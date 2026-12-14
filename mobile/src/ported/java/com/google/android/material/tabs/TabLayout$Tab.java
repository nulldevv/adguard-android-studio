package com.google.android.material.tabs;

/** TabLayout.java */
public class TabLayout$Tab {
    public static final int INVALID_POSITION = -1;
    private CharSequence contentDesc;
    private android.view.View customView;
    private android.graphics.drawable.Drawable icon;
    private int id;
    private int labelVisibilityMode;
    public com.google.android.material.tabs.TabLayout parent;
    private int position;
    private Object tag;
    private CharSequence text;
    public com.google.android.material.tabs.TabLayout$TabView view;

    public TabLayout$Tab() {
        this.position = -1;
        this.labelVisibilityMode = 1;
        this.id = -1;
    }

    public static int access$000(com.google.android.material.tabs.TabLayout$Tab tab) {
        return tab.id;
    }

    public static int access$1500(com.google.android.material.tabs.TabLayout$Tab tab) {
        return tab.labelVisibilityMode;
    }

    public static CharSequence access$300(com.google.android.material.tabs.TabLayout$Tab tab) {
        return tab.contentDesc;
    }

    public static CharSequence access$400(com.google.android.material.tabs.TabLayout$Tab tab) {
        return tab.text;
    }

    public com.google.android.material.badge.BadgeDrawable getBadge() {
        com.google.android.material.tabs.TabLayout$TabView tabView = this.view;
        return com.google.android.material.tabs.TabLayout$TabView.access$1000(tabView);
    }

    public CharSequence getContentDescription() {
        com.google.android.material.tabs.TabLayout$TabView tabView = this.view;
        if (tabView != null) {
            return ((android.view.View) tabView).getContentDescription();
        }
        return null;
    }

    public android.view.View getCustomView() {
        return this.customView;
    }

    public android.graphics.drawable.Drawable getIcon() {
        return this.icon;
    }

    public int getId() {
        return this.id;
    }

    public com.google.android.material.badge.BadgeDrawable getOrCreateBadge() {
        com.google.android.material.tabs.TabLayout$TabView tabView = this.view;
        return com.google.android.material.tabs.TabLayout$TabView.access$800(tabView);
    }

    public int getPosition() {
        return this.position;
    }

    public int getTabLabelVisibility() {
        return this.labelVisibilityMode;
    }

    public Object getTag() {
        return this.tag;
    }

    public CharSequence getText() {
        return this.text;
    }

    public boolean isSelected() {
        com.google.android.material.tabs.TabLayout tabLayout = this.parent;
        if (tabLayout == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Tab not attached to a TabLayout");
            throw illegalArgumentException;
        }
        int value = tabLayout.getSelectedTabPosition();
        if (value == -1) {
            return false;
        }
        int value2 = this.position;
        if (value != value2) {
            return false;
        }
        return true;
    }

    public void removeBadge() {
        com.google.android.material.tabs.TabLayout$TabView tabView = this.view;
        com.google.android.material.tabs.TabLayout$TabView.access$900(tabView);
    }

    public void reset() {
        this.parent = null;
        this.view = null;
        this.tag = null;
        this.icon = null;
        this.id = -1;
        this.text = null;
        this.contentDesc = null;
        this.position = -1;
        this.customView = null;
    }

    public void select() {
        com.google.android.material.tabs.TabLayout tabLayout = this.parent;
        if (tabLayout == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Tab not attached to a TabLayout");
            throw illegalArgumentException;
        }
        tabLayout.selectTab(this);
    }

    public com.google.android.material.tabs.TabLayout$Tab setContentDescription(int value) {
        com.google.android.material.tabs.TabLayout tabLayout = this.parent;
        if (tabLayout == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Tab not attached to a TabLayout");
            throw illegalArgumentException;
        }
        android.content.res.Resources resources = ((android.view.View) tabLayout).getResources();
        CharSequence charSequence = resources.getText(value);
        return this.setContentDescription(charSequence);
    }

    public com.google.android.material.tabs.TabLayout$Tab setContentDescription(CharSequence charSequence) {
        this.contentDesc = charSequence;
        this.updateView();
        return this;
    }

    public com.google.android.material.tabs.TabLayout$Tab setCustomView(int value) {
        com.google.android.material.tabs.TabLayout$TabView tabView = this.view;
        android.content.Context context = ((android.view.View) tabView).getContext();
        android.view.LayoutInflater layoutInflater = android.view.LayoutInflater.from(context);
        com.google.android.material.tabs.TabLayout$TabView tabView2 = this.view;
        android.view.View view2 = layoutInflater.inflate(value, (android.view.ViewGroup) tabView2, false);
        return this.setCustomView(view2);
    }

