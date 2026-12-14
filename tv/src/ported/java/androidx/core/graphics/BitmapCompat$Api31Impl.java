package androidx.core.graphics;

/** BitmapCompat.java */
class BitmapCompat$Api31Impl {
    private BitmapCompat$Api31Impl() {}

    public static android.graphics.Bitmap.Config getHardwareBitmapConfig(android.graphics.Bitmap bitmap) {
        android.hardware.HardwareBuffer hardwareBuffer = bitmap.getHardwareBuffer();
        int value = hardwareBuffer.getFormat();
        if (value != 22) {
            return android.graphics.Bitmap.Config.ARGB_8888;
        }
        return android.graphics.Bitmap.Config.RGBA_F16;
    }
}
