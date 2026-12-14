package androidx.core.graphics;

/** Bitmap.kt */
public final class BitmapKt {
    private BitmapKt() {}

    public static final android.graphics.Bitmap applyCanvas(android.graphics.Bitmap bitmap, kotlin.jvm.functions.Function1 function1) {
        android.graphics.Canvas canvas = new android.graphics.Canvas(bitmap);
        function1.invoke((Object) canvas);
        return bitmap;
    }

    public static final boolean contains(android.graphics.Bitmap bitmap, android.graphics.Point point) {
        int value = bitmap.getWidth();
        int value2 = point.x;
        if (value2 < 0) {
            return false;
        }
        if (value2 >= value) {
            return false;
        }
        int value3 = point.y;
        if (value3 < 0) {
            return false;
        }
        int value4 = bitmap.getHeight();
        if (value3 >= value4) {
            return false;
        }
        return true;
    }

    public static final boolean contains(android.graphics.Bitmap bitmap, android.graphics.PointF pointF) {
        float value = pointF.x;
        int value2 = (value == 0.0f ? 0 : value > 0.0f ? 1 : -1);
        if (value2 < 0) {
            return false;
        }
        int value3 = bitmap.getWidth();
        float value4 = (float) value3;
        int value5 = (value == value4 ? 0 : value < value4 ? -1 : 1);
        if (value5 >= 0) {
            return false;
        }
        float value6 = pointF.y;
        int value7 = (value6 == 0.0f ? 0 : value6 > 0.0f ? 1 : -1);
        if (value7 < 0) {
            return false;
        }
        int value8 = bitmap.getHeight();
        float value9 = (float) value8;
        int value10 = (value6 == value9 ? 0 : value6 < value9 ? -1 : 1);
        if (value10 >= 0) {
            return false;
        }
        return true;
    }

    public static final android.graphics.Bitmap createBitmap(int value, int value2, android.graphics.Bitmap.Config config) {
        return android.graphics.Bitmap.createBitmap(value, value2, config);
    }

    public static final android.graphics.Bitmap createBitmap(int value, int value2, android.graphics.Bitmap.Config config, boolean flag, android.graphics.ColorSpace colorSpace) {
        return android.graphics.Bitmap.createBitmap(value, value2, config, flag, colorSpace);
    }

    public static android.graphics.Bitmap createBitmap$default(int value, int value2, android.graphics.Bitmap.Config config, int value3, Object object) {
        int value4 = (value3 & 4);
        if (value4 == 0) {
            return android.graphics.Bitmap.createBitmap(value, value2, config);
        }
        android.graphics.Bitmap.Config config2 = android.graphics.Bitmap.Config.ARGB_8888;
        return android.graphics.Bitmap.createBitmap(value, value2, config2);
    }

    public static android.graphics.Bitmap createBitmap$default(int value, int value2, android.graphics.Bitmap.Config config, boolean flag, android.graphics.ColorSpace colorSpace, int value3, Object object) {
        int value4 = (value3 & 4);
        if (value4 == 0) {
            int value5 = (value3 & 8);
            if (value5 == 0) {
                int value6 = (value3 & 16);
                if (value6 == 0) {
                    return android.graphics.Bitmap.createBitmap(value, value2, config, flag, colorSpace);
                }
                android.graphics.ColorSpace.Named named = android.graphics.ColorSpace.Named.SRGB;
                android.graphics.ColorSpace colorSpace2 = android.graphics.ColorSpace.get(named);
                return android.graphics.Bitmap.createBitmap(value, value2, config, flag, colorSpace2);
            }
            int value7 = (value3 & 16);
            if (value7 == 0) {
                return android.graphics.Bitmap.createBitmap(value, value2, config, true, colorSpace);
            }
            android.graphics.ColorSpace.Named named2 = android.graphics.ColorSpace.Named.SRGB;
            android.graphics.ColorSpace colorSpace3 = android.graphics.ColorSpace.get(named2);
            return android.graphics.Bitmap.createBitmap(value, value2, config, true, colorSpace3);
        }
        android.graphics.Bitmap.Config config2 = android.graphics.Bitmap.Config.ARGB_8888;
        int value8 = (value3 & 8);
        if (value8 == 0) {
            int value9 = (value3 & 16);
            if (value9 == 0) {
                return android.graphics.Bitmap.createBitmap(value, value2, config2, flag, colorSpace);
            }
            android.graphics.ColorSpace.Named named3 = android.graphics.ColorSpace.Named.SRGB;
            android.graphics.ColorSpace colorSpace4 = android.graphics.ColorSpace.get(named3);
            return android.graphics.Bitmap.createBitmap(value, value2, config2, flag, colorSpace4);
        }
        int value10 = (value3 & 16);
        if (value10 == 0) {
            return android.graphics.Bitmap.createBitmap(value, value2, config2, true, colorSpace);
        }
        android.graphics.ColorSpace.Named named4 = android.graphics.ColorSpace.Named.SRGB;
        android.graphics.ColorSpace colorSpace5 = android.graphics.ColorSpace.get(named4);
        return android.graphics.Bitmap.createBitmap(value, value2, config2, true, colorSpace5);
    }

    public static final int get(android.graphics.Bitmap bitmap, int value, int value2) {
        return bitmap.getPixel(value, value2);
    }

    public static final android.graphics.Bitmap scale(android.graphics.Bitmap bitmap, int value, int value2, boolean flag) {
        return android.graphics.Bitmap.createScaledBitmap(bitmap, value, value2, flag);
    }

    public static android.graphics.Bitmap scale$default(android.graphics.Bitmap bitmap, int value, int value2, boolean flag, int value3, Object object) {
        int value4 = (value3 & 4);
        if (value4 == 0) {
            return android.graphics.Bitmap.createScaledBitmap(bitmap, value, value2, flag);
        }
        return android.graphics.Bitmap.createScaledBitmap(bitmap, value, value2, true);
    }

    public static final void set(android.graphics.Bitmap bitmap, int value, int value2, int value3) {
        bitmap.setPixel(value, value2, value3);
    }
}
