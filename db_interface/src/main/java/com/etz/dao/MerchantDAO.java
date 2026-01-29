package com.etz.dao;

import java.util.List;

import com.etz.model.Merchant;

public interface MerchantDAO {
    
    void add(Merchant merchant);

    Merchant getByFundgateId(String fundgateId);

    boolean existsById(String fundgateId);

    List<Merchant> listAll();

    void delete(String fundgateId);
}
