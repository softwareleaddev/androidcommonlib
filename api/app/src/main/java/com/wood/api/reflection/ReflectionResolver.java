package com.wood.api.reflection;

import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.widget.SwitchCompat;

import java.util.Objects;

public class ReflectionResolver
{
    public static <E> void setSwitch(E item, String propertyName, View view)
    {
        SwitchCompat switchCompat = (SwitchCompat) view;
        if(switchCompat == null)
        {
            return;
        }
        try{
            var obj = item.getClass().getDeclaredField(propertyName).get(item);
            var bool = (Boolean) obj;
            if(bool == null)
            {
                throw new Exception("Field for SwitchCompact is not a boolean or is null");
            }
            switchCompat.setChecked(bool);
        }
        catch (Exception ex)
        {
            throw new IllegalArgumentException("Field Name is not a boolean");
        }
    }

    public static <E> void setSpinner(E item, String propertyName, View view)
    {
        Spinner spinner = ((Spinner)view);
        if(spinner == null)
        {
            return;
        }
        try{
            var field = item.getClass().getDeclaredField(propertyName);
            var obj = field.get(item);
            if(obj == null)
            {
                return;
            }
            ArrayAdapter<String> adapter =(ArrayAdapter<String>) spinner.getAdapter();
            if(adapter == null)
            {
                return;
            }
            int index = 0;
            for(int i =0; i < adapter.getCount(); ++i) {
                String val = adapter.getItem(i);
                if(Objects.equals(val, obj))
                {
                    index = i;
                }
            }
            spinner.setSelection(index);
        }
        catch (Exception ex)
        {
            return;///ignored
        }
    }
    public static <E> void setText(E item, String propertyName, View view)
    {
        if(item == null)
        {
            return;
        }
        try {
            var field = item.getClass().getDeclaredField(propertyName);
            var obj = field.get(item);
            if(obj == null)
            {
                return;
            }
            TextView tv = (TextView) view;
            if(tv != null)
            {
                tv.setText(Objects.requireNonNull(obj).toString());
                return;
            }
        }
        catch (Exception ex)
        {
            return;
        }
    }
}
