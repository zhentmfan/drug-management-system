package com.example.drug.common.core.controller;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.example.drug.common.core.page.PageDomain;
import com.example.drug.common.core.page.TableDataInfo;
import com.example.drug.common.core.page.PageParamUtil;
import com.example.drug.common.core.domain.AjaxResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;

public class BaseController {
    protected final Logger logger = LoggerFactory.getLogger(this.getClass());

    protected void startPage() {
        PageDomain pageDomain = PageParamUtil.createPageRequest();
        Integer pageNum = pageDomain.getPageNum();
        Integer pageSize = pageDomain.getPageSize();
        String orderBy = pageDomain.getOrderBy();
        PageHelper.startPage(pageNum, pageSize, orderBy);
    }

    protected TableDataInfo getDataByPage(List<?> list) {
        TableDataInfo tableData = new TableDataInfo();
        tableData.setCode(200);
        tableData.setMsg("查询成功");
        tableData.setRows(list);
        tableData.setTotal(new PageInfo(list).getTotal());
        return tableData;
    }

    protected AjaxResult toAjax(int rows) {
        return rows > 0 ? AjaxResult.success() : AjaxResult.error();
    }
}