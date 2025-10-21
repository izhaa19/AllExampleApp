package com.example.allexampleapp.acara31;
import android.content.Context;
import android.content.SharedPreferences;

public class Preferences {
    private static final String PREF_NAME = "userPref";
    private static final String KEY_USERNAME = "username";
    private static final String KEY_PASSWORD = "password";
    private static final String KEY_ISLOGIN = "isLogin";

    private static SharedPreferences getSharedPreferences(Context context) {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }
    public static void setUser(Context context, String userName, String password) {
        SharedPreferences.Editor editor = getSharedPreferences(context).edit();
        editor.putString(KEY_USERNAME, userName);
        editor.putString(KEY_PASSWORD, password);
        editor.apply();
    }
    public static String getUserName(Context context) {
        return getSharedPreferences(context).getString(KEY_USERNAME, null);
    }
    public static String getPassword(Context context) {
        return getSharedPreferences(context).getString(KEY_PASSWORD, null);
    }
    public static void setLogin(Context context, boolean status) {
        SharedPreferences.Editor editor = getSharedPreferences(context).edit();
        editor.putBoolean(KEY_ISLOGIN, status);
        editor.apply();
    }
    public static boolean getLogin(Context context) {
        return getSharedPreferences(context).getBoolean(KEY_ISLOGIN, false);
    }
}
