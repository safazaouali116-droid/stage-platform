package com.stage.platform.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MaxUploadSizeExceededException.class)
    public String handleMaxSizeException(MaxUploadSizeExceededException e, Model model) {
        model.addAttribute("error", "Le fichier est trop volumineux. Taille maximale : 10MB");
        return "error/upload-error";
    }

    @ExceptionHandler(Exception.class)
    public String handleGenericException(Exception e, Model model) {
        model.addAttribute("error", "Une erreur est survenue : " + e.getMessage());
        model.addAttribute("stackTrace", e.getStackTrace());
        return "error/error";
    }
}