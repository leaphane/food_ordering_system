package com.jumpstart.food_ordering_system.exception;
import com.jumpstart.food_ordering_system.response.Response;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class ExceptionsHandler {

     @ExceptionHandler(CategoryNotFoundException.class)
    public Response<String> categoryNotFound(CategoryNotFoundException ex){

        return Response.error(404, ex.getMessage());// gets the message thrown by the specific exception from the service and returns it with a not found

    }
    @ExceptionHandler(DataIntegrityViolationException.class)
    public Response<String> conflictingCategory(DataIntegrityViolationException ex){
         return Response.error(409, ex.getMessage());
    }
    @ExceptionHandler(BadRequestException.class)
    public Response<String> badRequest(DataIntegrityViolationException ex){
        return Response.error(400, ex.getMessage());
    }
    @ExceptionHandler(NotFoundException.class)
    public Response<String> notFoundException(DataIntegrityViolationException ex){
        return Response.error(404, ex.getMessage());
    }



}
