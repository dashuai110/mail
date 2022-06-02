package com.citc.reporting.controller;

import com.citc.reporting.dto.ApiOldDynamicAgilePlanDto;
import com.citc.reporting.service.StatisticTablesService;
import com.mysql.cj.util.LogUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Slf4j
@RestController
@RequestMapping(value = "/api/statistic")
public class ApiStatisticController {
    @Autowired
    private StatisticTablesService statisticTablesService;
    /**根据sql统计*/
    @GetMapping(value = "/selectDataBase/statisticTables")
    public ApiOldDynamicAgilePlanDto selcetTables(@RequestParam String startTime, @RequestParam String endTime, @RequestParam List<String> projectIds,@RequestParam String organizationId) {
        log.info("fegin调用进来了");

        return statisticTablesService.selcetTables( startTime, endTime, projectIds);
    }
}
