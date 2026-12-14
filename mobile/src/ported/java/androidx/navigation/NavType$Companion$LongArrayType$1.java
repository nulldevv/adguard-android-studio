package androidx.navigation;

/** NavType.kt */
public final class NavType$Companion$LongArrayType$1 extends androidx.navigation.NavType {
    public NavType$Companion$LongArrayType$1() {
        super(true);
    }

    public Object get(android.os.Bundle bundle, String text) {
        long[] array = this.getTyped(bundle, text);
        return array;
    }

    public long[] getTyped(android.os.Bundle bundle, String key) {
        kotlin.jvm.internal.p.g((Object) bundle, "bundle");
        kotlin.jvm.internal.p.g((Object) key, "key");
        Object object = ((android.os.BaseBundle) bundle).get(key);
        return (long[]) object;
    }

    public String getName() {
        return "long[]";
    }

    public Object parseValue(String text) {
        long[] array = this.parseValueTyped(text);
        return array;
    }

    public Object parseValue(String text, Object object) {
        long[] array = (long[]) object;
        long[] array2 = this.parseValue(text, array);
        return array2;
    }

    public long[] parseValueTyped(String value) {
        kotlin.jvm.internal.p.g((Object) value, "value");
        androidx.navigation.NavType navType = androidx.navigation.NavType.LongType;
        Object object = navType.parseValue(value);
        Number number = (Number) object;
        long value2 = number.longValue();
        long[] array = new long[1];
        array[0] = value2;
        return array;
    }

    public long[] parseValue(String value, long[] array) {
        kotlin.jvm.internal.p.g((Object) value, "value");
        if (array == null) {
            return this.parseValueTyped(value);
        }
        long[] array2 = this.parseValueTyped(value);
        long[] array3 = f7.i.s(array, array2);
        if (array3 != null) {
            return array3;
        }
        return this.parseValueTyped(value);
    }

    public void put(android.os.Bundle bundle, String text, Object object) {
        long[] array = (long[]) object;
        this.put(bundle, text, array);
    }

    public void put(android.os.Bundle bundle, String key, long[] array) {
        kotlin.jvm.internal.p.g((Object) bundle, "bundle");
        kotlin.jvm.internal.p.g((Object) key, "key");
        ((android.os.BaseBundle) bundle).putLongArray(key, array);
    }
}
