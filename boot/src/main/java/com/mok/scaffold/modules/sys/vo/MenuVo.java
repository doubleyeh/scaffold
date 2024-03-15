package com.mok.scaffold.modules.sys.vo;

import com.mok.scaffold.modules.sys.entity.Menu;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class MenuVo extends Menu {

    private List<MenuVo> children = new ArrayList<>();

    private Long roleId;
}
