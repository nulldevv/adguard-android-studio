package y2;

/** DIDependencyBundle.kt */
public final class e {
    public final java.util.HashMap a;

    public e() {
        java.util.HashMap hashMap = new java.util.HashMap();
        this.a = hashMap;
    }

    public final void a(Object type, B6.a block) {
        kotlin.jvm.internal.p.f(type, "type");
        kotlin.jvm.internal.p.f((Object) block, "block");
        y2.d item = y2.d.a;
        y2.h item2 = item.d();
        kotlin.jvm.functions.Function1 function1 = item2.b();
        Object object = function1.invoke(type);
        Number number = (Number) object;
        int value = number.intValue();
        Integer integer = Integer.valueOf(value);
        java.util.HashMap hashMap = this.a;
        ((java.util.Map) hashMap).put((Object) integer, (Object) block);
    }

    public final Object b(Object type, String text) {
        kotlin.jvm.internal.p.f(type, "type");
        y2.d item = y2.d.a;
        return item.f(type, text);
    }

    public final java.util.HashMap c() {
        return this.a;
    }
}
