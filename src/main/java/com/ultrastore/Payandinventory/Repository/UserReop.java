package com.ultrastore.Payandinventory.Repository;

import com.ultrastore.Payandinventory.Model.Product;
import com.ultrastore.Payandinventory.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserReop extends JpaRepository<User, String> {

}
