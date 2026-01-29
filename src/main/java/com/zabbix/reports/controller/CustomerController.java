package com.zabbix.reports.controller;

import com.zabbix.reports.dto.CustomerDto;
import com.zabbix.reports.service.CustomerService;
import static com.zabbix.reports.util.Constant.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import static org.springframework.http.HttpStatus.*;


@Tag(name = "customer")
@RestController
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @GetMapping
    @Operation(summary = httpFindAllOperation, description = httpFindAllOperation)
    @ApiResponses(value = {@ApiResponse(responseCode = httpCodeOk, description = httpMessageOk),
            @ApiResponse(responseCode = httpCodeBadRequest, description = httpMessageBadRequest),
            @ApiResponse(responseCode = httpCodeNotFound, description = httpMessageNotFound),
            @ApiResponse(responseCode = httpCodeFailure, description = httpMessageFailure)})
    public List<CustomerDto> findAll() {
    
    	return customerService.findAll();
    }

    @GetMapping("/order")
    @Operation(summary = httpFindAllOperation, description = httpFindAllOperation)
    @ApiResponses(value = {@ApiResponse(responseCode = httpCodeOk, description = httpMessageOk),
            @ApiResponse(responseCode = httpCodeBadRequest, description = httpMessageBadRequest),
            @ApiResponse(responseCode = httpCodeNotFound, description = httpMessageNotFound),
            @ApiResponse(responseCode = httpCodeFailure, description = httpMessageFailure)})
    public List<CustomerDto> findAllOrderByTotal() {
    
    	return customerService.findAllByOrderByTotalAsc();
    }

    @GetMapping("/{id}")
    @Operation(summary = httpFindByIdOperation, description = httpFindByIdOperation)
    @ApiResponses(value = {@ApiResponse(responseCode = httpCodeOk, description = httpMessageOk),
            @ApiResponse(responseCode = httpCodeBadRequest, description = httpMessageBadRequest),
            @ApiResponse(responseCode = httpCodeNotFound, description = httpMessageNotFound),
            @ApiResponse(responseCode = httpCodeFailure, description = httpMessageFailure)})
    public CustomerDto findById(@PathVariable Long id) {
        return customerService.findById(id);
    }

    @PostMapping
    @ResponseStatus(CREATED)
    @Operation(summary = httpSaveOperation, description = httpSaveOperation)
    @ApiResponses(value = {@ApiResponse(responseCode = httpCodeCreated, description = httpMessageCreated),
            @ApiResponse(responseCode = httpCodeBadRequest, description = httpMessageBadRequest),
            @ApiResponse(responseCode = httpCodeForbidden, description = httpMessageForbidden),
            @ApiResponse(responseCode = httpCodeNotFound, description = httpMessageNotFound),
            @ApiResponse(responseCode = httpCodeFailure, description = httpMessageFailure)})
    public CustomerDto save(@RequestBody CustomerDto customer) {
        return customerService.save(customer);
    }

    @PutMapping
    @ResponseStatus(ACCEPTED)
    @Operation(summary = httpUpdateOperation, description = httpUpdateOperation)
    @ApiResponses(value = {@ApiResponse(responseCode = httpCodeAccepted, description = httpMessageAccepted),
            @ApiResponse(responseCode = httpCodeBadRequest, description = httpMessageBadRequest),
            @ApiResponse(responseCode = httpCodeForbidden, description = httpMessageForbidden),
            @ApiResponse(responseCode = httpCodeNotFound, description = httpMessageNotFound),
            @ApiResponse(responseCode = httpCodeFailure, description = httpMessageFailure)})
    public CustomerDto update(@RequestBody CustomerDto customer) {
        return customerService.save(customer);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(NO_CONTENT)
    @Operation(summary = httpDeleteOperation, description = httpDeleteOperation)
    @ApiResponses(value = {@ApiResponse(responseCode = httpCodeNoContent, description = httpMessageNoContent),
            @ApiResponse(responseCode = httpCodeBadRequest, description = httpMessageBadRequest),
            @ApiResponse(responseCode = httpCodeForbidden, description = httpMessageForbidden),
            @ApiResponse(responseCode = httpCodeNotFound, description = httpMessageNotFound),
            @ApiResponse(responseCode = httpCodeFailure, description = httpMessageFailure)})
    public void delete(@PathVariable Long id) {
        customerService.deleteById(id);

    }


}
