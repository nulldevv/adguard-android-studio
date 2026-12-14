package lowered.com.google.android.material.internal;

/** com.google.android.material.internal.TextDrawableHelper$1 */
public final class TextDrawableHelper$1 {
    /** Lcom/google/android/material/internal/TextDrawableHelper; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/internal/TextDrawableHelper;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.internal.TextDrawableHelper$1) self).this$0 = arg1;
        ((api.com.google.android.material.resources.TextAppearanceFontCallback) self).$init();
        return;
    }

    /** onFontRetrievalFailed(I)V */
    public static void onFontRetrievalFailed(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.com.google.android.material.internal.TextDrawableHelper$1) self).this$0;
                    i0 = 1;
                    api.com.google.android.material.internal.TextDrawableHelper.access$002(oA1, i0);
                    oA1 = ((api.com.google.android.material.internal.TextDrawableHelper$1) self).this$0;
                    oA1 = api.com.google.android.material.internal.TextDrawableHelper.access$100(oA1);
                    oA1 = ((api.java.lang.ref.Reference) oA1).get();
                    oA1 = bridge.Runtime.cast(oA1, api.com.google.android.material.internal.TextDrawableHelper$TextDrawableDelegate.class);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.internal.TextDrawableHelper$TextDrawableDelegate) oA1).onTextSizeChange();
                case 2:
                    return;
            }
        }
    }

    /** onFontRetrieved(Landroid/graphics/Typeface;Z)V */
    public static void onFontRetrieved(Object self, Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = ((api.com.google.android.material.internal.TextDrawableHelper$1) self).this$0;
                    arg2 = 1;
                    api.com.google.android.material.internal.TextDrawableHelper.access$002(arg1, arg2);
                    arg1 = ((api.com.google.android.material.internal.TextDrawableHelper$1) self).this$0;
                    arg1 = api.com.google.android.material.internal.TextDrawableHelper.access$100(arg1);
                    arg1 = ((api.java.lang.ref.Reference) arg1).get();
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.internal.TextDrawableHelper$TextDrawableDelegate.class);
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.internal.TextDrawableHelper$TextDrawableDelegate) arg1).onTextSizeChange();
                case 4:
                    return;
            }
        }
    }
}
