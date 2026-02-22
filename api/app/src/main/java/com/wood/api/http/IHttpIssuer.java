package com.wood.api.http;

import com.wood.api.models.PropertyValueModel;

import org.jetbrains.annotations.NotNull;

import java.util.List;

public interface IHttpIssuer
{
    void issueRequest(@NotNull String url,
                      @NotNull HttpIssuer.OnHttpIssueRequestListener callback,
                      HttpIssuer.HttpTypes type,
                      List<PropertyValueModel> parameters,
                      List<PropertyValueModel> headers,
                      HttpIssuer.ContentHeaderTypes contentHeaderTypes,
                      HttpIssuer.AcceptHeaderTypes acceptHeaderTypes);

}
