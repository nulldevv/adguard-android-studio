package x;

/** AdGuardEventsSender.kt */
public final class c$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;

    public c$b(String text) {
        super(1);
        this.e = text;
    }

    public final void a(T2.h item) {
        kotlin.jvm.internal.p.f((Object) item, "$this$post");
        String text = this.e;
        item.h(text);
    }

    public Object invoke(Object object) {
        T2.h item = (T2.h) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
