package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.collection.SimpleArrayMap;
import androidx.core.internal.view.SupportMenuItem;
import androidx.core.internal.view.SupportSubMenu;

abstract class BaseMenuWrapper {
    final Context mContext;
    private SimpleArrayMap mMenuItems;
    private SimpleArrayMap mSubMenus;

    public BaseMenuWrapper(Context mContext) {
        this.mContext = mContext;
    }

    public final MenuItem getMenuItemWrapper(MenuItem menuItem) {
        if (menuItem instanceof SupportMenuItem) {
            SupportMenuItem supportMenuItem = (SupportMenuItem)menuItem;
            if (this.mMenuItems == null) {
                this.mMenuItems = new SimpleArrayMap();
            }

            MenuItem menuItem2 = (MenuItem)this.mMenuItems.get(supportMenuItem);
            menuItem = menuItem2;
            if (menuItem2 == null) {
                menuItem = new MenuItemWrapperICS(this.mContext, supportMenuItem);
                this.mMenuItems.put(supportMenuItem, menuItem);
            }

            return menuItem;
        } else {
            return menuItem;
        }
    }

    public final SubMenu getSubMenuWrapper(SubMenu subMenu) {
        if (subMenu instanceof SupportSubMenu) {
            SupportSubMenu supportSubMenu = (SupportSubMenu)subMenu;
            if (this.mSubMenus == null) {
                this.mSubMenus = new SimpleArrayMap();
            }

            SubMenu subMenu2 = (SubMenu)this.mSubMenus.get(supportSubMenu);
            subMenu = subMenu2;
            if (subMenu2 == null) {
                subMenu = new SubMenuWrapperICS(this.mContext, supportSubMenu);
                this.mSubMenus.put(supportSubMenu, subMenu);
            }

            return subMenu;
        } else {
            return subMenu;
        }
    }

    public final void internalClear() {
        SimpleArrayMap mMenuItems = this.mMenuItems;
        if (mMenuItems != null) {
            mMenuItems.clear();
        }

        mMenuItems = this.mSubMenus;
        if (mMenuItems != null) {
            mMenuItems.clear();
        }
    }

    public final void internalRemoveGroup(int number) {
        if (this.mMenuItems != null) {
            int number2 = 0;

            while (number2 < this.mMenuItems.size()) {
                int number3 = number2;
                if (((SupportMenuItem)this.mMenuItems.keyAt(number2)).getGroupId() == number) {
                    this.mMenuItems.removeAt(number2);
                    number3 = number2 - 1;
                }

                number2 = number3 + 1;
            }
        }
    }

    public final void internalRemoveItem(int number) {
        if (this.mMenuItems != null) {
            for (int index = 0; index < this.mMenuItems.size(); index++) {
                if (((SupportMenuItem)this.mMenuItems.keyAt(index)).getItemId() == number) {
                    this.mMenuItems.removeAt(index);
                    break;
                }
            }
        }
    }
}
