package {{PACKAGE}};

import java.util.List;
import {{DOMAIN_PACKAGE}}.{{DOMAIN_NAME}};
{{VO_IMPORT}}

/**
 * {{TABLE_COMMENT}}Service接口
 *
 * @author {{AUTHOR}}
 * @date {{DATE}}
 */
public interface {{SERVICE_INTERFACE_NAME}}
{
    /**
     * 查询{{TABLE_COMMENT}}
     *
     * @param {{PK_FIELD}} {{TABLE_COMMENT}}主键
     * @return {{TABLE_COMMENT}}
     */
    public {{VO_OR_DOMAIN}} select{{DOMAIN_NAME}}By{{PK_NAME}}(Long {{PK_FIELD}});

    /**
     * 查询{{TABLE_COMMENT}}列表
     *
     * @param {{QUERY_DTO_NAME}} 查询条件
     * @return {{TABLE_COMMENT}}集合
     */
    public List<{{VO_NAME}}> select{{DOMAIN_NAME}}List({{QUERY_DTO_NAME}} {{QUERY_PARAM}});

    /**
     * 新增{{TABLE_COMMENT}}
     *
     * @param {{DTO_NAME}} 新增数据
     * @return 结果
     */
    public int insert{{DOMAIN_NAME}}({{DTO_NAME}} {{DTO_PARAM}});

    /**
     * 修改{{TABLE_COMMENT}}
     *
     * @param {{DTO_NAME}} 修改数据
     * @return 结果
     */
    public int update{{DOMAIN_NAME}}({{DTO_NAME}} {{DTO_PARAM}});

    /**
     * 批量删除{{TABLE_COMMENT}}
     *
     * @param {{PK_FIELD}}s 需要删除的{{TABLE_COMMENT}}主键集合
     * @return 结果
     */
    public int delete{{DOMAIN_NAME}}By{{PK_NAME}}s(Long[] {{PK_FIELD}}s);
}
