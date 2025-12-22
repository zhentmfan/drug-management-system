package com.example.drug.controller;

import com.example.drug.common.core.controller.BaseController;
import com.example.drug.common.core.domain.AjaxResult;
import com.example.drug.common.core.page.TableDataInfo;
import com.example.drug.domain.Drug;
import com.example.drug.domain.DrugDetail;
import com.example.drug.domain.DrugQueryParam;
import com.example.drug.service.DrugService;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

@CrossOrigin
@RestController
@RequestMapping("/drug")
public class DrugController extends BaseController {

    @Autowired
    DrugService drugService;

    @GetMapping
    public TableDataInfo list(DrugQueryParam param) {
        startPage();
        List<DrugDetail> list = drugService.list(param);
        return getDataByPage(list);
    }

    @PostMapping("/upload")
    public String uploadPhoto(MultipartFile file) throws IOException {
        String ext = "." + FilenameUtils.getExtension(file.getOriginalFilename());
        String pre = UUID.randomUUID().toString().replace("-", "");
        String filePath = "../photo/" + pre + ext;
        FileUtils.copyInputStreamToFile(file.getInputStream(), new File(filePath));
        return filePath.replace("..", "");
    }

    @PostMapping
    public AjaxResult add(@RequestBody Drug drug) {
        return toAjax(drugService.add(drug));
    }

    @PutMapping
    public AjaxResult edit(@RequestBody Drug drug) {
        return toAjax(drugService.edit(drug));
    }

    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(drugService.delete(ids));
    }
}