package com.mok.scaffold.modules.sys.vo;

import com.mok.scaffold.modules.sys.entity.Dept;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DeptVo extends Dept {

    private List<DeptVo> children;
}
