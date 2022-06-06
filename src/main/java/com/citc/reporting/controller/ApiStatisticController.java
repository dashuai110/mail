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

    /**迁移接口6点之前的*/
    @GetMapping(value = "/transferapi/statisticTables/{organizationId}/{startTime}/{endTime}")
    public void transferTables(@PathVariable("organizationId") String organizationId, @PathVariable("startTime") Long startTime, @PathVariable("endTime") Long endTime) {
        statisticTablesService.transferTablesApi(organizationId,startTime,endTime);
    }

    /**迁移接口6点之前的*/
    @GetMapping(value = "/transferapicase/statisticTables/{organizationId}/{startTime}/{endTime}")
    public void transferTablesApiCase(@PathVariable("organizationId") String organizationId, @PathVariable("startTime") Long startTime, @PathVariable("endTime") Long endTime ) {
        statisticTablesService.transferTablesApiCase(organizationId,startTime,endTime);
    }

    /**迁移接口6点之后的*/
    @GetMapping(value = "/transferAfterTables/statisticTables/{organizationId}/{startTime}/{endTime}")
    public void transferAfterTables(@PathVariable("organizationId") String organizationId,@PathVariable("startTime") Long startTime, @PathVariable("endTime") Long endTime  ) {
        statisticTablesService.transferAfterTables(organizationId,startTime,endTime);
    }

    /**迁移接口6点之后的*/
    @GetMapping(value = "/transferAfterApiCaseTables/statisticTables/{organizationId}/{startTime}/{endTime}")
    public void transferAfterApiCaseTables(@PathVariable("organizationId") String organizationId,@PathVariable("startTime") Long startTime, @PathVariable("endTime") Long endTime  ) {
        statisticTablesService.transferAfterApiCaseTables(organizationId,startTime,endTime);
    }
}
