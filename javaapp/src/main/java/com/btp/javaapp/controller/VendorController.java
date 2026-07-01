package com.btp.javaapp.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.btp.javaapp.model.Vendor;
import com.btp.javaapp.service.VendorService;

@RestController
public class VendorController {

    private final VendorService vendorService;

    public VendorController(VendorService vendorService) {
        this.vendorService = vendorService;
    }

    @GetMapping("/vendors")
    public List<Vendor> getVendors() throws Exception {

        return vendorService.getVendors();

    }
}