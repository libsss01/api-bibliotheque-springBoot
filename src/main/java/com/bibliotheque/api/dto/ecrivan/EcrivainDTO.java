package com.bibliotheque.api.dto.ecrivan;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;


public class EcrivainDTO {
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PostInput{
        @NotBlank
        private String nomEcrivain;
        @NotBlank
        private String prenomEcrivain;
        @NotNull
        @JsonFormat(pattern="yyyy-MM-dd")
        private LocalDate dateNaissanceEcrivain;
        @NotBlank
        private String nationaliteEcrivain;
        @NotBlank
        private String identifiantEcrivain;
        @NotBlank
        private String maisonEdition;
        @NotBlank
        private String type;
    }

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class PostOutput{

        private Long idEcrvain;

        private String nomEcrivain;

        private String prenomEcrivain;

        private LocalDate dateNaissanceEcrivain;

        private String nationaliteEcrivain;

        private String identifiantEcrivain;

        private String maisonEdition;

        private String type;

    }
}
