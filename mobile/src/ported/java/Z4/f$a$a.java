package Z4;

/** HostBackCallback.kt */
public final class f$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t7.a e;

    public f$a$a(t7.a item) {
        super(1);
        this.e = item;
    }

    public final void a(androidx.activity.OnBackPressedCallback onBackPressedCallback) {
        kotlin.jvm.internal.p.g((Object) onBackPressedCallback, "$this$addCallback");
        t7.a item = this.e;
        item.invoke();
    }

    public Object invoke(Object object) {
        androidx.activity.OnBackPressedCallback onBackPressedCallback = (androidx.activity.OnBackPressedCallback) object;
        this.a(onBackPressedCallback);
        e7.E item = e7.E.a;
        return item;
    }
}
