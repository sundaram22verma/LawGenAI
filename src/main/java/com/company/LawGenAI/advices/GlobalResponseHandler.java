package com.company.LawGenAI.advices;

import org.springframework.core.MethodParameter;
import org.springframework.core.io.Resource; // Import this
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.ResourceHttpMessageConverter; // Import this
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

import java.util.List;

@RestControllerAdvice
public class GlobalResponseHandler implements ResponseBodyAdvice<Object> {

    @Override
    public boolean supports(MethodParameter returnType, Class<? extends HttpMessageConverter<?>> converterType) {
        /**
         * CRITICAL FIX:
         * If the return type is a Resource (like a PDF or file), return false.
         * This prevents the advice from wrapping the file in an ApiResponse JSON.
         */
        boolean isResource = Resource.class.isAssignableFrom(returnType.getParameterType());
        boolean isResourceConverter = ResourceHttpMessageConverter.class.isAssignableFrom(converterType);

        return !isResource && !isResourceConverter;
    }

    @Override
    public Object beforeBodyWrite(Object body, MethodParameter returnType, MediaType selectedContentType, Class<? extends HttpMessageConverter<?>> selectedConverterType, ServerHttpRequest request, ServerHttpResponse response) {
        List<String> allowedRoutes = List.of("/v3/api-docs", "/actuator");

        boolean isAllowed = allowedRoutes
                .stream()
                .anyMatch(route -> request.getURI().getPath().contains(route));

        // If it's already an ApiResponse or an excluded route, don't wrap it again
        if (body instanceof ApiResponse<?> || isAllowed) {
            return body;
        }

        return new ApiResponse<>(body);
    }
}
