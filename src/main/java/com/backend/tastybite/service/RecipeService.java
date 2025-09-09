package com.backend.tastybite.service;

import com.backend.tastybite.dto.RecipeDTO;
import com.backend.tastybite.dto.RecipeSaveDTO;
import com.backend.tastybite.dto.RecipeUpdateDTO;
import com.backend.tastybite.model.Recipe;
import com.backend.tastybite.repo.RecipeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecipeService {
    private final RecipeRepository recipeRepository;

    public RecipeDTO getRecipeById(Long recipeId) {
        return recipeRepository.findById(recipeId)
                .map(recipe -> new RecipeDTO(
                        recipe.getId(),
                        recipe.getTitle(),
                        recipe.getDescription(),
                        recipe.getIngredients(),
                        recipe.getInstructions(),
                        recipe.getImageUrl()
                ))
                .orElse(null);
    }

    public RecipeDTO getRecipeByName(String title) {
        return recipeRepository.findByTitle(title).map(recipe -> new RecipeDTO(
                recipe.getId(),
                recipe.getTitle(),
                recipe.getDescription(),
                recipe.getIngredients(),
                recipe.getInstructions(),
                recipe.getImageUrl()
        )).orElse(null);
    }

    public List<RecipeDTO> getAllRecipes() {
        return recipeRepository.findAll().stream().map(recipe -> new RecipeDTO(
                recipe.getId(),
                recipe.getTitle(),
                recipe.getDescription(),
                recipe.getIngredients(),
                recipe.getInstructions(),
                recipe.getImageUrl()
        )).toList();
    }

    public RecipeDTO saveRecipe(RecipeSaveDTO recipeSaveDTO) {
        var recipe = recipeRepository.save(new Recipe(
                null,
                recipeSaveDTO.getTitle(),
                recipeSaveDTO.getDescription(),
                recipeSaveDTO.getIngredients(),
                recipeSaveDTO.getInstructions(),
                recipeSaveDTO.getImageUrl()
        ));
        return new RecipeDTO(
                recipe.getId(),
                recipe.getTitle(),
                recipe.getDescription(),
                recipe.getIngredients(),
                recipe.getInstructions(),
                recipe.getImageUrl()
        );
    }

    public RecipeDTO updateRecipe(RecipeUpdateDTO recipeUpdateDTO) {
        var existingRecipeOpt = recipeRepository.findById(recipeUpdateDTO.getId());
        if (existingRecipeOpt.isPresent()) {
            var existingRecipe = existingRecipeOpt.get();
            existingRecipe.setTitle(recipeUpdateDTO.getTitle());
            existingRecipe.setDescription(recipeUpdateDTO.getDescription());
            existingRecipe.setIngredients(recipeUpdateDTO.getIngredients());
            existingRecipe.setInstructions(recipeUpdateDTO.getInstructions());
            existingRecipe.setImageUrl(recipeUpdateDTO.getImageUrl());

            var updatedRecipe = recipeRepository.save(existingRecipe);
            return new RecipeDTO(
                    updatedRecipe.getId(),
                    updatedRecipe.getTitle(),
                    updatedRecipe.getDescription(),
                    updatedRecipe.getIngredients(),
                    updatedRecipe.getInstructions(),
                    updatedRecipe.getImageUrl()
            );
        } else{
            var newRecipe = recipeRepository.save(new Recipe(
                    null,
                    recipeUpdateDTO.getTitle(),
                    recipeUpdateDTO.getDescription(),
                    recipeUpdateDTO.getIngredients(),
                    recipeUpdateDTO.getInstructions(),
                    recipeUpdateDTO.getImageUrl()
            ));
            return new RecipeDTO(
                    newRecipe.getId(),
                    newRecipe.getTitle(),
                    newRecipe.getDescription(),
                    newRecipe.getIngredients(),
                    newRecipe.getInstructions(),
                    newRecipe.getImageUrl()
            );
        }
    }

    public void deleteRecipe(Long recipeId) {
        recipeRepository.deleteById(recipeId);
    }
}
