package com.citc.reporting.reportingenum;

public enum ReportingEnum {
    NET_COLLECTION("数据研发室", "1"),
    FIVE_COLLECTION("5G创新中心", "2"),
    NETPD_COLLECTION("产品研发室-内部","3"),
    NETRD_WCOLLECTION("网络中台研发室","4"),
    SHRDC_COLLECTION("上海研发中心","5"),
    WLCP_COLLECTION_TOB("产品研发室-2B","6"),
    WLCP_COLLECTION_TOC("产品研发室-2CH","7"),
    TEST_COLLECTION("产品研发室-2CH","8");

    private String name;

    private String value;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    ReportingEnum(String name, String value) {
        this.name = name;
        this.value = value;
    }

    public static ReportingEnum getById(String id){
        for(ReportingEnum transactType : values()){
            if (transactType.getValue().equals(id)) {
                //获取指定的枚举
                return transactType;
            }
        }
        return null;
    }
}
