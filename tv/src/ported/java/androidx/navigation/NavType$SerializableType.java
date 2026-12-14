package androidx.navigation;

/** NavType.kt */
public class NavType$SerializableType extends androidx.navigation.NavType {
    private final Class type;

    public NavType$SerializableType(Class type) {
        super(true);
        kotlin.jvm.internal.p.f((Object) type, "type");
        Class type2 = java.io.Serializable.class;
        boolean flag = type2.isAssignableFrom(type);
        if (!flag) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((Object) type);
            stringBuilder.append(" does not implement Serializable.");
            String text = stringBuilder.toString();
            String text2 = text.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
            throw illegalArgumentException;
        }
        boolean flag2 = type.isEnum();
        int value = (1 ^ (flag2 ? 1 : 0));
        if (value == 0) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append((Object) type);
            stringBuilder2.append(" is an Enum. You should use EnumType instead.");
            String text3 = stringBuilder2.toString();
            String text4 = text3.toString();
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text4);
            throw illegalArgumentException2;
        }
        this.type = type;
    }

    public NavType$SerializableType(boolean flag, Class type) {
        super(flag);
        kotlin.jvm.internal.p.f((Object) type, "type");
        Class type2 = java.io.Serializable.class;
        boolean flag2 = type2.isAssignableFrom(type);
        if (!flag2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((Object) type);
            stringBuilder.append(" does not implement Serializable.");
            String text = stringBuilder.toString();
            String text2 = text.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
            throw illegalArgumentException;
        }
        this.type = type;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof androidx.navigation.NavType$SerializableType;
            if (flag) {
                Class type2 = this.type;
                androidx.navigation.NavType$SerializableType serializableType = (androidx.navigation.NavType$SerializableType) object;
                Class type3 = serializableType.type;
                return kotlin.jvm.internal.p.a((Object) type2, (Object) type3);
            }
            return false;
        }
        return true;
    }

    public java.io.Serializable getTyped(android.os.Bundle bundle, String key) {
        kotlin.jvm.internal.p.f((Object) bundle, "bundle");
        kotlin.jvm.internal.p.f((Object) key, "key");
        Object object = ((android.os.BaseBundle) bundle).get(key);
        return (java.io.Serializable) object;
    }

    public Object get(android.os.Bundle bundle, String text) {
        java.io.Serializable serializable = this.getTyped(bundle, text);
        return serializable;
    }

    public String getName() {
        Class type2 = this.type;
        String text = type2.getName();
        kotlin.jvm.internal.p.e((Object) text, "type.name");
        return text;
    }

    public int hashCode() {
        Class type2 = this.type;
        return type2.hashCode();
    }

    public java.io.Serializable parseValueTyped(String value) {
        kotlin.jvm.internal.p.f((Object) value, "value");
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Serializables don\'t support default values.");
        throw unsupportedOperationException;
    }

    public Object parseValue(String text) {
        java.io.Serializable serializable = this.parseValueTyped(text);
        return serializable;
    }

    public void put(android.os.Bundle bundle, String key, java.io.Serializable value) {
        kotlin.jvm.internal.p.f((Object) bundle, "bundle");
        kotlin.jvm.internal.p.f((Object) key, "key");
        kotlin.jvm.internal.p.f((Object) value, "value");
        Class type2 = this.type;
        type2.cast((Object) value);
        bundle.putSerializable(key, value);
    }

    public void put(android.os.Bundle bundle, String text, Object object) {
        java.io.Serializable serializable = (java.io.Serializable) object;
        this.put(bundle, text, serializable);
    }
}
