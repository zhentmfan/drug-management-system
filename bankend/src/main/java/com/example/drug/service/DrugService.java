package com.example.drug.service;

import com.example.drug.domain.Drug;
import com.example.drug.domain.DrugDetail;
import com.example.drug.domain.DrugQueryParam;
import com.example.drug.mapper.DrugMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DrugService {
    @Autowired
    DrugMapper drugMapper;

    public List<DrugDetail> list(DrugQueryParam param) {
        return drugMapper.list(param);
    }

    public int add(Drug drug) {
        return drugMapper.add(drug);
    }

    public int edit(Drug drug) {
        return drugMapper.edit(drug);
    }

    public int delete(Long[] ids) {
        return drugMapper.delete(ids);
    }
}