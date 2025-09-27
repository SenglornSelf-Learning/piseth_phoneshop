package piseth_phoneshop.service;

import piseth_phoneshop.dto.BrandDTO;
import piseth_phoneshop.request.BrandRequest;

import java.util.List;


public interface BrandService {
    List<BrandDTO> getAllBrand();
    List<BrandDTO> findBrandByName(String brandName);
    BrandDTO getBrandById(Integer id);
    BrandDTO insertBrand(BrandRequest brandRequest);
    BrandDTO updateBrand(Integer id, BrandRequest brandRequest);
    BrandDTO deleteBrand(Integer id);
    List<BrandDTO> searchBrands(String brandName, String description);
}
