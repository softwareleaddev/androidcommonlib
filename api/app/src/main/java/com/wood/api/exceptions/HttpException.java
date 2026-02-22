package com.wood.api.exceptions;

public class HttpException extends Exception
{
    public HttpException(String msg, Exception innerException)
    {
        super(msg, innerException);
    }
}
