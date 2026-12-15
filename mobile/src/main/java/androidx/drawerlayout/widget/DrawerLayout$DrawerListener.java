package androidx.drawerlayout.widget;

import android.view.View;

/** DrawerLayout.java */
public interface DrawerLayout$DrawerListener {
    void onDrawerClosed(View view);

    void onDrawerOpened(View view);

    void onDrawerSlide(View view, float amount);

    void onDrawerStateChanged(int number);
}
