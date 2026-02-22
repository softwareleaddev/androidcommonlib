package com.wood.api.exceptions;

public class BinderException extends Exception
{
    public BinderException(String message, Exception innerException)
    {
        super(message, innerException);
    }
}
