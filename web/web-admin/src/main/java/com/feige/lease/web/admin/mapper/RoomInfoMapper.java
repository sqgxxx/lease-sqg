package com.feige.lease.web.admin.mapper;

import com.feige.lease.model.entity.RoomInfo;
import com.feige.lease.web.admin.vo.room.RoomItemVo;
import com.feige.lease.web.admin.vo.room.RoomQueryVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;

/**
* @author liubo
* @description 针对表【room_info(房间信息表)】的数据库操作Mapper
* @createDate 2023-07-24 15:48:00
* @Entity com.feige.lease.model.RoomInfo
*/
public interface RoomInfoMapper extends BaseMapper<RoomInfo> {
    /**
     * 分页查询房间列表
     * @param page
     * @param queryVo
     * @return
     */
    IPage<RoomItemVo> pageRoomItem(IPage<RoomItemVo> page, RoomQueryVo queryVo);
}




