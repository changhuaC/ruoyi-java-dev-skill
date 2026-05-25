package {{PACKAGE}};

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
{{DOMAIN_IMPORT}}
{{VO_IMPORT}}

/**
 * {{TABLE_COMMENT}}Mapper接口
 *
 * @author {{AUTHOR}}
 * @date {{DATE}}
 */
public interface {{MAPPER_NAME}} extends BaseMapper<{{DOMAIN_NAME}}>
{
    /**
     * 查询{{TABLE_COMMENT}}列表
     *
     * @param {{QUERY_PARAM}} 查询条件
     * @return {{TABLE_COMMENT}}集合
     */
    public List<{{VO_NAME}}> select{{DOMAIN_NAME}}List({{QUERY_DTO_NAME}} {{QUERY_PARAM}});
}
