package androidx.navigation;

/** NavType.kt */
public final class NavType$Companion$FloatArrayType$1 extends androidx.navigation.NavType {
    public NavType$Companion$FloatArrayType$1() {
        super(true);
    }

    public Object get(android.os.Bundle bundle, String text) {
        float[] array = this.getTyped(bundle, text);
        return array;
    }

    public float[] getTyped(android.os.Bundle bundle, String key) {
        kotlin.jvm.internal.p.f((Object) bundle, "bundle");
        kotlin.jvm.internal.p.f((Object) key, "key");
        Object object = ((android.os.BaseBundle) bundle).get(key);
        return (float[]) object;
    }

    public String getName() {
        return "float[]";
    }

    public Object parseValue(String text) {
        float[] array = this.parseValueTyped(text);
        return array;
    }

    public Object parseValue(String text, Object object) {
        float[] array = (float[]) object;
        float[] array2 = this.parseValue(text, array);
        return array2;
    }

    public float[] parseValueTyped(String value) {
        kotlin.jvm.internal.p.f((Object) value, "value");
        androidx.navigation.NavType navType = androidx.navigation.NavType.FloatType;
        Object object = navType.parseValue(value);
        Number number = (Number) object;
        float value2 = number.floatValue();
        float[] array = new float[1];
        array[0] = value2;
        return array;
    }

    public float[] parseValue(String value, float[] array) {
        kotlin.jvm.internal.p.f((Object) value, "value");
        if (array == null) {
            return this.parseValueTyped(value);
        }
        float[] array2 = this.parseValueTyped(value);
        float[] array3 = n6.i.q(array, array2);
        if (array3 != null) {
            return array3;
        }
        return this.parseValueTyped(value);
    }

    public void put(android.os.Bundle bundle, String text, Object object) {
        float[] array = (float[]) object;
        this.put(bundle, text, array);
    }

    public void put(android.os.Bundle bundle, String key, float[] array) {
        kotlin.jvm.internal.p.f((Object) bundle, "bundle");
        kotlin.jvm.internal.p.f((Object) key, "key");
        bundle.putFloatArray(key, array);
    }
}
