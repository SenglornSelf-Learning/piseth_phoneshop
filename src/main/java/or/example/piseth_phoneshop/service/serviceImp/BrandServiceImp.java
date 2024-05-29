package or.example.piseth_phoneshop.service.serviceImp;

import or.example.piseth_phoneshop.entity.Brand;
import or.example.piseth_phoneshop.repository.BrandRepository;
import or.example.piseth_phoneshop.service.BrandService;
import org.springframework.stereotype.Service;

@Service("BrandService")
public class BrandServiceImp implements BrandService {
    private final BrandRepository brandRepository;

    public BrandServiceImp(BrandRepository brandRepository) {
        this.brandRepository = brandRepository;
    }

    @Override
    public void createBrand(Brand brand) {
        brandRepository.save(brand);
    }

    @Override
    public void getBrandById(Integer brandId) {
        brandRepository.findById(brandId);
    }
}
