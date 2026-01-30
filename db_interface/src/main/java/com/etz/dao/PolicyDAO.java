package com.etz.dao;

import java.util.List;

import com.etz.model.Policy;

public interface PolicyDAO {
    
    int add (Policy policy);

    void update(int policy_id, boolean decision);

    boolean getDecision(int policy_id);

    boolean existsById(int policyId);

    Policy find(int id);

    boolean exists(int merchantId, int service_id);

    List<Policy> listAll();
    
    List<Policy> forMerchant(int id);

    void delete (int id);
}
