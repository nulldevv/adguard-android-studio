package androidx.navigation;

/** NavType.kt */
public final class NavType$Companion$StringType$1 extends androidx.navigation.NavType {
    public NavType$Companion$StringType$1() {
        super(true);
    }

    public Object get(android.os.Bundle bundle, String text) {
        String text2 = this.getTyped(bundle, text);
        return text2;
    }

    public String getTyped(android.os.Bundle bundle, String key) {
        kotlin.jvm.internal.p.g((Object) bundle, "bundle");
        kotlin.jvm.internal.p.g((Object) key, "key");
        Object object = ((android.os.BaseBundle) bundle).get(key);
        return (String) object;
    }

    public String getName() {
        return "string";
    }

    public Object parseValue(String text) {
        String text2 = this.parseValueTyped(text);
        return text2;
    }

    public String parseValueTyped(String value) {
        kotlin.jvm.internal.p.g((Object) value, "value");
        boolean flag = kotlin.jvm.internal.p.b((Object) value, (Object) "null");
        if (!flag) {
            return value;
        }
        return null;
    }

    public void put(android.os.Bundle bundle, String text, Object object) {
        String text2 = (String) object;
        this.put(bundle, text, text2);
    }

    public void put(android.os.Bundle bundle, String key, String text) {
        kotlin.jvm.internal.p.g((Object) bundle, "bundle");
        kotlin.jvm.internal.p.g((Object) key, "key");
        ((android.os.BaseBundle) bundle).putString(key, text);
    }

    public String serializeAsValue(Object object) {
        String text = (String) object;
        return this.serializeAsValue(text);
    }

    public String serializeAsValue(String text) {
        if (text == null) {
            if (0 != 0) {
                return null;
            }
            return "null";
        }
        String text2 = android.net.Uri.encode(text);
        if (text2 != null) {
            return text2;
        }
        return "null";
    }
}
