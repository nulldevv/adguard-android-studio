package androidx.navigation;

/** NavType.kt */
public final class NavType$ParcelableType extends androidx.navigation.NavType {
    private final Class type;

    public NavType$ParcelableType(Class type) {
        super(true);
        kotlin.jvm.internal.p.g((Object) type, "type");
        Class type2 = android.os.Parcelable.class;
        boolean flag = type2.isAssignableFrom(type);
        if (flag) {
            this.type = type;
            return;
        }
        Class type3 = java.io.Serializable.class;
        boolean flag2 = type3.isAssignableFrom(type);
        if (!flag2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((Object) type);
            stringBuilder.append(" does not implement Parcelable or Serializable.");
            String text = stringBuilder.toString();
            String text2 = text.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
            throw illegalArgumentException;
        }
        this.type = type;
    }

    public boolean equals(Object object) {
        if (this != object) {
            if (object == null) {
                return false;
            }
            Class type = object.getClass();
            Class type2 = androidx.navigation.NavType$ParcelableType.class;
            boolean flag = kotlin.jvm.internal.p.b((Object) type2, (Object) type);
            if (flag) {
                androidx.navigation.NavType$ParcelableType parcelableType = (androidx.navigation.NavType$ParcelableType) object;
                Class type3 = this.type;
                Class type4 = parcelableType.type;
                return kotlin.jvm.internal.p.b((Object) type3, (Object) type4);
            }
            return false;
        }
        return true;
    }

    public Object get(android.os.Bundle bundle, String key) {
        kotlin.jvm.internal.p.g((Object) bundle, "bundle");
        kotlin.jvm.internal.p.g((Object) key, "key");
        return ((android.os.BaseBundle) bundle).get(key);
    }

    public String getName() {
        Class type2 = this.type;
        String text = type2.getName();
        kotlin.jvm.internal.p.f((Object) text, "type.name");
        return text;
    }

    public int hashCode() {
        Class type2 = this.type;
        return type2.hashCode();
    }

    public Object parseValue(String value) {
        kotlin.jvm.internal.p.g((Object) value, "value");
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Parcelables don\'t support default values.");
        throw unsupportedOperationException;
    }

    public void put(android.os.Bundle bundle, String key, Object object) {
        kotlin.jvm.internal.p.g((Object) bundle, "bundle");
        kotlin.jvm.internal.p.g((Object) key, "key");
        Class type2 = this.type;
        type2.cast(object);
        if (object == null) {
            android.os.Parcelable parcelable = (android.os.Parcelable) object;
            bundle.putParcelable(key, parcelable);
            return;
        }
        boolean flag = object instanceof android.os.Parcelable;
        if (!flag) {
            boolean flag2 = object instanceof java.io.Serializable;
            if (!flag2) {
                return;
            }
            java.io.Serializable serializable = (java.io.Serializable) object;
            bundle.putSerializable(key, serializable);
            return;
        }
        android.os.Parcelable parcelable2 = (android.os.Parcelable) object;
        bundle.putParcelable(key, parcelable2);
    }
}
