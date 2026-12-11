package com.international_trade_logistics.trade_link_service.service;

import com.international_trade_logistics.trade_link_service.supplier.dto.SupplierResponse;
import com.international_trade_logistics.trade_link_service.supplier.entity.Supplier;
import com.international_trade_logistics.trade_link_service.supplier.repository.SupplierRepository;
import com.international_trade_logistics.trade_link_service.supplier.service.SupplierServiceImplementation;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class SupplierServiceTest
{
     @Mock
     private SupplierRepository repoSupplier;

     @InjectMocks
     private SupplierServiceImplementation supplierService;

     @Test
     void testGetSupplierById_ShouldReturnSupplier()
     {
         Supplier supplier = Supplier.builder()
                 .id(10L)
                 .supplierCode("SUS001")
                 .supplierName("L&T Company")
                 .country("Germany")
                 .contactPerson("Andrew")
                 .email("andrew123@gmail.com")
                 .phoneNumber("1234567890")
                 .address("Germany")
                 .status("ACTIVE")
                 .createdDate(LocalDateTime.now())
                 .createdDate(LocalDateTime.now())
                 .build();

         when(repoSupplier.findById(10L)).thenReturn(Optional.of(supplier));

         SupplierResponse result = supplierService.getSupplier(10L);

         assertNotNull(result);
         assertEquals("SUS001",result.getSupplierCode());
         verify(repoSupplier, times(1)).findById(10L);
     }

     @Test
     void testSupplierById_ShouldThrowException_WhenNotFound()
     {
          when(repoSupplier.findById(99L)).thenReturn(Optional.empty());

          assertThrows(RuntimeException.class, ()-> { supplierService.getSupplier(99L);});
     }
}
