package k5;

/** R8$$SyntheticClass */
public final class c implements Runnable {
    public final com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch e;
    public final l5.f i;
    public final kotlin.jvm.functions.Function1 j;

    public c(com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch animatedSwitch, l5.f item, kotlin.jvm.functions.Function1 function1) {
        this.e = animatedSwitch;
        this.i = item;
        this.j = function1;
    }

    public final void run() {
        com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch animatedSwitch = this.e;
        l5.f item = this.i;
        kotlin.jvm.functions.Function1 function1 = this.j;
        com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch.a(animatedSwitch, item, function1);
    }
}
