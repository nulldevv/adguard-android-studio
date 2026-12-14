package com.google.android.material.internal;

/** NavigationMenuPresenter.java */
public class NavigationMenuPresenter implements androidx.appcompat.view.menu.MenuPresenter {
    public static final int NO_TEXT_APPEARANCE_SET = 0;
    private static final String STATE_ADAPTER = "android:menu:adapter";
    private static final String STATE_HEADER = "android:menu:header";
    private static final String STATE_HIERARCHY = "android:menu:list";
    com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter adapter;
    private androidx.appcompat.view.menu.MenuPresenter$Callback callback;
    int dividerInsetEnd;
    int dividerInsetStart;
    boolean hasCustomItemIconSize;
    android.widget.LinearLayout headerLayout;
    android.content.res.ColorStateList iconTintList;
    private int id;
    boolean isBehindStatusBar;
    android.graphics.drawable.Drawable itemBackground;
    android.graphics.drawable.RippleDrawable itemForeground;
    int itemHorizontalPadding;
    int itemIconPadding;
    int itemIconSize;
    private int itemMaxLines;
    int itemVerticalPadding;
    android.view.LayoutInflater layoutInflater;
    androidx.appcompat.view.menu.MenuBuilder menu;
    private com.google.android.material.internal.NavigationMenuView menuView;
    final android.view.View.OnClickListener onClickListener;
    private int overScrollMode;
    int paddingSeparator;
    private int paddingTopDefault;
    android.content.res.ColorStateList subheaderColor;
    int subheaderInsetEnd;
    int subheaderInsetStart;
    int subheaderTextAppearance;
    int textAppearance;
    android.content.res.ColorStateList textColor;

    public NavigationMenuPresenter() {
        this.subheaderTextAppearance = 0;
        this.textAppearance = 0;
        this.isBehindStatusBar = true;
        this.overScrollMode = -1;
        com.google.android.material.internal.NavigationMenuPresenter$1 item = new com.google.android.material.internal.NavigationMenuPresenter$1(this);
        this.onClickListener = item;
    }

    public static int access$000(com.google.android.material.internal.NavigationMenuPresenter navigationMenuPresenter) {
        return navigationMenuPresenter.itemMaxLines;
    }

    private void updateTopPadding() {
        android.widget.LinearLayout linearLayout = this.headerLayout;
        int value = ((android.view.ViewGroup) linearLayout).getChildCount();
        if (value != 0) {
            com.google.android.material.internal.NavigationMenuView navigationMenuView = this.menuView;
            int value2 = ((android.view.View) navigationMenuView).getPaddingBottom();
            ((android.view.View) navigationMenuView).setPadding(0, 0, 0, value2);
            return;
        }
        boolean flag = this.isBehindStatusBar;
        if (!flag) {
            com.google.android.material.internal.NavigationMenuView navigationMenuView2 = this.menuView;
            int value3 = ((android.view.View) navigationMenuView2).getPaddingBottom();
            ((android.view.View) navigationMenuView2).setPadding(0, 0, 0, value3);
            return;
        }
        int value4 = this.paddingTopDefault;
        com.google.android.material.internal.NavigationMenuView navigationMenuView3 = this.menuView;
        int value5 = ((android.view.View) navigationMenuView3).getPaddingBottom();
        ((android.view.View) navigationMenuView3).setPadding(0, value4, 0, value5);
    }

    public void addHeaderView(android.view.View view) {
        android.widget.LinearLayout linearLayout = this.headerLayout;
        ((android.view.ViewGroup) linearLayout).addView(view);
        com.google.android.material.internal.NavigationMenuView navigationMenuView = this.menuView;
        int value = ((android.view.View) navigationMenuView).getPaddingBottom();
        ((android.view.View) navigationMenuView).setPadding(0, 0, 0, value);
    }

    public boolean collapseItemActionView(androidx.appcompat.view.menu.MenuBuilder menuBuilder, androidx.appcompat.view.menu.MenuItemImpl menuItemImpl) {
        return false;
    }

