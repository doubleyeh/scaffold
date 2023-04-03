package com.mok.scaffold.modules.sys.vo;

import java.util.List;

import com.mok.scaffold.modules.sys.entity.Dept;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class DeptVo extends Dept {

    private List<DeptVo> children;
}
