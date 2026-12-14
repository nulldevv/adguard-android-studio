package v3;

/** DIDependencyBundle.kt */
public final class e {
    public final java.util.HashMap a;

    public e() {
        java.util.HashMap hashMap = new java.util.HashMap();
        this.a = hashMap;
    }

    public static Object c(v3.e item, Object object, String text, int value, Object object2) {
        int value2 = (value & 2);
        if (value2 == 0) {
            return item.b(object, text);
        }
        return item.b(object, (String) null);
    }

    public final void a(Object type, t7.a block) {
        kotlin.jvm.internal.p.g(type, "type");
        kotlin.jvm.internal.p.g((Object) block, "block");
        v3.d item = v3.d.a;
        v3.h item2 = item.d();
        kotlin.jvm.functions.Function1 function1 = item2.b();
        Object object = function1.invoke(type);
        Number number = (Number) object;
        int value = number.intValue();
        Integer integer = Integer.valueOf(value);
        java.util.HashMap hashMap = this.a;
        ((java.util.Map) hashMap).put((Object) integer, (Object) block);
    }

    public final Object b(Object type, String text) {
        kotlin.jvm.internal.p.g(type, "type");
        v3.d item = v3.d.a;
        return item.f(type, text);
    }

    public final java.util.HashMap d() {
        return this.a;
    }
}
