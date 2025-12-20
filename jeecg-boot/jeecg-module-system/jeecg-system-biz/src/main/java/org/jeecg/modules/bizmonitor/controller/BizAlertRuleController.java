package org.jeecg.modules.bizmonitor.controller;

import org.jeecg.modules.bizmonitor.entity.BizAlertRule;
import org.jeecg.modules.bizmonitor.service.IBizAlertRuleService;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.jeecg.common.system.base.controller.JeecgController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Description: 预警规则表
 * @Author: jeecg-boot
 * @Date: 2025-01-01
 * @Version: V1.0
 */
@RestController
@RequestMapping("/monitor/bizAlertRule")
public class BizAlertRuleController extends JeecgController<BizAlertRule, IBizAlertRuleService> {

}
