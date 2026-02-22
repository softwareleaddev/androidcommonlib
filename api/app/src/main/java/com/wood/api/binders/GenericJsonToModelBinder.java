package com.wood.api.binders;

import com.google.gson.Gson;
import com.wood.api.exceptions.BinderException;

import java.lang.reflect.Type;

public class GenericJsonToModelBinder
{
    public static <E> E bind(E model, String json) throws BinderException {
        try{
            Type type = model.getClass();
            Gson gson = new Gson();
            model = gson.fromJson(json, type);
            return model;
        }
        catch (Exception ex)
        {
            throw new BinderException(ex.getMessage(), ex);
        }
    }
}
