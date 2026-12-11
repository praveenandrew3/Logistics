package com.international_trade_logistics.trade_link_service.supplier.service;

import com.international_trade_logistics.trade_link_service.exception.SupplierNotFoundException;
import com.international_trade_logistics.trade_link_service.supplier.dto.SupplierRequest;
import com.international_trade_logistics.trade_link_service.supplier.dto.SupplierResponse;
import com.international_trade_logistics.trade_link_service.supplier.entity.Supplier;
import com.international_trade_logistics.trade_link_service.exception.SupplierAlreadyExistsException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.international_trade_logistics.trade_link_service.supplier.repository.SupplierRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SupplierServiceImplementation implements SupplierService
{
    private final SupplierRepository supplierRepository;

    @Override
    public String createSupplier(SupplierRequest req)
    {

        if(supplierRepository.existsBySupplierCode(req.getSupplierCode()))
        {
            throw new SupplierAlreadyExistsException("Supplier Code Already Exists");
        }

        Supplier s = Supplier.builder()
                .supplierCode(req.getSupplierCode())
                .supplierName(req.getSupplierName())
                .country(req.getCountry())
                .contactPerson(req.getContactPerson())
                .email(req.getEmail())
                .phoneNumber(req.getPhoneNumber())
                .address(req.getAddress())
                .status("ACTIVE")
                .createdDate(LocalDateTime.now())
                .build();

        s =  supplierRepository.save(s);
        return message(s);
    }

    @Override
    public SupplierResponse getSupplier(Long id)
    {
         Optional<Supplier> sup = supplierRepository.findById(id);
         if (sup.isPresent())
         {
             Supplier res = sup.get();
             return convertToDTO(res);
         }
         else
         {
             throw new SupplierNotFoundException("Supplier Id not Found");
         }
    }

    @Override
    public Page<SupplierResponse> getAllSuppliers(Pageable pageable)
    {
        Page<Supplier> result = supplierRepository.findAll(pageable);
        return result.map(this::convertToDTO);
    }

    @Override
    public String updateSupplier(long id,SupplierRequest req)
    {
         if(supplierRepository.existsById(id))
         {
             Optional<Supplier> singleSupplier = supplierRepository.findById(id);
             Supplier res = singleSupplier.get();

             res.setAddress(req.getAddress());
             res.setContactPerson(req.getContactPerson());
             res.setCountry(req.getCountry());
             res.setEmail(req.getEmail());
             res.setPhoneNumber(req.getPhoneNumber());
             res.setSupplierName(req.getSupplierName());
             res.setUpdatedDate(LocalDateTime.now());

             return message(supplierRepository.save(res));
         }
         throw new SupplierNotFoundException("Supplier ID Doesn't Found");
    }

    @Override
    public String deleteSupplier(long id)
    {
           if(supplierRepository.existsById(id))
           {
               supplierRepository.deleteById(id);
               return "Deleted Successfully of ID : " + id;
           }
           throw new SupplierNotFoundException("Supplier ID Doesn't Founds");
    }

    public Long getCountSupplierCode(String str)
    {
         return supplierRepository.countByStatus(str);
    }

    @Override
    public Page<SupplierResponse> searchSupplier(String key,Pageable pageable)
    {
        Page<Supplier>  res =  supplierRepository.findBySupplierNameContainingIgnoreCaseOrSupplierCodeContainingIgnoreCase(
                key,key,pageable);

        return res.map(this::convertToDTO);
    }


    public SupplierResponse convertToDTO(Supplier supplier)
    {
           SupplierResponse supplierResponse = SupplierResponse.builder()
                   .id(supplier.getId())
                   .supplierCode(supplier.getSupplierCode())
                   .supplierName(supplier.getSupplierName())
                   .country(supplier.getCountry())
                   .contractPerson(supplier.getContactPerson())
                   .email(supplier.getEmail())
                   .phoneNumber(supplier.getPhoneNumber())
                   .address(supplier.getAddress())
                   .status(supplier.getStatus())
                   .build();

           return supplierResponse;
    }
    public String message(Supplier s)
    {
        boolean check =  Optional.ofNullable(s).isPresent();
        return check ? " Save Successfully in DataBase ID : " + s.getId() : " Save Failed to DataBase";
    }
}