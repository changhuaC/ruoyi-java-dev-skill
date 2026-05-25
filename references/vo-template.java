package {{PACKAGE}};

import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

/**
 * {{VO_COMMENT}}
 *
 * @author {{AUTHOR}}
 * @date {{DATE}}
 */
@Data
public class {{VO_NAME}} implements Serializable {

    private static final long serialVersionUID = 1L;

{{FIELDS}}
}
