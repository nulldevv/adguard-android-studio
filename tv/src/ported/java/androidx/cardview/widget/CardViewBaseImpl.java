package androidx.cardview.widget;

/** CardViewBaseImpl.java */
class CardViewBaseImpl implements androidx.cardview.widget.CardViewImpl {
    final android.graphics.RectF mCornerRect;

    public CardViewBaseImpl() {
        android.graphics.RectF rectF = new android.graphics.RectF();
        this.mCornerRect = rectF;
    }

    private androidx.cardview.widget.RoundRectDrawableWithShadow createBackground(android.content.Context context, android.content.res.ColorStateList colorStateList, float value, float value2, float value3) {
        android.content.res.Resources resources = context.getResources();
        androidx.cardview.widget.RoundRectDrawableWithShadow roundRectDrawableWithShadow = new androidx.cardview.widget.RoundRectDrawableWithShadow(resources, colorStateList, value, value2, value3);
        return roundRectDrawableWithShadow;
    }

    private androidx.cardview.widget.RoundRectDrawableWithShadow getShadowBackground(androidx.cardview.widget.CardViewDelegate cardViewDelegate) {
        android.graphics.drawable.Drawable drawable = cardViewDelegate.getCardBackground();
        return (androidx.cardview.widget.RoundRectDrawableWithShadow) drawable;
    }

    public android.content.res.ColorStateList getBackgroundColor(androidx.cardview.widget.CardViewDelegate cardViewDelegate) {
        androidx.cardview.widget.RoundRectDrawableWithShadow roundRectDrawableWithShadow = this.getShadowBackground(cardViewDelegate);
        return roundRectDrawableWithShadow.getColor();
    }

    public float getElevation(androidx.cardview.widget.CardViewDelegate cardViewDelegate) {
        androidx.cardview.widget.RoundRectDrawableWithShadow roundRectDrawableWithShadow = this.getShadowBackground(cardViewDelegate);
        return roundRectDrawableWithShadow.getShadowSize();
    }

    public float getMaxElevation(androidx.cardview.widget.CardViewDelegate cardViewDelegate) {
        androidx.cardview.widget.RoundRectDrawableWithShadow roundRectDrawableWithShadow = this.getShadowBackground(cardViewDelegate);
        return roundRectDrawableWithShadow.getMaxShadowSize();
    }

    public float getMinHeight(androidx.cardview.widget.CardViewDelegate cardViewDelegate) {
        androidx.cardview.widget.RoundRectDrawableWithShadow roundRectDrawableWithShadow = this.getShadowBackground(cardViewDelegate);
        return roundRectDrawableWithShadow.getMinHeight();
    }

    public float getMinWidth(androidx.cardview.widget.CardViewDelegate cardViewDelegate) {
        androidx.cardview.widget.RoundRectDrawableWithShadow roundRectDrawableWithShadow = this.getShadowBackground(cardViewDelegate);
        return roundRectDrawableWithShadow.getMinWidth();
    }

    public float getRadius(androidx.cardview.widget.CardViewDelegate cardViewDelegate) {
        androidx.cardview.widget.RoundRectDrawableWithShadow roundRectDrawableWithShadow = this.getShadowBackground(cardViewDelegate);
        return roundRectDrawableWithShadow.getCornerRadius();
    }

    public void initStatic() {
        androidx.cardview.widget.CardViewBaseImpl$1 item = new androidx.cardview.widget.CardViewBaseImpl$1(this);
        androidx.cardview.widget.RoundRectDrawableWithShadow.sRoundRectHelper = item;
    }

    public void initialize(androidx.cardview.widget.CardViewDelegate cardViewDelegate, android.content.Context context, android.content.res.ColorStateList colorStateList, float value, float value2, float value3) {
        androidx.cardview.widget.RoundRectDrawableWithShadow roundRectDrawableWithShadow = this.createBackground(context, colorStateList, value, value2, value3);
        boolean flag = cardViewDelegate.getPreventCornerOverlap();
        roundRectDrawableWithShadow.setAddPaddingForCorners(flag);
        cardViewDelegate.setCardBackground((android.graphics.drawable.Drawable) roundRectDrawableWithShadow);
        this.updatePadding(cardViewDelegate);
    }

    public void onCompatPaddingChanged(androidx.cardview.widget.CardViewDelegate cardViewDelegate) {

    }

    public void onPreventCornerOverlapChanged(androidx.cardview.widget.CardViewDelegate cardViewDelegate) {
        androidx.cardview.widget.RoundRectDrawableWithShadow roundRectDrawableWithShadow = this.getShadowBackground(cardViewDelegate);
        boolean flag = cardViewDelegate.getPreventCornerOverlap();
        roundRectDrawableWithShadow.setAddPaddingForCorners(flag);
        this.updatePadding(cardViewDelegate);
    }

    public void setBackgroundColor(androidx.cardview.widget.CardViewDelegate cardViewDelegate, android.content.res.ColorStateList colorStateList) {
        androidx.cardview.widget.RoundRectDrawableWithShadow roundRectDrawableWithShadow = this.getShadowBackground(cardViewDelegate);
        roundRectDrawableWithShadow.setColor(colorStateList);
    }

    public void setElevation(androidx.cardview.widget.CardViewDelegate cardViewDelegate, float value) {
        androidx.cardview.widget.RoundRectDrawableWithShadow roundRectDrawableWithShadow = this.getShadowBackground(cardViewDelegate);
        roundRectDrawableWithShadow.setShadowSize(value);
    }

    public void setMaxElevation(androidx.cardview.widget.CardViewDelegate cardViewDelegate, float value) {
        androidx.cardview.widget.RoundRectDrawableWithShadow roundRectDrawableWithShadow = this.getShadowBackground(cardViewDelegate);
        roundRectDrawableWithShadow.setMaxShadowSize(value);
        this.updatePadding(cardViewDelegate);
    }

    public void setRadius(androidx.cardview.widget.CardViewDelegate cardViewDelegate, float value) {
        androidx.cardview.widget.RoundRectDrawableWithShadow roundRectDrawableWithShadow = this.getShadowBackground(cardViewDelegate);
        roundRectDrawableWithShadow.setCornerRadius(value);
        this.updatePadding(cardViewDelegate);
    }

    public void updatePadding(androidx.cardview.widget.CardViewDelegate cardViewDelegate) {
        android.graphics.Rect rect = new android.graphics.Rect();
        androidx.cardview.widget.RoundRectDrawableWithShadow roundRectDrawableWithShadow = this.getShadowBackground(cardViewDelegate);
        roundRectDrawableWithShadow.getMaxShadowAndCornerPadding(rect);
        float value = this.getMinWidth(cardViewDelegate);
        double value2 = (double) value;
        double value3 = Math.ceil(value2);
        int value4 = (int) value3;
        float value5 = this.getMinHeight(cardViewDelegate);
        double value6 = (double) value5;
        double value7 = Math.ceil(value6);
        int value8 = (int) value7;
        cardViewDelegate.setMinWidthHeightInternal(value4, value8);
        int value9 = rect.left;
        int value10 = rect.top;
        int value11 = rect.right;
        int value12 = rect.bottom;
        cardViewDelegate.setShadowPadding(value9, value10, value11, value12);
    }
}
