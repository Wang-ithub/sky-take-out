package com.sky.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sky.constant.MessageConstant;
import com.sky.constant.StatusConstant;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.exception.DeletionNotAllowedException;
import com.sky.mapper.DishFlavorMapper;
import com.sky.mapper.DishMapper;
import com.sky.mapper.SetmealDishMapper;
import com.sky.result.PageResult;
import com.sky.service.DishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DishServiceImpl implements DishService {

    @Autowired
    private DishMapper dishMapper;
    @Autowired
    private SetmealDishMapper setmealDishMapper;
    @Autowired
    private DishFlavorMapper dishFlavorMapper;

    /**
     * 菜品分页查询
     * @param dishPageQueryDTO
     * @return
     */
    @Override
    public PageResult pageQuery(DishPageQueryDTO dishPageQueryDTO) {
        //开启分页查询
        PageHelper.startPage(dishPageQueryDTO.getPage(),dishPageQueryDTO.getPageSize());
        //执行查询
        Page result = dishMapper.pageQuery(dishPageQueryDTO);

        return new PageResult(result.getTotal(),result.getResult());
    }

    /**
     * 批量删除菜品
     * @param ids
     */
    @Override
    public void delectByIds(List<Long> ids) {
        //判断是否是起售中的菜品
        for (Long id : ids) {
            Dish dish = dishMapper.selectByIds(id);
            if(dish.getStatus()== StatusConstant.ENABLE){
                //起售中的菜品不能删除
                throw new DeletionNotAllowedException(MessageConstant.DISH_ON_SALE);
            }
        }

        //判断是否关联了套餐
        List<Long> setmeal = setmealDishMapper.selecrSetmealByDishId(ids);
        if(setmeal!=null&&setmeal.size()>0){
            //关联了套餐，不能删除
            throw new DeletionNotAllowedException(MessageConstant.DISH_BE_RELATED_BY_SETMEAL);
        }

//        for (Long id : ids) {
//            Integer count = setmealDishMapper.countByDishId(id);
//            if(count>0){
//                //关联了套餐，不能删除
//                throw new DeletionNotAllowedException(MessageConstant.DISH_BE_RELATED_BY_SETMEAL);
//            }
//        }


        //删除菜品
        dishMapper.delectByIds(ids);

        //菜品关联的口味也删除
        dishFlavorMapper.delectByDishIds(ids);

    }
}
