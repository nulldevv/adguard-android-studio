package com.adguard.android.ui.viewmodel.browser;

/** BrowserViewModel.kt */
public final class BrowserViewModel$G extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.viewmodel.browser.BrowserViewModel e;
    public final K2.b i;

    public BrowserViewModel$G(com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel, K2.b item) {
        super(1);
        this.e = browserViewModel;
        this.i = item;
    }

    public final void a(U3.e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$tablePrinter");
        ((U3.d) item).h("Browser Protection Configurations");
        ((U3.d) item).e();
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel = this.e;
        U0.a item2 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.l(browserViewModel);
        K2.b item3 = this.i;
        com.adguard.android.management.filtering.a$c item4 = item3.c();
        item2.g(item, item4);
        ((U3.d) item).e();
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel2 = this.e;
        U0.a item5 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.l(browserViewModel2);
        K2.b item6 = this.i;
        C.d$d item7 = item6.b();
        item5.e(item, item7);
        ((U3.d) item).e();
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel3 = this.e;
        U0.b item8 = com.adguard.android.ui.viewmodel.browser.BrowserViewModel.s(browserViewModel3);
        K2.b item9 = this.i;
        I0.d$b$a item10 = item9.d();
        item8.b(item, item10);
        ((U3.d) item).e();
        K2.b item11 = this.i;
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel$G$a item12 = new com.adguard.android.ui.viewmodel.browser.BrowserViewModel$G$a(item11);
        item.i((t7.a) item12);
    }

    public Object invoke(Object object) {
        U3.e item = (U3.e) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
