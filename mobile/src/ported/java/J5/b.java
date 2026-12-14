package J5;

/** StateBoxBuilder.kt */
public final class b {
    public final Object a;
    public java.util.HashMap b;

    public b(Object bundle) {
        kotlin.jvm.internal.p.g(bundle, "bundle");
        this.a = bundle;
        java.util.HashMap hashMap = new java.util.HashMap();
        this.b = hashMap;
    }

    public final J5.b a(u3.c state, kotlin.jvm.functions.Function1 action) {
        kotlin.jvm.internal.p.g((Object) state, "state");
        kotlin.jvm.internal.p.g((Object) action, "action");
        java.util.HashMap hashMap = this.b;
        ((java.util.Map) hashMap).put((Object) state, (Object) action);
        return this;
    }

    public final J5.a b() {
        Object object = this.a;
        java.util.HashMap hashMap = this.b;
        return new J5.a((u3.c) null, object, (java.util.Map) hashMap);
    }

    public final J5.a c(u3.c item) {
        Object object = this.a;
        java.util.HashMap hashMap = this.b;
        return new J5.a(item, object, (java.util.Map) hashMap);
    }
}
