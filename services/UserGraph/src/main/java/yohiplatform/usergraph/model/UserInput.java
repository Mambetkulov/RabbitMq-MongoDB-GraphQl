package yohiplatform.usergraph.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class UserInput {

    private Integer id;
    private String name;
    private String surname;
    private int age;
    private String email;



}
