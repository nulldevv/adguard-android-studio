package com.google.android.material.badge;

/** BadgeUtils.java */
class BadgeUtils$1 implements Runnable {
    final com.google.android.material.badge.BadgeDrawable val$badgeDrawable;
    final android.widget.FrameLayout val$customBadgeParent;
    final int val$menuItemId;
    final androidx.appcompat.widget.Toolbar val$toolbar;

    public BadgeUtils$1(androidx.appcompat.widget.Toolbar toolbar, int value, com.google.android.material.badge.BadgeDrawable badgeDrawable, android.widget.FrameLayout frameLayout) {
        this.val$toolbar = toolbar;
        this.val$menuItemId = value;
        this.val$badgeDrawable = badgeDrawable;
        this.val$customBadgeParent = frameLayout;
    }

    public void run() {
        androidx.appcompat.widget.Toolbar toolbar = this.val$toolbar;
        int value = this.val$menuItemId;
        androidx.appcompat.view.menu.ActionMenuItemView actionMenuItemView = com.google.android.material.internal.ToolbarUtils.getActionMenuItemView(toolbar, value);
        if (actionMenuItemView == null) {
            return;
        }
        com.google.android.material.badge.BadgeDrawable badgeDrawable = this.val$badgeDrawable;
        androidx.appcompat.widget.Toolbar toolbar2 = this.val$toolbar;
        android.content.res.Resources resources = ((android.view.View) toolbar2).getResources();
        com.google.android.material.badge.BadgeUtils.setToolbarOffset(badgeDrawable, resources);
        com.google.android.material.badge.BadgeDrawable badgeDrawable2 = this.val$badgeDrawable;
        android.widget.FrameLayout frameLayout = this.val$customBadgeParent;
        com.google.android.material.badge.BadgeUtils.attachBadgeDrawable(badgeDrawable2, (android.view.View) actionMenuItemView, frameLayout);
        com.google.android.material.badge.BadgeDrawable badgeDrawable3 = this.val$badgeDrawable;
        com.google.android.material.badge.BadgeUtils.access$000(badgeDrawable3, (android.view.View) actionMenuItemView);
    }
}
