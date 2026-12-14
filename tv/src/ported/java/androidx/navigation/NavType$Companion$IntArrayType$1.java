package androidx.navigation;

/** NavType.kt */
public final class NavType$Companion$IntArrayType$1 extends androidx.navigation.NavType {
    public NavType$Companion$IntArrayType$1() {
        super(true);
    }

    public Object get(android.os.Bundle bundle, String text) {
        int[] array = this.getTyped(bundle, text);
        return array;
    }

    public int[] getTyped(android.os.Bundle bundle, String key) {
        kotlin.jvm.internal.p.f((Object) bundle, "bundle");
        kotlin.jvm.internal.p.f((Object) key, "key");
        Object object = ((android.os.BaseBundle) bundle).get(key);
        return (int[]) object;
    }

    public String getName() {
        return "integer[]";
    }

    public Object parseValue(String text) {
        int[] array = this.parseValueTyped(text);
        return array;
    }

    public Object parseValue(String text, Object object) {
        int[] array = (int[]) object;
        int[] array2 = this.parseValue(text, array);
        return array2;
    }

    public int[] parseValueTyped(String value) {
        kotlin.jvm.internal.p.f((Object) value, "value");
        androidx.navigation.NavType navType = androidx.navigation.NavType.IntType;
        Object object = navType.parseValue(value);
        Number number = (Number) object;
        int value2 = number.intValue();
        int[] array = new int[] {value2};
        return array;
    }

    public int[] parseValue(String value, int[] array) {
        kotlin.jvm.internal.p.f((Object) value, "value");
        if (array == null) {
            return this.parseValueTyped(value);
        }
        int[] array2 = this.parseValueTyped(value);
        int[] array3 = n6.i.r(array, array2);
        if (array3 != null) {
            return array3;
        }
        return this.parseValueTyped(value);
    }

    public void put(android.os.Bundle bundle, String text, Object object) {
        int[] array = (int[]) object;
        this.put(bundle, text, array);
    }

    public void put(android.os.Bundle bundle, String key, int[] array) {
        kotlin.jvm.internal.p.f((Object) bundle, "bundle");
        kotlin.jvm.internal.p.f((Object) key, "key");
        ((android.os.BaseBundle) bundle).putIntArray(key, array);
    }
}
