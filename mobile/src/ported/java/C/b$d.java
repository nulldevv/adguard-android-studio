package C;

/** ExtensionDownloader.kt */
public final class b$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final C.b e;

    public b$d(C.b item) {
        super(1);
        this.e = item;
    }

    public final void a(Q3.h item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$get");
        C.b item2 = this.e;
        String text = C.b.a(item2);
        if (text == null) {
            item.j(20971520L);
            return;
        }
        item.e(text);
        item.j(20971520L);
    }

    public Object invoke(Object object) {
        Q3.h item = (Q3.h) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
