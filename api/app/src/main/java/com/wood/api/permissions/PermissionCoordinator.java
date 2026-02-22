package com.wood.api.permissions;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;

import androidx.core.app.ActivityCompat;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PermissionCoordinator
{
    public interface OnPermissionsListener
    {
        void needsPermissions(List<String> permissions);
        void wasSuccessful();
    }
    public static void hasPermissions(Context context, String[] permissions, OnPermissionsListener listener)
    {
        if(permissions == null || permissions.length == 0 || Build.VERSION.SDK_INT < Build.VERSION_CODES.M)
        {
            listener.wasSuccessful();
            return;
        }
        List<String> permissionsList = new ArrayList<>(Arrays.asList(permissions));
        if(Build.VERSION.SDK_INT < Build.VERSION_CODES.Q)
        {
            if(!hasName(permissionsList, Manifest.permission.READ_EXTERNAL_STORAGE))
            {
                permissionsList.add(Manifest.permission.READ_EXTERNAL_STORAGE);
            }
            if(!hasName(permissionsList, Manifest.permission.WRITE_EXTERNAL_STORAGE))
            {
                permissionsList.add(Manifest.permission.WRITE_EXTERNAL_STORAGE);
            }
        }
        else
        {
            if(!hasName(permissionsList, Manifest.permission.READ_EXTERNAL_STORAGE))
            {
                permissionsList.remove(Manifest.permission.READ_EXTERNAL_STORAGE);
            }
            if(!hasName(permissionsList, Manifest.permission.WRITE_EXTERNAL_STORAGE))
            {
                permissionsList.remove(Manifest.permission.WRITE_EXTERNAL_STORAGE);
            }
        }

        boolean flag = false;
        for (String per: permissionsList)
        {
            if(ActivityCompat.checkSelfPermission(context, per)
                    != PackageManager.PERMISSION_GRANTED)
            {
                flag = true;
                break;
            }
        }
        if(!flag)
        {
            listener.needsPermissions(permissionsList);

        }
        listener.wasSuccessful();

    }
    private static boolean hasName(List<String> permissions, String name)
    {
        for (String p: permissions)
        {
            if(p.equals(name))
            {
                return true;
            }
        }
        return false;
    }
}
