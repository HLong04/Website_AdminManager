package com.training.service;

import java.util.Map;

import com.training.model.ResponseDataModel;

public interface ProductService {

	ResponseDataModel searchWithConditions(Map<String, Object> searchConditions, int pageNumber);
}