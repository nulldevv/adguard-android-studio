package W3;

/** HostBackCallback.kt */
public final class a$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final B6.a e;

    public a$a$a(B6.a item) {
        super(1);
        this.e = item;
    }

    public final void a(androidx.activity.OnBackPressedCallback onBackPressedCallback) {
        kotlin.jvm.internal.p.f((Object) onBackPressedCallback, "$this$addCallback");
        B6.a item = this.e;
        item.invoke();
    }

    public Object invoke(Object object) {
        androidx.activity.OnBackPressedCallback onBackPressedCallback = (androidx.activity.OnBackPressedCallback) object;
        this.a(onBackPressedCallback);
        m6.E item = m6.E.a;
        return item;
    }
}
