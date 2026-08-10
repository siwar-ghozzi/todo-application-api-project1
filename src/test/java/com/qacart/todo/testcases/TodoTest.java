package com.qacart.todo.testcases;

import com.qacart.todo.apis.TodoApi;
import com.qacart.todo.data.ErrorMessages;
import com.qacart.todo.models.Todo;
import com.qacart.todo.steps.TodoSteps;
import com.qacart.todo.steps.UserSteps;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

@Feature("Todo Test")
public class TodoTest {
    @Story("Should Be Able To Add Task")
    @Test (description="Should Be Able To Add Task")
    public void shouldBeAbleToAddTask(){
        String token = UserSteps.getUserToken();
        Todo todo = TodoSteps.generateTask();
        Response response = TodoApi.addTask(todo, token);
        Todo returnedTask = response.body().as(Todo.class);
        assertThat(response.statusCode(), equalTo(201));
        assertThat(returnedTask.getItem(), equalTo(todo.getItem()));
    }

    @Story("Should Not Be Able To Add Task If IsCompleted Is Missing")
    @Test (description = "Should Not Be Able To Add Task If IsCompleted Is Missing")
    public void shouldNotBeAbleToAddTaskIfIsCompletedIsMissing(){
        Todo todo = new Todo("Learn Rest Assured");
        String token = UserSteps.getUserToken();
        Response response = TodoApi.addTask(todo, token);
        Error returnedError = response.body().as(Error.class);
        assertThat(response.statusCode(), equalTo(400));
        assertThat(returnedError.getMessage(), equalTo(ErrorMessages.ITEM_ISCOMPLETED_MISIING));
    }

    @Story("Should Be Able To Get Task By Id")
    @Test (description = "Should Be Able To Get Task By Id")
    public void shouldBeAbleToGetTaskById(){
        String token = UserSteps.getUserToken();
        Todo todo = TodoSteps.generateTask();
        String taskId =TodoSteps.getTaskId(todo, token);
        Response response = TodoApi.getTask(taskId, token);
        Todo returnedTask = response.body().as(Todo.class);
        assertThat(response.statusCode(), equalTo(200));
        assertThat(returnedTask.getItem(), equalTo(todo.getItem()));
    }

    @Story("Should Be Able To Delete Task By Id")
    @Test (description = "Should Be Able To Delete Task By Id")
    public void shouldBeAbleToDeleteTaskById(){
        String token = UserSteps.getUserToken();
        Todo todo = TodoSteps.generateTask();
        String taskId =TodoSteps.getTaskId(todo, token);
        Response response = TodoApi.deleteTask(taskId, token);
        Todo returnedTask = response.body().as(Todo.class);
        assertThat(response.statusCode(), equalTo(200));
        assertThat(returnedTask.getItem(), equalTo(todo.getItem()));
    }

//    @Test
//    public void ShouldBeAbleToUpdateTask(){
//        String body = "{\n" +
//                "  \"isCompleted\": \"false\",\n" +
//                "  \"item\": \"Learn Rest Assured\"\n" +
//                "}\n";
//        String taskId = "6a4a633e5be5ca001550e22a";
//        given()
//                .baseUri("https://todo.qacart.com")
//                .auth().oauth2("eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpZCI6IjZhNGE0Y2IwNWJlNWNhMDAxNTUwZTA5NCIsImZpcnN0TmFtZSI6IlNpd2FyIiwibGFzdE5hbWUiOiJHaG96emkiLCJpYXQiOjE3ODMyNTk2OTh9.YGak2wuE0ruHrzu_H0NQzCOZTiWz3E4fce83qunuCUw")
//                .contentType(ContentType.JSON)
//                .body(body)
//                .when()
//                .put("/api/v1/tasks/"+taskId)
//                .then()
//                .log().all()
//                .assertThat().statusCode(200)
//                .assertThat().body("isCompleted", equalTo(false));
//    }
}
