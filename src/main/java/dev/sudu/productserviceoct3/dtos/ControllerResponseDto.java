package dev.sudu.productserviceoct3.dtos;

import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatusCode;

@Getter
@Setter
public class ControllerResponseDto {
    private Object data;
    private HttpStatusCode code;

    public ControllerResponseDto(ControllerResponseDtoBuilder controllerResponseDtoBuilder) {
        this.data = controllerResponseDtoBuilder.data;
        this.code = controllerResponseDtoBuilder.code;
    }

    public static ControllerResponseDtoBuilder builder() {
        return new ControllerResponseDtoBuilder();
    }

    public static class ControllerResponseDtoBuilder {
        private Object data;
        private HttpStatusCode code;

        public ControllerResponseDtoBuilder setData(Object data) {
            this.data = data;
            return this;
        }

        public ControllerResponseDtoBuilder setCode(HttpStatusCode code) {
            this.code = code;
            return this;
        }

        public ControllerResponseDto build() {
            return new ControllerResponseDto(this);
        }
    }
}
