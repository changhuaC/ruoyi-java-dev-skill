---
name: ruoyi-java-dev
description: Use when developing or modifying Java backend code in this RuoYi-based project. Covers layered architecture (Controller/Service/Mapper/XML), naming conventions, code templates, MyBatis Plus usage, database migration patterns, and the full development workflow from SQL to Controller. Trigger when the user asks to add a new module, CRUD endpoints, business logic, or database changes in expert-management-system-service.
---

# RuoYi Java Development - Expert Management Platform

## Project Context

This is a customized RuoYi v3.8.7 project for the Expert Management System.

### Tech Stack

| Layer | Technology | Version |
|-------|-----------|---------|
| Framework | Spring Boot | 2.5.15 |
| ORM | MyBatis Plus | 3.5.2 |
| Pagination | PageHelper | 1.4.6 |
| Pool | Druid | 1.2.20 |
| Cache | Redis (Lettuce) | - |
| JSON | Fastjson2 | 2.0.43 |
| Auth | Spring Security + JWT | 0.9.1 |
| Java | JDK 1.8 (runs on 17) | - |

### Maven Module Map

```
expert-common/       = Common utils, BaseEntity, BaseController, exceptions
expert-framework/    = Security, filters, AOP, datasource, interceptors
expert-system/       = System management (sys_user, sys_role, sys_menu...)
expert-service/      = Expert core business (t_expert_info, t_expert_audit...)
expert-project/      = Project management (t_project_info, t_project_expert...)
expert-worktask/     = Work tasks
expert-quartz/       = Scheduled jobs
expert-generator/    = Code generator
expert-web/          = Controllers + startup + config
```

**Rule: All Controllers go into `expert-web/src/main/java/com/hjkz/web/controller/`.**

---

## Naming Conventions

| Layer | Pattern | Example |
|-------|---------|---------|
| Business Table | t_xxx | t_selection_rule |
| System Table | sys_xxx | sys_place |
| Domain Entity | TXxx (T-prefix biz, Sys-prefix system) | TSelectionRule, SysPlace |
| DTO (input) | XxxDTO / XxxQueryDTO | SelectionRuleDTO |
| VO (output) | XxxVO | SelectionRuleVO |
| Service Interface | ITXxxService | ITSelectionRuleService |
| Service Impl | TXxxServiceImpl | TSelectionRuleServiceImpl |
| Mapper Interface | TXxxMapper extends BaseMapper<TXxx> | TSelectionRuleMapper |
| Mapper XML | TXxxMapper.xml | TSelectionRuleMapper.xml |
| Controller | TXxxController extends BaseController | TSelectionRuleController |

### Package Paths

```
com.hjkz.common.core.controller = BaseController
com.hjkz.common.core.domain     = BaseEntity, AjaxResult
com.hjkz.common.core.page       = TableDataInfo
com.hjkz.system.domain/mapper/service = System management
com.hjkz.expert.domain/mapper/service = Expert business
com.hjkz.project.service         = Project business
com.hjkz.web.controller.xxx      = Controllers
```

---

## Development Workflow (MUST follow this order)

### Step 1: Database Migration SQL
- File: db/update_YYYYMMDD_description.sql
- Use ALTER TABLE or CREATE TABLE IF NOT EXISTS
- Every business table MUST include:
  create_by varchar(64), create_time datetime, update_by varchar(64),
  update_time datetime, del_flag char(1) default '0', remark varchar(500)

### Step 2: Domain Entity
- extends BaseEntity (provides createBy, createTime, updateBy, updateTime, remark)
- @TableId on PK, @TableLogic on delFlag, @Data (Lombok)
- @Excel(name="...") on fields for export
- Put in appropriate module under domain/

### Step 3: DTO & VO
- DTOs in dto/, VOs in vo/

### Step 4: Mapper Interface
- extends BaseMapper<TXxx>, declare custom query methods

### Step 5: Mapper XML
- Path: src/main/resources/mapper/xxx/TXxxMapper.xml
- Standard: <resultMap> + <sql id="...Vo"> + <select/insert/update/delete>
- Always: WHERE del_flag = '0'

### Step 6: Service Interface + Impl
- Interface: ITXxxService
- Impl: @Service + @Autowired mapper
- Use LambdaQueryWrapper, DateUtils.getNowDate(), SecurityUtils.getUsername()

### Step 7: Controller
- @RestController @RequestMapping("/xxx") extends BaseController
- startPage() before list -> getDataTable(list)
- toAjax(rows) for writes, AjaxResult.success(data) for single result
- @Log on write endpoints, @PreAuthorize for permissions

