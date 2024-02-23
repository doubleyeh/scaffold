package com.mok.scaffold.modules.sys.dto;

import com.mok.scaffold.common.entity.QueryDto;
import com.mok.scaffold.common.repository.SqlFilter;
import lombok.*;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.relational.core.sql.SQL;
import org.springframework.data.relational.core.sql.Table;

import java.util.Objects;

@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserDto extends QueryDto {

    private Long deptId;

    private String userName;

    private String nickName;

    private String phone;

    /** 状态：0 禁用, 1正常 */
    private Integer state = 1;

    /**
     * 用户类型 0员工用户，1客户用户
     */
    private Integer userType;

    public SqlFilter toSqlFilter(){
        Table table = SQL.table("sys_user");

        return SqlFilter.create()
                .and(table.column("dept_id").isEqualTo(SQL.literalOf(this.deptId)), Objects.nonNull(this.deptId))
                .and(table.column("state").isEqualTo(SQL.literalOf(this.state)),Objects.nonNull(this.state))
                .and(table.column("user_type").isEqualTo(SQL.literalOf(this.state)),Objects.nonNull(this.userType))
                .and(table.column("user_name").like(SQL.literalOf(likeStr(this.userName))), StringUtils.isNotBlank(this.userName))
                .and(table.column("nick_name").like(SQL.literalOf(likeStr(this.nickName))), StringUtils.isNotBlank(this.nickName))
                .and(table.column("phone").like(SQL.literalOf(likeStr(this.phone))), StringUtils.isNotBlank(this.phone))
                ;
    }
}
