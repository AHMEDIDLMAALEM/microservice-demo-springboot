package idlmaalem.ahmed.customerservice.controllers;


import idlmaalem.ahmed.customerservice.config.CustomerConfigParams;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RefreshScope
public class ConfigController {

    @Value("${global.params.p1}")
    private String p1;
    @Value("${global.params.p2}")
    private String p2;

    @Autowired
    private CustomerConfigParams customerConfigParams;

    @GetMapping("/config-test-properties")
    public CustomerConfigParams getCustomerConfigParams(){
        return customerConfigParams;
    }

    @GetMapping("/config-test")
    public Map<String,String> getConfig(){
        return Map.of("p1",p1,"p2",p2);
    }

}
