package androidx.navigation;

/** NavType.kt */
public final class NavType$Companion$ReferenceType$1 extends androidx.navigation.NavType {
    public NavType$Companion$ReferenceType$1() {
        super(false);
    }

    public Integer getTyped(android.os.Bundle bundle, String key) {
        kotlin.jvm.internal.p.g((Object) bundle, "bundle");
        kotlin.jvm.internal.p.g((Object) key, "key");
        Object object = ((android.os.BaseBundle) bundle).get(key);
        kotlin.jvm.internal.p.e(object, "null cannot be cast to non-null type kotlin.Int");
        return (Integer) object;
    }

    public Object get(android.os.Bundle bundle, String text) {
        Integer integer = this.getTyped(bundle, text);
        return integer;
    }

    public String getName() {
        return "reference";
    }

    public Integer parseValueTyped(String value) {
        kotlin.jvm.internal.p.g((Object) value, "value");
        boolean flag = N8.o.K(value, "0x", false, 2, (Object) null);
        if (!flag) {
            int value2 = Integer.parseInt(value);
            return Integer.valueOf(value2);
        }
        String text = value.substring(2);
        kotlin.jvm.internal.p.f((Object) text, "this as java.lang.String).substring(startIndex)");
        int value3 = N8.a.a(16);
        int value4 = Integer.parseInt(text, value3);
        return Integer.valueOf(value4);
    }

    public Object parseValue(String text) {
        Integer integer = this.parseValueTyped(text);
        return integer;
    }

    public void put(android.os.Bundle bundle, String key, int value) {
        kotlin.jvm.internal.p.g((Object) bundle, "bundle");
        kotlin.jvm.internal.p.g((Object) key, "key");
        ((android.os.BaseBundle) bundle).putInt(key, value);
    }

    public void put(android.os.Bundle bundle, String text, Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        this.put(bundle, text, value);
    }
}
