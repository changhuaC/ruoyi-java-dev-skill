package {{PACKAGE}};

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.hjkz.common.annotation.Log;
import com.hjkz.common.core.controller.BaseController;
import com.hjkz.common.core.domain.AjaxResult;
import com.hjkz.common.core.page.TableDataInfo;
import com.hjkz.common.enums.BusinessType;
import com.hjkz.common.utils.poi.ExcelUtil;
{{SERVICE_IMPORT}}
{{DTO_IMPORT}}
{{VO_IMPORT}}

/**
 * {{TABLE_COMMENT}}Controller
 *
 * @author {{AUTHOR}}
 * @date {{DATE}}
 */
@RestController
@RequestMapping("/{{REQUEST_PATH}}")
public class {{CONTROLLER_NAME}} extends BaseController
{
    @Autowired
    private {{SERVICE_INTERFACE_NAME}} {{SERVICE_VAR}};

    /**
     * 查询{{TABLE_COMMENT}}列表
     */
    @PreAuthorize("@ss.hasPermi('{{PERM_PREFIX}}:list')")
    @GetMapping("/list")
    public TableDataInfo list({{QUERY_DTO_NAME}} {{QUERY_PARAM}})
    {
        startPage();
        List<{{VO_NAME}}> list = {{SERVICE_VAR}}.select{{DOMAIN_NAME}}List({{QUERY_PARAM}});
        return getDataTable(list);
    }

    /**
     * 导出{{TABLE_COMMENT}}列表
     */
    @PreAuthorize("@ss.hasPermi('{{PERM_PREFIX}}:export')")
    @Log(title = "{{TABLE_COMMENT}}", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, {{QUERY_DTO_NAME}} {{QUERY_PARAM}})
    {
        List<{{VO_NAME}}> list = {{SERVICE_VAR}}.select{{DOMAIN_NAME}}List({{QUERY_PARAM}});
        ExcelUtil<{{VO_NAME}}> util = new ExcelUtil<>({{VO_NAME}}.class);
        util.exportExcel(response, list, "{{TABLE_COMMENT}}数据");
    }

    /**
     * 获取{{TABLE_COMMENT}}详细信息
     */
    @PreAuthorize("@ss.hasPermi('{{PERM_PREFIX}}:query')")
    @GetMapping("/{{{PK_FIELD}}}")
    public AjaxResult getInfo(@PathVariable Long {{PK_FIELD}})
    {
        return success({{SERVICE_VAR}}.select{{DOMAIN_NAME}}By{{PK_NAME}}({{PK_FIELD}}));
    }

    /**
     * 新增{{TABLE_COMMENT}}
     */
    @PreAuthorize("@ss.hasPermi('{{PERM_PREFIX}}:add')")
    @Log(title = "{{TABLE_COMMENT}}", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody {{DTO_NAME}} {{DTO_PARAM}})
    {
        return toAjax({{SERVICE_VAR}}.insert{{DOMAIN_NAME}}({{DTO_PARAM}}));
    }

    /**
     * 修改{{TABLE_COMMENT}}
     */
    @PreAuthorize("@ss.hasPermi('{{PERM_PREFIX}}:edit')")
    @Log(title = "{{TABLE_COMMENT}}", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody {{DTO_NAME}} {{DTO_PARAM}})
    {
        return toAjax({{SERVICE_VAR}}.update{{DOMAIN_NAME}}({{DTO_PARAM}}));
    }

    /**
     * 删除{{TABLE_COMMENT}}
     */
    @PreAuthorize("@ss.hasPermi('{{PERM_PREFIX}}:remove')")
    @Log(title = "{{TABLE_COMMENT}}", businessType = BusinessType.DELETE)
    @DeleteMapping("/{{{PK_FIELD}}s}")
    public AjaxResult remove(@PathVariable Long[] {{PK_FIELD}}s)
    {
        return toAjax({{SERVICE_VAR}}.delete{{DOMAIN_NAME}}By{{PK_NAME}}s({{PK_FIELD}}s));
    }
}
