package com.zabbix.reports.service;

import java.util.List;

import com.zabbix.reports.dto.CustomerDto;

public interface CustomerService {

    CustomerDto findById(Long id);

    List<CustomerDto> findAll();

    List<CustomerDto> findAllByOrderByTotalAsc();

    CustomerDto save(CustomerDto customer);

    void deleteById(Long id);



}
