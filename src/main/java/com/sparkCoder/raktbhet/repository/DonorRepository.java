package com.sparkCoder.raktbhet.repository;

import com.sparkCoder.raktbhet.entity.DonorEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface DonorRepository extends JpaRepository<DonorEntity, String> {

        Optional<DonorEntity> findByEmail(String email);

        boolean existsByEmail(String email);

        List<DonorEntity> findByBloodGrp(String bloodGrp);

        List<DonorEntity> findByAddress_City(String city);

       // List<DonorEntity> findByPincodeAndStateAndCity(String pincode, String state, String city);

        Optional<DonorEntity> findByRaktbhetId(Integer raktbhetId);

        /**
         * Get the donor with the highest raktbhetId. Used to generate the next raktbhet number.
         */
        @Query("""
            SELECT d FROM DonorEntity d
            WHERE d.address.city = :city
            OR d.address.state = :state
            OR d.address.pincode = :pincode
            """)
    Page<DonorEntity> findByPincodeAndStateAndCity(
            @Param("city") String city,
            @Param("state") String state,
            @Param("pincode") String pincode,
            Pageable pageable
    );
    @Query("""
        SELECT d
        FROM DonorEntity d
        WHERE d.bloodGrp = :bloodGrp
          OR d.address.city = :city
          OR d.address.state = :state
          OR d.address.pincode = :pincode
          OR d.donorId <> :donorId
    """)
    List<DonorEntity> findMatchedDonors(
            @Param("bloodGrp") String bloodGrp,
            @Param("city") String city,
            @Param("state") String state,
            @Param("pincode") String pincode,
            @Param("donorId") String donorId);
}




