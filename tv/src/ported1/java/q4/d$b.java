package q4;

/** EditWrapper.kt */
public final class d$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final q4.d e;

    public d$b(q4.d item) {
        super(1);
        this.e = item;
    }

    public final void a(com.adguard.mobile.multikit.common.ui.view.ConstructEditText it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        q4.d item = this.e;
        com.adguard.mobile.multikit.common.ui.view.ConstructEditText constructEditText = item.c();
        if (constructEditText != null) {
            ((android.view.View) constructEditText).setFocusableInTouchMode(false);
            q4.d item2 = this.e;
            com.adguard.mobile.multikit.common.ui.view.ConstructEditText constructEditText2 = item2.c();
            if (constructEditText2 == null) {
                q4.d item3 = this.e;
                com.adguard.mobile.multikit.common.ui.view.ConstructEditText constructEditText3 = item3.c();
                if (constructEditText3 != null) {
                    ((android.view.View) constructEditText3).setFocusableInTouchMode(true);
                    return;
                }
                return;
            }
            ((android.view.View) constructEditText2).clearFocus();
            q4.d item4 = this.e;
            com.adguard.mobile.multikit.common.ui.view.ConstructEditText constructEditText4 = item4.c();
            if (constructEditText4 != null) {
                ((android.view.View) constructEditText4).setFocusableInTouchMode(true);
                return;
            }
            return;
        }
        q4.d item5 = this.e;
        com.adguard.mobile.multikit.common.ui.view.ConstructEditText constructEditText5 = item5.c();
        if (constructEditText5 == null) {
            q4.d item6 = this.e;
            com.adguard.mobile.multikit.common.ui.view.ConstructEditText constructEditText6 = item6.c();
            if (constructEditText6 != null) {
                ((android.view.View) constructEditText6).setFocusableInTouchMode(true);
                return;
            }
            return;
        }
        ((android.view.View) constructEditText5).clearFocus();
        q4.d item7 = this.e;
        com.adguard.mobile.multikit.common.ui.view.ConstructEditText constructEditText7 = item7.c();
        if (constructEditText7 != null) {
            ((android.view.View) constructEditText7).setFocusableInTouchMode(true);
            return;
        }
    }

    public Object invoke(Object object) {
        com.adguard.mobile.multikit.common.ui.view.ConstructEditText constructEditText = (com.adguard.mobile.multikit.common.ui.view.ConstructEditText) object;
        this.a(constructEditText);
        m6.E item = m6.E.a;
        return item;
    }
}
