package pl.javastart.dianaart.data.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import pl.javastart.dianaart.data.entities.VendorEntity;
import pl.javastart.dianaart.data.errorsHandler.NotFoundException;
import pl.javastart.dianaart.data.models.Vendor;
import pl.javastart.dianaart.data.repositories.VendorRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class VendorService {
    private final VendorRepository vendorRepository;

    public List<Vendor> getFilteredVendors(String name) {
        List<Vendor> vendors = new ArrayList<>();

        if (StringUtils.hasLength(name)) {
            VendorEntity entity = vendorRepository.findVendorEntityByName(name);
            vendors.add(translateDbToWeb(entity));
        }else{
        Iterable<VendorEntity> entities = this.vendorRepository.findAll();
        entities.forEach(entity -> {vendors.add(translateDbToWeb(entity));});
    }
    return vendors;
}

    public Vendor addOrUpdate(Vendor vendor){
        VendorEntity entity = translateWebToDb(vendor);
        entity = vendorRepository.save(entity);
        return translateDbToWeb(entity);
    }

    public Vendor findVendorById(Long id){
        Optional<VendorEntity> entity = vendorRepository.findById(id);
        if(entity.isEmpty()){
            throw new NotFoundException("There is no vendor with id");
        }
        return translateDbToWeb(entity.get());
    }
    public void deleteVendor(Long id){
        vendorRepository.deleteById(id);
    }

    private Vendor translateDbToWeb(VendorEntity entity){
        return new Vendor(
                entity.getVendorId(),
                entity.getName(),
                entity.getContact(),
                entity.getPhone(),
                entity.getEmail(),
                entity.getAddress());
    }
    private VendorEntity translateWebToDb(Vendor vendor){
        VendorEntity entity = new VendorEntity ();
                entity.setVendorId(vendor.getVendorId());
                entity.setName(vendor.getName());
                entity.setContact(vendor.getContact());
                entity.setPhone(vendor.getPhoneNumber());
                entity.setEmail(vendor.getEmailAddress());
                entity.setAddress(vendor.getAddress());
                return entity;

    }
}