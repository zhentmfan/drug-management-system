package com.example.drug.common.core.page;

import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

public class PageParamUtil {
    public static final String PAGENUM = "pageNum";
    public static final String PAGESIZE = "pageSize";
    public static final String ORDERCOLUMN = "orderByColumn";
    public static final String ISASC = "isAsc";

    private static String getParameter(String name) {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        return attributes.getRequest().getParameter(name);
    }

    public static PageDomain createPageRequest() {
        PageDomain pageDomain = new PageDomain();
        pageDomain.setPageNum(Integer.valueOf(getParameter(PAGENUM) == null ? "1" : getParameter(PAGENUM)));
        pageDomain.setPageSize(Integer.valueOf(getParameter(PAGESIZE) == null ? "10" : getParameter(PAGESIZE)));
        pageDomain.setOrderByColumn(getParameter(ORDERCOLUMN));
        pageDomain.setIsAsc(getParameter(ISASC));
        return pageDomain;
    }
}