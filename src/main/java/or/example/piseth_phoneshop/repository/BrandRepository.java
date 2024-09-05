package or.example.piseth_phoneshop.repository;

import or.example.piseth_phoneshop.dto.BrandDTO;
import or.example.piseth_phoneshop.entity.Brand;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BrandRepository extends JpaRepository<Brand, Integer> {
    List<Brand> findByBrandNameContainingIgnoreCase(String brandName);
}
