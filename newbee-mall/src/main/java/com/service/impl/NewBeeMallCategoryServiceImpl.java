package com.service.impl;
import com.api.mall.vo.NewBeeMallIndexCategoryVO;
import com.api.mall.vo.SecondLevelCategoryVO;
import com.api.mall.vo.ThirdLevelCategoryVO;
import com.common.Constants;
import com.common.NewBeeMallCategoryLevelEnum;
import com.common.ServiceResultEnum;
import com.dao.GoodsCategoryMapper;
import com.entity.GoodsCategory;
import com.service.NewBeeMallCategoryService;
import com.util.BeanUtil;
import com.util.PageQueryUtil;
import com.util.PageResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.*;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.groupingBy;

@Service
public class NewBeeMallCategoryServiceImpl implements  NewBeeMallCategoryService {
    @Autowired
    private GoodsCategoryMapper goodsCategoryMapper;

    @Override
    public String saveCategory(GoodsCategory goodsCategory) {
        GoodsCategory temp = goodsCategoryMapper.selectByLevelAndName(goodsCategory.getCategoryLevel(), goodsCategory.getCategoryName());
        if (temp != null) {
            return ServiceResultEnum.SAME_CATEGORY_EXIST.getResult();
        }
        if (goodsCategoryMapper.insert(goodsCategory) > 0)
        {
            return ServiceResultEnum.SUCCESS.getResult();
        }
        return ServiceResultEnum.DB_ERROR.getResult();
    }


    @Override
    public String updateGoodsCategory(GoodsCategory goodsCategory)
    {
        GoodsCategory temp =goodsCategoryMapper.selectByPrimaryKey(goodsCategory.getCategoryId());
        if (temp == null) {
            return ServiceResultEnum.DATA_NOT_EXIST.getResult();
        }

        GoodsCategory temp2=goodsCategoryMapper.selectByLevelAndName(temp.getCategoryLevel(), temp.getCategoryName());
        if(temp2!=null&&!temp2.getCategoryId().equals(goodsCategory.getCategoryId())){
            //同名且不同id
            return ServiceResultEnum.DATA_NOT_EXIST.getResult();
        }

        goodsCategory.setUpdateTime(new Date());
        if(goodsCategoryMapper.updateByPrimaryKeySelective(goodsCategory)>0)
            return ServiceResultEnum.SUCCESS.getResult();

        return ServiceResultEnum.DB_ERROR.getResult();


    }

    @Override
    public GoodsCategory getGoodsCategoryById(Long id)
    {
        return   goodsCategoryMapper.selectByPrimaryKey(id);
    }

    @Override
    public Boolean deleteBatch(Long[] ids)
    {
        if(ids==null||ids.length<0){
            return false;
        }
        return  goodsCategoryMapper.deleteBatch(ids)>0;
    }



    @Override
    public PageResult getCategoriesPage(PageQueryUtil pageUtil) {
        List<GoodsCategory> goodsCategories = goodsCategoryMapper.findGoodsCategoryList(pageUtil);
        int total = goodsCategoryMapper.getTotalGoodsCategories(pageUtil);
        PageResult pageResult = new PageResult(goodsCategories, total, pageUtil.getLimit(), pageUtil.getPage());
        return pageResult;
    }


    @Override
    public List<GoodsCategory> selectByLevelAndParentIdsAndNumber(List<Long> parentIds, int categoryLevel) {
        return goodsCategoryMapper.selectByParentIdsAndLevelAndNumber(parentIds, categoryLevel,0);//0 代表查询所有
    }

