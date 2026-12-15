package androidx.appcompat.widget;

import android.content.Context;
import android.os.Build.VERSION;
import android.transition.Transition;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MenuItem;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.widget.MenuPopupWindow$Api23Impl;
import androidx.appcompat.widget.MenuPopupWindow$Api29Impl;
import androidx.appcompat.widget.MenuPopupWindow$MenuDropDownListView;
import java.lang.reflect.Method;

public class MenuPopupWindow extends ListPopupWindow implements MenuItemHoverListener {
    private static final String TAG = "MenuPopupWindow";
    private static Method sSetTouchModalMethod;
    private MenuItemHoverListener mHoverListener;

    static {
        try {
            if (VERSION.SDK_INT <= 28) {
                sSetTouchModalMethod = PopupWindow.class.getDeclaredMethod("setTouchModal", boolean.class);
            }
        } catch (NoSuchMethodException noSuchMethodException) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    public MenuPopupWindow(Context context, AttributeSet attributeSet, int number, int number2) {
        super(context, attributeSet, number, number2);
    }

    public DropDownListView createDropDownListView(Context context, boolean flag) {
        MenuPopupWindow$MenuDropDownListView menuDropDownListView = new MenuPopupWindow$MenuDropDownListView(context, flag);
        menuDropDownListView.setHoverListener(this);
        return menuDropDownListView;
    }

    public void onItemHoverEnter(MenuBuilder menuBuilder, MenuItem menuItem) {
        MenuItemHoverListener mHoverListener = this.mHoverListener;
        if (mHoverListener != null) {
            mHoverListener.onItemHoverEnter(menuBuilder, menuItem);
        }
    }

    public void onItemHoverExit(MenuBuilder menuBuilder, MenuItem menuItem) {
        MenuItemHoverListener mHoverListener = this.mHoverListener;
        if (mHoverListener != null) {
            mHoverListener.onItemHoverExit(menuBuilder, menuItem);
        }
    }

    public void setEnterTransition(Object value) {
        MenuPopupWindow$Api23Impl.setEnterTransition(super.mPopup, (Transition)value);
    }

    public void setExitTransition(Object value) {
        MenuPopupWindow$Api23Impl.setExitTransition(super.mPopup, (Transition)value);
    }

    public void setHoverListener(MenuItemHoverListener mHoverListener) {
        this.mHoverListener = mHoverListener;
    }

    public void setTouchModal(boolean flag) {
        if (VERSION.SDK_INT <= 28) {
            Method sSetTouchModalMethod2 = sSetTouchModalMethod;
            if (sSetTouchModalMethod2 != null) {
                try {
                    sSetTouchModalMethod2.invoke(super.mPopup, flag);
                } catch (Exception error) {
                    Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                }
            }
        } else {
            MenuPopupWindow$Api29Impl.setTouchModal(super.mPopup, flag);
        }
    }
}
