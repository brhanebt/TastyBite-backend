package com.backend.tastybite.config;

import com.backend.tastybite.dto.RecipeDTO;
import com.backend.tastybite.dto.RecipeSaveDTO;
import com.backend.tastybite.model.Recipe;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RecipeMapper {

    @Mapping(target = "title", source = "recipesavedto.title")
    Recipe recipeSaveDtoToRecipe(RecipeSaveDTO recipesavedto);
}