    public com.google.android.material.tabs.TabLayout$Tab setCustomView(android.view.View view) {
        this.customView = view;
        this.updateView();
        return this;
    }

    public com.google.android.material.tabs.TabLayout$Tab setIcon(int value) {
        com.google.android.material.tabs.TabLayout tabLayout = this.parent;
        if (tabLayout == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Tab not attached to a TabLayout");
            throw illegalArgumentException;
        }
        android.content.Context context = ((android.view.View) tabLayout).getContext();
        android.graphics.drawable.Drawable drawable = androidx.appcompat.content.res.AppCompatResources.getDrawable(context, value);
        return this.setIcon(drawable);
    }

    public com.google.android.material.tabs.TabLayout$Tab setIcon(android.graphics.drawable.Drawable drawable) {
        this.icon = drawable;
        com.google.android.material.tabs.TabLayout tabLayout = this.parent;
        int value = tabLayout.tabGravity;
        if (value == 1) {
            tabLayout.updateTabViews(true);
            this.updateView();
            boolean flag = com.google.android.material.badge.BadgeUtils.USE_COMPAT_PARENT;
            if (!flag) {
                return this;
            }
            com.google.android.material.tabs.TabLayout$TabView tabView = this.view;
            boolean flag2 = com.google.android.material.tabs.TabLayout$TabView.access$600(tabView);
            if (!flag2) {
                return this;
            }
            com.google.android.material.tabs.TabLayout$TabView tabView2 = this.view;
            com.google.android.material.badge.BadgeDrawable badgeDrawable = com.google.android.material.tabs.TabLayout$TabView.access$700(tabView2);
            boolean flag3 = ((android.graphics.drawable.Drawable) badgeDrawable).isVisible();
            if (!flag3) {
                return this;
            }
            com.google.android.material.tabs.TabLayout$TabView tabView3 = this.view;
            ((android.view.View) tabView3).invalidate();
            return this;
        }
        int value2 = tabLayout.mode;
        if (value2 != 2) {
            this.updateView();
            boolean flag4 = com.google.android.material.badge.BadgeUtils.USE_COMPAT_PARENT;
            if (!flag4) {
                return this;
            }
            com.google.android.material.tabs.TabLayout$TabView tabView4 = this.view;
            boolean flag5 = com.google.android.material.tabs.TabLayout$TabView.access$600(tabView4);
            if (!flag5) {
                return this;
            }
            com.google.android.material.tabs.TabLayout$TabView tabView5 = this.view;
            com.google.android.material.badge.BadgeDrawable badgeDrawable2 = com.google.android.material.tabs.TabLayout$TabView.access$700(tabView5);
            boolean flag6 = ((android.graphics.drawable.Drawable) badgeDrawable2).isVisible();
            if (!flag6) {
                return this;
            }
            com.google.android.material.tabs.TabLayout$TabView tabView6 = this.view;
            ((android.view.View) tabView6).invalidate();
            return this;
        }
        tabLayout.updateTabViews(true);
        this.updateView();
        boolean flag7 = com.google.android.material.badge.BadgeUtils.USE_COMPAT_PARENT;
        if (!flag7) {
            return this;
        }
        com.google.android.material.tabs.TabLayout$TabView tabView7 = this.view;
        boolean flag8 = com.google.android.material.tabs.TabLayout$TabView.access$600(tabView7);
        if (!flag8) {
            return this;
        }
        com.google.android.material.tabs.TabLayout$TabView tabView8 = this.view;
        com.google.android.material.badge.BadgeDrawable badgeDrawable3 = com.google.android.material.tabs.TabLayout$TabView.access$700(tabView8);
        boolean flag9 = ((android.graphics.drawable.Drawable) badgeDrawable3).isVisible();
        if (!flag9) {
            return this;
        }
        com.google.android.material.tabs.TabLayout$TabView tabView9 = this.view;
        ((android.view.View) tabView9).invalidate();
        return this;
    }

    public com.google.android.material.tabs.TabLayout$Tab setId(int value) {
        this.id = value;
        com.google.android.material.tabs.TabLayout$TabView tabView = this.view;
        if (tabView == null) {
            return this;
        }
        ((android.view.View) tabView).setId(value);
        return this;
    }

    public void setPosition(int value) {
        this.position = value;
    }

