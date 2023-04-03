package com.mok.scaffold.modules.sys.vo;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Data;

/**
 * 用户菜单
 */
@Data
public class Router implements Serializable {

    @JsonIgnore
    private Long id;
    @JsonIgnore
    private Long parentId;

    private String path;

    /**
     * 唯一
     */
    private String name;

    private String component;

    private String redirect;

    private RouterMeta meta;

    private List<Router> children;

    @Data
    public static class RouterMeta implements Serializable {
        /**
         * 显示名称
         */
        private String title;

        private Boolean isLink;

        private Boolean isHide;

        private Boolean isKeepAlive;

        private Boolean isAffix;

        private Boolean isFrame;

        private String icon = "iconfont icon-caidan";
    }
}
