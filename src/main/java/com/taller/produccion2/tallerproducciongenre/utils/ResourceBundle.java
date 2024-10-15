package com.taller.produccion2.tallerproducciongenre.utils;

import com.taller.produccion2.tallerproducciongenre.utils.annotations.Utility;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;

import java.util.Locale;

@Utility
public class ResourceBundle {
    private final MessageSource messageSource;

    public ResourceBundle(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    public String getMessage(String errorKey) {
        Locale locale = LocaleContextHolder.getLocale();
        return messageSource.getMessage(errorKey, null, locale);
    }
}
