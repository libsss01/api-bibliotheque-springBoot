package com.bibliotheque.api.dto.livre;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

public class LivreDTO {

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PostInput {
        @NotBlank
        private String reference;
        @NotBlank
        private String titre;

        private String description;
        @NotNull
        private Integer nombreExemplaires;
        @NotNull
        private Integer limitAge;

        @NotBlank
        private String identifiantAuteur;
    }


    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PostOutput {

        private String reference;

        private String titre;

        private String description;

        private Integer nombreExemplaires;

        private Integer limitAge;

        private String identifiantAuteur;
    }
}
