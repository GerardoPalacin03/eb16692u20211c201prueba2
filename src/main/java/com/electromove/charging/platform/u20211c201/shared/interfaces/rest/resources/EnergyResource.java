package com.electromove.charging.platform.u20211c201.shared.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.math.BigDecimal;

/**
 * REST representation of an energy value, used in requests and responses.
 *
 * @param amount the amount of energy. A non-negative number with up to two decimals.
 * @param unit   the unit of the amount: KWH or WH.
 * @author Palacin Lazo Gerardo Valentin
 */
@Schema(
        name = "Energy",
        description = "Amount of energy with its unit",
        example = "{\"amount\": 25.00, \"unit\": \"KWH\"}"
)
public record EnergyResource(
        @NotNull(message = "{validation.not-null}")
        @DecimalMin(value = "0.00", message = "{validation.non-negative}")
        @Digits(integer = 13, fraction = 2, message = "{validation.energy-amount}")
        @Schema(description = "Amount of energy. It cannot be negative and has up to two decimals.", example = "25.00")
        BigDecimal amount,

        @NotBlank(message = "{validation.not-blank}")
        @Pattern(regexp = "^(KWH|WH)$", message = "{validation.energy-unit}")
        @Schema(description = "Unit of the amount. KWH for kilowatt-hour and WH for watt-hour.", example = "KWH", allowableValues = {"KWH", "WH"})
        String unit
) {
}
