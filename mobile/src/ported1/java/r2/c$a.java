package r2;

/** SearchQueryNormalization.kt */
public final class c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final kotlin.jvm.functions.Function2 e;

    public c$a(kotlin.jvm.functions.Function2 function2) {
        super(2);
        this.e = function2;
    }

    public final Boolean a(N4.S item, String query) {
        kotlin.jvm.internal.p.g((Object) item, "$this$filter");
        kotlin.jvm.internal.p.g((Object) query, "query");
        kotlin.jvm.functions.Function2 function2 = this.e;
        String text = r2.c.b(query);
        Object object = function2.invoke((Object) item, (Object) text);
        return (Boolean) object;
    }

    public Object invoke(Object object, Object object2) {
        N4.S item = (N4.S) object;
        String text = (String) object2;
        Boolean item2 = this.a(item, text);
        return item2;
    }
}
