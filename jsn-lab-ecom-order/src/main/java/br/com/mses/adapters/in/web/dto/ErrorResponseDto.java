package br.com.mses.adapters.in.web.dto;

public class ErrorResponseDto {

    private String message ;
    private String status;
    private long timestamp;

    public ErrorResponseDto(){}


    public ErrorResponseDto(String message, String status, long timestamp) {
        this.message = message;
        this.status = status;
        this.timestamp = timestamp;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    

}
