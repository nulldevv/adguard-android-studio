package z;

/** AdGuardEventsSender.kt */
public final class c$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;

    public c$d(String text) {
        super(1);
        this.e = text;
    }

    public final void a(Q3.h item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$post");
        String text = this.e;
        item.h(text);
    }

    public Object invoke(Object object) {
        Q3.h item = (Q3.h) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
