package androidx.cardview.widget;

/** CardViewDelegate.java */
interface CardViewDelegate {
    android.graphics.drawable.Drawable getCardBackground();

    android.view.View getCardView();

    boolean getPreventCornerOverlap();

    boolean getUseCompatPadding();

    void setCardBackground(android.graphics.drawable.Drawable drawable);

    void setMinWidthHeightInternal(int value, int value2);

    void setShadowPadding(int value, int value2, int value3, int value4);
}
