package androidx.appcompat.view.menu;

import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.view.CollapsibleActionView;

/** MenuItemWrapperICS.java */
class MenuItemWrapperICS$CollapsibleActionViewWrapper extends FrameLayout implements CollapsibleActionView {
    final android.view.CollapsibleActionView mWrappedView;

    public MenuItemWrapperICS$CollapsibleActionViewWrapper(View view) {
        super(view.getContext());
        this.mWrappedView = (android.view.CollapsibleActionView)view;
        this.addView(view);
    }

    public View getWrappedView() {
        return (View)this.mWrappedView;
    }

    public void onActionViewCollapsed() {
        this.mWrappedView.onActionViewCollapsed();
    }

    public void onActionViewExpanded() {
        this.mWrappedView.onActionViewExpanded();
    }
}
