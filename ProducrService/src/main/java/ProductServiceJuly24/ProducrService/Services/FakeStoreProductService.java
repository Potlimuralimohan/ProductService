package ProductServiceJuly24.ProducrService.Services;

import ProductServiceJuly24.ProducrService.Models.Category;
import ProductServiceJuly24.ProducrService.Models.Product;
//import ProductServiceJuly24.ProducrService.dtos.FakeStoreProductDto;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;


@Service
public class FakeStoreProductService implements ProductService {

    RestTemplate restTemplate;

    public FakeStoreProductService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }
    @Override
    public Product getProductById(Long id) {
//        FakeStoreProductDto fakeStoreProductDto=restTemplate.getForObject("https://fakestoreapi.com/products" + id,
//                FakeStoreProductDto.class);

                return null;
                        //convertFakeStoreProductDtoToProduct(fakeStoreProductDto);
    }

//    private Product convertFakeStoreProductDtoToProduct(FakeStoreProductDto fakeStoreProductDto) {
//        if (fakeStoreProductDto == null) {
//            return null;
//        }
//
//        Product product = new Product();
//        product.setId(fakeStoreProductDto.getId());
//        product.setTitle(fakeStoreProductDto.getTitle());
//        product.setDescription(fakeStoreProductDto.getDescription());
//        product.setPrice(fakeStoreProductDto.getPrice());
//
//        // Convert category string → Category object
//        Category category = new Category();
//        //category.setId(null);  // FakeStore API does not provide a category ID
//        category.setTitle(fakeStoreProductDto.getCategory());
//
//        product.setCategory(category);
//        return product;
//    }

}
