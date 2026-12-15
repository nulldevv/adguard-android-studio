package androidx.appcompat.view.menu;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.MenuView$ItemView;
import java.util.ArrayList;

/** ListMenuPresenter.java */
class ListMenuPresenter$MenuAdapter extends BaseAdapter {
    private int mExpandedIndex;
    final ListMenuPresenter this$0;

    public ListMenuPresenter$MenuAdapter(ListMenuPresenter this$0) {
        this.this$0 = this$0;
        this.mExpandedIndex = -1;
        this.findExpandedIndex();
    }

    public void findExpandedIndex() {
        MenuItemImpl expandedItem = this.this$0.mMenu.getExpandedItem();
        if (expandedItem != null) {
            ArrayList nonActionItems = this.this$0.mMenu.getNonActionItems();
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

    public int getCount() {
        int nonActionItems = this.this$0.mMenu.getNonActionItems().size() - this.this$0.mItemIndexOffset;
        return this.mExpandedIndex < 0 ? nonActionItems : nonActionItems - 1;
    }

    public MenuItemImpl getItem(int number) {
        ArrayList nonActionItems = this.this$0.mMenu.getNonActionItems();
        int number2 = number + this.this$0.mItemIndexOffset;
        int mExpandedIndex = this.mExpandedIndex;
        number = number2;
        if (mExpandedIndex >= 0) {
            number = number2;
            if (number2 >= mExpandedIndex) {
                number = number2 + 1;
            }
        }

        return (MenuItemImpl)nonActionItems.get(number);
    }

    public long getItemId(int number) {
        return number;
    }

    public View getView(int number, View view, ViewGroup viewGroup) {
        View view2 = view;
        if (view == null) {
            ListMenuPresenter listMenuPresenter = this.this$0;
            view2 = listMenuPresenter.mInflater.inflate(listMenuPresenter.mItemLayoutRes, viewGroup, false);
        }

        ((MenuView$ItemView)view2).initialize(this.getItem(number), 0);
        return view2;
    }

    public void notifyDataSetChanged() {
        this.findExpandedIndex();
        super.notifyDataSetChanged();
    }
}