    public void dispatchApplyWindowInsets(androidx.core.view.WindowInsetsCompat windowInsetsCompat) {
        int value = windowInsetsCompat.getSystemWindowInsetTop();
        int value2 = this.paddingTopDefault;
        if (value2 == value) {
            com.google.android.material.internal.NavigationMenuView navigationMenuView = this.menuView;
            int value3 = ((android.view.View) navigationMenuView).getPaddingTop();
            int value4 = windowInsetsCompat.getSystemWindowInsetBottom();
            ((android.view.View) navigationMenuView).setPadding(0, value3, 0, value4);
            android.widget.LinearLayout linearLayout = this.headerLayout;
            androidx.core.view.ViewCompat.dispatchApplyWindowInsets((android.view.View) linearLayout, windowInsetsCompat);
            return;
        }
        this.paddingTopDefault = value;
        this.updateTopPadding();
        com.google.android.material.internal.NavigationMenuView navigationMenuView2 = this.menuView;
        int value5 = ((android.view.View) navigationMenuView2).getPaddingTop();
        int value6 = windowInsetsCompat.getSystemWindowInsetBottom();
        ((android.view.View) navigationMenuView2).setPadding(0, value5, 0, value6);
        android.widget.LinearLayout linearLayout2 = this.headerLayout;
        androidx.core.view.ViewCompat.dispatchApplyWindowInsets((android.view.View) linearLayout2, windowInsetsCompat);
    }

    public boolean expandItemActionView(androidx.appcompat.view.menu.MenuBuilder menuBuilder, androidx.appcompat.view.menu.MenuItemImpl menuItemImpl) {
        return false;
    }

    public boolean flagActionItems() {
        return false;
    }

    public androidx.appcompat.view.menu.MenuItemImpl getCheckedItem() {
        com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter navigationMenuAdapter = this.adapter;
        return navigationMenuAdapter.getCheckedItem();
    }

    public int getDividerInsetEnd() {
        return this.dividerInsetEnd;
    }

    public int getDividerInsetStart() {
        return this.dividerInsetStart;
    }

    public int getHeaderCount() {
        android.widget.LinearLayout linearLayout = this.headerLayout;
        return ((android.view.ViewGroup) linearLayout).getChildCount();
    }

    public android.view.View getHeaderView(int value) {
        android.widget.LinearLayout linearLayout = this.headerLayout;
        return ((android.view.ViewGroup) linearLayout).getChildAt(value);
    }

    public int getId() {
        return this.id;
    }

    public android.graphics.drawable.Drawable getItemBackground() {
        return this.itemBackground;
    }

    public int getItemHorizontalPadding() {
        return this.itemHorizontalPadding;
    }

    public int getItemIconPadding() {
        return this.itemIconPadding;
    }

    public int getItemMaxLines() {
        return this.itemMaxLines;
    }

    public android.content.res.ColorStateList getItemTextColor() {
        return this.textColor;
    }

    public android.content.res.ColorStateList getItemTintList() {
        return this.iconTintList;
    }

    public int getItemVerticalPadding() {
        return this.itemVerticalPadding;
    }

