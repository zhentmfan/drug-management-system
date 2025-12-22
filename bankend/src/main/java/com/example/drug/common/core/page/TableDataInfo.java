package com.example.drug.common.core.page;

import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.List;

@Data
@NoArgsConstructor
public class TableDataInfo implements Serializable {
    private long total;
    private List<?> rows;
    private int code;
    private String msg;

    public TableDataInfo(List<?> list, int total) {
        this.rows = list;
        this.total = total;
    }
}