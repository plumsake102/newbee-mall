package com.common;
//首页配置项，1搜索框热搜 2搜索下拉框热搜 3首页热销 4新品 5为你推荐
public enum IndexConfigTypeEnum {
    DEFAULT(0,"DEFAULT"),
    INDEX_CONFIG_HOTS(1,"INDEX_CONFIG_HOTS"),
    INDEX_SEARCH_DOWN_HOTS(2,"INDEX_SEARCH_DOWN_HOTS"),
    INDEX_GOODS_HOT(3,"INDEX_GOODS_HOT"),
    INDEX_GOODS_NEW(4,"INDEX_GOODS_NEW"),
    INDEX_GOODS_RECOMMEND(5,"INDEX_GOODS_RECOMMEND");
    private int type;
    private String name;

    IndexConfigTypeEnum(int type, String name) {
        this.type = type;
        this.name = name;
    }

    public static IndexConfigTypeEnum getIndexConfigTypeEnumByType(int type) {
        for (IndexConfigTypeEnum indexConfigTypeEnum : IndexConfigTypeEnum.values())
        {
            if(indexConfigTypeEnum.getType()==type)
            {
                return indexConfigTypeEnum;
            }
        }
        return DEFAULT;
    }

    public int getType() {return type;}
    public void setType(int type){this.type = type;}
    public String getName() {return name;}
    public void setName(String name){this.name = name;}

}
