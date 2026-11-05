package com.bibliotheque.api.dto.livre;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder

public class UpdateLivreDTO {



    @NoArgsConstructor
    @AllArgsConstructor
    @Data
    @Builder
    public static class PostInput {
        private String reference;

        private String titre;

        private String description;

        private Integer nombreExemplaires;

        private Integer limitAge;

        private String identifiantAuteur;
    }

}
