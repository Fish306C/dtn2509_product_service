package org.example.dtn2509productservice.dto.response;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductResponse
{
    private String id;

    @NotBlank
    private String name;

    @Positive
    @NotNull
    private Integer price;

    @Positive
    @NotNull
    private Integer stock;

    @NotBlank
    private String categoryId;
}
