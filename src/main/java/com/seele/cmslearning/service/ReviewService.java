package com.seele.cmslearning.service;

import com.seele.cmslearning.dto.SubmitReviewRequest;
import com.seele.cmslearning.entity.AppReviewRecord;
import com.seele.cmslearning.mapper.ReviewMapper;
import com.seele.cmslearning.vo.ReviewSubmissionVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private static final int PENDING_STATUS = 0;

    private final ReviewMapper reviewMapper;

    @Transactional
    public ReviewSubmissionVO submit(SubmitReviewRequest request) {
        AppReviewRecord reviewRecord = new AppReviewRecord();
        reviewRecord.setAppName(request.getAppName());
        reviewRecord.setPackageName(request.getPackageName());
        reviewRecord.setVersionCode(request.getVersionCode());
        reviewRecord.setVersionName(request.getVersionName());
        reviewRecord.setApkUrl(request.getApkUrl());
        reviewRecord.setSubmitter(request.getSubmitter());
        reviewRecord.setReviewStatus(PENDING_STATUS);

        reviewMapper.insert(reviewRecord);
        return new ReviewSubmissionVO(reviewRecord.getId(), "PENDING");
    }
}
