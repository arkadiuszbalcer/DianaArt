package pl.javastart.dianaart.data.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Vendor {
    public Long vendorId;
    public String name;
    public String contact;
    public String phoneNumber;
    public String emailAddress;
    public String address;
}
