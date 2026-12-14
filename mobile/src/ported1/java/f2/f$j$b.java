package f2;

/** BrowserHomeFragment.kt */
public final class f$j$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final androidx.fragment.app.FragmentActivity e;

    public f$j$b(androidx.fragment.app.FragmentActivity fragmentActivity) {
        super(1);
        this.e = fragmentActivity;
    }

    public final void a(D4.g item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        androidx.fragment.app.FragmentActivity fragmentActivity = this.e;
        f2.f$j$b$a item2 = new f2.f$j$b$a(fragmentActivity);
        item.q((kotlin.jvm.functions.Function1) item2);
        f2.f$j$b$b item3 = f2.f$j$b$b.e;
        item.o((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        D4.g item = (D4.g) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
