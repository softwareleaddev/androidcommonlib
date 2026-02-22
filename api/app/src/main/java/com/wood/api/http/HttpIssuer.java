package com.wood.api.http;

import com.wood.api.exceptions.HttpException;
import com.wood.api.models.PropertyValueModel;

import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import javax.net.ssl.HttpsURLConnection;

public class HttpIssuer implements IHttpIssuer
{
    public enum HttpTypes
    {
        GET,
        POST,
        PUT,
        PATCH,
        OPTIONS,
        DELETE
    }

    public enum ContentHeaderTypes
    {
        FormData,
        Json
    }

    public enum AcceptHeaderTypes
    {
        Xml,
        Json
    }
    public interface OnHttpIssueRequestListener
    {
        void onResult(String data);
        void onError(Exception error);
    }
    public HttpIssuer()
    {

    }

    public void issueRequest(@NotNull String url,
                             @NotNull OnHttpIssueRequestListener callback,
                             HttpTypes type,
                             List<PropertyValueModel> parameters,
                             List<PropertyValueModel> headers,
                             ContentHeaderTypes contentHeaderTypes,
                             AcceptHeaderTypes acceptHeaderTypes)
    {
        try{
            var formData = new StringBuilder();
            boolean doOutput = type != HttpTypes.GET
                    && parameters != null
                    && !parameters.isEmpty();
            JSONObject jsonInput = new JSONObject();
            if(parameters != null) {
                for (var str : parameters) {
                    jsonInput.put(str.key, str.value);
                    formData.append(str.key)
                            .append("=");
                    if(str.value != null)
                    {
                        formData.append(str.value);
                    }
                    formData.append("&");
                }

            }
            if(type == HttpTypes.GET)
            {
                if(!url.contains("?"))
                {
                    url += "?" + formData;
                }
            }
            URL urlIssued = new URL(url);
            HttpURLConnection httpURLConnection;
            if(url.startsWith("https"))
            {
                httpURLConnection = (HttpsURLConnection) urlIssued.openConnection();
            }
            else
            {
                httpURLConnection = (HttpURLConnection)  urlIssued.openConnection();
            }
            httpURLConnection.setRequestMethod(type.name());
            httpURLConnection.setDoOutput(doOutput);
            StringBuilder response = new StringBuilder();
            if(headers == null)
            {
                headers = new ArrayList<>();
            }
            headers.add(new PropertyValueModel("Content-Type", contentHeaderTypes.name()));
            headers.add(new PropertyValueModel("Accept", acceptHeaderTypes.name().equalsIgnoreCase("json")
                ? "application/json" : "application/x-www-form-urlencoded"));
            for (PropertyValueModel pvm: headers)
            {
                httpURLConnection.setRequestProperty(pvm.key, pvm.value == null? "": pvm.value.toString());
            }
            if(doOutput) {
                OutputStream out = httpURLConnection.getOutputStream();
                BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(out));
                if(contentHeaderTypes == ContentHeaderTypes.FormData) {
                    writer.write(formData.toString());
                }
                else
                {
                    writer.write(jsonInput.toString());
                }
                out.close();
            }
            httpURLConnection.setDoInput(true);
            InputStream stream = httpURLConnection.getInputStream();
            BufferedReader readerBuf = new BufferedReader(new InputStreamReader(stream));

            String line;
            while ((line = readerBuf.readLine()) != null)
            {
                response.append(line);
            }
            callback.onResult(line);

        }
        catch (Exception ex)
        {
            callback.onError(new HttpException(ex.getMessage(),ex));
        }
    }
}
