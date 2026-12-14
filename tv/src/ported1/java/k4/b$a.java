package k4;

/** HideableEndImageWrapperAndEditWrapperConfigurator.kt */
public final class b$a extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.mobile.multikit.common.ui.view.ConstructEditText e;

    public b$a(com.adguard.mobile.multikit.common.ui.view.ConstructEditText constructEditText) {
        super(0);
        this.e = constructEditText;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.mobile.multikit.common.ui.view.ConstructEditText constructEditText = this.e;
        ((android.widget.TextView) constructEditText).setText((CharSequence) "");
    }
}
