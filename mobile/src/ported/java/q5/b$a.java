package q5;

/** HideableEndImageWrapperAndEditWrapperConfigurator.kt */
public final class b$a extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.mobile.multikit.common.ui.view.ConstructEditText e;

    public b$a(com.adguard.mobile.multikit.common.ui.view.ConstructEditText constructEditText) {
        super(0);
        this.e = constructEditText;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.mobile.multikit.common.ui.view.ConstructEditText constructEditText = this.e;
        ((android.widget.TextView) constructEditText).setText((CharSequence) "");
    }
}
