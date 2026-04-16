package org.example.session10.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ApiResponse<T> {
    private String status;
    private int code;
    private T data;
    private Object meta;

    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>("success", 200, data, null);
    }

    public static <T> ApiResponse<T> success(T data, Object meta) {
        return new ApiResponse<>("success", 200, data, meta);
    }

    public static <T> ApiResponse<T> error(int code, String message) {
        return new ApiResponse<>("error", code, null, message);
    }
}