### Step 8: Register in Menu (sys_menu + sys_role_menu)

---

## Controller Template

@RestController
@RequestMapping("/selection/rule")
public class TSelectionRuleController extends BaseController {
    @Autowired
    private ITSelectionRuleService selectionRuleService;

    @GetMapping("/list")
    public TableDataInfo list(SelectionRuleQueryDTO queryDTO) {
        startPage();
        List<SelectionRuleVO> list = selectionRuleService.selectRuleList(queryDTO);
        return getDataTable(list);
    }

    @GetMapping("/{ruleId}")
    public AjaxResult getInfo(@PathVariable Long ruleId) {
        return success(selectionRuleService.selectRuleById(ruleId));
    }

    @PostMapping
    @Log(title = "...", businessType = BusinessType.INSERT)
    public AjaxResult add(@RequestBody SelectionRuleDTO dto) {
        return toAjax(selectionRuleService.insertRule(dto));
    }

    @PutMapping
    @Log(title = "...", businessType = BusinessType.UPDATE)
    public AjaxResult edit(@RequestBody SelectionRuleDTO dto) {
        return toAjax(selectionRuleService.updateRule(dto));
    }

    @DeleteMapping("/{ruleIds}")
    @Log(title = "...", businessType = BusinessType.DELETE)
    public AjaxResult remove(@PathVariable Long[] ruleIds) {
        return toAjax(selectionRuleService.deleteRuleByIds(ruleIds));
    }
}

---

## ServiceImpl Template

@Service
public class TSelectionRuleServiceImpl implements ITSelectionRuleService {
    @Autowired
    private TSelectionRuleMapper ruleMapper;

    @Override
    public List<SelectionRuleVO> selectRuleList(SelectionRuleQueryDTO queryDTO) {
        return ruleMapper.selectRuleList(queryDTO);
    }

    @Override
    public int insertRule(SelectionRuleDTO dto) {
        TSelectionRule entity = new TSelectionRule();
        BeanUtils.copyProperties(dto, entity);
        entity.setCreateTime(DateUtils.getNowDate());
        entity.setCreateBy(SecurityUtils.getUsername());
        return ruleMapper.insert(entity);
    }

    @Override
    public int updateRule(SelectionRuleDTO dto) {
        TSelectionRule entity = new TSelectionRule();
        BeanUtils.copyProperties(dto, entity);
        entity.setUpdateTime(DateUtils.getNowDate());
        entity.setUpdateBy(SecurityUtils.getUsername());
        return ruleMapper.updateById(entity);
    }

    @Override
    public int deleteRuleByIds(Long[] ruleIds) {
        return ruleMapper.deleteBatchIds(Arrays.asList(ruleIds));
    }
}

---

## Key Imports

// Base
import com.hjkz.common.core.controller.BaseController;
import com.hjkz.common.core.domain.BaseEntity;
import com.hjkz.common.core.domain.AjaxResult;
import com.hjkz.common.core.page.TableDataInfo;

// Annotations
import com.hjkz.common.annotation.Log;
import com.hjkz.common.annotation.Excel;
import com.hjkz.common.enums.BusinessType;

// Utils
import com.hjkz.common.utils.DateUtils;
import com.hjkz.common.utils.SecurityUtils;

// MyBatis Plus
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;

// Exception
import com.hjkz.common.exception.ServiceException;

---

## Verification Checklist

- [ ] Domain extends BaseEntity
- [ ] Domain PK has @TableId
- [ ] Domain delFlag has @TableLogic
- [ ] Mapper XML WHERE includes del_flag = '0'
- [ ] Controller list calls startPage() before service
- [ ] Controller writes have @Log
- [ ] Service sets createTime/createBy on insert, updateTime/updateBy on update
- [ ] SQL file in db/ with date prefix
- [ ] New table has all 6 audit columns

---

## References

For complete file templates with {{placeholder}} variables, see references/ directory:

| Template | Description |
|----------|-------------|
| references/sql-template.sql | CREATE TABLE migration with audit columns |
| references/domain-template.java | Entity class extending BaseEntity |
| references/dto-template.java | DTO (input/query) class |
| references/vo-template.java | VO (output) class |
| references/mapper-interface-template.java | Mapper extending BaseMapper |
| references/mapper-xml-template.xml | MyBatis XML with CRUD + pagination |
| references/service-interface-template.java | Service interface |
| references/service-impl-template.java | Service implementation |
| references/controller-template.java | Controller with full CRUD + export |

All placeholders use `{{VARIABLE_NAME}}` format. After replacing, the files compile directly in this project.
