package androidx.navigation;

/** NavType.kt */
public final class NavType$Companion$BoolArrayType$1 extends androidx.navigation.NavType {
    public NavType$Companion$BoolArrayType$1() {
        super(true);
    }

    public Object get(android.os.Bundle bundle, String text) {
        boolean[] array = this.getTyped(bundle, text);
        return array;
    }

    public boolean[] getTyped(android.os.Bundle bundle, String key) {
        kotlin.jvm.internal.p.f((Object) bundle, "bundle");
        kotlin.jvm.internal.p.f((Object) key, "key");
        Object object = ((android.os.BaseBundle) bundle).get(key);
        return (boolean[]) object;
    }

    public String getName() {
        return "boolean[]";
    }

    public Object parseValue(String text) {
        boolean[] array = this.parseValueTyped(text);
        return array;
    }

    public Object parseValue(String text, Object object) {
        boolean[] array = (boolean[]) object;
        boolean[] array2 = this.parseValue(text, array);
        return array2;
    }

    public boolean[] parseValueTyped(String value) {
        kotlin.jvm.internal.p.f((Object) value, "value");
        androidx.navigation.NavType navType = androidx.navigation.NavType.BoolType;
        Object object = navType.parseValue(value);
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        boolean[] array = new boolean[1];
        array[0] = flag;
        return array;
    }

    public boolean[] parseValue(String value, boolean[] array) {
        kotlin.jvm.internal.p.f((Object) value, "value");
        if (array == null) {
            return this.parseValueTyped(value);
        }
        boolean[] array2 = this.parseValueTyped(value);
        boolean[] array3 = n6.i.u(array, array2);
        if (array3 != null) {
            return array3;
        }
        return this.parseValueTyped(value);
    }

    public void put(android.os.Bundle bundle, String text, Object object) {
        boolean[] array = (boolean[]) object;
        this.put(bundle, text, array);
    }

    public void put(android.os.Bundle bundle, String key, boolean[] array) {
        kotlin.jvm.internal.p.f((Object) bundle, "bundle");
        kotlin.jvm.internal.p.f((Object) key, "key");
        ((android.os.BaseBundle) bundle).putBooleanArray(key, array);
    }
}
