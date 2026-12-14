package androidx.appcompat.app;

/** ActionBarDrawerToggle.java */
class ActionBarDrawerToggle$1 implements android.view.View.OnClickListener {
    final androidx.appcompat.app.ActionBarDrawerToggle this$0;

    public ActionBarDrawerToggle$1(androidx.appcompat.app.ActionBarDrawerToggle actionBarDrawerToggle) {
        this.this$0 = actionBarDrawerToggle;
    }

    public void onClick(android.view.View view) {
        androidx.appcompat.app.ActionBarDrawerToggle actionBarDrawerToggle = this.this$0;
        boolean flag = actionBarDrawerToggle.mDrawerIndicatorEnabled;
        if (!flag) {
            android.view.View.OnClickListener onClickListener = actionBarDrawerToggle.mToolbarNavigationClickListener;
            if (onClickListener == null) {
                return;
            }
            onClickListener.onClick(view);
            return;
        }
        actionBarDrawerToggle.toggle();
    }
}
