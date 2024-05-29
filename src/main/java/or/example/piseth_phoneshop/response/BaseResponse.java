package or.example.piseth_phoneshop.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BaseResponse<T> {
    private LocalDateTime time;
    private HttpStatus status;
    private String messages;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private T data;

}
