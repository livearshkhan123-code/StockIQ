package com.stockmaket.backend.Model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(
        name = "stock-price",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"stock_id","date"})
        }
    )
@Getter
@Setter
@NoArgsConstructor
public class StockPrice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate date;

    @Column(precision = 19,scale = 4)
    private BigDecimal open;
    @Column(precision = 19,scale = 4)
    private BigDecimal high;
    @Column(precision = 19,scale = 4)
    private BigDecimal low;
    @Column(precision = 19,scale = 4)
    private BigDecimal close;
    @Column(precision = 19,scale = 4)
    private BigDecimal last;
    @Column(precision = 19,scale = 4)
    private BigDecimal prev_close;

    private Long volume;

    @Column(precision = 19,scale = 4)
    private BigDecimal turnover;

    private Integer trades;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="stock_id",nullable = false)
    private Stock stock;
}
