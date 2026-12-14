package com.google.android.material.resources;

/** CancelableFontCallback.java */
public final class CancelableFontCallback extends com.google.android.material.resources.TextAppearanceFontCallback {
    private final com.google.android.material.resources.CancelableFontCallback$ApplyFont applyFont;
    private boolean cancelled;
    private final android.graphics.Typeface fallbackFont;

    public CancelableFontCallback(com.google.android.material.resources.CancelableFontCallback$ApplyFont applyFont, android.graphics.Typeface typeface) {
        super();
        this.fallbackFont = typeface;
        this.applyFont = applyFont;
    }

    private void updateIfNotCancelled(android.graphics.Typeface typeface) {
        boolean flag = this.cancelled;
        if (flag) {
            return;
        }
        com.google.android.material.resources.CancelableFontCallback$ApplyFont applyFont2 = this.applyFont;
        applyFont2.apply(typeface);
    }

    public void cancel() {
        this.cancelled = true;
    }

    public void onFontRetrievalFailed(int value) {
        android.graphics.Typeface typeface = this.fallbackFont;
        this.updateIfNotCancelled(typeface);
    }

    public void onFontRetrieved(android.graphics.Typeface typeface, boolean flag) {
        this.updateIfNotCancelled(typeface);
    }
}