    public androidx.appcompat.view.menu.MenuView getMenuView(android.view.ViewGroup viewGroup) {
        com.google.android.material.internal.NavigationMenuView navigationMenuView = this.menuView;
        if (navigationMenuView != null) {
            com.google.android.material.internal.NavigationMenuView navigationMenuView2 = this.menuView;
            return navigationMenuView2;
        }
        android.view.LayoutInflater layoutInflater2 = this.layoutInflater;
        int value = com.google.android.material.R.layout.design_navigation_menu;
        android.view.View view = layoutInflater2.inflate(value, viewGroup, false);
        com.google.android.material.internal.NavigationMenuView navigationMenuView3 = (com.google.android.material.internal.NavigationMenuView) view;
        this.menuView = navigationMenuView3;
        com.google.android.material.internal.NavigationMenuView navigationMenuView4 = this.menuView;
        com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuViewAccessibilityDelegate navigationMenuViewAccessibilityDelegate = new com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuViewAccessibilityDelegate(this, (androidx.recyclerview.widget.RecyclerView) navigationMenuView4);
        ((androidx.recyclerview.widget.RecyclerView) navigationMenuView3).setAccessibilityDelegateCompat((androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate) navigationMenuViewAccessibilityDelegate);
        com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter navigationMenuAdapter = this.adapter;
        if (navigationMenuAdapter != null) {
            int value2 = this.overScrollMode;
            if (value2 == -1) {
                android.view.LayoutInflater layoutInflater3 = this.layoutInflater;
                int value3 = com.google.android.material.R.layout.design_navigation_item_header;
                com.google.android.material.internal.NavigationMenuView navigationMenuView5 = this.menuView;
                android.view.View view2 = layoutInflater3.inflate(value3, (android.view.ViewGroup) navigationMenuView5, false);
                android.widget.LinearLayout linearLayout = (android.widget.LinearLayout) view2;
                this.headerLayout = linearLayout;
                com.google.android.material.internal.NavigationMenuView navigationMenuView6 = this.menuView;
                com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter navigationMenuAdapter2 = this.adapter;
                ((androidx.recyclerview.widget.RecyclerView) navigationMenuView6).setAdapter((androidx.recyclerview.widget.RecyclerView$Adapter) navigationMenuAdapter2);
                com.google.android.material.internal.NavigationMenuView navigationMenuView7 = this.menuView;
                return navigationMenuView7;
            }
            com.google.android.material.internal.NavigationMenuView navigationMenuView8 = this.menuView;
            ((android.view.View) navigationMenuView8).setOverScrollMode(value2);
            android.view.LayoutInflater layoutInflater4 = this.layoutInflater;
            int value4 = com.google.android.material.R.layout.design_navigation_item_header;
            com.google.android.material.internal.NavigationMenuView navigationMenuView9 = this.menuView;
            android.view.View view3 = layoutInflater4.inflate(value4, (android.view.ViewGroup) navigationMenuView9, false);
            android.widget.LinearLayout linearLayout2 = (android.widget.LinearLayout) view3;
            this.headerLayout = linearLayout2;
            com.google.android.material.internal.NavigationMenuView navigationMenuView10 = this.menuView;
            com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter navigationMenuAdapter3 = this.adapter;
            ((androidx.recyclerview.widget.RecyclerView) navigationMenuView10).setAdapter((androidx.recyclerview.widget.RecyclerView$Adapter) navigationMenuAdapter3);
            com.google.android.material.internal.NavigationMenuView navigationMenuView11 = this.menuView;
            return navigationMenuView11;
        }
        com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter navigationMenuAdapter4 = new com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter(this);
        this.adapter = navigationMenuAdapter4;
        int value5 = this.overScrollMode;
        if (value5 == -1) {
            android.view.LayoutInflater layoutInflater5 = this.layoutInflater;
            int value6 = com.google.android.material.R.layout.design_navigation_item_header;
            com.google.android.material.internal.NavigationMenuView navigationMenuView12 = this.menuView;
            android.view.View view4 = layoutInflater5.inflate(value6, (android.view.ViewGroup) navigationMenuView12, false);
            android.widget.LinearLayout linearLayout3 = (android.widget.LinearLayout) view4;
            this.headerLayout = linearLayout3;
            com.google.android.material.internal.NavigationMenuView navigationMenuView13 = this.menuView;
            com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter navigationMenuAdapter5 = this.adapter;
            ((androidx.recyclerview.widget.RecyclerView) navigationMenuView13).setAdapter((androidx.recyclerview.widget.RecyclerView$Adapter) navigationMenuAdapter5);
            com.google.android.material.internal.NavigationMenuView navigationMenuView14 = this.menuView;
            return navigationMenuView14;
        }
        com.google.android.material.internal.NavigationMenuView navigationMenuView15 = this.menuView;
        ((android.view.View) navigationMenuView15).setOverScrollMode(value5);
        android.view.LayoutInflater layoutInflater6 = this.layoutInflater;
        int value7 = com.google.android.material.R.layout.design_navigation_item_header;
        com.google.android.material.internal.NavigationMenuView navigationMenuView16 = this.menuView;
        android.view.View view5 = layoutInflater6.inflate(value7, (android.view.ViewGroup) navigationMenuView16, false);
        android.widget.LinearLayout linearLayout4 = (android.widget.LinearLayout) view5;
        this.headerLayout = linearLayout4;
        com.google.android.material.internal.NavigationMenuView navigationMenuView17 = this.menuView;
        com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter navigationMenuAdapter6 = this.adapter;
        ((androidx.recyclerview.widget.RecyclerView) navigationMenuView17).setAdapter((androidx.recyclerview.widget.RecyclerView$Adapter) navigationMenuAdapter6);
        com.google.android.material.internal.NavigationMenuView navigationMenuView18 = this.menuView;
        return navigationMenuView18;
    }

