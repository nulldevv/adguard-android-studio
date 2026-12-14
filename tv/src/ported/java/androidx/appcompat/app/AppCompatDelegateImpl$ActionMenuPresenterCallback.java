package androidx.appcompat.app;

/** AppCompatDelegateImpl.java */
final class AppCompatDelegateImpl$ActionMenuPresenterCallback implements androidx.appcompat.view.menu.MenuPresenter$Callback {
    final androidx.appcompat.app.AppCompatDelegateImpl this$0;

    public AppCompatDelegateImpl$ActionMenuPresenterCallback(androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl) {
        this.this$0 = appCompatDelegateImpl;
    }

    public void onCloseMenu(androidx.appcompat.view.menu.MenuBuilder menuBuilder, boolean flag) {
        androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl = this.this$0;
        appCompatDelegateImpl.checkCloseActionMenu(menuBuilder);
    }

    public boolean onOpenSubMenu(androidx.appcompat.view.menu.MenuBuilder menuBuilder) {
        androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl = this.this$0;
        android.view.Window.Callback callback = appCompatDelegateImpl.getWindowCallback();
        if (callback == null) {
            return true;
        }
        callback.onMenuOpened(108, (android.view.Menu) menuBuilder);
        return true;
    }
}
