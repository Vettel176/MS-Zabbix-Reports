package com.zabbix.reports.service;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.retry.RetryCallback;
import org.springframework.retry.RetryContext;
import org.springframework.retry.support.RetryTemplate;
import org.springframework.stereotype.Service;

import com.zabbix.reports.dto.CustomerDto;
import com.zabbix.reports.entity.Customer;
import com.zabbix.reports.repository.CustomerRepository;

@Service
public class CustomerServiceImpl implements CustomerService {
	private static final Logger logger = LoggerFactory.getLogger(CustomerServiceImpl.class);

	@Autowired
	private CustomerRepository customerRepository;

	@Autowired
	private RetryTemplate retryTemplate;

	@Override
	public List<CustomerDto> findAll() {
		List<CustomerDto> listCustomerDto = new ArrayList<>();

		retryTemplate.execute(arg0 -> {
			logger.debug("CustomerServiceImpl::findAll:retry");
			List<Customer> listCustomer = customerRepository.findAll();
			listCustomer.stream().forEach(p -> listCustomerDto.add(new CustomerDto(p)));
			return listCustomerDto;
		});

		logger.debug("CustomerServiceImpl::findAll");
		return listCustomerDto;
	}

	@Override
	public List<CustomerDto> findAllByOrderByTotalAsc() {
		List<CustomerDto> listCustomerDto = new ArrayList<>();

		retryTemplate.execute(arg0 -> {
			logger.debug("CustomerServiceImpl::findAllOrderBayTotal:retry");
			List<Customer> listCustomer = customerRepository.findAllByOrderByTotalAsc();
			listCustomer.stream().forEach(p -> listCustomerDto.add(new CustomerDto(p)));
			return listCustomerDto;
		});

		logger.debug("CustomerServiceImpl::findAllOrderByTotal");
		return listCustomerDto;
	}


	@Override
	public CustomerDto findById(Long id) {
		CustomerDto customer;

		customer = retryTemplate.execute(new RetryCallback<CustomerDto, RuntimeException>() {
			@Override
			public CustomerDto doWithRetry(RetryContext retryContext) {
				CustomerDto customerDto = new CustomerDto();
				logger.debug("CustomerServiceImpl::findById:retry");
				customerDto = new CustomerDto(customerRepository.findById(id).orElseThrow());
				return customerDto;
			}
		});

		logger.debug("CustomerServiceImpl::findById");
		return customer;
	}

	@Override
	public CustomerDto save(CustomerDto customer) {
		CustomerDto customerDto;

		customerDto = retryTemplate.execute(new RetryCallback<CustomerDto, RuntimeException>() {
			@Override
			public CustomerDto doWithRetry(RetryContext retryContext) {
				CustomerDto customerDtoRetry = new CustomerDto();
				logger.debug("CustomerServiceImpl::save:retry");
				customerDtoRetry = new CustomerDto(customerRepository.save(new Customer(customer)));
				return customerDtoRetry;
			}
		});

		logger.debug("CustomerServiceImpl::save");
		return customerDto;
	}

	@Override
	public void deleteById(Long id) {
		retryTemplate.execute(arg0 -> {
			logger.debug("CustomerServiceImpl::delete:retry");
			customerRepository.deleteById(id);
			return null;
		});
		logger.debug("CustomerServiceImpl::delete");
	}
}
