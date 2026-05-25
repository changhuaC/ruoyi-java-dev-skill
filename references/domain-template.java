package {{PACKAGE}};

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import lombok.Data;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.hjkz.common.annotation.Excel;
import com.hjkz.common.core.domain.BaseEntity;

/**
 * {{TABLE_COMMENT}}对象 {{TABLE_NAME}}
 *
 * @author {{AUTHOR}}
 * @date {{DATE}}
 */
@Data
public class {{DOMAIN_NAME}} extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** {{PK_COMMENT}} */
    @TableId
    private Long {{PK_FIELD}};

{{FIELDS}}
}
