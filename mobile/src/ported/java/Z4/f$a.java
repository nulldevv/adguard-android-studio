package Z4;

/** HostBackCallback.kt */
public final class f$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final androidx.fragment.app.FragmentActivity e;
    public final t7.a i;

    public f$a(androidx.fragment.app.FragmentActivity fragmentActivity, t7.a item) {
        super(1);
        this.e = fragmentActivity;
        this.i = item;
    }

    public Object invoke(Object object) {
        androidx.lifecycle.LifecycleOwner lifecycleOwner = (androidx.lifecycle.LifecycleOwner) object;
        this.invoke(lifecycleOwner);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invoke(androidx.lifecycle.LifecycleOwner lifecycleOwner) {
        if (lifecycleOwner != null) {
            androidx.fragment.app.FragmentActivity fragmentActivity = this.e;
            androidx.activity.OnBackPressedDispatcher onBackPressedDispatcher = ((androidx.activity.ComponentActivity) fragmentActivity).getOnBackPressedDispatcher();
            kotlin.jvm.internal.p.f((Object) onBackPressedDispatcher, "<get-onBackPressedDispatcher>(...)");
            t7.a item = this.i;
            Z4.f$a$a item2 = new Z4.f$a$a(item);
            androidx.activity.OnBackPressedDispatcherKt.addCallback$default(onBackPressedDispatcher, lifecycleOwner, false, (kotlin.jvm.functions.Function1) item2, 2, (Object) null);
            return;
        }
    }
}
