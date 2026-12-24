package com.stockmaket.backend.Service;

import com.stockmaket.backend.Model.Stock;
import com.stockmaket.backend.Repository.StockRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StockService {

    @Autowired
    StockRepository stockRepository;


    public ResponseEntity<List<Stock>> getAllStocks() {
        return new ResponseEntity<>(stockRepository.findAll(), HttpStatus.OK);
    }

    public ResponseEntity<Stock> getStockBYId(Long id) {
        Stock stock = (stockRepository.findById(id).orElse(null));
        if(stock!=null){
            return new ResponseEntity<>(stock,HttpStatus.OK);
        }
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

    public ResponseEntity<Stock> AddQuestion(Stock stock) {
        return new ResponseEntity<>(stockRepository.save(stock),HttpStatus.OK);
    }

    public ResponseEntity<Stock> getBySymbol(String symbol) {
        Stock stock = stockRepository.findBySymbol(symbol).orElse(null);
        if(stock!=null){
            return new ResponseEntity<>(stock,HttpStatus.OK);
        }
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);


    }
}
