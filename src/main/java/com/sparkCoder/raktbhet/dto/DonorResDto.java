package com.sparkCoder.raktbhet.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DonorResDto {

        private String donorId;
        private Integer raktbhetId;
        private String name;
        private String password;
        private Integer age;
        private String gender;
        private String bloodGrp;
        private String contact;
        private String email;
        private AddressDto address;



}
