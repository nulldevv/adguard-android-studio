package W1;

/** R8$$SyntheticClass */
public final class a implements Runnable {
    public final com.adguard.android.ui.view.tv.TvAnimatedMainSwitch e;
    public final boolean i;
    public final boolean j;
    public final kotlin.jvm.functions.Function1 k;

    public a(com.adguard.android.ui.view.tv.TvAnimatedMainSwitch tvAnimatedMainSwitch, boolean flag, boolean flag2, kotlin.jvm.functions.Function1 function1) {
        this.e = tvAnimatedMainSwitch;
        this.i = flag;
        this.j = flag2;
        this.k = function1;
    }

    public final void run() {
        com.adguard.android.ui.view.tv.TvAnimatedMainSwitch tvAnimatedMainSwitch = this.e;
        boolean flag = this.i;
        boolean flag2 = this.j;
        kotlin.jvm.functions.Function1 function1 = this.k;
        com.adguard.android.ui.view.tv.TvAnimatedMainSwitch.a(tvAnimatedMainSwitch, flag, flag2, function1);
    }
}
