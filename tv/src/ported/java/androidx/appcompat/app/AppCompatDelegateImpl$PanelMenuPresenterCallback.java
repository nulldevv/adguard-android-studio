package androidx.appcompat.app;

/** AppCompatDelegateImpl.java */
final class AppCompatDelegateImpl$PanelMenuPresenterCallback implements androidx.appcompat.view.menu.MenuPresenter$Callback {
    final androidx.appcompat.app.AppCompatDelegateImpl this$0;

    public AppCompatDelegateImpl$PanelMenuPresenterCallback(androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl) {
        this.this$0 = appCompatDelegateImpl;
    }

    public void onCloseMenu(androidx.appcompat.view.menu.MenuBuilder menuBuilder, boolean flag) {
        androidx.appcompat.view.menu.MenuBuilder menuBuilder2 = menuBuilder.getRootMenu();
        if (menuBuilder2 == menuBuilder) {
            androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl = this.this$0;
            if (0 == 0) {
                androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState panelFeatureState = appCompatDelegateImpl.findMenuPanel((android.view.Menu) menuBuilder);
                if (panelFeatureState == null) {
                    return;
                }
                if (0 == 0) {
                    androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl2 = this.this$0;
                    appCompatDelegateImpl2.closePanel(panelFeatureState, flag);
                    return;
                }
                androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl3 = this.this$0;
                int value = panelFeatureState.featureId;
                appCompatDelegateImpl3.callOnPanelClosed(value, panelFeatureState, (android.view.Menu) menuBuilder2);
                androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl4 = this.this$0;
                appCompatDelegateImpl4.closePanel(panelFeatureState, true);
                return;
            }
            androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState panelFeatureState2 = appCompatDelegateImpl.findMenuPanel((android.view.Menu) menuBuilder2);
            if (panelFeatureState2 == null) {
                return;
            }
            if (0 == 0) {
                androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl5 = this.this$0;
                appCompatDelegateImpl5.closePanel(panelFeatureState2, flag);
                return;
            }
            androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl6 = this.this$0;
            int value2 = panelFeatureState2.featureId;
            appCompatDelegateImpl6.callOnPanelClosed(value2, panelFeatureState2, (android.view.Menu) menuBuilder2);
            androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl7 = this.this$0;
            appCompatDelegateImpl7.closePanel(panelFeatureState2, true);
            return;
        }
        androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl8 = this.this$0;
        if (1 == 0) {
            androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState panelFeatureState3 = appCompatDelegateImpl8.findMenuPanel((android.view.Menu) menuBuilder);
            if (panelFeatureState3 == null) {
                return;
            }
            if (1 == 0) {
                androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl9 = this.this$0;
                appCompatDelegateImpl9.closePanel(panelFeatureState3, flag);
                return;
            }
            androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl10 = this.this$0;
            int value3 = panelFeatureState3.featureId;
            appCompatDelegateImpl10.callOnPanelClosed(value3, panelFeatureState3, (android.view.Menu) menuBuilder2);
            androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl11 = this.this$0;
            appCompatDelegateImpl11.closePanel(panelFeatureState3, true);
            return;
        }
        androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState panelFeatureState4 = appCompatDelegateImpl8.findMenuPanel((android.view.Menu) menuBuilder2);
        if (panelFeatureState4 == null) {
            return;
        }
        if (1 == 0) {
            androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl12 = this.this$0;
            appCompatDelegateImpl12.closePanel(panelFeatureState4, flag);
            return;
        }
        androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl13 = this.this$0;
        int value4 = panelFeatureState4.featureId;
        appCompatDelegateImpl13.callOnPanelClosed(value4, panelFeatureState4, (android.view.Menu) menuBuilder2);
        androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl14 = this.this$0;
        appCompatDelegateImpl14.closePanel(panelFeatureState4, true);
    }

    public boolean onOpenSubMenu(androidx.appcompat.view.menu.MenuBuilder menuBuilder) {
        androidx.appcompat.view.menu.MenuBuilder menuBuilder2 = menuBuilder.getRootMenu();
        if (menuBuilder != menuBuilder2) {
            return true;
        }
        androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl = this.this$0;
        boolean flag = appCompatDelegateImpl.mHasActionBar;
        if (!flag) {
            return true;
        }
        android.view.Window.Callback callback = appCompatDelegateImpl.getWindowCallback();
        if (callback == null) {
            return true;
        }
        androidx.appcompat.app.AppCompatDelegateImpl appCompatDelegateImpl2 = this.this$0;
        boolean flag2 = appCompatDelegateImpl2.mDestroyed;
        if (flag2) {
            return true;
        }
        callback.onMenuOpened(108, (android.view.Menu) menuBuilder);
        return true;
    }
}
