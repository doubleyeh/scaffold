package com.mok.scaffold.common.entity;

import java.io.Serializable;


public class QueryDto implements Serializable {

    public String likeStr(String val){
        return "%"+val+"%";
    }
}
