package com.example.exception;

import org.springframework.boot.web.error.ErrorAttributeOptions;
import org.springframework.boot.web.reactive.error.DefaultErrorAttributes;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import com.example.config.Constants;
import java.util.Map;

@Component
public class GlobalErrorAttributes extends DefaultErrorAttributes {

    @Override
    public Map<String, Object> getErrorAttributes(ServerRequest request, ErrorAttributeOptions options) {
        Map<String, Object> map = super.getErrorAttributes(request, options);
        Throwable error = getError(request);

        if (error instanceof ItemNotFoundException) {
            map.put(Constants.ERROR_ATTRIBUTE_STATUS, HttpStatus.NOT_FOUND.value());
            map.put(Constants.ERROR_ATTRIBUTE_MESSAGE, error.getMessage());
        } else {
            map.put(Constants.ERROR_ATTRIBUTE_STATUS, HttpStatus.INTERNAL_SERVER_ERROR.value());
            map.put(Constants.ERROR_ATTRIBUTE_MESSAGE, Constants.ERROR_MESSAGE_UNEXPECTED_ERROR);
        }
        map.remove(Constants.ERROR_ATTRIBUTE_ERROR);
        map.remove(Constants.ERROR_ATTRIBUTE_REQUEST_ID);

        return map;
    }
}
