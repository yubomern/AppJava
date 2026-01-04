package com.example.demo.service;

import com.example.demo.dtos.stockexit.CreateStockExitDto;
import com.example.demo.dtos.stockexit.UpdateStockExitDto;
import com.example.demo.models.StockExit;

import java.util.List;

public interface IStockExitService {
    StockExit createStockExit(CreateStockExitDto createStockExitDto);

    StockExit getStockExitById(Long id);

    List<StockExit> getStockExitByArticle(Long id);

    List<StockExit> getAllStockExit();

    StockExit updateStockExit(UpdateStockExitDto updateStockExitDto, Long id);
}
