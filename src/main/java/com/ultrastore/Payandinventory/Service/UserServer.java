package com.ultrastore.Payandinventory.Service;
import com.ultrastore.Payandinventory.Model.User;
import com.ultrastore.Payandinventory.Repository.UserReop;
import org.springframework.stereotype.Service;

import com.ultrastore.Payandinventory.Model.Product;
import com.ultrastore.Payandinventory.Repository.ProudctReop;
import org.springframework.beans.factory.annotation.Autowired;
@Service
public class UserServer {
    @Autowired
    private UserReop userReop;

    public User findUser(String id){
        System.out.println(userReop.findAll());
         var finf = userReop.findById(id).get();
         if (finf != null){
             return  finf;
         } else  {
             return  null;
         }


    };
}
