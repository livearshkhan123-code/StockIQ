package com.stockmaket.backend.dto;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class TejHQResponse {
    private List<TejHQPriceDto> data;

}
