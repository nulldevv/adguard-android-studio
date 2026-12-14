package D7;

/** RuntimeTypeMapper.kt */
public final class i$a extends D7.i {
    public final java.lang.reflect.Field a;

    public i$a(java.lang.reflect.Field field) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) field, "field");
        this.a = field;
    }

    public String a() {
        StringBuilder stringBuilder = new StringBuilder();
        java.lang.reflect.Field field = this.a;
        String text = field.getName();
        kotlin.jvm.internal.p.f((Object) text, "getName(...)");
        String text2 = S7.A.b(text);
        stringBuilder.append(text2);
        stringBuilder.append("()");
        java.lang.reflect.Field field2 = this.a;
        Class type = field2.getType();
        kotlin.jvm.internal.p.f((Object) type, "getType(...)");
        String text3 = P7.d.b(type);
        stringBuilder.append(text3);
        return stringBuilder.toString();
    }

    public final java.lang.reflect.Field b() {
        return this.a;
    }
}
