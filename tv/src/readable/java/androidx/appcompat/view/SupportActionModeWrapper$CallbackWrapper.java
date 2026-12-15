package androidx.appcompat.view;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import androidx.appcompat.view.ActionMode$Callback;
import androidx.appcompat.view.menu.MenuItemWrapperICS;
import androidx.appcompat.view.menu.MenuWrapperICS;
import androidx.collection.SimpleArrayMap;
import androidx.core.internal.view.SupportMenu;
import androidx.core.internal.view.SupportMenuItem;
import java.util.ArrayList;

/** SupportActionModeWrapper.java */
public class SupportActionModeWrapper$CallbackWrapper implements ActionMode$Callback {
    final ArrayList mActionModes;
    final Context mContext;
    final SimpleArrayMap mMenus;
    final android.view.ActionMode.Callback mWrappedCallback;

    public SupportActionModeWrapper$CallbackWrapper(Context mContext, android.view.ActionMode.Callback mWrappedCallback) {
        this.mContext = mContext;
        this.mWrappedCallback = mWrappedCallback;
        this.mActionModes = new ArrayList();
        this.mMenus = new SimpleArrayMap();
    }

    private Menu getMenuWrapper(Menu menu) {
        Menu menu2 = (Menu)this.mMenus.get(menu);
        Object value = menu2;
        if (menu2 == null) {
            value = new MenuWrapperICS(this.mContext, (SupportMenu)menu);
            this.mMenus.put(menu, value);
        }

        return (Menu)value;
    }

    public ActionMode getActionModeWrapper(androidx.appcompat.view.ActionMode actionMode) {
        int number = this.mActionModes.size();

        for (int index = 0; index < number; index++) {
            SupportActionModeWrapper supportActionModeWrapper = (SupportActionModeWrapper)this.mActionModes.get(index);
            if (supportActionModeWrapper != null && supportActionModeWrapper.mWrappedObject == actionMode) {
                return supportActionModeWrapper;
            }
        }

        SupportActionModeWrapper supportActionModeWrapper2 = new SupportActionModeWrapper(this.mContext, actionMode);
        this.mActionModes.add(supportActionModeWrapper2);
        return supportActionModeWrapper2;
    }

    public boolean onActionItemClicked(androidx.appcompat.view.ActionMode actionMode, MenuItem menuItem) {
        return this.mWrappedCallback.onActionItemClicked(this.getActionModeWrapper(actionMode), new MenuItemWrapperICS(this.mContext, (SupportMenuItem)menuItem));
    }

    public boolean onCreateActionMode(androidx.appcompat.view.ActionMode actionMode, Menu menu) {
        return this.mWrappedCallback.onCreateActionMode(this.getActionModeWrapper(actionMode), this.getMenuWrapper(menu));
    }

    public void onDestroyActionMode(androidx.appcompat.view.ActionMode actionMode) {
        this.mWrappedCallback.onDestroyActionMode(this.getActionModeWrapper(actionMode));
    }

    public boolean onPrepareActionMode(androidx.appcompat.view.ActionMode actionMode, Menu menu) {
        return this.mWrappedCallback.onPrepareActionMode(this.getActionModeWrapper(actionMode), this.getMenuWrapper(menu));
    }
}
