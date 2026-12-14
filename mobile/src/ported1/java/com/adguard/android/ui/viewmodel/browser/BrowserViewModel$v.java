package com.adguard.android.ui.viewmodel.browser;

/** BrowserViewModel.kt */
public final class BrowserViewModel$v extends kotlin.jvm.internal.r implements t7.a {
    public final T0.i e;
    public final com.adguard.android.ui.viewmodel.browser.BrowserViewModel i;

    public BrowserViewModel$v(T0.i item, com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel) {
        super(0);
        this.e = item;
        this.i = browserViewModel;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        T0.i item = this.e;
        T0.i$d item2 = item.f();
        int[] array = com.adguard.android.ui.viewmodel.browser.BrowserViewModel$v$a.a;
        int value = ((Enum) item2).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel = this.i;
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel.d(browserViewModel);
            return;
        }
        if (value2 == 2) {
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel2 = this.i;
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel.d(browserViewModel2);
            return;
        }
        if (value2 == 3) {
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel3 = this.i;
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel.d(browserViewModel3);
            return;
        }
    }
}
