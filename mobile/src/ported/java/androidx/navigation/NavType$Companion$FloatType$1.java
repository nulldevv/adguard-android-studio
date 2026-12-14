package androidx.navigation;

/** NavType.kt */
public final class NavType$Companion$FloatType$1 extends androidx.navigation.NavType {
    public NavType$Companion$FloatType$1() {
        super(false);
    }

    public Float getTyped(android.os.Bundle bundle, String key) {
        kotlin.jvm.internal.p.g((Object) bundle, "bundle");
        kotlin.jvm.internal.p.g((Object) key, "key");
        Object object = ((android.os.BaseBundle) bundle).get(key);
        kotlin.jvm.internal.p.e(object, "null cannot be cast to non-null type kotlin.Float");
        return (Float) object;
    }

    public Object get(android.os.Bundle bundle, String text) {
        Float item = this.getTyped(bundle, text);
        return item;
    }

    public String getName() {
        return "float";
    }

    public Float parseValueTyped(String value) {
        kotlin.jvm.internal.p.g((Object) value, "value");
        float value2 = Float.parseFloat(value);
        return Float.valueOf(value2);
    }

    public Object parseValue(String text) {
        Float item = this.parseValueTyped(text);
        return item;
    }

    public void put(android.os.Bundle bundle, String key, float value) {
        kotlin.jvm.internal.p.g((Object) bundle, "bundle");
        kotlin.jvm.internal.p.g((Object) key, "key");
        bundle.putFloat(key, value);
    }

    public void put(android.os.Bundle bundle, String text, Object object) {
        Number number = (Number) object;
        float value = number.floatValue();
        this.put(bundle, text, value);
    }
}
