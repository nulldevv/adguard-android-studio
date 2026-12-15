package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ActionProvider.VisibilityListener;
import androidx.core.view.ActionProvider;

/** MenuItemWrapperICS.java */
class MenuItemWrapperICS$ActionProviderWrapper extends ActionProvider implements VisibilityListener {
    private final android.view.ActionProvider mInner;
    private androidx.core.view.ActionProvider$VisibilityListener mListener;
    final MenuItemWrapperICS this$0;

    public MenuItemWrapperICS$ActionProviderWrapper(MenuItemWrapperICS this$0, Context context, android.view.ActionProvider mInner) {
        super(context);
        this.this$0 = this$0;
        this.mInner = mInner;
    }

    public static android.view.ActionProvider access$000(MenuItemWrapperICS$ActionProviderWrapper actionProviderWrapper) {
        return actionProviderWrapper.mInner;
    }

    public boolean hasSubMenu() {
        return this.mInner.hasSubMenu();
    }

    public boolean isVisible() {
        return this.mInner.isVisible();
    }

    public void onActionProviderVisibilityChanged(boolean flag) {
        androidx.core.view.ActionProvider$VisibilityListener mListener = this.mListener;
        if (mListener != null) {
            mListener.onActionProviderVisibilityChanged(flag);
        }
    }

    public View onCreateActionView() {
        return this.mInner.onCreateActionView();
    }

    public View onCreateActionView(MenuItem menuItem) {
        return this.mInner.onCreateActionView(menuItem);
    }

    public boolean onPerformDefaultAction() {
        return this.mInner.onPerformDefaultAction();
    }

    public void onPrepareSubMenu(SubMenu subMenu) {
        this.mInner.onPrepareSubMenu(this.this$0.getSubMenuWrapper(subMenu));
    }

    public boolean overridesItemVisibility() {
        return this.mInner.overridesItemVisibility();
    }

    public void refreshVisibility() {
        this.mInner.refreshVisibility();
    }

    public void setVisibilityListener(androidx.core.view.ActionProvider$VisibilityListener mListener) {
        this.mListener = mListener;
        android.view.ActionProvider mInner = this.mInner;
        MenuItemWrapperICS$ActionProviderWrapper actionProviderWrapper;
        if (mListener != null) {
            actionProviderWrapper = this;
        } else {
            actionProviderWrapper = null;
        }

        mInner.setVisibilityListener(actionProviderWrapper);
    }
}
