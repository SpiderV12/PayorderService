package com.ultrastore.Payandinventory.Service;
import org.springframework.stereotype.Service;

import com.ultrastore.Payandinventory.Model.Product;
import com.ultrastore.Payandinventory.Repository.ProudctReop;
import org.springframework.beans.factory.annotation.Autowired;
@Service
public class ProductServce {

    @Autowired
    private ProudctReop proudctReop;



    public Product getProduct(int id){
        var find = proudctReop.findById(id).get();
        if (find !=  null){
            return  find;
        } else  {
            return  null;
        }

    }
}
