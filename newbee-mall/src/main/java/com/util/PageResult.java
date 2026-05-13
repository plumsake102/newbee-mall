package com.util;

import java.util.List;
import java.io.Serializable;
import io.swagger.v3.oas.annotations.media.Schema;
public class PageResult<T> implements Serializable {
    @Schema(description = "总记录数")
    private int totalCount;
    @Schema(description = "每页记录数")
    private int pageSize;
    @Schema(description = "总页数")
    private int totalPage;
    @Schema(description = "当前页数")
    private int currPage;
    @Schema(description = "列表数据")
    private List<T> list;


    public PageResult(List<T>list,int totalCount,int pageSize,int currPage)
    {
        this.list=list;
        this.totalCount=totalCount;
        this.pageSize=pageSize;
        this.currPage=currPage;
        this.totalPage=(int)Math.ceil((double)totalCount/pageSize);
    }

    public int getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(int totalCount) {
        this.totalCount = totalCount;
    }

    public int getPageSize() {
        return pageSize;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public int getTotalPage() {
        return totalPage;
    }

    public void setTotalPage(int totalPage) {
        this.totalPage = totalPage;
    }

    public int getCurrPage() {
        return currPage;
    }

    public void setCurrPage(int currPage) {
        this.currPage = currPage;
    }

    public List<T> getList() {
        return list;
    }

    public void setList(List<T> list) {
        this.list = list;
    }

}
