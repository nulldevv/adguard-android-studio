package G3;

/** TvDialog.kt */
public final class d$c$a$a extends kotlin.jvm.internal.r implements B6.a {
    public final androidx.lifecycle.Lifecycle e;
    public final com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.DialogLiquidator i;

    public d$c$a$a(androidx.lifecycle.Lifecycle lifecycle, com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.DialogLiquidator dialogLiquidator) {
        super(0);
        this.e = lifecycle;
        this.i = dialogLiquidator;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        androidx.lifecycle.Lifecycle lifecycle = this.e;
        com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.DialogLiquidator dialogLiquidator = this.i;
        lifecycle.removeObserver((androidx.lifecycle.LifecycleObserver) dialogLiquidator);
    }
}
