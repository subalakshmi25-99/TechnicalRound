package com.mock.TechnicalRound.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SuccessResponse {
    private String message;
    private boolean error;
    private HttpStatus httpStatus;
    private Object data;


}
