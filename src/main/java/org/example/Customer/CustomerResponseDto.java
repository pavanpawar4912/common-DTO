package org.example.Customer;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.Vehicle.VehicleResponseDto;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerResponseDto {

    private Long id;
    private String name;
    private String email;
    private List<VehicleResponseDto> vehicles;
}
