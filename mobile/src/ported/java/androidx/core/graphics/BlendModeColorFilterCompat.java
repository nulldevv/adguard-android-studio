package androidx.core.graphics;

/** BlendModeColorFilterCompat.java */
public class BlendModeColorFilterCompat {
    private BlendModeColorFilterCompat() {}

    public static android.graphics.ColorFilter createBlendModeColorFilterCompat(int value, androidx.core.graphics.BlendModeCompat blendModeCompat) {
        int value2 = android.os.Build.VERSION.SDK_INT;
        if (value2 < 29) {
            android.graphics.PorterDuff.Mode mode = androidx.core.graphics.BlendModeUtils.obtainPorterDuffFromCompat(blendModeCompat);
            if (mode == null) {
                return null;
            }
            android.graphics.PorterDuffColorFilter porterDuffColorFilter = new android.graphics.PorterDuffColorFilter(value, mode);
            return porterDuffColorFilter;
        }
        Object object = androidx.core.graphics.BlendModeUtils$Api29Impl.obtainBlendModeFromCompat(blendModeCompat);
        if (object == null) {
            return null;
        }
        return androidx.core.graphics.BlendModeColorFilterCompat$Api29Impl.createBlendModeColorFilter(value, object);
    }
}
