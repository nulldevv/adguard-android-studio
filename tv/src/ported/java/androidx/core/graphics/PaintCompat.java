package androidx.core.graphics;

/** PaintCompat.java */
public final class PaintCompat {
    private static final String EM_STRING = "m";
    private static final String TOFU_STRING = "\udb3f\udffd";
    private static final ThreadLocal sRectThreadLocal;

    static {
        ThreadLocal threadLocal = new ThreadLocal();
        sRectThreadLocal = threadLocal;
    }

    private PaintCompat() {}

    public static boolean hasGlyph(android.graphics.Paint paint, String text) {
        return androidx.core.graphics.PaintCompat$Api23Impl.hasGlyph(paint, text);
    }

    private static androidx.core.util.Pair obtainEmptyRects() {
        ThreadLocal threadLocal = androidx.core.graphics.PaintCompat.sRectThreadLocal;
        Object object = threadLocal.get();
        androidx.core.util.Pair pair = (androidx.core.util.Pair) object;
        if (pair != null) {
            Object object2 = pair.first;
            android.graphics.Rect rect = (android.graphics.Rect) object2;
            rect.setEmpty();
            Object object3 = pair.second;
            android.graphics.Rect rect2 = (android.graphics.Rect) object3;
            rect2.setEmpty();
            return pair;
        }
        android.graphics.Rect rect3 = new android.graphics.Rect();
        android.graphics.Rect rect4 = new android.graphics.Rect();
        androidx.core.util.Pair pair2 = new androidx.core.util.Pair((Object) rect3, (Object) rect4);
        threadLocal.set((Object) pair2);
        return pair2;
    }

    public static boolean setBlendMode(android.graphics.Paint paint, androidx.core.graphics.BlendModeCompat blendModeCompat) {
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 29) {
            if (blendModeCompat == null) {
                paint.setXfermode((android.graphics.Xfermode) null);
                return true;
            }
            android.graphics.PorterDuff.Mode mode = androidx.core.graphics.BlendModeUtils.obtainPorterDuffFromCompat(blendModeCompat);
            if (mode == null) {
                paint.setXfermode((android.graphics.Xfermode) null);
                if (mode == null) {
                    return false;
                }
                return true;
            }
            android.graphics.PorterDuffXfermode porterDuffXfermode = new android.graphics.PorterDuffXfermode(mode);
            paint.setXfermode((android.graphics.Xfermode) porterDuffXfermode);
            if (mode == null) {
                return false;
            }
            return true;
        }
        if (blendModeCompat == null) {
            androidx.core.graphics.PaintCompat$Api29Impl.setBlendMode(paint, (Object) null);
            return true;
        }
        Object object = androidx.core.graphics.BlendModeUtils$Api29Impl.obtainBlendModeFromCompat(blendModeCompat);
        androidx.core.graphics.PaintCompat$Api29Impl.setBlendMode(paint, object);
        return true;
    }
}
