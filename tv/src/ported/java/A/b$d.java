package A;

/** ExtensionDownloader.kt */
public final class b$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final A.b e;

    public b$d(A.b item) {
        super(1);
        this.e = item;
    }

    public final void a(T2.h item) {
        kotlin.jvm.internal.p.f((Object) item, "$this$get");
        A.b item2 = this.e;
        String text = A.b.a(item2);
        if (text == null) {
            item.j(20971520L);
            return;
        }
        item.e(text);
        item.j(20971520L);
    }

    public Object invoke(Object object) {
        T2.h item = (T2.h) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
