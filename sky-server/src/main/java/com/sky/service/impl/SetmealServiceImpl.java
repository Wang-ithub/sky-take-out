package com.sky.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sky.dto.SetmealDTO;
import com.sky.dto.SetmealPageQueryDTO;
import com.sky.entity.Setmeal;
import com.sky.entity.SetmealDish;
import com.sky.mapper.SetmealMapper;
import com.sky.result.PageResult;
import com.sky.service.SetmealService;
import com.sky.vo.SetmealVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SetmealServiceImpl implements SetmealService {

    @Autowired
    private SetmealMapper setmealMapper;

    /**
     * 分页查询套餐
     * @param setmealPageQueryDTO
     * @return
     */
    @Override
    public PageResult pageQuery(SetmealPageQueryDTO setmealPageQueryDTO) {
        //开始分页查询
        PageHelper.startPage(setmealPageQueryDTO.getPage(), setmealPageQueryDTO.getPageSize());
        //查询套餐
        Page<SetmealVO> page = setmealMapper.pageQuery(setmealPageQueryDTO);
        return new PageResult(page.getTotal(),page.getResult());
    }

    /**
     * 根据id查询套餐
     *
     */
    @Override
    @Transactional
    public SetmealVO getById(Integer id) {
        //查询套餐
        SetmealVO setmealVO = setmealMapper.getByid(id);
        //查询套餐对应的菜品
        List<SetmealDish> setmealDishes = setmealMapper.getsetmealwithdish(id);
        //将菜品放入套餐中
        setmealVO.setSetmealDishes(setmealDishes);
        return setmealVO;
    }

    /**
     * 修改套餐
     */
    @Transactional
    @Override
    public void update(SetmealDTO setmealDTO) {
        //修改套餐
        setmealMapper.update(setmealDTO);
        //删除套餐对应的菜品
        setmealMapper.deleteSetmealDish(setmealDTO.getId());
        //修改套餐对应的菜品
        List<SetmealDish> setmealDishes = setmealDTO.getSetmealDishes();
        if(setmealDishes != null){
            for (SetmealDish setmealDish : setmealDishes) {
                setmealMapper.addSetmealDish(setmealDish);
            }
        }
    }

    /**
     * 添加套餐
     */
    @Override
    public void add(SetmealDTO setmealDTO) {
        Setmeal setmeal = new Setmeal();
        BeanUtils.copyProperties(setmealDTO, setmeal);
        //添加套餐
        setmealMapper.add(setmeal);
        //添加套餐对应的菜品
        List<SetmealDish> setmealDishes = setmealDTO.getSetmealDishes();
        if(setmealDishes != null){
            for (SetmealDish setmealDish : setmealDishes) {
                setmealMapper.addSetmealDish(setmealDish);
            }
        }
    }
}