    @Override
    public List<NewBeeMallIndexCategoryVO>getCategoriesForIndex(){
        List<NewBeeMallIndexCategoryVO> newBeeMallIndexCategoryVOS=new ArrayList<>();
        //获取一级分类的固定数量的数据
        List<GoodsCategory>firstLevelCategories=goodsCategoryMapper.selectByParentIdsAndLevelAndNumber(Collections.singletonList(0L),NewBeeMallCategoryLevelEnum.LEVEL_ONE.getLevel(),Constants.INDEX_CATEGORY_NUMBER);
        if(!CollectionUtils.isEmpty(firstLevelCategories)){
            List<Long>firstLevelCategoryIds=firstLevelCategories.stream().map(GoodsCategory::getCategoryId).collect(Collectors.toList());
            //获取二级分类
            if(!CollectionUtils.isEmpty(firstLevelCategoryIds)){
                List<Long>secondLevelCategoryIds=firstLevelCategories.stream().map(GoodsCategory::getCategoryId).collect(Collectors.toList());
                if(!CollectionUtils.isEmpty(secondLevelCategoryIds)){
                    List<GoodsCategory>thirdLevelCategories=goodsCategoryMapper.selectByParentIdsAndLevelAndNumber(secondLevelCategoryIds,NewBeeMallCategoryLevelEnum.LEVEL_THREE.getLevel(), 0);
                    if(!CollectionUtils.isEmpty(thirdLevelCategories)){
                        //根据parentId将thirdLevel分类
                        Map<Long ,List<GoodsCategory> >thirdLevelCategoryMap=thirdLevelCategories.stream().collect(groupingBy(GoodsCategory::getParentId));
                        List<SecondLevelCategoryVO>secondLevelCategoryVOS=new ArrayList<>();
                        //处理二级分类
                        for(GoodsCategory goodsCategory:thirdLevelCategories){
                            SecondLevelCategoryVO secondLevelCategoryVO=new SecondLevelCategoryVO();
                            BeanUtil.copyProperties(goodsCategory,secondLevelCategoryVO);
                            //如果二级分类下有数据则放入secondLevelCategoryVOS
                            if(thirdLevelCategoryMap.containsKey(goodsCategory.getCategoryId())){
                                //根据二级分类的id取出thirdLevelCategoryMap中的三级分类list
                                List<GoodsCategory>tempGoodsCategory=thirdLevelCategoryMap.get(goodsCategory.getCategoryId());
                                secondLevelCategoryVO.setThirdLevelCategoryVOS(BeanUtil.copyList(tempGoodsCategory,ThirdLevelCategoryVO.class));
                                secondLevelCategoryVOS.add(secondLevelCategoryVO);
                            }
                        }

                        //处理一级分类
                        if(!CollectionUtils.isEmpty(secondLevelCategoryIds)) {
                            //根据parentId将thirdLevelCategory分组
                            Map<Long, List<SecondLevelCategoryVO>> secondLevelCategoryVOMap = secondLevelCategoryVOS.stream().collect(groupingBy(SecondLevelCategoryVO::getParentId));
                            for (GoodsCategory firstCategory : firstLevelCategories) {
                                NewBeeMallIndexCategoryVO newBeeMallIndexCategoryVO = new NewBeeMallIndexCategoryVO();
                                BeanUtil.copyProperties(firstCategory, newBeeMallIndexCategoryVO);
                                //如果该一级分类下有数据则放入 newBeeMallIndexCategoryVOS 对象中
                                if (secondLevelCategoryVOMap.containsKey(firstCategory.getCategoryId())) {
                                    //根据一级分类的id取出secondLevelCategoryVOMap分组中的二级级分类list
                                    List<SecondLevelCategoryVO> tempGoodsCategories = secondLevelCategoryVOMap.get(firstCategory.getCategoryId());
                                    newBeeMallIndexCategoryVO.setSecondLevelCategoryVOS(tempGoodsCategories);
                                    newBeeMallIndexCategoryVOS.add(newBeeMallIndexCategoryVO);
                                }
                            }
                        }
                    }
                }
                return newBeeMallIndexCategoryVOS;
            }else {
                return null;
            }
        }


        return newBeeMallIndexCategoryVOS;
    }
}
