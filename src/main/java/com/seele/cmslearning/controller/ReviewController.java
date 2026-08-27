package com.seele.cmslearning.controller;

import com.seele.cmslearning.common.ApiResponse;
import com.seele.cmslearning.dto.SubmitReviewRequest;
import com.seele.cmslearning.service.ReviewService;
import com.seele.cmslearning.vo.ReviewSubmissionVO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<ReviewSubmissionVO> submit(@Valid @RequestBody SubmitReviewRequest request) {
        return ApiResponse.success(reviewService.submit(request));
    }
}
