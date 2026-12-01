package com.yousefobeid.dm2_assign1;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

import androidx.room.TypeConverter;

import java.io.ByteArrayOutputStream;
import java.util.Date;

public class Converter {
    @TypeConverter
    public static Long fromDateToLong (Date date){
        return date.getTime();
    }

    @TypeConverter
    public static Date fromLongToDate(Long date) {
        return new Date(date);
    }
    @TypeConverter
    public static byte[] getBitmapAsByteArry(Bitmap bitmap) {
        if (bitmap == null) return null;
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, outputStream);
        return outputStream.toByteArray();
    }

    @TypeConverter
    public static Bitmap getByteArryAsBitmap(byte[] byteArray) {
        if (byteArray == null) return null;
        return BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
    }
}
