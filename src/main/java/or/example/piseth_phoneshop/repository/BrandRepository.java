package or.example.piseth_phoneshop.repository;

import or.example.piseth_phoneshop.entity.brand.Brand;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BrandRepository extends JpaRepository<Brand, Integer> {
}
