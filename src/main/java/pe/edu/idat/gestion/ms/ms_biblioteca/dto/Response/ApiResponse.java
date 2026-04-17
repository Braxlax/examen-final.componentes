package pe.edu.idat.gestion.ms.ms_biblioteca.dto.Response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)

public class ApiResponse<T> {

    private  boolean succcess;
    private String message;
    private T data;
    private LocalDateTime timestamp;

    public static <T> ApiResponse<T> ok(T data) {

        return ApiResponse.<T>builder()
                .succcess(true)
                .message("OK")
                .data(data)
                .timestamp(LocalDateTime.now())
                .build();

    }

    public static <T> ApiResponse<T> ok(String message, T data) {

        return ApiResponse.<T>builder()
                .succcess(true)
                .message(message)
                .data(data)
                .timestamp(LocalDateTime.now())
                .build();

    }

    public static <T> ApiResponse<T> error(String message) {

        return ApiResponse.<T>builder()
                .succcess(false)
                .message(message)
                .timestamp(LocalDateTime.now())
                .build();

    }


}
