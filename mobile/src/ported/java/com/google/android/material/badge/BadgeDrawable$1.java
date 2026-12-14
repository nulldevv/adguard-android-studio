package com.google.android.material.badge;

/** BadgeDrawable.java */
class BadgeDrawable$1 implements Runnable {
    final com.google.android.material.badge.BadgeDrawable this$0;
    final android.view.View val$anchorView;
    final android.widget.FrameLayout val$frameLayout;

    public BadgeDrawable$1(com.google.android.material.badge.BadgeDrawable badgeDrawable, android.view.View view, android.widget.FrameLayout frameLayout) {
        this.this$0 = badgeDrawable;
        this.val$anchorView = view;
        this.val$frameLayout = frameLayout;
    }

    public void run() {
        com.google.android.material.badge.BadgeDrawable badgeDrawable = this.this$0;
        android.view.View view = this.val$anchorView;
        android.widget.FrameLayout frameLayout = this.val$frameLayout;
        badgeDrawable.updateBadgeCoordinates(view, frameLayout);
    }
}
