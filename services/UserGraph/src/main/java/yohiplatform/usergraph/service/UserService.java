package yohiplatform.usergraph.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import yohiplatform.usergraph.dto.UserDto;
import yohiplatform.usergraph.model.User;
import yohiplatform.usergraph.model.UserInput;
import yohiplatform.usergraph.rabbit.RabbitMqService;
import yohiplatform.usergraph.repo.UserRepo;

import java.util.List;


@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepo userRepo;
    private final RabbitMqService rabbitService;

    public List<User> getAll() {
        return userRepo.findAll();
    }

    public User getById(Integer id) {
        return userRepo.findById(id);
    }


    public String createUser(UserInput input) {
        User user = new User();
        user.setId(input.getId());
        return template(user,input,"user created");
    }


    public String updateUser(Integer id,UserInput input){
        User user = userRepo.findById(id);
        return template(user,input,"user updated");
    }



    public String deleteUser(Integer id) {
        User user = userRepo.findById(id);
        try{
            userRepo.delete(user);
        }catch (Exception e){
            return "something went wrong";
        }
        rabbitService.send(new UserDto(user.getId(), user.getName(),"DELETED"));
        return "user deleted";
    }


    private String template (User user,UserInput userInput,  String result){

        user.setName(userInput.getName());
        user.setEmail(userInput.getEmail());
        user.setSurname(userInput.getSurname());
        user.setAge(user.getAge());
        try{
            userRepo.save(user);
            if(result.equals("user created")){
                rabbitService.send(new UserDto(user.getId(), user.getName(),"CREATED"));
            }else{
                rabbitService.send(new UserDto(user.getId(), user.getName(),"UPDATED"));
            }
        }catch (Exception e){
            return "something went wrong";
        }
        return result;

    }





}
