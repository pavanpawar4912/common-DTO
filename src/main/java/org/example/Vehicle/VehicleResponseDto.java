package org.example.Vehicle;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VehicleResponseDto {

    private Long id;
    private String vehicleNumber;
    private String vehicleType;
    private String brand;

}
