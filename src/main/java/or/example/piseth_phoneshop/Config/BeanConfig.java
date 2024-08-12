package or.example.piseth_phoneshop.Config;

import or.example.piseth_phoneshop.mapper.BrandMapper;
import or.example.piseth_phoneshop.mapper.BrandMapperImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {
    @Bean
    public BrandMapper brandMapper(){
        return new BrandMapperImpl();
    }
}
