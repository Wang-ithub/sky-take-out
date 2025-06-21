package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface SetmealDishMapper {

    /**\
     * 根据菜品id查询关联的套餐id
     * @return
     */
    List<Long> selecrSetmealByDishId(List<Long> dishIds);
}