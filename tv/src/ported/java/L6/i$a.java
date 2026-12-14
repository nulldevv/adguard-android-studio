package L6;

/** RuntimeTypeMapper.kt */
public final class i$a extends L6.i {
    public final java.lang.reflect.Field a;

    public i$a(java.lang.reflect.Field field) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.f((Object) field, "field");
        this.a = field;
    }

    public String a() {
        StringBuilder stringBuilder = new StringBuilder();
        java.lang.reflect.Field field = this.a;
        String text = field.getName();
        kotlin.jvm.internal.p.e((Object) text, "getName(...)");
        String text2 = a7.A.b(text);
        stringBuilder.append(text2);
        stringBuilder.append("()");
        java.lang.reflect.Field field2 = this.a;
        Class type = field2.getType();
        kotlin.jvm.internal.p.e((Object) type, "getType(...)");
        String text3 = X6.d.b(type);
        stringBuilder.append(text3);
        return stringBuilder.toString();
    }

    public final java.lang.reflect.Field b() {
        return this.a;
    }
}
