package W3;

/** HostBackCallback.kt */
public final class a {
    private a() {}

    public static final void a(androidx.fragment.app.FragmentActivity fragmentActivity, androidx.fragment.app.Fragment navHost, B6.a action) {
        kotlin.jvm.internal.p.f((Object) fragmentActivity, "<this>");
        kotlin.jvm.internal.p.f((Object) navHost, "navHost");
        kotlin.jvm.internal.p.f((Object) action, "action");
        androidx.lifecycle.LiveData liveData = navHost.getViewLifecycleOwnerLiveData();
        W3.a$a item = new W3.a$a(fragmentActivity, action);
        W3.a$b item2 = new W3.a$b((kotlin.jvm.functions.Function1) item);
        liveData.observe((androidx.lifecycle.LifecycleOwner) navHost, (androidx.lifecycle.Observer) item2);
    }
}
