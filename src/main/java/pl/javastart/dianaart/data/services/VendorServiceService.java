package pl.javastart.dianaart.data.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import pl.javastart.dianaart.data.entities.VendorServiceEntity;
import pl.javastart.dianaart.data.errorsHandler.NotFoundException;
import pl.javastart.dianaart.data.models.VendorServices;
import pl.javastart.dianaart.data.repositories.ServiceRepositoryy;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class VendorServiceService {
    ServiceRepositoryy serviceRepository;

    public List<VendorServices> getAllServices(String serviceName) {
        List<VendorServices> services = new ArrayList<>();
        if (StringUtils.hasLength(serviceName)) {
            VendorServiceEntity entity = this.serviceRepository.findByName(serviceName);
            services.add(translateDbToWeb(entity));
        }else{
            Iterable<VendorServiceEntity> entities = this.serviceRepository.findAll();
            entities.forEach(entity -> {
                services.add(translateDbToWeb(entity));
            });
        }
        return services;
    }

    public VendorServices findServiceById(Long id){
        Optional<VendorServiceEntity> optional = this.serviceRepository.findById(id);
        if(optional.isEmpty()){
            throw new NotFoundException("Service with Id not found");
        }
        return translateDbToWeb(optional.get());
    }

    public VendorServices addOrUpdate(VendorServices services){
        VendorServiceEntity entity= translateWebToDb(services);
        entity =this.serviceRepository.save(entity);
        return translateDbToWeb(entity);
    }

    public void deleteService(Long id){
        this.serviceRepository.deleteById(id);
    }
    private VendorServices translateDbToWeb(VendorServiceEntity entity) {
        return new VendorServices(
                entity.getServiceId(),
                entity.getName(),
                entity.getPrice()
        );
    }

    private VendorServiceEntity translateWebToDb(VendorServices services){
        VendorServiceEntity entity= new VendorServiceEntity();
        entity.setServiceId(services.getServicesId());
        entity.setName(services.getName());
        entity.setPrice(services.getPrice());
        return entity;
    }

}
