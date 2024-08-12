package or.example.piseth_phoneshop.service;

import or.example.piseth_phoneshop.dto.BrandDTO;
import or.example.piseth_phoneshop.entity.Brand;


public interface BrandService {
    void createBrand(Brand brand);

    BrandDTO getBrandById(Integer id);
}
