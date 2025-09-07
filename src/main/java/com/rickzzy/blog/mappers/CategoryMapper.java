package com.rickzzy.blog.mappers;

import com.rickzzy.blog.domain.PostStatus;
import com.rickzzy.blog.domain.dtos.CategoryDto;
import com.rickzzy.blog.domain.dtos.CreateCategoryRequest;
import com.rickzzy.blog.domain.entities.Category;
import com.rickzzy.blog.domain.entities.Post;
import com.rickzzy.blog.repositories.CategoryRepository;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface  CategoryMapper {
    @Mapping(target = "postCount", source = "posts", qualifiedByName = "calculatePostCount")
    CategoryDto toDto(Category category);

    Category toEntity(CreateCategoryRequest createCategoryRequest);
    @Named("calculatePostCount")
    default long calculatePostCount(List<Post> posts){
        if(null == posts) return 0;
        return posts.stream()
                .filter(post -> PostStatus.PUBLISHED.equals(post.getStatus()))
                .count();
    }
}
