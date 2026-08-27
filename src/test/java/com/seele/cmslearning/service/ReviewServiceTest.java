package com.seele.cmslearning.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doAnswer;

import com.seele.cmslearning.dto.SubmitReviewRequest;
import com.seele.cmslearning.entity.AppReviewRecord;
import com.seele.cmslearning.mapper.ReviewMapper;
import com.seele.cmslearning.vo.ReviewSubmissionVO;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ReviewServiceTest {

    @Mock
    private ReviewMapper reviewMapper;

    @InjectMocks
    private ReviewService reviewService;

    @Test
    void submit_shouldInsertPendingRecordAndReturnGeneratedId() {
        SubmitReviewRequest request = new SubmitReviewRequest();
        request.setAppName("CMS Learning");
        request.setPackageName("com.seele.cmslearning");
        request.setVersionCode(1L);
        request.setVersionName("1.0.0");
        request.setApkUrl("https://example.com/cms-learning.apk");
        request.setSubmitter("seele");
        doAnswer(invocation -> {
            AppReviewRecord record = invocation.getArgument(0);
            record.setId(1L);
            return 1;
        }).when(reviewMapper).insert(any(AppReviewRecord.class));

        ReviewSubmissionVO response = reviewService.submit(request);

        assertThat(response.getId()).isEqualTo(1L);
        assertThat(response.getReviewStatus()).isEqualTo("PENDING");
    }
}
