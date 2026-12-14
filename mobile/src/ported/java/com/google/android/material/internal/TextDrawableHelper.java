package com.google.android.material.internal;

/** TextDrawableHelper.java */
public class TextDrawableHelper {
    private java.lang.ref.WeakReference delegate;
    private final com.google.android.material.resources.TextAppearanceFontCallback fontCallback;
    private com.google.android.material.resources.TextAppearance textAppearance;
    private final android.text.TextPaint textPaint;
    private float textWidth;
    private boolean textWidthDirty;

    public TextDrawableHelper(com.google.android.material.internal.TextDrawableHelper$TextDrawableDelegate textDrawableDelegate) {
        android.text.TextPaint textPaint = new android.text.TextPaint(1);
        this.textPaint = textPaint;
        com.google.android.material.internal.TextDrawableHelper$1 item = new com.google.android.material.internal.TextDrawableHelper$1(this);
        this.fontCallback = item;
        this.textWidthDirty = true;
        java.lang.ref.WeakReference weakReference = new java.lang.ref.WeakReference((Object) null);
        this.delegate = weakReference;
        this.setDelegate(textDrawableDelegate);
    }

    public static boolean access$002(com.google.android.material.internal.TextDrawableHelper textDrawableHelper, boolean flag) {
        textDrawableHelper.textWidthDirty = flag;
        return flag;
    }

    public static java.lang.ref.WeakReference access$100(com.google.android.material.internal.TextDrawableHelper textDrawableHelper) {
        return textDrawableHelper.delegate;
    }

    private float calculateTextWidth(CharSequence charSequence) {
        if (charSequence != null) {
            android.text.TextPaint textPaint2 = this.textPaint;
            int value = charSequence.length();
            return ((android.graphics.Paint) textPaint2).measureText(charSequence, 0, value);
        }
        return 0.0f;
    }

    public com.google.android.material.resources.TextAppearance getTextAppearance() {
        return this.textAppearance;
    }

    public android.text.TextPaint getTextPaint() {
        return this.textPaint;
    }

    public float getTextWidth(String text) {
        boolean flag = this.textWidthDirty;
        if (flag) {
            float value = this.calculateTextWidth((CharSequence) text);
            this.textWidth = value;
            this.textWidthDirty = false;
            return value;
        }
        return this.textWidth;
    }

    public boolean isTextWidthDirty() {
        return this.textWidthDirty;
    }

    public void setDelegate(com.google.android.material.internal.TextDrawableHelper$TextDrawableDelegate textDrawableDelegate) {
        java.lang.ref.WeakReference weakReference = new java.lang.ref.WeakReference((Object) textDrawableDelegate);
        this.delegate = weakReference;
    }

    public void setTextAppearance(com.google.android.material.resources.TextAppearance textAppearance, android.content.Context context) {
        com.google.android.material.resources.TextAppearance textAppearance2 = this.textAppearance;
        if (textAppearance2 == textAppearance) {
            return;
        }
        this.textAppearance = textAppearance;
        if (textAppearance == null) {
            java.lang.ref.WeakReference weakReference = this.delegate;
            Object object = ((java.lang.ref.Reference) weakReference).get();
            com.google.android.material.internal.TextDrawableHelper$TextDrawableDelegate textDrawableDelegate = (com.google.android.material.internal.TextDrawableHelper$TextDrawableDelegate) object;
            if (textDrawableDelegate == null) {
                return;
            }
            textDrawableDelegate.onTextSizeChange();
            int[] array = textDrawableDelegate.getState();
            textDrawableDelegate.onStateChange(array);
            return;
        }
        android.text.TextPaint textPaint2 = this.textPaint;
        com.google.android.material.resources.TextAppearanceFontCallback textAppearanceFontCallback = this.fontCallback;
        textAppearance.updateMeasureState(context, textPaint2, textAppearanceFontCallback);
        java.lang.ref.WeakReference weakReference2 = this.delegate;
        Object object2 = ((java.lang.ref.Reference) weakReference2).get();
        com.google.android.material.internal.TextDrawableHelper$TextDrawableDelegate textDrawableDelegate2 = (com.google.android.material.internal.TextDrawableHelper$TextDrawableDelegate) object2;
        if (textDrawableDelegate2 == null) {
            android.text.TextPaint textPaint3 = this.textPaint;
            com.google.android.material.resources.TextAppearanceFontCallback textAppearanceFontCallback2 = this.fontCallback;
            textAppearance.updateDrawState(context, textPaint3, textAppearanceFontCallback2);
            this.textWidthDirty = true;
            java.lang.ref.WeakReference weakReference3 = this.delegate;
            Object object3 = ((java.lang.ref.Reference) weakReference3).get();
            com.google.android.material.internal.TextDrawableHelper$TextDrawableDelegate textDrawableDelegate3 = (com.google.android.material.internal.TextDrawableHelper$TextDrawableDelegate) object3;
            if (textDrawableDelegate3 == null) {
                return;
            }
            textDrawableDelegate3.onTextSizeChange();
            int[] array2 = textDrawableDelegate3.getState();
            textDrawableDelegate3.onStateChange(array2);
            return;
        }
        android.text.TextPaint textPaint4 = this.textPaint;
        int[] array3 = textDrawableDelegate2.getState();
        textPaint4.drawableState = array3;
        android.text.TextPaint textPaint5 = this.textPaint;
        com.google.android.material.resources.TextAppearanceFontCallback textAppearanceFontCallback3 = this.fontCallback;
        textAppearance.updateDrawState(context, textPaint5, textAppearanceFontCallback3);
        this.textWidthDirty = true;
        java.lang.ref.WeakReference weakReference4 = this.delegate;
        Object object4 = ((java.lang.ref.Reference) weakReference4).get();
        com.google.android.material.internal.TextDrawableHelper$TextDrawableDelegate textDrawableDelegate4 = (com.google.android.material.internal.TextDrawableHelper$TextDrawableDelegate) object4;
        if (textDrawableDelegate4 == null) {
            return;
        }
        textDrawableDelegate4.onTextSizeChange();
        int[] array4 = textDrawableDelegate4.getState();
        textDrawableDelegate4.onStateChange(array4);
    }

    public void setTextWidthDirty(boolean flag) {
        this.textWidthDirty = flag;
    }

    public void updateTextPaintDrawState(android.content.Context context) {
        com.google.android.material.resources.TextAppearance textAppearance2 = this.textAppearance;
        android.text.TextPaint textPaint2 = this.textPaint;
        com.google.android.material.resources.TextAppearanceFontCallback textAppearanceFontCallback = this.fontCallback;
        textAppearance2.updateDrawState(context, textPaint2, textAppearanceFontCallback);
    }
}
