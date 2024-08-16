package or.example.piseth_phoneshop.service;

import or.example.piseth_phoneshop.dto.BrandDTO;
import or.example.piseth_phoneshop.entity.Brand;
import or.example.piseth_phoneshop.request.BrandRequest;

import java.util.List;


public interface BrandService {

    void createBrand(Brand brand);
    List<BrandDTO> getAllBrand();
    BrandDTO getBrandById(Integer id);
    BrandDTO insertBrand(BrandRequest brandRequest);
}
