package idlmaalem.ahmed.billingservice.controllers;

import idlmaalem.ahmed.billingservice.entities.Bill;
import idlmaalem.ahmed.billingservice.feign.CustomerRestClient;
import idlmaalem.ahmed.billingservice.feign.ProductRestClient;
import idlmaalem.ahmed.billingservice.models.Product;
import idlmaalem.ahmed.billingservice.repositories.BillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class BillController {

    @Autowired
    private CustomerRestClient customerRestClient;

    @Autowired
    private ProductRestClient productRestClient;

    @Autowired
    private BillRepository billRepository;

    @GetMapping("/bills")
    public List<Bill> getBills(){
        List<Bill> bills = billRepository.findAll();
        bills.forEach(bill->{
           bill.setCustomer(customerRestClient.getCustomer(bill.getCustomerId()));
           bill.getProductItems().forEach(productItem -> {
              productItem.setProduct(productRestClient.getProduct(productItem.getProductId()));
           });
        });
        return bills;
    }


}
