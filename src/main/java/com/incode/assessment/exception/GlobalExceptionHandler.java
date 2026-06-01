package com.incode.assessment.exception;

import com.incode.assessment.dto.response.ApiError;
import com.incode.assessment.dto.response.ApiResponse;
import com.incode.assessment.exception.company.CompanyNotFoundException;
import com.incode.assessment.exception.company.CompanyPayloadNotFoundException;
import com.incode.assessment.exception.service.ServiceUnavailableException;
import com.incode.assessment.exception.verification.VerificationAlreadyExistsException;
import com.incode.assessment.exception.verification.VerificationNotFoundException;
import com.incode.assessment.factory.ResponseFactory;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.List;

@Slf4j
@ControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {

    private final ResponseFactory responseFactory;

    @ExceptionHandler({CompanyNotFoundException.class,
            VerificationNotFoundException.class,
            CompanyPayloadNotFoundException.class})
    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ResponseBody
    public ResponseEntity<ApiResponse<ApiError>> handleNotFoundException(ApiException exception,
                                                                       HttpServletRequest request) {
        return sendResponseFromApiException(exception, request);
    }

    @ExceptionHandler(ServiceUnavailableException.class)
    @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
    @ResponseBody
    public ResponseEntity<ApiResponse<ApiError>> handleServiceUnavailable(ApiException exception,
                                                                          HttpServletRequest request) {
        return sendResponseFromApiException(exception, request);
    }

    @ExceptionHandler(VerificationAlreadyExistsException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    @ResponseBody
    public ResponseEntity<ApiResponse<ApiError>> handleConflict(ApiException exception,
                                                                HttpServletRequest request) {
        return sendResponseFromApiException(exception, request);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ResponseBody
    public ResponseEntity<ApiResponse<ApiError>> handleConstraintViolation(ConstraintViolationException ex,
                                                                           HttpServletRequest request) {
        log.error("Validation exception: {}", ex.getMessage());

        List<String> details = ex.getConstraintViolations()
                .stream()
                .map(ConstraintViolation::getMessage)
                .toList();

        return responseFactory.error(
                HttpStatus.BAD_REQUEST,
                ErrorCode.VALIDATION_ERROR.name(),
                "Validation failed for the request.",
                details,
                request
        );
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ResponseBody
    public ResponseEntity<ApiResponse<ApiError>> handleMissingServletRequestParameter(MissingServletRequestParameterException ex,
                                                                                      HttpServletRequest request) {
        log.error("Missing request parameter: {}", ex.getMessage());
        String detail = "Required parameter '%s' is missing".formatted(ex.getParameterName());

        return responseFactory.error(
                HttpStatus.BAD_REQUEST,
                ErrorCode.VALIDATION_ERROR.name(),
                "Missing request parameter.",
                List.of(detail),
                request
        );
    }

     @ExceptionHandler(Exception.class)
     @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
     @ResponseBody
     public ResponseEntity<ApiResponse<ApiError>> handleGenericException(Exception ex,
                                                                         HttpServletRequest request) {
         log.error("An unexpected error occurred: {}", ex.getMessage(), ex);

         return responseFactory.error(
                 HttpStatus.INTERNAL_SERVER_ERROR,
                 ErrorCode.INTERNAL_SERVER_ERROR.name(),
                 "Unexpected internal server error",
                 request);
     }

    private ResponseEntity<ApiResponse<ApiError>> sendResponseFromApiException(ApiException exception,
                                                                               HttpServletRequest request) {
        log.error(exception.getMessage());
        return responseFactory.success(
                exception.getHttpStatus(),
                exception.getMessage(),
                null,
                request);
    }
}
