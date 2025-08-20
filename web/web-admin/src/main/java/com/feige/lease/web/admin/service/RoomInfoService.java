package com.feige.lease.web.admin.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.feige.lease.model.entity.RoomInfo;
import com.baomidou.mybatisplus.extension.service.IService;
import com.feige.lease.web.admin.vo.room.RoomDetailVo;
import com.feige.lease.web.admin.vo.room.RoomItemVo;
import com.feige.lease.web.admin.vo.room.RoomQueryVo;
import com.feige.lease.web.admin.vo.room.RoomSubmitVo;

/**
* @author liubo
* @description 针对表【room_info(房间信息表)】的数据库操作Service
* @createDate 2023-07-24 15:48:00
*/
public interface RoomInfoService extends IService<RoomInfo> {

    void saveOrUpdateRoom(RoomSubmitVo roomSubmitVo);

    IPage<RoomItemVo> pageRoomItem(IPage<RoomItemVo> page, RoomQueryVo queryVo);

    RoomDetailVo getRoomDetailById(Long id);

    void removeRoomById(Long id);
}
