package or.example.piseth_phoneshop.service;

import or.example.piseth_phoneshop.entity.Brand;


public interface BrandService {
    void createBrand(Brand brand);

    void getBrandById(Integer brandId);
}
