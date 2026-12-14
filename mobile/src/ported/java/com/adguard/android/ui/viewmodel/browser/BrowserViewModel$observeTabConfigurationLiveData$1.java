package com.adguard.android.ui.viewmodel.browser;

/** BrowserViewModel.kt */
public final class BrowserViewModel$observeTabConfigurationLiveData$1 implements androidx.lifecycle.DefaultLifecycleObserver {
    public final androidx.lifecycle.LifecycleOwner e;
    public final com.adguard.android.ui.viewmodel.browser.BrowserViewModel i;
    public final String j;

    public BrowserViewModel$observeTabConfigurationLiveData$1(androidx.lifecycle.LifecycleOwner lifecycleOwner, com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel, String text) {
        this.e = lifecycleOwner;
        this.i = browserViewModel;
        this.j = text;
    }

    public void onDestroy(androidx.lifecycle.LifecycleOwner owner) {
        kotlin.jvm.internal.p.g((Object) owner, "owner");
        androidx.lifecycle.LifecycleOwner lifecycleOwner = this.e;
        androidx.lifecycle.Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        lifecycle.removeObserver((androidx.lifecycle.LifecycleObserver) this);
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel = this.i;
        m3.L item = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.w(browserViewModel);
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel2 = this.i;
        String text = this.j;
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel$observeTabConfigurationLiveData$1$a item2 = new com.adguard.android.ui.viewmodel.browser.BrowserViewModel$observeTabConfigurationLiveData$1$a(browserViewModel2, text);
        ((m3.P) item).d((t7.a) item2);
    }
}
