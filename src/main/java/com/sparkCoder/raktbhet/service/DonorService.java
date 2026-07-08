package com.sparkCoder.raktbhet.service;

import com.sparkCoder.raktbhet.dto.DonorReqDto;
import com.sparkCoder.raktbhet.dto.DonorResDto;
import com.sparkCoder.raktbhet.entity.AddressEntity;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Optional;
/**
 * Service API for donor operations.
 */
public interface DonorService {

        DonorResDto createDonor(DonorReqDto createDTO);

        Optional<DonorResDto> findById(String donorId);

        Optional<DonorResDto> findByEmail(String email);

        Optional<DonorResDto> findByRaktbhetId(Integer raktbhetId);

        List<DonorResDto> findByBloodGrp(String bloodGrp);

        Page<DonorResDto> getAddress (String pincode, String state, String city, Integer pagenumber, Integer pagesize);

        List<DonorResDto> getMatched(String donorId);

        void deleteById(String donorId);

    }



