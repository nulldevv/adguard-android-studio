package M;

/** ImportAssistantImpl.kt */
public final class f$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final M.f e;

    public f$c(M.f item) {
        super(1);
        this.e = item;
    }

    public final java.util.List a(String json) {
        kotlin.jvm.internal.p.g((Object) json, "json");
        M.f item = this.e;
        X3.c item2 = M.f.c(item);
        M.f$c$a item3 = M.f$c$a.e;
        Object object = item2.a(json, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        java.util.List list = this.a(text);
        return list;
    }
}
