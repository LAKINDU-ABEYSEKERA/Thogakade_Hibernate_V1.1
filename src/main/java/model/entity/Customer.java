package model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@ToString
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "customer")
public class Customer {
    @Id
    private String customerId;
    private String title;
    private String name;
    private LocalDate dateOfBirth;
    private BigDecimal salary;
    private  String address;
    private String city;
    private String province;
    private String postalCode;
}
