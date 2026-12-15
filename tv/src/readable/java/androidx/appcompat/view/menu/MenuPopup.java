package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.MeasureSpec;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.PopupWindow.OnDismissListener;

abstract class MenuPopup implements ShowableListMenu, MenuPresenter, OnItemClickListener {
    private Rect mEpicenterBounds;

    public MenuPopup() {
    }

    public static int measureIndividualMenuWidth(ListAdapter listAdapter, ViewGroup viewGroup, Context context, int number) {
        int number2 = 0;
        int number3 = MeasureSpec.makeMeasureSpec(0, 0);
        int number4 = MeasureSpec.makeMeasureSpec(0, 0);
        int count = listAdapter.getCount();
        int number5 = 0;
        int number6 = 0;
        Object value = null;
        Object value2 = viewGroup;
        View view = (View)value;

        while (number2 < count) {
            int itemViewType = listAdapter.getItemViewType(number2);
            int number7 = number6;
            if (itemViewType != number6) {
                view = null;
                number7 = itemViewType;
            }

            value = value2;
            if (value2 == null) {
                value = new FrameLayout(context);
            }

            view = listAdapter.getView(number2, view, (ViewGroup)value);
            view.measure(number3, number4);
            itemViewType = view.getMeasuredWidth();
            if (itemViewType >= number) {
                return number;
            }

            number6 = number5;
            if (itemViewType > number5) {
                number6 = itemViewType;
            }

            number2++;
            number5 = number6;
            number6 = number7;
            value2 = value;
        }

        return number5;
    }

    public static boolean shouldPreserveIconSpacing(MenuBuilder menuBuilder) {
        int number = menuBuilder.size();
        boolean flag = false;
        int number2 = 0;

        boolean flag2;
        while (true) {
            flag2 = flag;
            if (number2 >= number) {
                break;
            }

            MenuItem item = menuBuilder.getItem(number2);
            if (item.isVisible() && item.getIcon() != null) {
                flag2 = true;
                break;
            }

            number2++;
        }

        return flag2;
    }

    public static MenuAdapter toMenuAdapter(ListAdapter listAdapter) {
        return listAdapter instanceof HeaderViewListAdapter ? (MenuAdapter)((HeaderViewListAdapter)listAdapter).getWrappedAdapter() : (MenuAdapter)listAdapter;
    }

    public abstract void addMenu(MenuBuilder menuBuilder);

    public boolean closeMenuOnSubMenuOpened() {
        return true;
    }

    public boolean collapseItemActionView(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
        return false;
    }

    public boolean expandItemActionView(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
        return false;
    }

    public Rect getEpicenterBounds() {
        return this.mEpicenterBounds;
    }

    public int getId() {
        return 0;
    }

    public MenuView getMenuView(ViewGroup viewGroup) {
        throw new UnsupportedOperationException("MenuPopups manage their own views");
    }

    public void initForMenu(Context context, MenuBuilder menuBuilder) {
    }

    public void onItemClick(AdapterView adapterView, View view, int number, long number2) {
        ListAdapter listAdapter = (ListAdapter)adapterView.getAdapter();
        MenuBuilder menuBuilder = toMenuAdapter(listAdapter).mAdapterMenu;
        MenuItem menuItem = (MenuItem)listAdapter.getItem(number);
        byte octet;
        if (this.closeMenuOnSubMenuOpened()) {
            octet = 0;
        } else {
            octet = 4;
        }

        menuBuilder.performItemAction(menuItem, this, octet);
    }

    public abstract void setAnchorView(View view);

    public void setEpicenterBounds(Rect mEpicenterBounds) {
        this.mEpicenterBounds = mEpicenterBounds;
    }

    public abstract void setForceShowIcon(boolean flag);

    public abstract void setGravity(int number);

    public abstract void setHorizontalOffset(int number);

    public abstract void setOnDismissListener(OnDismissListener onDismissListener);

    public abstract void setShowTitle(boolean flag);

    public abstract void setVerticalOffset(int number);
}
