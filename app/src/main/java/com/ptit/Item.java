package com.ptit;

import android.os.Parcel;
import android.os.Parcelable;

public class Item implements Parcelable {

    private final String name;
    private final String description;
    private final int imageResId;

    public Item(String name, String description, int imageResId) {
        this.name = name;
        this.description = description;
        this.imageResId = imageResId;
    }

    protected Item(Parcel in) {
        name = in.readString();
        description = in.readString();
        imageResId = in.readInt();
    }

    public static final Creator<Item> CREATOR = new Creator<Item>() {
        @Override
        public Item createFromParcel(Parcel in) {
            return new Item(in);
        }

        @Override
        public Item[] newArray(int size) {
            return new Item[size];
        }
    };

    public String getName() { return name; }
    public String getDescription() { return description; }
    public int getImageResId() { return imageResId; }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(name);
        dest.writeString(description);
        dest.writeInt(imageResId);
    }

    @Override
    public int describeContents() { return 0; }
}
