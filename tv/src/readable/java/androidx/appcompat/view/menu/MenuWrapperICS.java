package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.core.internal.view.SupportMenu;

public class MenuWrapperICS extends BaseMenuWrapper implements Menu {
    private final SupportMenu mWrappedObject;

    public MenuWrapperICS(Context context, SupportMenu mWrappedObject) {
        super(context);
        if (mWrappedObject != null) {
            this.mWrappedObject = mWrappedObject;
        } else {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
    }

    public MenuItem add(int number) {
        return this.getMenuItemWrapper(this.mWrappedObject.add(number));
    }

    public MenuItem add(int number, int number2, int number3, int number4) {
        return this.getMenuItemWrapper(this.mWrappedObject.add(number, number2, number3, number4));
    }

    public MenuItem add(int number, int number2, int number3, CharSequence charSequence) {
        return this.getMenuItemWrapper(this.mWrappedObject.add(number, number2, number3, charSequence));
    }

    public MenuItem add(CharSequence charSequence) {
        return this.getMenuItemWrapper(this.mWrappedObject.add(charSequence));
    }

    public int addIntentOptions(int number, int number2, int number3, ComponentName componentName, Intent[] values, Intent intent, int number4, MenuItem[] values2) {
        MenuItem[] values3;
        if (values2 != null) {
            values3 = new MenuItem[values2.length];
        } else {
            values3 = null;
        }

        number2 = this.mWrappedObject.addIntentOptions(number, number2, number3, componentName, values, intent, number4, values3);
        if (values3 != null) {
            number3 = values3.length;

            for (int index = 0; index < number3; index++) {
                values2[index] = this.getMenuItemWrapper(values3[index]);
            }
        }

        return number2;
    }

    public SubMenu addSubMenu(int number) {
        return this.getSubMenuWrapper(this.mWrappedObject.addSubMenu(number));
    }

    public SubMenu addSubMenu(int number, int number2, int number3, int number4) {
        return this.getSubMenuWrapper(this.mWrappedObject.addSubMenu(number, number2, number3, number4));
    }

    public SubMenu addSubMenu(int number, int number2, int number3, CharSequence charSequence) {
        return this.getSubMenuWrapper(this.mWrappedObject.addSubMenu(number, number2, number3, charSequence));
    }

    public SubMenu addSubMenu(CharSequence charSequence) {
        return this.getSubMenuWrapper(this.mWrappedObject.addSubMenu(charSequence));
    }

    public void clear() {
        this.internalClear();
        this.mWrappedObject.clear();
    }

    public void close() {
        this.mWrappedObject.close();
    }

    public MenuItem findItem(int number) {
        return this.getMenuItemWrapper(this.mWrappedObject.findItem(number));
    }

    public MenuItem getItem(int number) {
        return this.getMenuItemWrapper(this.mWrappedObject.getItem(number));
    }

    public boolean hasVisibleItems() {
        return this.mWrappedObject.hasVisibleItems();
    }

    public boolean isShortcutKey(int number, KeyEvent keyEvent) {
        return this.mWrappedObject.isShortcutKey(number, keyEvent);
    }

    public boolean performIdentifierAction(int number, int number2) {
        return this.mWrappedObject.performIdentifierAction(number, number2);
    }

    public boolean performShortcut(int number, KeyEvent keyEvent, int number2) {
        return this.mWrappedObject.performShortcut(number, keyEvent, number2);
    }

    public void removeGroup(int number) {
        this.internalRemoveGroup(number);
        this.mWrappedObject.removeGroup(number);
    }

    public void removeItem(int number) {
        this.internalRemoveItem(number);
        this.mWrappedObject.removeItem(number);
    }

    public void setGroupCheckable(int number, boolean flag, boolean flag2) {
        this.mWrappedObject.setGroupCheckable(number, flag, flag2);
    }

    public void setGroupEnabled(int number, boolean flag) {
        this.mWrappedObject.setGroupEnabled(number, flag);
    }

    public void setGroupVisible(int number, boolean flag) {
        this.mWrappedObject.setGroupVisible(number, flag);
    }

    public void setQwertyMode(boolean flag) {
        this.mWrappedObject.setQwertyMode(flag);
    }

    public int size() {
        return this.mWrappedObject.size();
    }
}
