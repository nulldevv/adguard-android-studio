package I6;

/** TypesJVM.kt */
public final class a implements java.lang.reflect.GenericArrayType, java.lang.reflect.Type {
    public final java.lang.reflect.Type e;

    public a(java.lang.reflect.Type elementType) {
        kotlin.jvm.internal.p.f((Object) elementType, "elementType");
        this.e = elementType;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof java.lang.reflect.GenericArrayType;
        if (!flag) {
            return false;
        }
        java.lang.reflect.Type type = this.getGenericComponentType();
        java.lang.reflect.GenericArrayType genericArrayType = (java.lang.reflect.GenericArrayType) object;
        java.lang.reflect.Type type2 = genericArrayType.getGenericComponentType();
        boolean flag2 = kotlin.jvm.internal.p.a((Object) type, (Object) type2);
        if (!flag2) {
            return false;
        }
        return true;
    }

    public java.lang.reflect.Type getGenericComponentType() {
        return this.e;
    }

    public String getTypeName() {
        StringBuilder stringBuilder = new StringBuilder();
        java.lang.reflect.Type type = this.e;
        String text = I6.u.b(type);
        stringBuilder.append(text);
        stringBuilder.append("[]");
        return stringBuilder.toString();
    }

    public int hashCode() {
        java.lang.reflect.Type type = this.getGenericComponentType();
        return type.hashCode();
    }

    public String toString() {
        return this.getTypeName();
    }
}