    public com.google.android.material.tabs.TabLayout$Tab setTabLabelVisibility(int value) {
        this.labelVisibilityMode = value;
        com.google.android.material.tabs.TabLayout tabLayout = this.parent;
        int value2 = tabLayout.tabGravity;
        if (value2 == 1) {
            tabLayout.updateTabViews(true);
            this.updateView();
            boolean flag = com.google.android.material.badge.BadgeUtils.USE_COMPAT_PARENT;
            if (!flag) {
                return this;
            }
            com.google.android.material.tabs.TabLayout$TabView tabView = this.view;
            boolean flag2 = com.google.android.material.tabs.TabLayout$TabView.access$600(tabView);
            if (!flag2) {
                return this;
            }
            com.google.android.material.tabs.TabLayout$TabView tabView2 = this.view;
            com.google.android.material.badge.BadgeDrawable badgeDrawable = com.google.android.material.tabs.TabLayout$TabView.access$700(tabView2);
            boolean flag3 = ((android.graphics.drawable.Drawable) badgeDrawable).isVisible();
            if (!flag3) {
                return this;
            }
            com.google.android.material.tabs.TabLayout$TabView tabView3 = this.view;
            ((android.view.View) tabView3).invalidate();
            return this;
        }
        int value3 = tabLayout.mode;
        if (value3 != 2) {
            this.updateView();
            boolean flag4 = com.google.android.material.badge.BadgeUtils.USE_COMPAT_PARENT;
            if (!flag4) {
                return this;
            }
            com.google.android.material.tabs.TabLayout$TabView tabView4 = this.view;
            boolean flag5 = com.google.android.material.tabs.TabLayout$TabView.access$600(tabView4);
            if (!flag5) {
                return this;
            }
            com.google.android.material.tabs.TabLayout$TabView tabView5 = this.view;
            com.google.android.material.badge.BadgeDrawable badgeDrawable2 = com.google.android.material.tabs.TabLayout$TabView.access$700(tabView5);
            boolean flag6 = ((android.graphics.drawable.Drawable) badgeDrawable2).isVisible();
            if (!flag6) {
                return this;
            }
            com.google.android.material.tabs.TabLayout$TabView tabView6 = this.view;
            ((android.view.View) tabView6).invalidate();
            return this;
        }
        tabLayout.updateTabViews(true);
        this.updateView();
        boolean flag7 = com.google.android.material.badge.BadgeUtils.USE_COMPAT_PARENT;
        if (!flag7) {
            return this;
        }
        com.google.android.material.tabs.TabLayout$TabView tabView7 = this.view;
        boolean flag8 = com.google.android.material.tabs.TabLayout$TabView.access$600(tabView7);
        if (!flag8) {
            return this;
        }
        com.google.android.material.tabs.TabLayout$TabView tabView8 = this.view;
        com.google.android.material.badge.BadgeDrawable badgeDrawable3 = com.google.android.material.tabs.TabLayout$TabView.access$700(tabView8);
        boolean flag9 = ((android.graphics.drawable.Drawable) badgeDrawable3).isVisible();
        if (!flag9) {
            return this;
        }
        com.google.android.material.tabs.TabLayout$TabView tabView9 = this.view;
        ((android.view.View) tabView9).invalidate();
        return this;
    }

    public com.google.android.material.tabs.TabLayout$Tab setTag(Object object) {
        this.tag = object;
        return this;
    }

    public com.google.android.material.tabs.TabLayout$Tab setText(int value) {
        com.google.android.material.tabs.TabLayout tabLayout = this.parent;
        if (tabLayout == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Tab not attached to a TabLayout");
            throw illegalArgumentException;
        }
        android.content.res.Resources resources = ((android.view.View) tabLayout).getResources();
        CharSequence charSequence = resources.getText(value);
        return this.setText(charSequence);
    }

    public com.google.android.material.tabs.TabLayout$Tab setText(CharSequence charSequence) {
        CharSequence charSequence2 = this.contentDesc;
        boolean flag = android.text.TextUtils.isEmpty(charSequence2);
        if (!flag) {
            this.text = charSequence;
            this.updateView();
            return this;
        }
        boolean flag2 = android.text.TextUtils.isEmpty(charSequence);
        if (flag2) {
            this.text = charSequence;
            this.updateView();
            return this;
        }
        com.google.android.material.tabs.TabLayout$TabView tabView = this.view;
        ((android.view.View) tabView).setContentDescription(charSequence);
        this.text = charSequence;
        this.updateView();
        return this;
    }

    public void updateView() {
        com.google.android.material.tabs.TabLayout$TabView tabView = this.view;
        if (tabView == null) {
            return;
        }
        tabView.update();
    }
}
