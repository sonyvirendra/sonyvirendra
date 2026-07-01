package com.btp.javaapp.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.btp.javaapp.model.Vendor;

class VendorServiceTest {

    @Test
    void shouldLoadVendorsFromJsonResource() throws Exception {
        VendorService service = new VendorService();

        List<Vendor> vendors = service.getVendors();

        assertNotNull(vendors);
        assertEquals(3, vendors.size());
        assertEquals("Vendor A", vendors.get(0).getName());
        assertEquals("vendor_a", vendors.get(0).getId());
        assertEquals("This is Vendor A's description.", vendors.get(0).getDescription());
    }
}
