package androidx.appcompat.view;

/** StandaloneActionMode.java */
public class StandaloneActionMode extends androidx.appcompat.view.ActionMode implements androidx.appcompat.view.menu.MenuBuilder$Callback {
    private androidx.appcompat.view.ActionMode$Callback mCallback;
    private android.content.Context mContext;
    private androidx.appcompat.widget.ActionBarContextView mContextView;
    private java.lang.ref.WeakReference mCustomView;
    private boolean mFinished;
    private boolean mFocusable;
    private androidx.appcompat.view.menu.MenuBuilder mMenu;

    public StandaloneActionMode(android.content.Context context, androidx.appcompat.widget.ActionBarContextView actionBarContextView, androidx.appcompat.view.ActionMode$Callback callback, boolean flag) {
        super();
        this.mContext = context;
        this.mContextView = actionBarContextView;
        this.mCallback = callback;
        android.content.Context context2 = ((android.view.View) actionBarContextView).getContext();
        androidx.appcompat.view.menu.MenuBuilder menuBuilder = new androidx.appcompat.view.menu.MenuBuilder(context2);
        androidx.appcompat.view.menu.MenuBuilder menuBuilder2 = menuBuilder.setDefaultShowAsAction(1);
        this.mMenu = menuBuilder2;
        menuBuilder2.setCallback((androidx.appcompat.view.menu.MenuBuilder$Callback) this);
        this.mFocusable = flag;
    }

    public void finish() {
        boolean flag = this.mFinished;
        if (!flag) {
            this.mFinished = true;
            androidx.appcompat.view.ActionMode$Callback callback = this.mCallback;
            callback.onDestroyActionMode((androidx.appcompat.view.ActionMode) this);
            return;
        }
    }

    public android.view.View getCustomView() {
        java.lang.ref.WeakReference weakReference = this.mCustomView;
        if (weakReference == null) {
            return null;
        }
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.view.View view = (android.view.View) object;
        return view;
    }

    public android.view.Menu getMenu() {
        androidx.appcompat.view.menu.MenuBuilder menuBuilder = this.mMenu;
        return menuBuilder;
    }

    public android.view.MenuInflater getMenuInflater() {
        androidx.appcompat.widget.ActionBarContextView actionBarContextView = this.mContextView;
        android.content.Context context = ((android.view.View) actionBarContextView).getContext();
        androidx.appcompat.view.SupportMenuInflater supportMenuInflater = new androidx.appcompat.view.SupportMenuInflater(context);
        return supportMenuInflater;
    }

    public CharSequence getSubtitle() {
        androidx.appcompat.widget.ActionBarContextView actionBarContextView = this.mContextView;
        return actionBarContextView.getSubtitle();
    }

    public CharSequence getTitle() {
        androidx.appcompat.widget.ActionBarContextView actionBarContextView = this.mContextView;
        return actionBarContextView.getTitle();
    }

    public void invalidate() {
        androidx.appcompat.view.ActionMode$Callback callback = this.mCallback;
        androidx.appcompat.view.menu.MenuBuilder menuBuilder = this.mMenu;
        callback.onPrepareActionMode((androidx.appcompat.view.ActionMode) this, (android.view.Menu) menuBuilder);
    }

    public boolean isTitleOptional() {
        androidx.appcompat.widget.ActionBarContextView actionBarContextView = this.mContextView;
        return actionBarContextView.isTitleOptional();
    }

    public boolean isUiFocusable() {
        return this.mFocusable;
    }

    public void onCloseMenu(androidx.appcompat.view.menu.MenuBuilder menuBuilder, boolean flag) {

    }

    public void onCloseSubMenu(androidx.appcompat.view.menu.SubMenuBuilder subMenuBuilder) {

    }

    public boolean onMenuItemSelected(androidx.appcompat.view.menu.MenuBuilder menuBuilder, android.view.MenuItem menuItem) {
        androidx.appcompat.view.ActionMode$Callback callback = this.mCallback;
        return callback.onActionItemClicked((androidx.appcompat.view.ActionMode) this, menuItem);
    }

    public void onMenuModeChange(androidx.appcompat.view.menu.MenuBuilder menuBuilder) {
        this.invalidate();
        androidx.appcompat.widget.ActionBarContextView actionBarContextView = this.mContextView;
        actionBarContextView.showOverflowMenu();
    }

    public boolean onSubMenuSelected(androidx.appcompat.view.menu.SubMenuBuilder subMenuBuilder) {
        boolean flag = ((androidx.appcompat.view.menu.MenuBuilder) subMenuBuilder).hasVisibleItems();
        if (flag) {
            androidx.appcompat.widget.ActionBarContextView actionBarContextView = this.mContextView;
            android.content.Context context = ((android.view.View) actionBarContextView).getContext();
            androidx.appcompat.view.menu.MenuPopupHelper menuPopupHelper = new androidx.appcompat.view.menu.MenuPopupHelper(context, (androidx.appcompat.view.menu.MenuBuilder) subMenuBuilder);
            menuPopupHelper.show();
            return true;
        }
        return true;
    }

    public void setCustomView(android.view.View view) {
        androidx.appcompat.widget.ActionBarContextView actionBarContextView = this.mContextView;
        actionBarContextView.setCustomView(view);
        if (view == null) {
            this.mCustomView = null;
            return;
        }
        java.lang.ref.WeakReference weakReference = new java.lang.ref.WeakReference((Object) view);
        this.mCustomView = weakReference;
    }

    public void setSubtitle(int value) {
        android.content.Context context = this.mContext;
        String text = context.getString(value);
        this.setSubtitle((CharSequence) text);
    }

    public void setSubtitle(CharSequence charSequence) {
        androidx.appcompat.widget.ActionBarContextView actionBarContextView = this.mContextView;
        actionBarContextView.setSubtitle(charSequence);
    }

    public void setTitle(int value) {
        android.content.Context context = this.mContext;
        String text = context.getString(value);
        this.setTitle((CharSequence) text);
    }

    public void setTitle(CharSequence charSequence) {
        androidx.appcompat.widget.ActionBarContextView actionBarContextView = this.mContextView;
        actionBarContextView.setTitle(charSequence);
    }

    public void setTitleOptionalHint(boolean flag) {
        super.setTitleOptionalHint(flag);
        androidx.appcompat.widget.ActionBarContextView actionBarContextView = this.mContextView;
        actionBarContextView.setTitleOptional(flag);
    }
}
