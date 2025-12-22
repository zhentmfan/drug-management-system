package com.example.drug.mapper;

import com.example.drug.domain.Drug;
import com.example.drug.domain.DrugDetail;
import com.example.drug.domain.DrugQueryParam;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface DrugMapper {

    @Select({
            "<script>",
            "SELECT d.id, d.name, d.descp, d.photoUrl, d.manufacturer, ",
            "d.price, d.stock, d.specification, d.usage_method AS usageMethod, ",
            "d.production_date AS productionDate, d.expire_date AS expireDate, ",
            "d.cat_id AS catId, c.name AS categoryName ",
            "FROM drug d LEFT JOIN category c ON d.cat_id = c.id ",
            "<where>",
            "   <if test='catId != null and catId != 0'>AND d.cat_id = #{catId}</if>",
            "   <if test='name != null and name != \"\"'>AND d.name LIKE CONCAT('%', #{name}, '%')</if>",
            "   <if test='manufacturer != null and manufacturer != \"\"'>AND d.manufacturer LIKE CONCAT('%', #{manufacturer}, '%')</if>",
            "   <if test='descp != null and descp != \"\"'>AND d.descp LIKE CONCAT('%', #{descp}, '%')</if>",
            "   <if test='price1 != null'>AND d.price &gt;= #{price1}</if>",
            "   <if test='price2 != null'>AND d.price &lt;= #{price2}</if>",
            "   <if test='stockMin != null'>AND d.stock &gt;= #{stockMin}</if>",
            "   <if test='stockMax != null'>AND d.stock &lt;= #{stockMax}</if>",
            "</where>",
            "ORDER BY d.id DESC",
            "</script>"
    })
    List<DrugDetail> list(DrugQueryParam param);

    @Insert({
            "INSERT INTO drug(name, descp, photoUrl, manufacturer, price, stock, ",
            "specification, usage_method, production_date, expire_date, cat_id) ",
            "VALUES(#{name}, #{descp}, #{photoUrl}, #{manufacturer}, #{price}, #{stock}, ",
            "#{specification}, #{usageMethod}, #{productionDate}, #{expireDate}, #{catId})"
    })
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int add(Drug drug);

    @Update({
            "<script>",
            "UPDATE drug ",
            "<set>",
            "   <if test='name != null'>name = #{name},</if>",
            "   <if test='descp != null'>descp = #{descp},</if>",
            "   <if test='photoUrl != null'>photoUrl = #{photoUrl},</if>",
            "   <if test='manufacturer != null'>manufacturer = #{manufacturer},</if>",
            "   <if test='price != null'>price = #{price},</if>",
            "   <if test='stock != null'>stock = #{stock},</if>",
            "   <if test='specification != null'>specification = #{specification},</if>",
            "   <if test='usageMethod != null'>usage_method = #{usageMethod},</if>",
            "   <if test='productionDate != null'>production_date = #{productionDate},</if>",
            "   <if test='expireDate != null'>expire_date = #{expireDate},</if>",
            "   <if test='catId != null'>cat_id = #{catId},</if>",
            "</set>",
            "WHERE id = #{id}",
            "</script>"
    })
    int edit(Drug drug);

    @Delete({
            "<script>",
            "DELETE FROM drug WHERE id IN ",
            "<foreach collection='ids' item='id' open='(' separator=',' close=')'>",
            "#{id}",
            "</foreach>",
            "</script>"
    })
    int delete(@Param("ids") Long[] ids);
}