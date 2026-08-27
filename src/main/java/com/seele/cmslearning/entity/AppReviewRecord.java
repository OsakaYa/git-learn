package com.seele.cmslearning.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@TableName("app_review_record")
public class AppReviewRecord {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String appName;
    private String packageName;
    private Long versionCode;
    private String versionName;
    private String apkUrl;
    private String submitter;
    private Integer reviewStatus;
    private String rejectReason;
    private String reviewedBy;
    private LocalDateTime reviewedAt;
    private LocalDateTime submittedAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
