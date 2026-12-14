package q4;

/** EditWrapper.kt */
public final class d$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.view.ConstructEditText e;
    public final CharSequence i;

    public d$e(com.adguard.mobile.multikit.common.ui.view.ConstructEditText constructEditText, CharSequence charSequence) {
        super(1);
        this.e = constructEditText;
        this.i = charSequence;
    }

    public final void a(boolean flag) {
        com.adguard.mobile.multikit.common.ui.view.ConstructEditText constructEditText = this.e;
        if (!flag) {
            ((android.widget.TextView) constructEditText).setHint((CharSequence) null);
            return;
        }
        CharSequence charSequence = this.i;
        ((android.widget.TextView) constructEditText).setHint(charSequence);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
