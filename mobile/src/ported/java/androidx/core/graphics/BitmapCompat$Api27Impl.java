package androidx.core.graphics;

/** BitmapCompat.java */
class BitmapCompat$Api27Impl {
    private BitmapCompat$Api27Impl() {}

    public static android.graphics.Bitmap copyBitmapIfHardware(android.graphics.Bitmap bitmap) {
        android.graphics.Bitmap.Config config = bitmap.getConfig();
        android.graphics.Bitmap.Config config2 = android.graphics.Bitmap.Config.HARDWARE;
        if (config != config2) {
            return bitmap;
        }
        android.graphics.Bitmap.Config config3 = android.graphics.Bitmap.Config.ARGB_8888;
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 31) {
            return bitmap.copy(config3, true);
        }
        android.graphics.Bitmap.Config config4 = androidx.core.graphics.BitmapCompat$Api31Impl.getHardwareBitmapConfig(bitmap);
        return bitmap.copy(config4, true);
    }

    public static android.graphics.Bitmap createBitmapWithSourceColorspace(int value, int value2, android.graphics.Bitmap bitmap, boolean flag) {
        android.graphics.Bitmap.Config config = bitmap.getConfig();
        android.graphics.ColorSpace colorSpace = bitmap.getColorSpace();
        android.graphics.ColorSpace.Named named = android.graphics.ColorSpace.Named.LINEAR_EXTENDED_SRGB;
        android.graphics.ColorSpace colorSpace2 = android.graphics.ColorSpace.get(named);
        if (!flag) {
            android.graphics.Bitmap.Config config2 = bitmap.getConfig();
            android.graphics.Bitmap.Config config3 = android.graphics.Bitmap.Config.HARDWARE;
            if (config2 != config3) {
                boolean flag2 = bitmap.hasAlpha();
                return android.graphics.Bitmap.createBitmap(value, value2, config, flag2, colorSpace);
            }
            android.graphics.Bitmap.Config config4 = android.graphics.Bitmap.Config.ARGB_8888;
            int value3 = android.os.Build.VERSION.SDK_INT;
            if (value3 < 31) {
                boolean flag3 = bitmap.hasAlpha();
                return android.graphics.Bitmap.createBitmap(value, value2, config4, flag3, colorSpace);
            }
            android.graphics.Bitmap.Config config5 = androidx.core.graphics.BitmapCompat$Api31Impl.getHardwareBitmapConfig(bitmap);
            boolean flag4 = bitmap.hasAlpha();
            return android.graphics.Bitmap.createBitmap(value, value2, config5, flag4, colorSpace);
        }
        android.graphics.ColorSpace colorSpace3 = bitmap.getColorSpace();
        boolean flag5 = colorSpace3.equals((Object) colorSpace2);
        if (flag5) {
            android.graphics.Bitmap.Config config6 = bitmap.getConfig();
            android.graphics.Bitmap.Config config7 = android.graphics.Bitmap.Config.HARDWARE;
            if (config6 != config7) {
                boolean flag6 = bitmap.hasAlpha();
                return android.graphics.Bitmap.createBitmap(value, value2, config, flag6, colorSpace);
            }
            android.graphics.Bitmap.Config config8 = android.graphics.Bitmap.Config.ARGB_8888;
            int value4 = android.os.Build.VERSION.SDK_INT;
            if (value4 < 31) {
                boolean flag7 = bitmap.hasAlpha();
                return android.graphics.Bitmap.createBitmap(value, value2, config8, flag7, colorSpace);
            }
            android.graphics.Bitmap.Config config9 = androidx.core.graphics.BitmapCompat$Api31Impl.getHardwareBitmapConfig(bitmap);
            boolean flag8 = bitmap.hasAlpha();
            return android.graphics.Bitmap.createBitmap(value, value2, config9, flag8, colorSpace);
        }
        android.graphics.Bitmap.Config config10 = android.graphics.Bitmap.Config.RGBA_F16;
        boolean flag9 = bitmap.hasAlpha();
        return android.graphics.Bitmap.createBitmap(value, value2, config10, flag9, colorSpace2);
    }

    public static boolean isAlreadyF16AndLinear(android.graphics.Bitmap bitmap) {
        android.graphics.ColorSpace.Named named = android.graphics.ColorSpace.Named.LINEAR_EXTENDED_SRGB;
        android.graphics.ColorSpace colorSpace = android.graphics.ColorSpace.get(named);
        android.graphics.Bitmap.Config config = bitmap.getConfig();
        android.graphics.Bitmap.Config config2 = android.graphics.Bitmap.Config.RGBA_F16;
        if (config != config2) {
            return false;
        }
        android.graphics.ColorSpace colorSpace2 = bitmap.getColorSpace();
        boolean flag = colorSpace2.equals((Object) colorSpace);
        if (!flag) {
            return false;
        }
        return true;
    }
}
