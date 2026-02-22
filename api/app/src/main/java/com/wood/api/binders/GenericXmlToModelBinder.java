package com.wood.api.binders;

import com.wood.api.exceptions.BinderException;

import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

import java.io.StringReader;
import java.lang.reflect.Field;
import java.util.Date;

public class GenericXmlToModelBinder
{
    public static <E> E bind(E item, String xml) throws BinderException
    {
        try {
            XmlPullParser parser = XmlPullParserFactory.newInstance().newPullParser();
            parser.setInput(new StringReader(xml));
            int eventType = parser.getEventType();
            Field[] fields = item.getClass().getDeclaredFields();
            String tagName;
            String id = null, name = null, email = null;

            while (eventType != XmlPullParser.END_DOCUMENT) {

                switch (eventType) {

                    case XmlPullParser.START_TAG:
                        tagName = parser.getName();
                        var field = getNamedField(fields, tagName);
                        if(field == null)
                        {
                            continue;
                        }
                        field.set(item, getValue(parser.nextText()));

                        break;

                    case XmlPullParser.END_TAG:
                        if ("user".equals(parser.getName())) {
                            System.out.println("User:");
                            System.out.println("ID: " + id);
                            System.out.println("Name: " + name);
                            System.out.println("Email: " + email);
                            System.out.println("-------------------");
                        }
                        break;
                }

                eventType = parser.next();
            }

            return item;
        }
        catch (Exception ex)
        {
            throw new BinderException(ex.getMessage(), ex);
        }

    }

    private static Object getValue(String valueStr)
    {
        try{
            return Integer.parseInt(valueStr);
        }
        catch (Exception ex)
        {
            /// Ignore
        }
        try{
            return Long.parseLong(valueStr);
        }
        catch (Exception ex)
        {
            /// Ignore
        }
        try{
            return Float.parseFloat(valueStr);
        }
        catch (Exception ex)
        {
            /// ignore
        }
        try{
            return Double.parseDouble(valueStr);
        }
        catch (Exception ex)
        {
            /// ignore
        }
        try{
            return Date.parse(valueStr);
        }
        catch (Exception ex)
        {

        }
        return valueStr;
    }

    private static Field getNamedField(Field[] fields, String name)
    {
        for (Field f: fields)
        {
            if(f.getName().equals(name))
            {
                return f;
            }
        }
        return null;
    }
}
