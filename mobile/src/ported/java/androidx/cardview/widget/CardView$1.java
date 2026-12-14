package androidx.cardview.widget;

/** CardView.java */
class CardView$1 implements androidx.cardview.widget.CardViewDelegate {
    private android.graphics.drawable.Drawable mCardBackground;
    final androidx.cardview.widget.CardView this$0;

    public CardView$1(androidx.cardview.widget.CardView cardView) {
        this.this$0 = cardView;
    }

    public android.graphics.drawable.Drawable getCardBackground() {
        return this.mCardBackground;
    }

    public android.view.View getCardView() {
        androidx.cardview.widget.CardView cardView = this.this$0;
        return cardView;
    }

    public boolean getPreventCornerOverlap() {
        androidx.cardview.widget.CardView cardView = this.this$0;
        return cardView.getPreventCornerOverlap();
    }

    public boolean getUseCompatPadding() {
        androidx.cardview.widget.CardView cardView = this.this$0;
        return cardView.getUseCompatPadding();
    }

    public void setCardBackground(android.graphics.drawable.Drawable drawable) {
        this.mCardBackground = drawable;
        androidx.cardview.widget.CardView cardView = this.this$0;
        ((android.view.View) cardView).setBackgroundDrawable(drawable);
    }

    public void setMinWidthHeightInternal(int value, int value2) {
        androidx.cardview.widget.CardView cardView = this.this$0;
        int value3 = cardView.mUserSetMinWidth;
        if (value <= value3) {
            androidx.cardview.widget.CardView cardView2 = this.this$0;
            int value4 = cardView2.mUserSetMinHeight;
            if (value2 <= value4) {
                return;
            }
            androidx.cardview.widget.CardView.access$201(cardView2, value2);
            return;
        }
        androidx.cardview.widget.CardView.access$101(cardView, value);
        androidx.cardview.widget.CardView cardView3 = this.this$0;
        int value5 = cardView3.mUserSetMinHeight;
        if (value2 <= value5) {
            return;
        }
        androidx.cardview.widget.CardView.access$201(cardView3, value2);
    }

    public void setShadowPadding(int value, int value2, int value3, int value4) {
        androidx.cardview.widget.CardView cardView = this.this$0;
        android.graphics.Rect rect = cardView.mShadowBounds;
        rect.set(value, value2, value3, value4);
        androidx.cardview.widget.CardView cardView2 = this.this$0;
        android.graphics.Rect rect2 = cardView2.mContentPadding;
        int value5 = rect2.left;
        int value6 = (value + value5);
        int value7 = rect2.top;
        int value8 = (value2 + value7);
        int value9 = rect2.right;
        int value10 = (value3 + value9);
        int value11 = rect2.bottom;
        int value12 = (value4 + value11);
        androidx.cardview.widget.CardView.access$001(cardView2, value6, value8, value10, value12);
    }
}
