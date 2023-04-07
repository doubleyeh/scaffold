package com.mok.scaffold.modules.sys.vo;

import java.util.ArrayList;
import java.util.List;

import com.mok.scaffold.modules.sys.entity.Menu;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class MenuVo extends Menu {

    private List<MenuVo> children = new ArrayList<>();
}
