package androidx.appcompat.app;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPopupHelper;
import androidx.appcompat.view.menu.SubMenuBuilder;
import androidx.appcompat.view.menu.MenuBuilder$Callback;
import java.lang.ref.WeakReference;

/** WindowDecorActionBar.java */
public class WindowDecorActionBar$ActionModeImpl extends ActionMode implements MenuBuilder$Callback {
    private final Context mActionModeContext;
    private androidx.appcompat.view.ActionMode$Callback mCallback;
    private WeakReference mCustomView;
    private final MenuBuilder mMenu;
    final WindowDecorActionBar this$0;

    public WindowDecorActionBar$ActionModeImpl(WindowDecorActionBar this$0, Context mActionModeContext, androidx.appcompat.view.ActionMode$Callback mCallback) {
        this.this$0 = this$0;
        this.mActionModeContext = mActionModeContext;
        this.mCallback = mCallback;
        MenuBuilder menuBuilder = new MenuBuilder(mActionModeContext).setDefaultShowAsAction(1);
        this.mMenu = menuBuilder;
        menuBuilder.setCallback(this);
    }

    public boolean dispatchOnCreate() {
        this.mMenu.stopDispatchingItemsChanged();

        boolean flag;
        try {
            flag = this.mCallback.onCreateActionMode(this, this.mMenu);
        } finally {
            this.mMenu.startDispatchingItemsChanged();
        }

        return flag;
    }

    public void finish() {
        WindowDecorActionBar windowDecorActionBar = this.this$0;
        if (windowDecorActionBar.mActionMode == this) {
            if (!WindowDecorActionBar.checkShowingFlags(windowDecorActionBar.mHiddenByApp, windowDecorActionBar.mHiddenBySystem, false)) {
                windowDecorActionBar = this.this$0;
                windowDecorActionBar.mDeferredDestroyActionMode = this;
                windowDecorActionBar.mDeferredModeDestroyCallback = this.mCallback;
            } else {
                this.mCallback.onDestroyActionMode(this);
            }

            this.mCallback = null;
            this.this$0.animateToMode(false);
            this.this$0.mContextView.closeMode();
            windowDecorActionBar = this.this$0;
            windowDecorActionBar.mOverlayLayout.setHideOnContentScrollEnabled(windowDecorActionBar.mHideOnContentScroll);
            this.this$0.mActionMode = null;
        }
    }

    public View getCustomView() {
        WeakReference mCustomView = this.mCustomView;
        View view;
        if (mCustomView != null) {
            view = (View)mCustomView.get();
        } else {
            view = null;
        }

        return view;
    }

    public Menu getMenu() {
        return this.mMenu;
    }

    public MenuInflater getMenuInflater() {
        return new SupportMenuInflater(this.mActionModeContext);
    }

    public CharSequence getSubtitle() {
        return this.this$0.mContextView.getSubtitle();
    }

    public CharSequence getTitle() {
        return this.this$0.mContextView.getTitle();
    }

    public void invalidate() {
        if (this.this$0.mActionMode == this) {
            this.mMenu.stopDispatchingItemsChanged();

            try {
                this.mCallback.onPrepareActionMode(this, this.mMenu);
            } finally {
                this.mMenu.startDispatchingItemsChanged();
            }
        }
    }

    public boolean isTitleOptional() {
        return this.this$0.mContextView.isTitleOptional();
    }

    public void onCloseMenu(MenuBuilder menuBuilder, boolean flag) {
    }

    public void onCloseSubMenu(SubMenuBuilder subMenuBuilder) {
    }

    public boolean onMenuItemSelected(MenuBuilder menuBuilder, MenuItem menuItem) {
        androidx.appcompat.view.ActionMode$Callback mCallback = this.mCallback;
        return mCallback != null ? mCallback.onActionItemClicked(this, menuItem) : false;
    }

    public void onMenuModeChange(MenuBuilder menuBuilder) {
        if (this.mCallback != null) {
            this.invalidate();
            this.this$0.mContextView.showOverflowMenu();
        }
    }

    public boolean onSubMenuSelected(SubMenuBuilder subMenuBuilder) {
        if (this.mCallback == null) {
            return false;
        } else if (!subMenuBuilder.hasVisibleItems()) {
            return true;
        } else {
            new MenuPopupHelper(this.this$0.getThemedContext(), subMenuBuilder).show();
            return true;
        }
    }

    public void setCustomView(View view) {
        this.this$0.mContextView.setCustomView(view);
        this.mCustomView = new WeakReference(view);
    }

    public void setSubtitle(int number) {
        this.setSubtitle(this.this$0.mContext.getResources().getString(number));
    }

    public void setSubtitle(CharSequence charSequence) {
        this.this$0.mContextView.setSubtitle(charSequence);
    }

    public void setTitle(int number) {
        this.setTitle(this.this$0.mContext.getResources().getString(number));
    }

    public void setTitle(CharSequence charSequence) {
        this.this$0.mContextView.setTitle(charSequence);
    }

    public void setTitleOptionalHint(boolean flag) {
        super.setTitleOptionalHint(flag);
        this.this$0.mContextView.setTitleOptional(flag);
    }
}
