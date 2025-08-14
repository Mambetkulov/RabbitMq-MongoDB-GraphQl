package yohiplatform.usergraph.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import yohiplatform.usergraph.model.User;
import yohiplatform.usergraph.model.UserInput;
import yohiplatform.usergraph.service.UserService;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;


    @QueryMapping
    public List<User> users(){
        return userService.getAll();
    }

    @QueryMapping
    public User getUserById(@Argument Integer id){
        return userService.getById(id);
    }



    @MutationMapping
    public String createUser(@Argument("user") UserInput input){
        return userService.createUser(input);
    }

    @MutationMapping
    public String updateUser(@Argument Integer id,@Argument("user") UserInput input){
        return userService.updateUser(id, input);
    }

    @MutationMapping
    public String deleteUser(@Argument Integer id){
        return userService.deleteUser(id);
    }


}
