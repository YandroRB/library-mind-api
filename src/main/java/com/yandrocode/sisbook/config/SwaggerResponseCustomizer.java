package com.yandrocode.sisbook.config;

// Modelos de OpenAPI (NO los de swagger annotations, sino los del modelo)
import com.yandrocode.sisbook.annotations.ApiOkResponse;
import io.swagger.v3.oas.models.Operation;
import io.swagger.v3.oas.models.media.Content;
import io.swagger.v3.oas.models.media.MediaType;
import io.swagger.v3.oas.models.media.Schema;
import io.swagger.v3.oas.models.responses.ApiResponse;
// SpringDoc
import org.springdoc.core.customizers.OperationCustomizer;
// Spring
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;

@Component
public class SwaggerResponseCustomizer implements OperationCustomizer {

    @Override
    public Operation customize(Operation operation, HandlerMethod handlerMethod) {
        ApiOkResponse apiOkResponse= handlerMethod.getMethodAnnotation(ApiOkResponse.class);
        if (apiOkResponse == null) {
            apiOkResponse = handlerMethod.getBeanType().getAnnotation(ApiOkResponse.class);
        }
        if (apiOkResponse != null) {
            operation.getResponses().addApiResponse("200", buildResponse(
                    apiOkResponse.description(),  apiOkResponse.responseType()));
        }

        return operation;
    }

    private ApiResponse buildResponse(String description, Class<?> responseType) {
        Schema<?> schema = new Schema<>();
        schema.set$ref("#/components/schemas/" + responseType.getSimpleName());

        return new ApiResponse()
                .description(description)
                .content(new Content().addMediaType("application/json",
                        new MediaType().schema(schema)));
    }
}
