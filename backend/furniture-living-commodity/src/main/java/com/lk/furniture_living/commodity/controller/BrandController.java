package com.lk.furniture_living.commodity.controller;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

//import org.apache.shiro.authz.annotation.RequiresPermissions;
import com.lk.common.valid.SaveGroup;
import com.lk.common.valid.UpdateGroup;
import com.lk.common.valid.UpdateIsshowGroup;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.lk.furniture_living.commodity.entity.BrandEntity;
import com.lk.furniture_living.commodity.service.BrandService;
import com.lk.common.utils.PageUtils;
import com.lk.common.utils.R;


/**
 * 家居品牌
 *
 * @author lk
 * @email 1573002354@qq.com
 * @date 2026-03-19 17:19:44
 */
@RestController
@RequestMapping("commodity/brand")
public class BrandController {
    @Autowired
    private BrandService brandService;

    /**
     * 列表
     */
    @RequestMapping("/list")
//    @RequiresPermissions("commodity:brand:list")
    public R list(@RequestParam Map<String, Object> params) {
        PageUtils page = brandService.queryPage(params);

        return R.ok().put("page", page);
    }


    /**
     * 信息
     */
    @RequestMapping("/info/{id}")
//    @RequiresPermissions("commodity:brand:info")
    public R info(@PathVariable("id") Long id) {
        BrandEntity brand = brandService.getById(id);

        return R.ok().put("brand", brand);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
//    @RequiresPermissions("commodity:brand:save")
    public R save(@Validated({SaveGroup.class}) @RequestBody BrandEntity brand/*, BindingResult bindingResult*/) {
//        if (bindingResult.hasErrors()) {
//            // 收集后端校验的错误信息
//            Map<String, String> map = new HashMap<>();
//            bindingResult.getFieldErrors().forEach((item) -> {
//                String key = item.getField();
//                String value = item.getDefaultMessage();
//                map.put(key, value);
//            });
//            return R.error(400, "后端校验不通过").put("data", map);
//        }
        brandService.save(brand);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
//    @RequiresPermissions("commodity:brand:update")
    public R update(@Validated({UpdateGroup.class}) @RequestBody BrandEntity brand) {
        brandService.updateById(brand);
        return R.ok();
    }

    /**
     * switch控件修改isshow时调用
     */
    @RequestMapping("/update/isshow")
//    @RequiresPermissions("commodity:brand:update")
    public R updateIsshow(@Validated({UpdateIsshowGroup.class}) @RequestBody BrandEntity brand) {
        brandService.updateById(brand);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
//    @RequiresPermissions("commodity:brand:delete")
    public R delete(@RequestBody Long[] ids) {
        brandService.removeByIds(Arrays.asList(ids));

        return R.ok();
    }

}
