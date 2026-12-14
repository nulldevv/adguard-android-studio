package androidx.appcompat.widget;

/** ActionBarBackgroundDrawable.java */
class ActionBarBackgroundDrawable extends android.graphics.drawable.Drawable {
    final androidx.appcompat.widget.ActionBarContainer mContainer;

    public ActionBarBackgroundDrawable(androidx.appcompat.widget.ActionBarContainer actionBarContainer) {
        super();
        this.mContainer = actionBarContainer;
    }

    public void draw(android.graphics.Canvas canvas) {
        androidx.appcompat.widget.ActionBarContainer actionBarContainer = this.mContainer;
        boolean flag = actionBarContainer.mIsSplit;
        if (!flag) {
            android.graphics.drawable.Drawable drawable = actionBarContainer.mBackground;
            if (drawable == null) {
                androidx.appcompat.widget.ActionBarContainer actionBarContainer2 = this.mContainer;
                android.graphics.drawable.Drawable drawable2 = actionBarContainer2.mStackedBackground;
                if (drawable2 == null) {
                    return;
                }
                boolean flag2 = actionBarContainer2.mIsStacked;
                if (!flag2) {
                    return;
                }
                drawable2.draw(canvas);
                return;
            }
            drawable.draw(canvas);
            androidx.appcompat.widget.ActionBarContainer actionBarContainer3 = this.mContainer;
            android.graphics.drawable.Drawable drawable3 = actionBarContainer3.mStackedBackground;
            if (drawable3 == null) {
                return;
            }
            boolean flag3 = actionBarContainer3.mIsStacked;
            if (!flag3) {
                return;
            }
            drawable3.draw(canvas);
            return;
        }
        android.graphics.drawable.Drawable drawable4 = actionBarContainer.mSplitBackground;
        if (drawable4 == null) {
            return;
        }
        drawable4.draw(canvas);
    }

    public int getOpacity() {
        return 0;
    }

    public void getOutline(android.graphics.Outline outline) {
        androidx.appcompat.widget.ActionBarContainer actionBarContainer = this.mContainer;
        boolean flag = actionBarContainer.mIsSplit;
        if (!flag) {
            android.graphics.drawable.Drawable drawable = actionBarContainer.mBackground;
            if (drawable == null) {
                return;
            }
            androidx.appcompat.widget.ActionBarBackgroundDrawable$Api21Impl.getOutline(drawable, outline);
            return;
        }
        android.graphics.drawable.Drawable drawable2 = actionBarContainer.mSplitBackground;
        if (drawable2 == null) {
            return;
        }
        android.graphics.drawable.Drawable drawable3 = actionBarContainer.mBackground;
        androidx.appcompat.widget.ActionBarBackgroundDrawable$Api21Impl.getOutline(drawable3, outline);
    }

    public void setAlpha(int value) {

    }

    public void setColorFilter(android.graphics.ColorFilter colorFilter) {

    }
}
