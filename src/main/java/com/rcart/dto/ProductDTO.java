package com.rcart.dto;

import java.util.Date;

public record ProductDTO(Integer id, String productName, String productCategory, Integer quantity, Date addedDate, String dealerDetails, Double price) {
}
