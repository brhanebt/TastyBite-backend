package com.backend.tastybite.controller;

import com.backend.tastybite.dto.RecipeDTO;
import com.backend.tastybite.dto.RecipeSaveDTO;
import com.backend.tastybite.dto.RecipeUpdateDTO;
import com.backend.tastybite.service.RecipeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/recipes")
@CrossOrigin(origins = "http://localhost:4200", methods = {RequestMethod.DELETE, RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.PATCH})
public class RecipeController {
    private final RecipeService recipeService;

    @GetMapping("{recipeId}")
    public RecipeDTO getRecipe(@PathVariable Long recipeId) {
        return recipeService.getRecipeById(recipeId);
    }

    @GetMapping("/by-name/{name}")
    public RecipeDTO getRecipe(String name) {
        return recipeService.getRecipeByName(name);
    }

    @GetMapping()
    public List<RecipeDTO> getAllRecipes() {
        return recipeService.getAllRecipes();
    }

    @PostMapping
    public RecipeDTO saveRecipe(@RequestBody RecipeSaveDTO recipeSaveDTO) {
        return recipeService.saveRecipe(recipeSaveDTO);
    }

    @PutMapping
    public RecipeDTO updateRecipe(@RequestBody RecipeUpdateDTO recipeUpdateDTO) {
        return recipeService.updateRecipe(recipeUpdateDTO);
    }

    @DeleteMapping("/{recipeId}")
    public void deleteRecipe(@PathVariable Long recipeId) {
        recipeService.deleteRecipe(recipeId);
    }
}
