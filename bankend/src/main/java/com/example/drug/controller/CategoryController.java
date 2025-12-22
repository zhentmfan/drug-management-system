package com.example.drug.controller;

import com.example.drug.common.core.controller.BaseController;
import com.example.drug.common.core.domain.AjaxResult;
import com.example.drug.common.core.page.TableDataInfo;
import com.example.drug.domain.Category;
import com.example.drug.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/category")
public class CategoryController extends BaseController {

    @Autowired
    CategoryService categoryService;

    @PostMapping
    public AjaxResult add(@RequestBody Category category) {
        return toAjax(categoryService.add(category));
    }

    @GetMapping
    public TableDataInfo list(Category category) {
        startPage();
        List<Category> list = categoryService.list(category);
        return getDataByPage(list);
    }

    @PutMapping
    public AjaxResult edit(@RequestBody Category category) {
        return toAjax(categoryService.edit(category));
    }

    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(categoryService.delete(ids));
    }
}