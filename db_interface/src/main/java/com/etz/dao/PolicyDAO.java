package com.etz.dao;

import java.util.List;

import com.etz.model.Policy;

public interface PolicyDAO {
    
    void add (Policy policy);

    Policy find(int merchant_id, int service_id);

    boolean exists(int id);

    List<Policy> listAll();
    
    List<Policy> forMerchant(int id);
}
