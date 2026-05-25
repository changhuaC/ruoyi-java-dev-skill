-- {{DESCRIPTION}}
-- @author {{AUTHOR}}
-- @date {{DATE}}

CREATE TABLE IF NOT EXISTS `{{TABLE_NAME}}` (
    `{{PK_COLUMN}}`       bigint        NOT NULL AUTO_INCREMENT COMMENT '{{PK_COMMENT}}',
{{COLUMN_DEFS}}
    `create_by`   varchar(64)  DEFAULT ''    COMMENT '创建者',
    `create_time` datetime     DEFAULT NULL  COMMENT '创建时间',
    `update_by`   varchar(64)  DEFAULT ''    COMMENT '更新者',
    `update_time` datetime     DEFAULT NULL  COMMENT '更新时间',
    `del_flag`    char(1)      DEFAULT '0'   COMMENT '删除标志（0正常 1删除）',
    `remark`      varchar(500) DEFAULT NULL  COMMENT '备注',
    PRIMARY KEY (`{{PK_COLUMN}}`){{INDEXES}}
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='{{TABLE_COMMENT}}';
