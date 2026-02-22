package com.wood.api.models;

public class ItemToViewResolverModel
{
    public final String itemField;
    public final int viewId;
    public ItemToViewResolverModel(String itemField, int viewId)
    {
        this.itemField = itemField;
        this.viewId = viewId;
    }
}
