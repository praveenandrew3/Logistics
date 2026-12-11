package com.international_trade_logistics.trade_link_service.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler
{
    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleProductNotFoundException(ProductNotFoundException ex)
    {
        ErrorResponse errorResponse = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(404)
                .error("NOT_FOUND")
                .message(ex.getMessage())
                .build();

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(errorResponse);
    }

    @ExceptionHandler(ResourceAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> handleResourceAlreadyExistsException(ResourceAlreadyExistsException ex)
    {
        ErrorResponse response =
                ErrorResponse.builder()
                        .timestamp(LocalDateTime.now())
                        .status(409)
                        .error("CONFLICT")
                        .message(ex.getMessage())
                        .build();

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(response);
    }


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationErrors(MethodArgumentNotValidException msg, HttpServletRequest req)
    {

        Map<String,String> mapError = new HashMap<>();

        msg.getBindingResult()
                .getFieldErrors()
                .forEach(error -> {
                    mapError.put(error.getField(), error.getDefaultMessage());
                });
        ErrorResponse obj = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.NOT_FOUND.value())
                .error(HttpStatus.NOT_FOUND.getReasonPhrase())
                .message("Validation Failed")
                .errors(mapError)
                .path(req.getRequestURI())
                .build();

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(obj);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleJsonParseError(HttpMessageNotReadableException ex,HttpServletRequest req)
    {

        ErrorResponse response = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.BAD_REQUEST.value())
                .error(HttpStatus.BAD_REQUEST.getReasonPhrase())
                .message("JSON Format Wrong! PLEASE CHECK YOU DATA ")
                .path(req.getRequestURI())
                .build();

        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(SupplierAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> controlSupplierAlreadyExistsException(SupplierAlreadyExistsException msg,HttpServletRequest req)
    {
        ErrorResponse errorResponse = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(409)
                .error("CONFLICT")
                .message(msg.getMessage())
                .path(req.getRequestURI())
                .build();

        return ResponseEntity.status(HttpStatus.CONFLICT).body(errorResponse);
    }

    @ExceptionHandler(SupplierNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleSupplierNotFoundException(SupplierNotFoundException ex, HttpServletRequest req)
    {
        ErrorResponse err = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(404)
                .error("NOT FOUND")
                .message(ex.getMessage())
                .path(req.getRequestURI())
                .build();

        return ResponseEntity.status(404).body(err);
    }

    @ExceptionHandler(PurchaseAlreadyOrderSameSupplier.class)
    public ResponseEntity<ErrorResponse> handlePurchaseAlreadyOrdersException(PurchaseAlreadyOrderSameSupplier ex,HttpServletRequest req)
    {
        ErrorResponse err = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(404)
                .error("CONFLICT")
                .message(ex.getMessage())
                .path(req.getRequestURI())
                .build();
        return ResponseEntity.status(409).body(err);
    }

    @ExceptionHandler(PurchaseOrderNotFoundException.class)
    public ResponseEntity<ErrorResponse> handlePurchaseOrderNotFoundException(PurchaseOrderNotFoundException ex,HttpServletRequest req)
    {
        ErrorResponse err = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(404)
                .error("CONFLICT")
                .message(ex.getMessage())
                .path(req.getRequestURI())
                .build();
        return ResponseEntity.status(409).body(err);
    }

    @ExceptionHandler(PurchaseOrderUpdateNotAllowedException.class)
    public ResponseEntity<ErrorResponse> handlePurchaseOrderUpdateNotAllowedException(PurchaseOrderUpdateNotAllowedException ex,
                                                                                      HttpServletRequest req)
    {
        ErrorResponse err = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(404)
                .error("CONFLICT")
                .message(ex.getMessage())
                .path(req.getRequestURI())
                .build();
        return ResponseEntity.status(409).body(err);
    }

    @ExceptionHandler(PurchaseOrderOperationNotAllowedException.class)
    public ResponseEntity<ErrorResponse> handlePurchaseOrderOperationNotAllowedException(PurchaseOrderOperationNotAllowedException ex,
                                                                                         HttpServletRequest req)
    {
        ErrorResponse err = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(404)
                .error("CONFLICT")
                .message(ex.getMessage())
                .path(req.getRequestURI())
                .build();
        return ResponseEntity.status(409).body(err);
    }

    @ExceptionHandler(InventoryNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleInventoryNotFoundException(InventoryNotFoundException ex,
                                                                          HttpServletRequest req)
    {
        ErrorResponse err = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(404)
                .error("NOT_FOUND")
                .message(ex.getMessage())
                .path(req.getRequestURI())
                .build();

        return ResponseEntity.status(404).body(err);
    }

    @ExceptionHandler(InventoryReceivedDifferentArugumentValue.class)
    public ResponseEntity<ErrorResponse> handleInventoryReceivedDifferentArugumentValue(InventoryReceivedDifferentArugumentValue ex,
                                                                                        HttpServletRequest req)
    {
        ErrorResponse err = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(409)
                .error("CONFLICT")
                .message(ex.getMessage())
                .path(req.getRequestURI())
                .build();

        return ResponseEntity.status(404).body(err);
    }

    @ExceptionHandler(GoodsProductReceiptNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleGoodsProductReceiptNotFoundException(GoodsProductReceiptNotFoundException ex,
                                                                                    HttpServletRequest req)
    {
        ErrorResponse err = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(404)
                .error("NOT_FOUND")
                .message(ex.getMessage())
                .path(req.getRequestURI())
                .build();

        return ResponseEntity.status(404).body(err);
    }

    @ExceptionHandler(CustomerNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleCustomerNotFoundException(CustomerNotFoundException ex,
                                                                         HttpServletRequest req)
    {
        ErrorResponse err = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(404)
                .error("NOT_FOUND")
                .message(ex.getMessage())
                .path(req.getRequestURI())
                .build();

        return ResponseEntity.status(404).body(err);
    }

    @ExceptionHandler(CustomerAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> handleCustomerAlreadyExistsException(CustomerAlreadyExistsException ex,
                                                                              HttpServletRequest req)
    {
        ErrorResponse err = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(404)
                .error("NOT_FOUND")
                .message(ex.getMessage())
                .path(req.getRequestURI())
                .build();

        return ResponseEntity.status(404).body(err);
    }

    @ExceptionHandler(InsufficientStockException.class)
    public ResponseEntity<ErrorResponse> handleInsufficientStockException(InsufficientStockException ex,
                                                                          HttpServletRequest req)
    {
        ErrorResponse err = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(404)
                .error("NOT_FOUND")
                .message(ex.getMessage())
                .path(req.getRequestURI())
                .build();

        return ResponseEntity.status(404).body(err);
    }

    @ExceptionHandler(SalesOrderNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleSalesOrderNotFoundException(SalesOrderNotFoundException ex,
                                                                           HttpServletRequest req)
    {
        ErrorResponse err = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(404)
                .error("NOT_FOUND")
                .message(ex.getMessage())
                .path(req.getRequestURI())
                .build();

        return ResponseEntity.status(404).body(err);
    }

    @ExceptionHandler(SalesOrderOperationNotAllowedException.class)
    public ResponseEntity<ErrorResponse> handleSalesOrderOperationNotAllowedException(SalesOrderOperationNotAllowedException ex,
                                                                                      HttpServletRequest req)
    {
        ErrorResponse err = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(404)
                .error("NOT_FOUND")
                .message(ex.getMessage())
                .path(req.getRequestURI())
                .build();

        return ResponseEntity.status(404).body(err);
    }
}