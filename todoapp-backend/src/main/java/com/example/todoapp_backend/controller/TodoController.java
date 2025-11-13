package com.example.todoapp_backend.controller;

import com.example.todoapp_backend.dto.RespondDTO;
import com.example.todoapp_backend.dto.TodoDTO;
import com.example.todoapp_backend.service.TodoService;
import com.example.todoapp_backend.util.VarList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todos")
@CrossOrigin("http://localhost:4200")
public class TodoController {

    @Autowired
    private TodoService todoService;

    @PostMapping("/createTodo")
    public ResponseEntity createTodo(@RequestBody TodoDTO todoDTO){
        try{
            String rsp = todoService.createTodo(todoDTO);
            if(VarList.RSP_SUCCESS.equals(rsp)){
                return new ResponseEntity(RespondDTO.of(VarList.RSP_SUCCESS, "Successfully Saved", todoDTO), HttpStatus.CREATED);
            }
            return new ResponseEntity(RespondDTO.of(VarList.RSP_FAIL, "Failed to create.", null), HttpStatus.BAD_REQUEST);
        }catch (Exception e){
            return new ResponseEntity(RespondDTO.of(VarList.RSP_ERROR, "Error Occured", null), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/updateTodo/{id}")
    public ResponseEntity updateTodo(@PathVariable Long id, @RequestBody TodoDTO todoDTO){
        try{
            String rsp = todoService.updateTodo(id, todoDTO);
            if(VarList.RSP_SUCCESS.equals(rsp)){
                return new ResponseEntity(RespondDTO.of(VarList.RSP_SUCCESS, "Successfully Updated", todoDTO), HttpStatus.OK);
            }else if(VarList.RSP_NO_DATA_FOUND.equals(rsp)){
                return new ResponseEntity(RespondDTO.of(VarList.RSP_NO_DATA_FOUND, "Not Found", null), HttpStatus.NOT_FOUND);
            }else{
                return new ResponseEntity(RespondDTO.of(VarList.RSP_FAIL, "Failed To update", null), HttpStatus.BAD_REQUEST);
            }
        } catch (Exception e) {
            return new ResponseEntity(RespondDTO.of(VarList.RSP_ERROR, e.getMessage(), null), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/getTodoById/{id}")
    public ResponseEntity getTodoById(@PathVariable Long id){
        try{
            TodoDTO dto = todoService.getTodoById(id);
            if(dto != null){
                return new ResponseEntity(RespondDTO.of(VarList.RSP_SUCCESS, "Successfully Fetched", dto), HttpStatus.OK);
            }else{
                return new ResponseEntity(RespondDTO.of(VarList.RSP_NO_DATA_FOUND, "Not Found", null), HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity(RespondDTO.of(VarList.RSP_ERROR, e.getMessage(), null), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/getAllTodos")
    public ResponseEntity getAllTodos(){
        try{
            List<TodoDTO> todoDTOList = todoService.getAllTodos();
            if (todoDTOList != null){
                return new ResponseEntity(RespondDTO.of(VarList.RSP_SUCCESS, "Successfully Fetched", todoDTOList), HttpStatus.OK);
            }else{
                return new ResponseEntity(RespondDTO.of(VarList.RSP_NO_DATA_FOUND, "Not Found", null), HttpStatus.BAD_REQUEST);
            }
        }catch (Exception e){
            return new ResponseEntity(RespondDTO.of(VarList.RSP_ERROR, e.getMessage(), null), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/deleteTodo/{id}")
    public ResponseEntity deleteTodo(@PathVariable Long id){
        try{
            String rsp = todoService.deleteTodo(id);
            if(VarList.RSP_SUCCESS.equals(rsp)){
                return new ResponseEntity(RespondDTO.of(VarList.RSP_SUCCESS, "Successfully Deleted", null), HttpStatus.OK);
            }else if(VarList.RSP_NO_DATA_FOUND.equals(rsp)){
                return new ResponseEntity(RespondDTO.of(VarList.RSP_NO_DATA_FOUND, "Not found", null), HttpStatus.NOT_FOUND);
            }else{
                return new ResponseEntity(RespondDTO.of(VarList.RSP_FAIL, "Failed to Delete", null), HttpStatus.BAD_REQUEST);
            }
        }catch (Exception e){
            return new ResponseEntity(RespondDTO.of(VarList.RSP_ERROR, e.getMessage(), null), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


}
