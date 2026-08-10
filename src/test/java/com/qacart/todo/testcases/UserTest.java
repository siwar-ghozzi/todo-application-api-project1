package com.qacart.todo.testcases;

import com.qacart.todo.apis.UserApi;
import com.qacart.todo.data.ErrorMessages;
import com.qacart.todo.models.User;
import com.qacart.todo.steps.UserSteps;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.not;
@Feature("User Test")
public class UserTest {
    @Story("Should Be Able To Register")
    @Test (description = "Should Be Able To Register")
    public void shouldBeAbleToRegister(){
       // String body = "{\n" +
       //         "  \"firstName\": \"Siwar\",\n" +
        //        "  \"lastName\": \"Ghozzi\",\n" +
          //      "  \"email\": \"siwar@exemple1.com\",\n" +
          //      "  \"password\": \"Test123!\"\n" +
          //      "}";
          //User user = new User("Siwar", "Ghozzi", "siwar@exemple6.com", "Test123!");
        User user = UserSteps.generateUser();
//        user.setFirstName("Siwar");
//        user.setLastName("Ghozzi");
//        user.setEmail("siwar@exemple2.com");
//        user.setPassword("Test123!");
        Response response = UserApi.register(user);
        User returnedUser = response.body().as(User.class);
        assertThat(response.statusCode(), equalTo(201));
        assertThat(returnedUser.getFirstName(), equalTo(user.getFirstName()));
                //.assertThat().statusCode(201)
                //.assertThat().body("firstName", equalTo("Siwar"));
    }

    @Story("Should Not Be Able To Register With The Same Email")
    @Test (description = "Should Not Be Able To Register With The Same Email")
    public void shouldNotBeAbleToRegisterWithTheSameEmail(){
        User user = UserSteps.getRegistredUser();
        Response response = UserApi.register(user);
        Error returnedError = response.body().as(Error.class);
         assertThat(response.statusCode(), equalTo(400));
         assertThat(returnedError.getMessage(), equalTo(ErrorMessages.EMAIL_IS_ALREADY_REGISTERED));
    }

    @Story("Should Be Able To LogIn")
    @Test (description = "Should Be Able To LogIn")
    public void shouldBeAbleToLogIn(){
        User user = UserSteps.getRegistredUser();
        User loginData = new User(user.getEmail(), user.getPassword());

        Response response = UserApi.login(loginData);
        User returnedUser = response.body().as(User.class);
        assertThat(response.statusCode(), equalTo(200));
        assertThat(returnedUser.getFirstName(), equalTo(user.getFirstName()));
        assertThat(returnedUser.getAccessToken(), not(equalTo(null)));
    }

    @Story("Should Not Be Able To LogIn With Wrong Password")
    @Test (description = "Should Not Be Able To LogIn With Wrong Password")
    public void shouldNotBeAbleToLogInWithWrongPassword(){
        User user = UserSteps.getRegistredUser();
        User loginData = new User(user.getEmail(), "wrongPassword");
        Response response = UserApi.login(loginData);
        Error returnedError = response.body().as(Error.class);
        assertThat(response.statusCode(), equalTo(401));
        assertThat(returnedError.getMessage(), equalTo(ErrorMessages.EMAIL_OR_PASSWORD_IS_WRONG));
    }

}
