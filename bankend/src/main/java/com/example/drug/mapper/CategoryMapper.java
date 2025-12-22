package com.example.drug.mapper;

import com.example.drug.domain.Category;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface CategoryMapper {
    @Insert("INSERT INTO category(name, descp) VALUES(#{name}, #{descp})")
    int insert(Category category);

    @Select({
            "<script>",
            "SELECT id, name, descp FROM category",
            "<where>",
            "   <if test='name != null'>AND name LIKE CONCAT('%', #{name}, '%')</if>",
            "   <if test='descp != null'>AND descp LIKE CONCAT('%', #{descp}, '%')</if>",
            "</where>",
            "</script>"
    })
    List<Category> list(Category category);

    @Update({
            "<script>",
            "UPDATE category ",
            "<set>",
            "   <if test='name != null'>name = #{name},</if>",
            "   <if test='descp != null'>descp = #{descp},</if>",
            "</set>",
            "WHERE id = #{id}",
            "</script>"
    })
    int edit(Category category);

    @Delete({
            "<script>",
            "DELETE FROM category WHERE id IN ",
            "<foreach collection='array' item='id' open='(' close=')' separator=','>",
            "#{id}",
            "</foreach>",
            "</script>"
    })
    int delete(Long[] ids);
}