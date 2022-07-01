package com.citc.reporting.controller;

import com.citc.reporting.dto.ApiOldDynamicAgilePlanDto;
import com.citc.reporting.service.StatisticTablesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author shahaiinfo666
 */
@RestController
@RequestMapping(value = "/api/statistic")
public class ApiStatisticController {
    @Autowired
    private StatisticTablesService statisticTablesService;
    /**根据sql统计*/
    @GetMapping(value = "/selectDataBase/statisticTables")
    public ApiOldDynamicAgilePlanDto selectTables(@RequestParam String startTime, @RequestParam String endTime, @RequestParam List<String> projectIds,@RequestParam String organizationId) {
       return statisticTablesService.selectTables( startTime, endTime, projectIds,organizationId);
    }

}
