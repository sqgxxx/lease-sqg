package com.feige.lease.web.admin.mapper;

import com.feige.lease.model.entity.ApartmentFeeValue;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.feige.lease.web.admin.vo.fee.FeeValueVo;

import java.util.List;

/**
* @author liubo
* @description 针对表【apartment_fee_value(公寓&杂费关联表)】的数据库操作Mapper
* @createDate 2023-07-24 15:48:00
* @Entity com.feige.lease.model.ApartmentFeeValue
*/
public interface ApartmentFeeValueMapper extends BaseMapper<ApartmentFeeValue> {

    List<FeeValueVo> selectListByApartmentId(Long id);
}




