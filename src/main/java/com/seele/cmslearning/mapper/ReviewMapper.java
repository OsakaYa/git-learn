package com.seele.cmslearning.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.seele.cmslearning.entity.AppReviewRecord;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ReviewMapper extends BaseMapper<AppReviewRecord> {
}
