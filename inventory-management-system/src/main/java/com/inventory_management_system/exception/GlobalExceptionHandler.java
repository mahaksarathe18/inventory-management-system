package com.inventory_management_system.exception;

public class GlobalExceptionHandler extends RuntimeException {
    public GlobalExceptionHandler(String message) {
        super(message);
    }
}
//@RestControllerAdvice
//public class GlobalExceptionHandler {
//
//    @ExceptionHandler(MethodArgumentNotValidException.class)
//    public ResponseEntity<?> validation(
//            MethodArgumentNotValidException ex) {
//
//        Map<String,String> errors = new HashMap<>();
//
//        ex.getBindingResult()
//                .getFieldErrors()
//                .forEach(error ->
//                        errors.put(error.getField(),
//                                error.getDefaultMessage()));
//
//        return ResponseEntity.badRequest().body(errors);
//    }
//}