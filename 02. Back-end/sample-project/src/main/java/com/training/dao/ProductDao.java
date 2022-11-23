package com.training.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.training.entity.ProductEntity;

/**
 * This interface is used to declare functions to react with Database for Product Entities
 * 
 * @author Red Devil
 * @since 2020-10-10
 */
@Repository
public interface ProductDao extends JpaRepository<ProductEntity, Long>, JpaSpecificationExecutor<ProductEntity> {
}
