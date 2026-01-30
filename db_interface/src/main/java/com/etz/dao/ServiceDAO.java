package com.etz.dao;

import java.util.List;

import com.etz.model.Service;

public interface ServiceDAO {
    
    void add (Service service);

    boolean exists(String serviceCode);

    Service getByCode(String serviceCode);

    List<Service> listAll();

    List<Service> forMerchant(int id);

    void delete(String code);
}
