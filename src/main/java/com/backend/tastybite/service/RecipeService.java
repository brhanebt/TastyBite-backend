package com.backend.tastybite.service;

import com.backend.tastybite.config.RecipeMapper;
import com.backend.tastybite.dto.RecipeDTO;
import com.backend.tastybite.dto.RecipeSaveDTO;
import com.backend.tastybite.dto.RecipeUpdateDTO;
import com.backend.tastybite.model.Recipe;
import com.backend.tastybite.repo.RecipeRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecipeService {
    private final RecipeRepository recipeRepository;
    private final ModelMapper modelMapper;
    private final RecipeMapper recipeMapper;

    public RecipeDTO getRecipeById(Long recipeId) {
        var recipeOpt = recipeRepository.findById(recipeId);
        if (recipeOpt.isPresent()) {
            Recipe recipe = recipeOpt.get();
            return modelMapper.map(recipe, RecipeDTO.class);
        } else {
            return null;
        }
    }

    public RecipeDTO getRecipeByName(String title) {
        var recipeOpt = recipeRepository.findByTitle(title);
        if (recipeOpt.isPresent()) {
            Recipe recipe = recipeOpt.get();
            return modelMapper.map(recipe, RecipeDTO.class);
        } else {
            return null;
        }
    }

    public List<RecipeDTO> getAllRecipes() {

        var recipes = recipeRepository.findAll();
        if (recipes.isEmpty()) {
            return List.of();
        } else {
            return recipes.stream()
                    .map(recipe -> modelMapper.map(recipe, RecipeDTO.class))
                    .toList();
        }
    }

    public RecipeDTO saveRecipe(RecipeSaveDTO recipeSaveDTO) {
        var newRecipe = recipeMapper.recipeSaveDtoToRecipe(recipeSaveDTO);
        //var newRecipe = modelMapper.map(recipeSaveDTO, Recipe.class);
        var savedRecipe = recipeRepository.save(newRecipe);
        return modelMapper.map(savedRecipe, RecipeDTO.class);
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
            return modelMapper.map(updatedRecipe, RecipeDTO.class);
        } else{
            var newRecipe = recipeRepository.save(new Recipe(
                    null,
                    recipeUpdateDTO.getTitle(),
                    recipeUpdateDTO.getDescription(),
                    recipeUpdateDTO.getIngredients(),
                    recipeUpdateDTO.getInstructions(),
                    recipeUpdateDTO.getImageUrl()
            ));
            return modelMapper.map(newRecipe, RecipeDTO.class);
        }
    }

    public void deleteRecipe(Long recipeId) {
        recipeRepository.deleteById(recipeId);
    }
}
