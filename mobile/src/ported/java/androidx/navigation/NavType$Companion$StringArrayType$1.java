package androidx.navigation;

/** NavType.kt */
public final class NavType$Companion$StringArrayType$1 extends androidx.navigation.NavType {
    public NavType$Companion$StringArrayType$1() {
        super(true);
    }

    public Object get(android.os.Bundle bundle, String text) {
        String[] array = this.getTyped(bundle, text);
        return array;
    }

    public String[] getTyped(android.os.Bundle bundle, String key) {
        kotlin.jvm.internal.p.g((Object) bundle, "bundle");
        kotlin.jvm.internal.p.g((Object) key, "key");
        Object object = ((android.os.BaseBundle) bundle).get(key);
        return (String[]) object;
    }

    public String getName() {
        return "string[]";
    }

    public Object parseValue(String text) {
        String[] array = this.parseValueTyped(text);
        return array;
    }

    public Object parseValue(String text, Object object) {
        String[] array = (String[]) object;
        String[] array2 = this.parseValue(text, array);
        return array2;
    }

    public String[] parseValueTyped(String value) {
        kotlin.jvm.internal.p.g((Object) value, "value");
        String[] array = new String[] {value};
        return array;
    }

    public String[] parseValue(String value, String[] array) {
        kotlin.jvm.internal.p.g((Object) value, "value");
        if (array == null) {
            return this.parseValueTyped(value);
        }
        String[] array2 = this.parseValueTyped(value);
        Object[] array3 = f7.i.t((Object[]) array, (Object[]) array2);
        String[] array4 = (String[]) array3;
        if (array4 != null) {
            return array4;
        }
        return this.parseValueTyped(value);
    }

    public void put(android.os.Bundle bundle, String text, Object object) {
        String[] array = (String[]) object;
        this.put(bundle, text, array);
    }

    public void put(android.os.Bundle bundle, String key, String[] array) {
        kotlin.jvm.internal.p.g((Object) bundle, "bundle");
        kotlin.jvm.internal.p.g((Object) key, "key");
        ((android.os.BaseBundle) bundle).putStringArray(key, array);
    }
}
