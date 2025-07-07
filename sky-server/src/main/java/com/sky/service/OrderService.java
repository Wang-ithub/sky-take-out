package com.sky.service;

import com.sky.dto.OrdersSubmitDTO;
import com.sky.result.PageResult;
import com.sky.vo.OrderSubmitVO;

public interface OrderService {
    /**
     * 用户下单
     */
    OrderSubmitVO submitOrder(OrdersSubmitDTO ordersSubmitDTO);

    /**
     * 查询历史订单
     */
    PageResult pageQuery(int pageNum, int pageSize, Integer status);

    /**
     * 再来一单
     * @param id
     */
    void repetition(Long id);
}
