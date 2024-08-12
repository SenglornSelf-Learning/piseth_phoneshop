package or.example.piseth_phoneshop.service.serviceImp;

import or.example.piseth_phoneshop.dto.BrandDTO;
import or.example.piseth_phoneshop.entity.Brand;
import or.example.piseth_phoneshop.exception.NotFoundException;
import or.example.piseth_phoneshop.mapper.BrandMapper;
import or.example.piseth_phoneshop.repository.BrandRepository;
import or.example.piseth_phoneshop.service.BrandService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@Service("BrandService")
public class BrandServiceImp implements BrandService {
    private final BrandRepository brandRepository;
    private final BrandMapper brandMapper;

    public BrandServiceImp(BrandRepository brandRepository, BrandMapper brandMapper) {
        this.brandRepository = brandRepository;
        this.brandMapper = brandMapper;
    }


    @Override
    public void createBrand(Brand brand) {
        brandRepository.save(brand);
    }

    @Override
    public BrandDTO getBrandById(Integer id) {
        return brandRepository.findById(id)
                .map(brandMapper::brandToBrandDTO)
                .orElseThrow(() -> new NotFoundException("Brand not found with a ID " + id));
    }
}
