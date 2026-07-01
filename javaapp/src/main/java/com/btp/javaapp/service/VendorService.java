package com.btp.javaapp.service;

import java.io.InputStream;
import java.util.List;

import org.springframework.stereotype.Service;

import com.btp.javaapp.model.Vendor;
import com.btp.javaapp.model.VendorList;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class VendorService {

    public List<Vendor> getVendors() throws Exception {

        ObjectMapper mapper = new ObjectMapper();

        InputStream is = getClass()
                .getClassLoader()
                .getResourceAsStream("vendor.json");

        if (is == null) {
            throw new RuntimeException("vendor.json not found in resources folder.");
        }

        VendorList vendorList = mapper.readValue(is, VendorList.class);

        return vendorList.getVendors();
    }
}