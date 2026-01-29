package com.etz.dao;

import java.util.List;

import com.etz.model.Service;

public interface ServiceDAO {
    
    void add (Service service);

    boolean exists(int serviceId);

    List<Service> listAll();

    List<Service> forMerchant(int id);

    void delete(int id);
}
