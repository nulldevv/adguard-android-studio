package com.adguard.android.ui.activity.tv;

/** TvMainActivity.kt */
public final class TvMainActivity$h implements androidx.drawerlayout.widget.DrawerLayout$DrawerListener {
    public final com.adguard.android.ui.activity.tv.TvMainActivity a;

    public TvMainActivity$h(com.adguard.android.ui.activity.tv.TvMainActivity tvMainActivity) {
        this.a = tvMainActivity;
    }

    public void onDrawerClosed(android.view.View drawerView) {
        kotlin.jvm.internal.p.f((Object) drawerView, "drawerView");
    }

    public void onDrawerOpened(android.view.View drawerView) {
        kotlin.jvm.internal.p.f((Object) drawerView, "drawerView");
    }

    public void onDrawerSlide(android.view.View drawerView, float value) {
        kotlin.jvm.internal.p.f((Object) drawerView, "drawerView");
    }

    public void onDrawerStateChanged(int value) {
        if (value == 0) {
            com.adguard.android.ui.activity.tv.TvMainActivity tvMainActivity = this.a;
            androidx.constraintlayout.widget.ConstraintLayout constraintLayout = com.adguard.android.ui.activity.tv.TvMainActivity.M(tvMainActivity);
            if (constraintLayout != null) {
                ((android.view.View) constraintLayout).setFocusable(true);
                return;
            }
            return;
        }
        if (value == 2) {
            com.adguard.android.ui.activity.tv.TvMainActivity tvMainActivity2 = this.a;
            androidx.constraintlayout.widget.ConstraintLayout constraintLayout2 = com.adguard.android.ui.activity.tv.TvMainActivity.M(tvMainActivity2);
            if (constraintLayout2 != null) {
                ((android.view.View) constraintLayout2).setFocusable(false);
                return;
            }
            return;
        }
    }
}
