package androidx.viewpager.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/** ViewPager.java */
class ViewPager$4 implements OnApplyWindowInsetsListener {
    private final Rect mTempRect;
    final ViewPager this$0;

    public ViewPager$4(ViewPager this$0) {
        this.this$0 = this$0;
        this.mTempRect = new Rect();
    }

    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat windowInsetsCompat2 = ViewCompat.onApplyWindowInsets(view, windowInsetsCompat);
        if (windowInsetsCompat2.isConsumed()) {
            return windowInsetsCompat2;
        } else {
            Rect mTempRect = this.mTempRect;
            mTempRect.left = windowInsetsCompat2.getSystemWindowInsetLeft();
            mTempRect.top = windowInsetsCompat2.getSystemWindowInsetTop();
            mTempRect.right = windowInsetsCompat2.getSystemWindowInsetRight();
            mTempRect.bottom = windowInsetsCompat2.getSystemWindowInsetBottom();
            int childCount = this.this$0.getChildCount();

            for (int index = 0; index < childCount; index++) {
                WindowInsetsCompat windowInsetsCompat3 = ViewCompat.dispatchApplyWindowInsets(this.this$0.getChildAt(index), windowInsetsCompat2);
                mTempRect.left = Math.min(windowInsetsCompat3.getSystemWindowInsetLeft(), mTempRect.left);
                mTempRect.top = Math.min(windowInsetsCompat3.getSystemWindowInsetTop(), mTempRect.top);
                mTempRect.right = Math.min(windowInsetsCompat3.getSystemWindowInsetRight(), mTempRect.right);
                mTempRect.bottom = Math.min(windowInsetsCompat3.getSystemWindowInsetBottom(), mTempRect.bottom);
            }

            return windowInsetsCompat2.replaceSystemWindowInsets(mTempRect.left, mTempRect.top, mTempRect.right, mTempRect.bottom);
        }
    }
}
