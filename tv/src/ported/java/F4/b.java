package F4;

/** StateBoxBuilder.kt */
public final class b {
    public final Object a;
    public java.util.HashMap b;

    public b(Object bundle) {
        kotlin.jvm.internal.p.f(bundle, "bundle");
        this.a = bundle;
        java.util.HashMap hashMap = new java.util.HashMap();
        this.b = hashMap;
    }

    public final F4.b a(x2.c state, kotlin.jvm.functions.Function1 action) {
        kotlin.jvm.internal.p.f((Object) state, "state");
        kotlin.jvm.internal.p.f((Object) action, "action");
        java.util.HashMap hashMap = this.b;
        ((java.util.Map) hashMap).put((Object) state, (Object) action);
        return this;
    }

    public final F4.a b() {
        Object object = this.a;
        java.util.HashMap hashMap = this.b;
        return new F4.a((x2.c) null, object, (java.util.Map) hashMap);
    }

    public final F4.a c(x2.c item) {
        Object object = this.a;
        java.util.HashMap hashMap = this.b;
        return new F4.a(item, object, (java.util.Map) hashMap);
    }
}
