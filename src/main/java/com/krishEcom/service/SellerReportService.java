package com.krishEcom.service;

import com.krishEcom.model.Seller;
import com.krishEcom.model.SellerReport;

public interface SellerReportService {
    SellerReport getSellerReport(Seller seller);
    SellerReport updateSellerReport( SellerReport sellerReport);

}
