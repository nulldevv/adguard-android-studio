package androidx.core.graphics;

/** BlendModeColorFilterCompat.java */
class BlendModeColorFilterCompat$Api29Impl {
    private BlendModeColorFilterCompat$Api29Impl() {}

    public static android.graphics.ColorFilter createBlendModeColorFilter(int value, Object object) {
        android.graphics.BlendMode blendMode = (android.graphics.BlendMode) object;
        android.graphics.BlendModeColorFilter blendModeColorFilter = new android.graphics.BlendModeColorFilter(value, blendMode);
        return blendModeColorFilter;
    }
}
