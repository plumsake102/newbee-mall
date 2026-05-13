package com.dao;
import com.entity.MallUser;
import com.util.PageQueryUtil;
import org.apache.ibatis.annotations.Param;
import java.util.List;
public interface MallUserMapper {
    int deleteByPrimaryKey(Integer userId);
    int insert(MallUser record);
    int insertSelective(MallUser record);
    MallUser selectByPrimaryKey(Long userId);
    MallUser selectByLoginName(String loginName);
    MallUser selectByLoginNameAndPassword(@Param("longinName") String loginName,@Param("password") String password);
    int updateByPrimaryKeySelective(MallUser record);
    int updateByPrimaryKey(MallUser record);
    List<MallUser> findMallUserList(PageQueryUtil pageUtil);
    int getTotalMallUsers(PageQueryUtil pageQueryUtil);
    int lockUserBatch(@Param("ids") Long[] ids ,@Param("lockStatus") int lockStatus);
}
