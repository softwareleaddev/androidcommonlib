package com.wood.api.models;

public class PropertyValueModel
{
    public final String key;
    public final Object value;
    public PropertyValueModel(String key, Object value)
    {
        this.key = key;
        this.value = value;
    }
}
