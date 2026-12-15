package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.MenuView$ItemView;
import java.util.ArrayList;

public class MenuAdapter extends BaseAdapter {
    MenuBuilder mAdapterMenu;
    private int mExpandedIndex = -1;
    private boolean mForceShowIcon;
    private final LayoutInflater mInflater;
    private final int mItemLayoutRes;
    private final boolean mOverflowOnly;

    public MenuAdapter(MenuBuilder mAdapterMenu, LayoutInflater mInflater, boolean mOverflowOnly, int mItemLayoutRes) {
        this.mOverflowOnly = mOverflowOnly;
        this.mInflater = mInflater;
        this.mAdapterMenu = mAdapterMenu;
        this.mItemLayoutRes = mItemLayoutRes;
        this.findExpandedIndex();
    }

    public void findExpandedIndex() {
        MenuItemImpl expandedItem = this.mAdapterMenu.getExpandedItem();
        if (expandedItem != null) {
            ArrayList nonActionItems = this.mAdapterMenu.getNonActionItems();
            int number = nonActionItems.size();

            for (int index = 0; index < number; index++) {
                if ((MenuItemImpl)nonActionItems.get(index) == expandedItem) {
                    this.mExpandedIndex = index;
                    return;
                }
            }
        }

        this.mExpandedIndex = -1;
    }

    public MenuBuilder getAdapterMenu() {
        return this.mAdapterMenu;
    }

    public int getCount() {
        ArrayList nonActionItems;
        if (this.mOverflowOnly) {
            nonActionItems = this.mAdapterMenu.getNonActionItems();
        } else {
            nonActionItems = this.mAdapterMenu.getVisibleItems();
        }

        return this.mExpandedIndex < 0 ? nonActionItems.size() : nonActionItems.size() - 1;
    }

    public boolean getForceShowIcon() {
        return this.mForceShowIcon;
    }

    public MenuItemImpl getItem(int number) {
        ArrayList nonActionItems;
        if (this.mOverflowOnly) {
            nonActionItems = this.mAdapterMenu.getNonActionItems();
        } else {
            nonActionItems = this.mAdapterMenu.getVisibleItems();
        }

        int mExpandedIndex = this.mExpandedIndex;
        int number2 = number;
        if (mExpandedIndex >= 0) {
            number2 = number;
            if (number >= mExpandedIndex) {
                number2 = number + 1;
            }
        }

        return (MenuItemImpl)nonActionItems.get(number2);
    }

    public long getItemId(int number) {
        return number;
    }

    public View getView(int number, View view, ViewGroup viewGroup) {
        View view2 = view;
        if (view == null) {
            view2 = this.mInflater.inflate(this.mItemLayoutRes, viewGroup, false);
        }

        int item = this.getItem(number).getGroupId();
        int item2 = number - 1;
        if (item2 >= 0) {
            item2 = this.getItem(item2).getGroupId();
        } else {
            item2 = item;
        }

        ListMenuItemView listMenuItemView = (ListMenuItemView)view2;
        boolean flag = this.mAdapterMenu.isGroupDividerEnabled() && item != item2;

        listMenuItemView.setGroupDividerEnabled(flag);
        MenuView$ItemView itemView = (MenuView$ItemView)view2;
        if (this.mForceShowIcon) {
            listMenuItemView.setForceShowIcon(true);
        }

        itemView.initialize(this.getItem(number), 0);
        return view2;
    }

    public void notifyDataSetChanged() {
        this.findExpandedIndex();
        super.notifyDataSetChanged();
    }

    public void setForceShowIcon(boolean mForceShowIcon) {
        this.mForceShowIcon = mForceShowIcon;
    }
}
