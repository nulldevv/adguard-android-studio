package z0;

/** Adaptation_N91.kt */
public final class a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final z0.a e;

    public a$b(z0.a item) {
        super(1);
        this.e = item;
    }

    public final String a(java.util.List serverList) {
        kotlin.jvm.internal.p.g((Object) serverList, "serverList");
        z0.a item = this.e;
        X3.c item2 = z0.a.d(item);
        z0.a$b$a item3 = new z0.a$b$a(serverList);
        return item2.d((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        String text = this.a(list);
        return text;
    }
}
