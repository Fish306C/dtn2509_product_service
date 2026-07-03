package org.example.dtn2509productservice.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LockProductItemRequest
{
    @NotBlank
    private String productId;

    @Positive
    @NotNull
    private Integer quantity;
}
