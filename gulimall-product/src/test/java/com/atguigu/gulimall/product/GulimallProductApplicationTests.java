package com.atguigu.gulimall.product;

import com.atguigu.gulimall.product.entity.BrandEntity;
import com.atguigu.gulimall.product.service.BrandService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class GulimallProductApplicationTests {
    @Autowired
    private BrandService brandService;

    @Test
    void contextLoads() {
    }
    @Test
    public void test(){
        //c
//        BrandEntity brandEntity = new BrandEntity();
//        brandEntity.setName("华为华为");
//        brandService.save(brandEntity);
//        System.out.println("保存成功");
        //u
//        BrandEntity brandEntity = new BrandEntity();
//        brandEntity.setBrandId(34L);
//        brandEntity.setName("华为");
//        brandService.updateById(brandEntity);
        //d
//        brandService.removeById(34L);
        //q
//        List<BrandEntity> brandId = brandService.list(new QueryWrapper<BrandEntity>().eq("brand_id", 34L));
//        brandId.forEach(System.out::println);

    }
}
