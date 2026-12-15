package com.google.android.material.navigation;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Rect;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import com.google.android.material.internal.ContextUtils;
import com.google.android.material.internal.WindowUtils;

/** NavigationView.java */
class NavigationView$2 implements OnGlobalLayoutListener {
    final NavigationView this$0;

    public NavigationView$2(NavigationView this$0) {
        this.this$0 = this$0;
    }

    public void onGlobalLayout() {
        NavigationView navigationView = this.this$0;
        navigationView.getLocationOnScreen(NavigationView.access$000(navigationView));
        int[] indices = NavigationView.access$000(this.this$0);
        boolean flag = true;
        boolean flag2 = indices[1] == 0;

        NavigationView.access$100(this.this$0).setBehindStatusBar(flag2);
        navigationView = this.this$0;
        flag2 = flag2 && navigationView.isTopInsetScrimEnabled();

        navigationView.setDrawTopInsetForeground(flag2);
        if (NavigationView.access$000(this.this$0)[0] != 0 && NavigationView.access$000(this.this$0)[0] + this.this$0.getWidth() != 0) {
            flag2 = false;
        } else {
            flag2 = true;
        }

        this.this$0.setDrawLeftInsetForeground(flag2);
        Activity activity = ContextUtils.getActivity(this.this$0.getContext());
        if (activity != null) {
            Rect currentWindowBounds = WindowUtils.getCurrentWindowBounds(activity);
            boolean flag3 = currentWindowBounds.height() - this.this$0.getHeight() == NavigationView.access$000(this.this$0)[1];

            boolean flag4 = Color.alpha(activity.getWindow().getNavigationBarColor()) != 0;

            NavigationView navigationView2 = this.this$0;
            flag2 = flag3 && flag4 && navigationView2.isBottomInsetScrimEnabled();

            navigationView2.setDrawBottomInsetForeground(flag2);
            flag2 = flag;
            if (currentWindowBounds.width() != NavigationView.access$000(this.this$0)[0]) {
                if (currentWindowBounds.width() - this.this$0.getWidth() == NavigationView.access$000(this.this$0)[0]) {
                    flag2 = flag;
                } else {
                    flag2 = false;
                }
            }

            this.this$0.setDrawRightInsetForeground(flag2);
        }
    }
}
