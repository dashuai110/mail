package com.citc.reporting.dao.mapper;


import com.citc.reporting.dao.entity.DownloadRecord;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface DownloadRecordRepository extends JpaRepository<DownloadRecord, Integer> {

    @Query("SELECT COUNT(d) FROM DownloadRecord d WHERE d.userId = :userId AND DATE(d.downloadTime) = CURRENT_DATE")
    Integer countTodayDownloadsByUserId(@Param("userId") Integer userId);

    @Query("SELECT COUNT(d) FROM DownloadRecord d WHERE d.userId = :userId AND d.productId = :productId")
    Integer countUserProductDownloads(@Param("userId") Integer userId, @Param("productId") Integer productId);

    List<DownloadRecord> findByUserIdOrderByDownloadTimeDesc(Integer userId);

    @Query("SELECT d FROM DownloadRecord d WHERE d.userId = :userId AND d.downloadTime BETWEEN :startDate AND :endDate ORDER BY d.downloadTime DESC")
    List<DownloadRecord> findByUserIdAndDateRange(@Param("userId") Integer userId,
                                                  @Param("startDate") Date startDate,
                                                  @Param("endDate") Date endDate);


    /**
     * 统计用户的总下载记录数量
     * @param userId 用户ID
     * @return 用户的下载记录总数
     */
    int countByUserId(Integer userId);


    /**
     * 分页查询用户的下载记录
     * @param userId 用户ID
     * @param pageable 分页参数
     * @return 分页的下载记录
     */
    Page<DownloadRecord> findByUserId(Integer userId, Pageable pageable);
}
