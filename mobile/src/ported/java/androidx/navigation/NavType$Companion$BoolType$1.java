package androidx.navigation;

/** NavType.kt */
public final class NavType$Companion$BoolType$1 extends androidx.navigation.NavType {
    public NavType$Companion$BoolType$1() {
        super(false);
    }

    public Boolean getTyped(android.os.Bundle bundle, String key) {
        kotlin.jvm.internal.p.g((Object) bundle, "bundle");
        kotlin.jvm.internal.p.g((Object) key, "key");
        Object object = ((android.os.BaseBundle) bundle).get(key);
        return (Boolean) object;
    }

    public Object get(android.os.Bundle bundle, String text) {
        Boolean item = this.getTyped(bundle, text);
        return item;
    }

    public String getName() {
        return "boolean";
    }

    public Boolean parseValueTyped(String value) {
        kotlin.jvm.internal.p.g((Object) value, "value");
        boolean flag = kotlin.jvm.internal.p.b((Object) value, (Object) "true");
        if (!flag) {
            boolean flag2 = kotlin.jvm.internal.p.b((Object) value, (Object) "false");
            if (!flag2) {
                IllegalArgumentException illegalArgumentException = new IllegalArgumentException("A boolean NavType only accepts \"true\" or \"false\" values.");
                throw illegalArgumentException;
            }
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object parseValue(String text) {
        Boolean item = this.parseValueTyped(text);
        return item;
    }

    public void put(android.os.Bundle bundle, String text, Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.put(bundle, text, flag);
    }

    public void put(android.os.Bundle bundle, String key, boolean flag) {
        kotlin.jvm.internal.p.g((Object) bundle, "bundle");
        kotlin.jvm.internal.p.g((Object) key, "key");
        ((android.os.BaseBundle) bundle).putBoolean(key, flag);
    }
}
