package org.afiss.billingservice.repository;

import org.afiss.billingservice.entities.ProductItem;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.List;
@RepositoryRestResource
public interface ProductItemRepository extends JpaRepository<ProductItem,Long> {

    List<ProductItem> findByBillId(Long billId);
}
