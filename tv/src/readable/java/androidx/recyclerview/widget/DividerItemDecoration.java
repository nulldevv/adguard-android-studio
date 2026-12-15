package androidx.recyclerview.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView$ItemDecoration;
import androidx.recyclerview.widget.RecyclerView$State;
import io.sentry.android.core.w0;

public class DividerItemDecoration extends RecyclerView$ItemDecoration {
    private static final int[] ATTRS = new int[]{16843284};
    public static final int HORIZONTAL = 0;
    private static final String TAG = "DividerItem";
    public static final int VERTICAL = 1;
    private final Rect mBounds = new Rect();
    private Drawable mDivider;
    private int mOrientation;

    public DividerItemDecoration(Context context, int number) {
        TypedArray typedArray = context.obtainStyledAttributes(ATTRS);
        Drawable drawable = typedArray.getDrawable(0);
        this.mDivider = drawable;
        if (drawable == null) {
            w0.f(
                "DividerItem",
                "@android:attr/listDivider was not set in the theme used for this DividerItemDecoration. Please set that attribute all call setDrawable()"
            );
        }

        typedArray.recycle();
        this.setOrientation(number);
    }

    private void drawHorizontal(Canvas canvas, RecyclerView recyclerView) {
        canvas.save();
        boolean clipToPadding = recyclerView.getClipToPadding();
        int number = 0;
        int height;
        int paddingTop;
        if (clipToPadding) {
            paddingTop = recyclerView.getPaddingTop();
            height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
            canvas.clipRect(recyclerView.getPaddingLeft(), paddingTop, recyclerView.getWidth() - recyclerView.getPaddingRight(), height);
        } else {
            height = recyclerView.getHeight();
            paddingTop = 0;
        }

        for (int childCount = recyclerView.getChildCount(); number < childCount; number++) {
            View childAt = recyclerView.getChildAt(number);
            recyclerView.getLayoutManager().getDecoratedBoundsWithMargins(childAt, this.mBounds);
            int number2 = this.mBounds.right + Math.round(childAt.getTranslationX());
            int intrinsicWidth = this.mDivider.getIntrinsicWidth();
            this.mDivider.setBounds(number2 - intrinsicWidth, paddingTop, number2, height);
            this.mDivider.draw(canvas);
        }

        canvas.restore();
    }

    private void drawVertical(Canvas canvas, RecyclerView recyclerView) {
        canvas.save();
        boolean clipToPadding = recyclerView.getClipToPadding();
        int number = 0;
        int paddingLeft;
        int width;
        if (clipToPadding) {
            paddingLeft = recyclerView.getPaddingLeft();
            width = recyclerView.getWidth() - recyclerView.getPaddingRight();
            canvas.clipRect(paddingLeft, recyclerView.getPaddingTop(), width, recyclerView.getHeight() - recyclerView.getPaddingBottom());
        } else {
            width = recyclerView.getWidth();
            paddingLeft = 0;
        }

        for (int childCount = recyclerView.getChildCount(); number < childCount; number++) {
            View childAt = recyclerView.getChildAt(number);
            recyclerView.getDecoratedBoundsWithMargins(childAt, this.mBounds);
            int number2 = this.mBounds.bottom + Math.round(childAt.getTranslationY());
            int intrinsicHeight = this.mDivider.getIntrinsicHeight();
            this.mDivider.setBounds(paddingLeft, number2 - intrinsicHeight, width, number2);
            this.mDivider.draw(canvas);
        }

        canvas.restore();
    }

    public Drawable getDrawable() {
        return this.mDivider;
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView$State state) {
        Drawable mDivider = this.mDivider;
        if (mDivider == null) {
            rect.set(0, 0, 0, 0);
        } else {
            if (this.mOrientation == 1) {
                rect.set(0, 0, 0, mDivider.getIntrinsicHeight());
            } else {
                rect.set(0, 0, mDivider.getIntrinsicWidth(), 0);
            }
        }
    }

    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView$State state) {
        if (recyclerView.getLayoutManager() != null && this.mDivider != null) {
            if (this.mOrientation == 1) {
                this.drawVertical(canvas, recyclerView);
            } else {
                this.drawHorizontal(canvas, recyclerView);
            }
        }
    }

    public void setDrawable(Drawable mDivider) {
        if (mDivider != null) {
            this.mDivider = mDivider;
        } else {
            throw new IllegalArgumentException("Drawable cannot be null.");
        }
    }

    public void setOrientation(int mOrientation) {
        if (mOrientation != 0 && mOrientation != 1) {
            throw new IllegalArgumentException("Invalid orientation. It should be either HORIZONTAL or VERTICAL");
        } else {
            this.mOrientation = mOrientation;
        }
    }
}
