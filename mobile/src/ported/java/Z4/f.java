package Z4;

/** HostBackCallback.kt */
public final class f {
    private f() {}

    public static final void a(androidx.fragment.app.FragmentActivity fragmentActivity, androidx.fragment.app.Fragment navHost, t7.a action) {
        kotlin.jvm.internal.p.g((Object) fragmentActivity, "<this>");
        kotlin.jvm.internal.p.g((Object) navHost, "navHost");
        kotlin.jvm.internal.p.g((Object) action, "action");
        androidx.lifecycle.LiveData liveData = navHost.getViewLifecycleOwnerLiveData();
        Z4.f$a item = new Z4.f$a(fragmentActivity, action);
        Z4.f$b item2 = new Z4.f$b((kotlin.jvm.functions.Function1) item);
        liveData.observe((androidx.lifecycle.LifecycleOwner) navHost, (androidx.lifecycle.Observer) item2);
    }
}