    public int getSubheaderInsetEnd() {
        return this.subheaderInsetEnd;
    }

    public int getSubheaderInsetStart() {
        return this.subheaderInsetStart;
    }

    public android.view.View inflateHeaderView(int value) {
        android.view.LayoutInflater layoutInflater2 = this.layoutInflater;
        android.widget.LinearLayout linearLayout = this.headerLayout;
        android.view.View view = layoutInflater2.inflate(value, (android.view.ViewGroup) linearLayout, false);
        this.addHeaderView(view);
        return view;
    }

    public void initForMenu(android.content.Context context, androidx.appcompat.view.menu.MenuBuilder menuBuilder) {
        android.view.LayoutInflater layoutInflater = android.view.LayoutInflater.from(context);
        this.layoutInflater = layoutInflater;
        this.menu = menuBuilder;
        android.content.res.Resources resources = context.getResources();
        int value = com.google.android.material.R.dimen.design_navigation_separator_vertical_padding;
        int value2 = resources.getDimensionPixelOffset(value);
        this.paddingSeparator = value2;
    }

    public boolean isBehindStatusBar() {
        return this.isBehindStatusBar;
    }

    public void onCloseMenu(androidx.appcompat.view.menu.MenuBuilder menuBuilder, boolean flag) {
        androidx.appcompat.view.menu.MenuPresenter$Callback callback2 = this.callback;
        if (callback2 == null) {
            return;
        }
        callback2.onCloseMenu(menuBuilder, flag);
    }

    public void onRestoreInstanceState(android.os.Parcelable parcelable) {
        boolean flag = parcelable instanceof android.os.Bundle;
        if (!flag) {
            return;
        }
        android.os.Bundle bundle = (android.os.Bundle) parcelable;
        android.util.SparseArray sparseArray = bundle.getSparseParcelableArray("android:menu:list");
        if (sparseArray == null) {
            android.os.Bundle bundle2 = bundle.getBundle("android:menu:adapter");
            if (bundle2 == null) {
                android.util.SparseArray sparseArray2 = bundle.getSparseParcelableArray("android:menu:header");
                if (sparseArray2 == null) {
                    return;
                }
                android.widget.LinearLayout linearLayout = this.headerLayout;
                ((android.view.View) linearLayout).restoreHierarchyState(sparseArray2);
                return;
            }
            com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter navigationMenuAdapter = this.adapter;
            navigationMenuAdapter.restoreInstanceState(bundle2);
            android.util.SparseArray sparseArray3 = bundle.getSparseParcelableArray("android:menu:header");
            if (sparseArray3 == null) {
                return;
            }
            android.widget.LinearLayout linearLayout2 = this.headerLayout;
            ((android.view.View) linearLayout2).restoreHierarchyState(sparseArray3);
            return;
        }
        com.google.android.material.internal.NavigationMenuView navigationMenuView = this.menuView;
        ((android.view.View) navigationMenuView).restoreHierarchyState(sparseArray);
        android.os.Bundle bundle3 = bundle.getBundle("android:menu:adapter");
        if (bundle3 == null) {
            android.util.SparseArray sparseArray4 = bundle.getSparseParcelableArray("android:menu:header");
            if (sparseArray4 == null) {
                return;
            }
            android.widget.LinearLayout linearLayout3 = this.headerLayout;
            ((android.view.View) linearLayout3).restoreHierarchyState(sparseArray4);
            return;
        }
        com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter navigationMenuAdapter2 = this.adapter;
        navigationMenuAdapter2.restoreInstanceState(bundle3);
        android.util.SparseArray sparseArray5 = bundle.getSparseParcelableArray("android:menu:header");
        if (sparseArray5 == null) {
            return;
        }
        android.widget.LinearLayout linearLayout4 = this.headerLayout;
        ((android.view.View) linearLayout4).restoreHierarchyState(sparseArray5);
    }

