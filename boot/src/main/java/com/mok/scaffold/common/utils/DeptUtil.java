package com.mok.scaffold.common.utils;

import java.util.*;
import java.util.stream.Collectors;

import org.springframework.util.CollectionUtils;

import com.mok.scaffold.modules.sys.vo.DeptVo;

/**
 * 部门树
 */
public class DeptUtil {

    public static List<DeptVo> transToTree(List<DeptVo> sources) {
        if (CollectionUtils.isEmpty(sources)) {
            return Collections.emptyList();
        }
        Map<Long, DeptVo> sourceMap = sources.stream().collect(Collectors.toMap(DeptVo::getId, e -> e));
        Map<Long, List<DeptVo>> pIdToChildrenListMap =
            sources.stream().collect(Collectors.groupingBy(DeptVo::getParentId));
        List<Long> willBeRemovedIdList = new LinkedList<>();
        for (Map.Entry<Long, List<DeptVo>> entry : pIdToChildrenListMap.entrySet()) {
            DeptVo leaf = sourceMap.get(entry.getKey());
            if (Objects.isNull(leaf)) {
                continue;
            }
            leaf.setChildren(
                entry.getValue().stream().sorted(Comparator.comparing(DeptVo::getSort)).collect(Collectors.toList()));
            willBeRemovedIdList.add(entry.getKey());
        }
        willBeRemovedIdList.forEach(pIdToChildrenListMap::remove);
        // 获取顶级
        return pIdToChildrenListMap.values().stream().flatMap(Collection::stream)
            .sorted(Comparator.comparing(DeptVo::getSort)).collect(Collectors.toList());
    }
}
