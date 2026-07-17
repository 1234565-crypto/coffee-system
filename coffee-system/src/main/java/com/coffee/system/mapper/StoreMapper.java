package com.coffee.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.coffee.system.entity.Store;
import org.apache.ibatis.annotations.Mapper;

/**
 * 门店Mapper
 */
@Mapper
public interface StoreMapper extends BaseMapper<Store> {
}