    public android.os.Parcelable onSaveInstanceState() {
        android.os.Bundle bundle = new android.os.Bundle();
        com.google.android.material.internal.NavigationMenuView navigationMenuView = this.menuView;
        if (navigationMenuView == null) {
            com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter navigationMenuAdapter = this.adapter;
            if (navigationMenuAdapter == null) {
                android.widget.LinearLayout linearLayout = this.headerLayout;
                if (linearLayout == null) {
                    return bundle;
                }
                android.util.SparseArray sparseArray = new android.util.SparseArray();
                android.widget.LinearLayout linearLayout2 = this.headerLayout;
                ((android.view.View) linearLayout2).saveHierarchyState(sparseArray);
                bundle.putSparseParcelableArray("android:menu:header", sparseArray);
                return bundle;
            }
            android.os.Bundle bundle2 = navigationMenuAdapter.createInstanceState();
            bundle.putBundle("android:menu:adapter", bundle2);
            android.widget.LinearLayout linearLayout3 = this.headerLayout;
            if (linearLayout3 == null) {
                return bundle;
            }
            android.util.SparseArray sparseArray2 = new android.util.SparseArray();
            android.widget.LinearLayout linearLayout4 = this.headerLayout;
            ((android.view.View) linearLayout4).saveHierarchyState(sparseArray2);
            bundle.putSparseParcelableArray("android:menu:header", sparseArray2);
            return bundle;
        }
        android.util.SparseArray sparseArray3 = new android.util.SparseArray();
        com.google.android.material.internal.NavigationMenuView navigationMenuView2 = this.menuView;
        ((android.view.View) navigationMenuView2).saveHierarchyState(sparseArray3);
        bundle.putSparseParcelableArray("android:menu:list", sparseArray3);
        com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter navigationMenuAdapter2 = this.adapter;
        if (navigationMenuAdapter2 == null) {
            android.widget.LinearLayout linearLayout5 = this.headerLayout;
            if (linearLayout5 == null) {
                return bundle;
            }
            android.util.SparseArray sparseArray4 = new android.util.SparseArray();
            android.widget.LinearLayout linearLayout6 = this.headerLayout;
            ((android.view.View) linearLayout6).saveHierarchyState(sparseArray4);
            bundle.putSparseParcelableArray("android:menu:header", sparseArray4);
            return bundle;
        }
        android.os.Bundle bundle3 = navigationMenuAdapter2.createInstanceState();
        bundle.putBundle("android:menu:adapter", bundle3);
        android.widget.LinearLayout linearLayout7 = this.headerLayout;
        if (linearLayout7 == null) {
            return bundle;
        }
        android.util.SparseArray sparseArray5 = new android.util.SparseArray();
        android.widget.LinearLayout linearLayout8 = this.headerLayout;
        ((android.view.View) linearLayout8).saveHierarchyState(sparseArray5);
        bundle.putSparseParcelableArray("android:menu:header", sparseArray5);
        return bundle;
    }

    public boolean onSubMenuSelected(androidx.appcompat.view.menu.SubMenuBuilder subMenuBuilder) {
        return false;
    }

    public void removeHeaderView(android.view.View view) {
        android.widget.LinearLayout linearLayout = this.headerLayout;
        ((android.view.ViewGroup) linearLayout).removeView(view);
        android.widget.LinearLayout linearLayout2 = this.headerLayout;
        int value = ((android.view.ViewGroup) linearLayout2).getChildCount();
        if (value != 0) {
            return;
        }
        com.google.android.material.internal.NavigationMenuView navigationMenuView = this.menuView;
        int value2 = this.paddingTopDefault;
        int value3 = ((android.view.View) navigationMenuView).getPaddingBottom();
        ((android.view.View) navigationMenuView).setPadding(0, value2, 0, value3);
    }

