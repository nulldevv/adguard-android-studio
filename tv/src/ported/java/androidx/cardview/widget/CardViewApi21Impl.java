package androidx.cardview.widget;

/** CardViewApi21Impl.java */
class CardViewApi21Impl implements androidx.cardview.widget.CardViewImpl {
    public CardViewApi21Impl() {}

    private androidx.cardview.widget.RoundRectDrawable getCardBackground(androidx.cardview.widget.CardViewDelegate cardViewDelegate) {
        android.graphics.drawable.Drawable drawable = cardViewDelegate.getCardBackground();
        return (androidx.cardview.widget.RoundRectDrawable) drawable;
    }

    public android.content.res.ColorStateList getBackgroundColor(androidx.cardview.widget.CardViewDelegate cardViewDelegate) {
        androidx.cardview.widget.RoundRectDrawable roundRectDrawable = this.getCardBackground(cardViewDelegate);
        return roundRectDrawable.getColor();
    }

    public float getElevation(androidx.cardview.widget.CardViewDelegate cardViewDelegate) {
        android.view.View view = cardViewDelegate.getCardView();
        return view.getElevation();
    }

    public float getMaxElevation(androidx.cardview.widget.CardViewDelegate cardViewDelegate) {
        androidx.cardview.widget.RoundRectDrawable roundRectDrawable = this.getCardBackground(cardViewDelegate);
        return roundRectDrawable.getPadding();
    }

    public float getMinHeight(androidx.cardview.widget.CardViewDelegate cardViewDelegate) {
        float value = this.getRadius(cardViewDelegate);
        return (value * 2.0f);
    }

    public float getMinWidth(androidx.cardview.widget.CardViewDelegate cardViewDelegate) {
        float value = this.getRadius(cardViewDelegate);
        return (value * 2.0f);
    }

    public float getRadius(androidx.cardview.widget.CardViewDelegate cardViewDelegate) {
        androidx.cardview.widget.RoundRectDrawable roundRectDrawable = this.getCardBackground(cardViewDelegate);
        return roundRectDrawable.getRadius();
    }

    public void initStatic() {

    }

    public void initialize(androidx.cardview.widget.CardViewDelegate cardViewDelegate, android.content.Context context, android.content.res.ColorStateList colorStateList, float value, float value2, float value3) {
        androidx.cardview.widget.RoundRectDrawable roundRectDrawable = new androidx.cardview.widget.RoundRectDrawable(colorStateList, value);
        cardViewDelegate.setCardBackground((android.graphics.drawable.Drawable) roundRectDrawable);
        android.view.View view = cardViewDelegate.getCardView();
        view.setClipToOutline(true);
        view.setElevation(value2);
        this.setMaxElevation(cardViewDelegate, value3);
    }

    public void onCompatPaddingChanged(androidx.cardview.widget.CardViewDelegate cardViewDelegate) {
        float value = this.getMaxElevation(cardViewDelegate);
        this.setMaxElevation(cardViewDelegate, value);
    }

    public void onPreventCornerOverlapChanged(androidx.cardview.widget.CardViewDelegate cardViewDelegate) {
        float value = this.getMaxElevation(cardViewDelegate);
        this.setMaxElevation(cardViewDelegate, value);
    }

    public void setBackgroundColor(androidx.cardview.widget.CardViewDelegate cardViewDelegate, android.content.res.ColorStateList colorStateList) {
        androidx.cardview.widget.RoundRectDrawable roundRectDrawable = this.getCardBackground(cardViewDelegate);
        roundRectDrawable.setColor(colorStateList);
    }

    public void setElevation(androidx.cardview.widget.CardViewDelegate cardViewDelegate, float value) {
        android.view.View view = cardViewDelegate.getCardView();
        view.setElevation(value);
    }

    public void setMaxElevation(androidx.cardview.widget.CardViewDelegate cardViewDelegate, float value) {
        androidx.cardview.widget.RoundRectDrawable roundRectDrawable = this.getCardBackground(cardViewDelegate);
        boolean flag = cardViewDelegate.getUseCompatPadding();
        boolean flag2 = cardViewDelegate.getPreventCornerOverlap();
        roundRectDrawable.setPadding(value, flag, flag2);
        this.updatePadding(cardViewDelegate);
    }

    public void setRadius(androidx.cardview.widget.CardViewDelegate cardViewDelegate, float value) {
        androidx.cardview.widget.RoundRectDrawable roundRectDrawable = this.getCardBackground(cardViewDelegate);
        roundRectDrawable.setRadius(value);
    }

    public void updatePadding(androidx.cardview.widget.CardViewDelegate cardViewDelegate) {
        boolean flag = cardViewDelegate.getUseCompatPadding();
        if (flag) {
            float value = this.getMaxElevation(cardViewDelegate);
            float value2 = this.getRadius(cardViewDelegate);
            boolean flag2 = cardViewDelegate.getPreventCornerOverlap();
            float value3 = androidx.cardview.widget.RoundRectDrawableWithShadow.calculateHorizontalPadding(value, value2, flag2);
            double value4 = (double) value3;
            double value5 = Math.ceil(value4);
            int value6 = (int) value5;
            boolean flag3 = cardViewDelegate.getPreventCornerOverlap();
            float value7 = androidx.cardview.widget.RoundRectDrawableWithShadow.calculateVerticalPadding(value, value2, flag3);
            double value8 = (double) value7;
            double value9 = Math.ceil(value8);
            int value10 = (int) value9;
            cardViewDelegate.setShadowPadding(value6, value10, value6, value10);
            return;
        }
        cardViewDelegate.setShadowPadding(0, 0, 0, 0);
    }
}
