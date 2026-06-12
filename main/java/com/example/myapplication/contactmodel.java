package com.example.myapplication;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;

public class contactmodel implements Parcelable {
   public String name;
    public  String username;
    public  String password;

    public contactmodel(){

    }

    public contactmodel(String valuname, String valuusername, String valupassword) {
        this.name = valuname;
        this.username = valuusername;
        this.password = valupassword;
    }

    protected contactmodel(Parcel in) {
        name = in.readString();
        username = in.readString();
        password = in.readString();
    }

    public static final Creator<contactmodel> CREATOR = new Creator<contactmodel>() {
        @Override
        public contactmodel createFromParcel(Parcel in) {
            return new contactmodel(in);
        }

        @Override
        public contactmodel[] newArray(int size) {
            return new contactmodel[size];
        }
    };

    public String getName() {
        return name;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public void setPassword(String password) {
        this.password = password;
    }


    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(name);
        dest.writeString(username);
        dest.writeString(password);
    }
}