    public void setBehindStatusBar(boolean flag) {
        boolean flag2 = this.isBehindStatusBar;
        if (flag2 == flag) {
            return;
        }
        this.isBehindStatusBar = flag;
        this.updateTopPadding();
    }

    public void setCallback(androidx.appcompat.view.menu.MenuPresenter$Callback callback) {
        this.callback = callback;
    }

    public void setCheckedItem(androidx.appcompat.view.menu.MenuItemImpl menuItemImpl) {
        com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter navigationMenuAdapter = this.adapter;
        navigationMenuAdapter.setCheckedItem(menuItemImpl);
    }

    public void setDividerInsetEnd(int value) {
        this.dividerInsetEnd = value;
        this.updateMenuView(false);
    }

    public void setDividerInsetStart(int value) {
        this.dividerInsetStart = value;
        this.updateMenuView(false);
    }

    public void setId(int value) {
        this.id = value;
    }

    public void setItemBackground(android.graphics.drawable.Drawable drawable) {
        this.itemBackground = drawable;
        this.updateMenuView(false);
    }

    public void setItemForeground(android.graphics.drawable.RippleDrawable rippleDrawable) {
        this.itemForeground = rippleDrawable;
        this.updateMenuView(false);
    }

    public void setItemHorizontalPadding(int value) {
        this.itemHorizontalPadding = value;
        this.updateMenuView(false);
    }

    public void setItemIconPadding(int value) {
        this.itemIconPadding = value;
        this.updateMenuView(false);
    }

    public void setItemIconSize(int value) {
        int value2 = this.itemIconSize;
        if (value2 == value) {
            return;
        }
        this.itemIconSize = value;
        this.hasCustomItemIconSize = true;
        this.updateMenuView(false);
    }

    public void setItemIconTintList(android.content.res.ColorStateList colorStateList) {
        this.iconTintList = colorStateList;
        this.updateMenuView(false);
    }

    public void setItemMaxLines(int value) {
        this.itemMaxLines = value;
        this.updateMenuView(false);
    }

    public void setItemTextAppearance(int value) {
        this.textAppearance = value;
        this.updateMenuView(false);
    }

    public void setItemTextColor(android.content.res.ColorStateList colorStateList) {
        this.textColor = colorStateList;
        this.updateMenuView(false);
    }

    public void setItemVerticalPadding(int value) {
        this.itemVerticalPadding = value;
        this.updateMenuView(false);
    }

    public void setOverScrollMode(int value) {
        this.overScrollMode = value;
        com.google.android.material.internal.NavigationMenuView navigationMenuView = this.menuView;
        if (navigationMenuView == null) {
            return;
        }
        ((android.view.View) navigationMenuView).setOverScrollMode(value);
    }

    public void setSubheaderColor(android.content.res.ColorStateList colorStateList) {
        this.subheaderColor = colorStateList;
        this.updateMenuView(false);
    }

    public void setSubheaderInsetEnd(int value) {
        this.subheaderInsetEnd = value;
        this.updateMenuView(false);
    }

    public void setSubheaderInsetStart(int value) {
        this.subheaderInsetStart = value;
        this.updateMenuView(false);
    }

    public void setSubheaderTextAppearance(int value) {
        this.subheaderTextAppearance = value;
        this.updateMenuView(false);
    }

    public void setUpdateSuspended(boolean flag) {
        com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter navigationMenuAdapter = this.adapter;
        if (navigationMenuAdapter == null) {
            return;
        }
        navigationMenuAdapter.setUpdateSuspended(flag);
    }

    public void updateMenuView(boolean flag) {
        com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter navigationMenuAdapter = this.adapter;
        if (navigationMenuAdapter == null) {
            return;
        }
        navigationMenuAdapter.update();
    }
}
