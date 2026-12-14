package androidx.navigation;

/** NavType.kt */
public final class NavType$Companion$LongType$1 extends androidx.navigation.NavType {
    public NavType$Companion$LongType$1() {
        super(false);
    }

    public Long getTyped(android.os.Bundle bundle, String key) {
        kotlin.jvm.internal.p.f((Object) bundle, "bundle");
        kotlin.jvm.internal.p.f((Object) key, "key");
        Object object = ((android.os.BaseBundle) bundle).get(key);
        kotlin.jvm.internal.p.d(object, "null cannot be cast to non-null type kotlin.Long");
        return (Long) object;
    }

    public Object get(android.os.Bundle bundle, String text) {
        Long item = this.getTyped(bundle, text);
        return item;
    }

    public String getName() {
        return "long";
    }

    public Long parseValueTyped(String value) {
        kotlin.jvm.internal.p.f((Object) value, "value");
        boolean flag = V7.o.w(value, "L", false, 2, (Object) null);
        if (!flag) {
            boolean flag2 = V7.o.K(value, "0x", false, 2, (Object) null);
            if (!flag2) {
                long value2 = Long.parseLong(value);
                return Long.valueOf(value2);
            }
            String text = value.substring(2);
            kotlin.jvm.internal.p.e((Object) text, "this as java.lang.String).substring(startIndex)");
            int value3 = V7.a.a(16);
            long value4 = Long.parseLong(text, value3);
            return Long.valueOf(value4);
        }
        int value5 = value.length();
        int value6 = (value5 + -1);
        String text2 = value.substring(0, value6);
        kotlin.jvm.internal.p.e((Object) text2, "this as java.lang.String\u2026ing(startIndex, endIndex)");
        boolean flag3 = V7.o.K(value, "0x", false, 2, (Object) null);
        if (!flag3) {
            long value7 = Long.parseLong(text2);
            return Long.valueOf(value7);
        }
        String text3 = text2.substring(2);
        kotlin.jvm.internal.p.e((Object) text3, "this as java.lang.String).substring(startIndex)");
        int value8 = V7.a.a(16);
        long value9 = Long.parseLong(text3, value8);
        return Long.valueOf(value9);
    }

    public Object parseValue(String text) {
        Long item = this.parseValueTyped(text);
        return item;
    }

    public void put(android.os.Bundle bundle, String key, long value) {
        kotlin.jvm.internal.p.f((Object) bundle, "bundle");
        kotlin.jvm.internal.p.f((Object) key, "key");
        ((android.os.BaseBundle) bundle).putLong(key, value);
    }

    public void put(android.os.Bundle bundle, String text, Object object) {
        Number number = (Number) object;
        long value = number.longValue();
        this.put(bundle, text, value);
    }
}
