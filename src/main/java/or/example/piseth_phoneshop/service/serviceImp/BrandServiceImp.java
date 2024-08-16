package or.example.piseth_phoneshop.service.serviceImp;

import or.example.piseth_phoneshop.dto.BrandDTO;
import or.example.piseth_phoneshop.entity.Brand;
import or.example.piseth_phoneshop.exception.NotFoundException;
import or.example.piseth_phoneshop.exception.NotHaveDataException;
import or.example.piseth_phoneshop.mapper.BrandMapper;
import or.example.piseth_phoneshop.repository.BrandRepository;
import or.example.piseth_phoneshop.request.BrandRequest;
import or.example.piseth_phoneshop.service.BrandService;
import org.springframework.stereotype.Service;

import java.util.List;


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
    public List<BrandDTO> getAllBrand() {
        List<Brand> brands = brandRepository.findAll();

        if (brands.isEmpty()){
            throw new NotHaveDataException("No brands found in the database.");
        }

        List<BrandDTO> brandDTOs = brandMapper.brandToBrandDTOs(brands);
        return brandDTOs;
    }

    @Override
    public BrandDTO getBrandById(Integer id) {
        return brandRepository.findById(id)
                .map(brandMapper::brandToBrandDTO)
                .orElseThrow(() -> new NotFoundException("Brand not found with a ID " + id));
    }

    @Override
    public BrandDTO insertBrand(BrandRequest brandRequest) {
        Brand brand = brandMapper.brandToBrandRequest(brandRequest);
        Brand insertBrand = brandRepository.save(brand);

        return brandMapper.brandToBrandDTO(insertBrand);
    }
}
