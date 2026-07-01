package com.btp.javaapp.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorTest {

    @Test
    void shouldStoreAndRetrieveVendorDetails() {
        Vendor vendor = new Vendor();

        vendor.setId("vendor_a");
        vendor.setName("Vendor A");
        // vendor.setContact("contact@example.com");
        vendor.setDescription("A sample vendor");

        assertEquals("vendor_a", vendor.getId());
        assertEquals("Vendor A", vendor.getName());
        // assertEquals("contact@example.com", vendor.getContact());
        assertEquals("A sample vendor", vendor.getDescription());
    }
}
