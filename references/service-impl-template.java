package {{PACKAGE}};

import java.util.Arrays;
import java.util.List;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.hjkz.common.utils.DateUtils;
import com.hjkz.common.utils.SecurityUtils;
{{DOMAIN_IMPORT}}
{{MAPPER_IMPORT}}
{{DTO_IMPORT}}
{{VO_IMPORT}}
{{SERVICE_INTERFACE_IMPORT}}

/**
 * {{TABLE_COMMENT}}Service业务层处理
 *
 * @author {{AUTHOR}}
 * @date {{DATE}}
 */
@Service
public class {{SERVICE_IMPL_NAME}} implements {{SERVICE_INTERFACE_NAME}}
{
    @Autowired
    private {{MAPPER_NAME}} {{MAPPER_VAR}};

    /**
     * 查询{{TABLE_COMMENT}}
     *
     * @param {{PK_FIELD}} {{TABLE_COMMENT}}主键
     * @return {{TABLE_COMMENT}}
     */
    @Override
    public {{DOMAIN_NAME}} select{{DOMAIN_NAME}}By{{PK_NAME}}(Long {{PK_FIELD}})
    {
        return {{MAPPER_VAR}}.selectById({{PK_FIELD}});
    }

    /**
     * 查询{{TABLE_COMMENT}}列表
     *
     * @param {{QUERY_PARAM}} 查询条件
     * @return {{TABLE_COMMENT}}集合
     */
    @Override
    public List<{{VO_NAME}}> select{{DOMAIN_NAME}}List({{QUERY_DTO_NAME}} {{QUERY_PARAM}})
    {
        return {{MAPPER_VAR}}.select{{DOMAIN_NAME}}List({{QUERY_PARAM}});
    }

    /**
     * 新增{{TABLE_COMMENT}}
     *
     * @param {{DTO_PARAM}} 新增数据
     * @return 结果
     */
    @Override
    public int insert{{DOMAIN_NAME}}({{DTO_NAME}} {{DTO_PARAM}})
    {
        {{DOMAIN_NAME}} entity = new {{DOMAIN_NAME}}();
        BeanUtils.copyProperties({{DTO_PARAM}}, entity);
        entity.setCreateTime(DateUtils.getNowDate());
        entity.setCreateBy(SecurityUtils.getUsername());
        return {{MAPPER_VAR}}.insert(entity);
    }

    /**
     * 修改{{TABLE_COMMENT}}
     *
     * @param {{DTO_PARAM}} 修改数据
     * @return 结果
     */
    @Override
    public int update{{DOMAIN_NAME}}({{DTO_NAME}} {{DTO_PARAM}})
    {
        {{DOMAIN_NAME}} entity = new {{DOMAIN_NAME}}();
        BeanUtils.copyProperties({{DTO_PARAM}}, entity);
        entity.setUpdateTime(DateUtils.getNowDate());
        entity.setUpdateBy(SecurityUtils.getUsername());
        return {{MAPPER_VAR}}.updateById(entity);
    }

    /**
     * 批量删除{{TABLE_COMMENT}}
     *
     * @param {{PK_FIELD}}s 需要删除的{{TABLE_COMMENT}}主键
     * @return 结果
     */
    @Override
    public int delete{{DOMAIN_NAME}}By{{PK_NAME}}s(Long[] {{PK_FIELD}}s)
    {
        return {{MAPPER_VAR}}.deleteBatchIds(Arrays.asList({{PK_FIELD}}s));
    }
}
