package f2;

/** TabFragment.kt */
public final class L$p extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.view.ConstructIEII e;
    public final f2.L i;
    public final String j;

    public L$p(com.adguard.android.ui.view.ConstructIEII constructIEII, f2.L item, String text) {
        super(1);
        this.e = constructIEII;
        this.i = item;
        this.j = text;
    }

    public final void a(com.adguard.android.ui.view.ConstructIEII it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.ui.view.ConstructIEII constructIEII = this.e;
        com.adguard.mobile.multikit.common.ui.view.ConstructEditText constructEditText = constructIEII.getEditTextView();
        if (constructEditText == null) {
            f2.L item = this.i;
            com.adguard.android.ui.view.ConstructIEII constructIEII2 = this.e;
            kotlin.jvm.internal.p.f((Object) constructIEII2, "$search");
            String text = this.j;
            f2.L.G0(item, constructIEII2, text);
            com.adguard.android.ui.view.ConstructIEII constructIEII3 = this.e;
            com.adguard.mobile.multikit.common.ui.view.ConstructEditText constructEditText2 = constructIEII3.getEditTextView();
            if (constructEditText2 == null) {
                f2.L item2 = this.i;
                com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel = ((f2.l) item2).I();
                f2.L item3 = this.i;
                String text2 = item3.b1();
                String text3 = this.j;
                browserViewModel.X0(text2, text3);
                return;
            }
            String text4 = this.j;
            int value = text4.length();
            ((android.widget.EditText) constructEditText2).setSelection(value);
            f2.L item4 = this.i;
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel2 = ((f2.l) item4).I();
            f2.L item5 = this.i;
            String text5 = item5.b1();
            String text6 = this.j;
            browserViewModel2.X0(text5, text6);
            return;
        }
        ((android.view.View) constructEditText).requestFocus();
        f2.L item6 = this.i;
        com.adguard.android.ui.view.ConstructIEII constructIEII4 = this.e;
        kotlin.jvm.internal.p.f((Object) constructIEII4, "$search");
        String text7 = this.j;
        f2.L.G0(item6, constructIEII4, text7);
        com.adguard.android.ui.view.ConstructIEII constructIEII5 = this.e;
        com.adguard.mobile.multikit.common.ui.view.ConstructEditText constructEditText3 = constructIEII5.getEditTextView();
        if (constructEditText3 == null) {
            f2.L item7 = this.i;
            com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel3 = ((f2.l) item7).I();
            f2.L item8 = this.i;
            String text8 = item8.b1();
            String text9 = this.j;
            browserViewModel3.X0(text8, text9);
            return;
        }
        String text10 = this.j;
        int value2 = text10.length();
        ((android.widget.EditText) constructEditText3).setSelection(value2);
        f2.L item9 = this.i;
        com.adguard.android.ui.viewmodel.browser.BrowserViewModel browserViewModel4 = ((f2.l) item9).I();
        f2.L item10 = this.i;
        String text11 = item10.b1();
        String text12 = this.j;
        browserViewModel4.X0(text11, text12);
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.view.ConstructIEII constructIEII = (com.adguard.android.ui.view.ConstructIEII) object;
        this.a(constructIEII);
        e7.E item = e7.E.a;
        return item;
    }
}
