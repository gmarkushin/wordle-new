package api.dto;

public class ErrorResponse {
    private int statusCode;
    private String message;


    //так
    public void setStatusCode(int statusCode){
        this.statusCode = statusCode;
    }

    public void setMessage(String message){
        this.message = message;
    }


    //или так
    public ErrorResponse(int statusCode, String message){
        this.statusCode= statusCode;
        this.message = message;
    }
}
