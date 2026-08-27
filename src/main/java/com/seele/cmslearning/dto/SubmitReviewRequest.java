package com.seele.cmslearning.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class SubmitReviewRequest {

    @NotBlank(message = "must not be blank")
    @Size(max = 128, message = "must be at most 128 characters")
    private String appName;

    @NotBlank(message = "must not be blank")
    @Size(max = 255, message = "must be at most 255 characters")
    private String packageName;

    @NotNull(message = "must not be null")
    @Positive(message = "must be greater than 0")
    private Long versionCode;

    @NotBlank(message = "must not be blank")
    @Size(max = 64, message = "must be at most 64 characters")
    private String versionName;

    @NotBlank(message = "must not be blank")
    @Size(max = 1024, message = "must be at most 1024 characters")
    private String apkUrl;

    @NotBlank(message = "must not be blank")
    @Size(max = 64, message = "must be at most 64 characters")
    private String submitter;
}
