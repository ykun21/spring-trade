package com.springseason.spring_trade.order.dto;

import com.springseason.spring_trade.order.enums.*;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import org.antlr.v4.runtime.misc.NotNull;

@Schema(description = "Order placement payload (Kite Connect order params)")
public record PlaceOrderRequest(
    @Schema(
            description = "Trading symbol",
            example = "INFY",
            requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank
        String tradingSymbol,
    @Schema(description = "Exchange", example = "NSE", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank
        String exchange,
    @Schema(description = "BUY or SELL", requiredMode = Schema.RequiredMode.REQUIRED) @NotNull
        TransactionType transactionType,
    @Schema(description = "MARKET / LIMIT / SL / SL_M", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull
        OrderType orderType,
    @Schema(description = "Product (CNC / MIS / NRML)", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull
        Product product,
    @Schema(description = "Order validity (DAY / IOC)", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull
        Validity validity,
    @Schema(
            description = "Quantity, must be > 0",
            example = "10",
            requiredMode = Schema.RequiredMode.REQUIRED)
        @Positive
        int quantity,
    @Schema(description = "Limit price (required for LIMIT orders)", example = "1540.00")
        BigDecimal price,
    @Schema(description = "Trigger price (required for SL / SL_M orders)", example = "1535.00")
        BigDecimal triggerPrice,
    @Schema(description = "Disclosed quantity for iceberg orders", example = "0") @Min(0)
        int disclosedQuantity,
    @Schema(description = "Free-text tag, max 20 chars", example = "algo-1") @Size(max = 20)
        String tag) {}
