package com.krishEcom.service;

import com.krishEcom.model.Home;
import com.krishEcom.model.HomeCategory;

import java.util.List;

public interface HomeService {

    Home creatHomePageData(List<HomeCategory> categories);

}
