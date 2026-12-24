package com.stockmaket.backend.dto;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class TejHQPriceDto {
    private LocalDate date;
    private BigDecimal open;
    private BigDecimal high;
    private BigDecimal low;
    private BigDecimal close;
    private BigDecimal last;

    private BigDecimal prev_close;

    private Long volume;
    private BigDecimal turnover;
    private Integer trades;

}
