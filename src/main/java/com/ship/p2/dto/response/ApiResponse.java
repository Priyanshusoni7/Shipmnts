package com.ship.p2.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T> {
    // private boolean success;
    // private String message;
    private int status;
    private T data;
}
