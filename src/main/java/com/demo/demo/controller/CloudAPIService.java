package com.demo.demo.controller;

import com.demo.demo.model.CloudVendor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/vendor")
public class CloudAPIService {
    public CloudVendor cloudVendor;
    @GetMapping("{vendorId}")
    public CloudVendor getCloudVendorDetails(@PathVariable String vendorId) {
        return cloudVendor;
    }
    @PostMapping
    public String createCloudVendorDetails(@RequestBody CloudVendor cloudVendor) {
        this.cloudVendor = cloudVendor;
        System.out.println("Cloud Vendor created");
        System.out.println(cloudVendor.toString());
        return "Cloud Vendor created";
    }
    @PutMapping
    public String updateCloudVendorDetails(@RequestBody CloudVendor cloudVendor) {
        this.cloudVendor = cloudVendor;
        System.out.println("Cloud Vendor created");
        System.out.println(cloudVendor.toString());
        return "Cloud Vendor updated";
    }

    @DeleteMapping("{vendorId}")
    public String deleteCloudVendorDetails(@PathVariable String vendorId){
        this.cloudVendor = null;
        return "Cloud Vendor deleted";
    }
}
