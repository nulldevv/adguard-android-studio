package androidx.appcompat.view.menu;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.AdapterView.OnItemClickListener;
import androidx.appcompat.view.menu.MenuBuilder$ItemInvoker;
import androidx.appcompat.widget.TintTypedArray;

public final class ExpandedMenuView extends ListView implements MenuBuilder$ItemInvoker, MenuView, OnItemClickListener {
    private static final int[] TINT_ATTRS = new int[]{16842964, 16843049};
    private int mAnimations;
    private MenuBuilder mMenu;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842868);
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int number) {
        super(context, attributeSet);
        this.setOnItemClickListener(this);
        TintTypedArray tintTypedArray = TintTypedArray.obtainStyledAttributes(context, attributeSet, TINT_ATTRS, number, 0);
        if (tintTypedArray.hasValue(0)) {
            this.setBackgroundDrawable(tintTypedArray.getDrawable(0));
        }

        if (tintTypedArray.hasValue(1)) {
            this.setDivider(tintTypedArray.getDrawable(1));
        }

        tintTypedArray.recycle();
    }

    public int getWindowAnimations() {
        return this.mAnimations;
    }

    public void initialize(MenuBuilder mMenu) {
        this.mMenu = mMenu;
    }

    public boolean invokeItem(MenuItemImpl menuItemImpl) {
        return this.mMenu.performItemAction(menuItemImpl, 0);
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.setChildrenDrawingCacheEnabled(false);
    }

    public void onItemClick(AdapterView adapterView, View view, int number, long number2) {
        this.invokeItem((MenuItemImpl)this.getAdapter().getItem(number));
    }
}
