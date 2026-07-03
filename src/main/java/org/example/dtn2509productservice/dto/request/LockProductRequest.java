package org.example.dtn2509productservice.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class LockProductRequest
{
    @Valid
    @NotEmpty
    private List<LockProductItemRequest> items;
}
