package project.bai1.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class CartItemDTO {
    @NotBlank(message = "UserId is required")
    private String userId;
    @NotBlank(message = "ProductId is required")
    private String productId;
    @Min(value = 1, message = "Quantity more than 0")
    private Integer quantity;

}
