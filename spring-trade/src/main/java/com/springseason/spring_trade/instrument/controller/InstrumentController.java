package com.springseason.spring_trade.instrument.controller;

import com.springseason.spring_trade.instrument.domain.Instrument;
import com.springseason.spring_trade.instrument.dto.InstrumentDto;
import com.springseason.spring_trade.instrument.repository.InstrumentRepository;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Instrument master search. Requires a bearer token.
 *
 * <p>Backs symbol lookup for the order and quote flows. Results are paginated.
 */
@Tag(name = "Instruments", description = "Search the tradable instrument master")
@SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("api/v1/instruments")
class InstrumentController {
  private final InstrumentRepository instruments;

  InstrumentController(InstrumentRepository repository) {
    this.instruments = repository;
  }

  @Operation(
      summary = "Search instruments",
      description =
          "Case-insensitive match against trading symbol or name. "
              + "Blank query returns all instruments. Supports page/size/sort.")
  @ApiResponses({
    @ApiResponse(responseCode = "200", description = "Page of matching instruments"),
    @ApiResponse(responseCode = "401", description = "Missing or invalid bearer token")
  })
  @GetMapping()
  Page<InstrumentDto> search(
      @Parameter(description = "Symbol or name fragment to match", example = "INFY")
          @RequestParam(defaultValue = "")
          String q,
      @ParameterObject @PageableDefault(size = 20, sort = "tradingSymbol") Pageable pageable) {
    Page<Instrument> page =
        q.isBlank()
            ? instruments.findAll(pageable)
            : instruments.findByTradingSymbolContainingIgnoreCaseOrNameContainingIgnoreCase(
                q, q, pageable);
    return page.map(InstrumentController::toDto);
  }

  static InstrumentDto toDto(Instrument i) {
    return new InstrumentDto(
        i.getInstrumentToken(),
        i.getTradingSymbol(),
        i.getName(),
        i.getExchange(),
        i.getSegment(),
        i.getInstrumentType(),
        i.getTickSize(),
        i.getLotSize() == null ? 1 : i.getLotSize());
  }
}
