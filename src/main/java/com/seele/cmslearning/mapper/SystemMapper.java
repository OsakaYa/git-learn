package com.seele.cmslearning.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface SystemMapper {

    @Select("SELECT DATABASE()")
    String currentDatabase();
}
