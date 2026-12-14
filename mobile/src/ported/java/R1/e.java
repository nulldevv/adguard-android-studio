package R1;

/** HttpsInstallTaskFragment.kt */
public abstract class e extends P1.j {
    public boolean m;
    public final String n;

    public e() {
        super();
        this.n = "ca_install_task_executed";
    }

    public final void B(boolean flag) {
        this.m = flag;
    }

    public void onResume() {
        super.onResume();
        k3.a item = k3.a.a;
        boolean flag = item.g();
        if (flag) {
            return;
        }
        boolean flag2 = this.m;
        if (!flag2) {
            return;
        }
        androidx.fragment.app.FragmentActivity fragmentActivity = this.getActivity();
        if (fragmentActivity == null) {
            return;
        }
        ((android.app.Activity) fragmentActivity).setResult(-1);
        ((android.app.Activity) fragmentActivity).finish();
    }

    public void onSaveInstanceState(android.os.Bundle outState) {
        kotlin.jvm.internal.p.g((Object) outState, "outState");
        String text = this.n;
        boolean flag = this.m;
        ((android.os.BaseBundle) outState).putBoolean(text, flag);
        super.onSaveInstanceState(outState);
    }

    public void onViewCreated(android.view.View view, android.os.Bundle bundle) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        super.onViewCreated(view, bundle);
        if (bundle == null) {
            return;
        }
        String text = this.n;
        boolean flag = ((android.os.BaseBundle) bundle).getBoolean(text, false);
        this.m = flag;
    }
}
