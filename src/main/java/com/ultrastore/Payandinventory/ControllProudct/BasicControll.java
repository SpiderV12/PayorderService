package com.ultrastore.Payandinventory.ControllProudct;

import com.ultrastore.Payandinventory.DTO.Comingorder;
import com.ultrastore.Payandinventory.Model.Product;
import com.ultrastore.Payandinventory.Model.User;
import com.ultrastore.Payandinventory.Service.ProductServce;
import com.ultrastore.Payandinventory.Service.Savaorder;
import com.ultrastore.Payandinventory.Service.UserServer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;

@RestController
public class BasicControll {
    @Autowired
    private ProductServce productServce;
    @Autowired
    private Savaorder savaorder;
   @Autowired
    private UserServer userServer;
    @GetMapping("/product/{id}")
    public Product hello(@PathVariable int id) {
     return    productServce.getProduct(id);
    };

    @GetMapping("/User/{id}")
    public User hello(@PathVariable String id) {

    System.out.println(id);
        return    userServer.findUser(id);
    };

    @PostMapping("/putOrder")
    public String  hellotest(@RequestBody Comingorder comingorder) {
         var respon = savaorder.saveOrder(comingorder);

        return  respon;
    };
}
