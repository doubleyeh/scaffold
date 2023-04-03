package com.mok.scaffold.modules.sys.api;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.querydsl.binding.QuerydslPredicate;
import org.springframework.util.CollectionUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.mok.scaffold.common.Constant;
import com.mok.scaffold.common.R;
import com.mok.scaffold.common.utils.DeptUtil;
import com.mok.scaffold.modules.sys.convert.DeptConvert;
import com.mok.scaffold.modules.sys.entity.Dept;
import com.mok.scaffold.modules.sys.service.DeptService;
import com.mok.scaffold.modules.sys.vo.DeptVo;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@RestController
@RequestMapping(value = Constant.API_PREFIX + "dept")
public class DeptApi {

    private final DeptService deptService;

    private final DeptConvert deptConvert;

    @PostMapping
    public R<Dept> add(@RequestBody @Validated final Dept dept) {
        return R.success(deptService.add(dept));
    }

    @GetMapping
    public R<List<DeptVo>> search(@QuerydslPredicate(root = Dept.class) Predicate predicate, final Pageable pageable) {
        if (predicate == null)
            predicate = new BooleanBuilder();
        final Page<Dept> page = deptService.searchPage(predicate, pageable);
        List<Dept> list = page.getContent();
        List<DeptVo> voList = deptConvert.toVoList(list);
        return R.success(CollectionUtils.isEmpty(voList) ? Collections.emptyList() : DeptUtil.transToTree(voList));
    }

    @GetMapping("/{id}")
    public R<Dept> detail(@PathVariable final Long id) {
        final Optional<Dept> Menu = deptService.get(id);
        return Menu.map(R::success).orElseGet(() -> R.error("未找到信息"));
    }

    @PutMapping
    public R<Dept> update(@RequestBody @Validated final Dept dept) {
        return R.success(deptService.update(dept));
    }

    @DeleteMapping("/{id}")
    public R<Boolean> delete(@PathVariable final Long id) {
        if (deptService.deleteById(id)) {
            return R.success(true);
        }
        return R.error("删除失败");
    }
}
