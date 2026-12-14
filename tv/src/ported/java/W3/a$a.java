package W3;

/** HostBackCallback.kt */
public final class a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final androidx.fragment.app.FragmentActivity e;
    public final B6.a i;

    public a$a(androidx.fragment.app.FragmentActivity fragmentActivity, B6.a item) {
        super(1);
        this.e = fragmentActivity;
        this.i = item;
    }

    public Object invoke(Object object) {
        androidx.lifecycle.LifecycleOwner lifecycleOwner = (androidx.lifecycle.LifecycleOwner) object;
        this.invoke(lifecycleOwner);
        m6.E item = m6.E.a;
        return item;
    }

    public final void invoke(androidx.lifecycle.LifecycleOwner lifecycleOwner) {
        if (lifecycleOwner != null) {
            androidx.fragment.app.FragmentActivity fragmentActivity = this.e;
            androidx.activity.OnBackPressedDispatcher onBackPressedDispatcher = ((androidx.activity.ComponentActivity) fragmentActivity).getOnBackPressedDispatcher();
            kotlin.jvm.internal.p.e((Object) onBackPressedDispatcher, "<get-onBackPressedDispatcher>(...)");
            B6.a item = this.i;
            W3.a$a$a item2 = new W3.a$a$a(item);
            androidx.activity.OnBackPressedDispatcherKt.addCallback$default(onBackPressedDispatcher, lifecycleOwner, false, (kotlin.jvm.functions.Function1) item2, 2, (Object) null);
            return;
        }
    }
}
