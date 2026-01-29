package com.etz.dao;

import java.util.List;

import com.etz.model.Merchant;

public interface MerchantDAO {
    
    void add(Merchant merchant);

    Merchant getById(int id);

    boolean existsById(int id);

    List<Merchant> listAll();

    void delete(int id);
}
