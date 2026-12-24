package com.stockmaket.backend.Repository;

import com.stockmaket.backend.Model.Stock;
import com.stockmaket.backend.Model.StockPrice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface StockPriceRepository extends JpaRepository<StockPrice,Long> {

    List<StockPrice> findByStockSymbol(String symbol);
    Boolean existsByStockAndDate(Stock stock, LocalDate date);

    List<StockPrice> findByStock_SymbolOrderByDateAsc(String symbol);

    List<StockPrice> findByStockSymbolOrderByDateDesc(String symbol);

}
