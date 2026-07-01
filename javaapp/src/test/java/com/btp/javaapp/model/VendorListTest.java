package com.btp.javaapp.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.List;

import org.junit.jupiter.api.Test;

class VendorListTest {

    @Test
    void shouldStoreAndRetrieveVendorList() {
        VendorList vendorList = new VendorList();
        Vendor vendor = new Vendor();
        vendor.setName("Vendor A");

        vendorList.setVendors(List.of(vendor));

        assertNotNull(vendorList.getVendors());
        assertEquals(1, vendorList.getVendors().size());
        assertEquals("Vendor A", vendorList.getVendors().get(0).getName());
    }
}
