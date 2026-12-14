package com.google.android.material.resources;

/** TextAppearanceFontCallback.java */
public abstract class TextAppearanceFontCallback {
    public TextAppearanceFontCallback() {}

    public abstract void onFontRetrievalFailed(int value);

    public abstract void onFontRetrieved(android.graphics.Typeface typeface, boolean flag);
}
