package {{PACKAGE}};

import java.io.Serializable;
import lombok.Data;

/**
 * {{DTO_COMMENT}}
 *
 * @author {{AUTHOR}}
 * @date {{DATE}}
 */
@Data
public class {{DTO_NAME}} implements Serializable {

    private static final long serialVersionUID = 1L;

{{FIELDS}}
}
