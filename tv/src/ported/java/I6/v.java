package I6;

/** TypesJVM.kt */
public final class v implements java.lang.reflect.WildcardType, java.lang.reflect.Type {
    public static final I6.v$a j;
    public static final I6.v k;
    public final java.lang.reflect.Type e;
    public final java.lang.reflect.Type i;

    static {
        I6.v$a item = new I6.v$a((kotlin.jvm.internal.h) null);
        j = item;
        I6.v item2 = new I6.v((java.lang.reflect.Type) null, (java.lang.reflect.Type) null);
        k = item2;
    }

    public v(java.lang.reflect.Type type, java.lang.reflect.Type type2) {
        this.e = type;
        this.i = type2;
    }

    public static final I6.v a() {
        return I6.v.k;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof java.lang.reflect.WildcardType;
        if (!flag) {
            return false;
        }
        java.lang.reflect.Type[] array = this.getUpperBounds();
        java.lang.reflect.WildcardType wildcardType = (java.lang.reflect.WildcardType) object;
        java.lang.reflect.Type[] array2 = wildcardType.getUpperBounds();
        boolean flag2 = java.util.Arrays.equals((Object[]) array, (Object[]) array2);
        if (!flag2) {
            return false;
        }
        java.lang.reflect.Type[] array3 = this.getLowerBounds();
        java.lang.reflect.Type[] array4 = wildcardType.getLowerBounds();
        boolean flag3 = java.util.Arrays.equals((Object[]) array3, (Object[]) array4);
        if (!flag3) {
            return false;
        }
        return true;
    }

    public java.lang.reflect.Type[] getLowerBounds() {
        java.lang.reflect.Type type = this.i;
        if (type != null) {
            java.lang.reflect.Type[] array = new java.lang.reflect.Type[1];
            array[0] = type;
            return array;
        }
        java.lang.reflect.Type[] array2 = new java.lang.reflect.Type[0];
        return array2;
    }

    public String getTypeName() {
        java.lang.reflect.Type type = this.i;
        if (type == null) {
            java.lang.reflect.Type type2 = this.e;
            if (type2 == null) {
                return "?";
            }
            Class type3 = Object.class;
            boolean flag = kotlin.jvm.internal.p.a((Object) type2, (Object) type3);
            if (flag) {
                return "?";
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("? extends ");
            java.lang.reflect.Type type4 = this.e;
            String text = I6.u.b(type4);
            stringBuilder.append(text);
            String text2 = stringBuilder.toString();
            return text2;
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("? super ");
        java.lang.reflect.Type type5 = this.i;
        String text3 = I6.u.b(type5);
        stringBuilder2.append(text3);
        String text4 = stringBuilder2.toString();
        return text4;
    }

    public java.lang.reflect.Type[] getUpperBounds() {
        java.lang.reflect.Type type = this.e;
        if (type != null) {
            java.lang.reflect.Type[] array = new java.lang.reflect.Type[1];
            array[0] = type;
            return array;
        }
        Class type2 = Object.class;
        java.lang.reflect.Type[] array2 = new java.lang.reflect.Type[1];
        array2[0] = type2;
        return array2;
    }

    public int hashCode() {
        java.lang.reflect.Type[] array = this.getUpperBounds();
        int value = java.util.Arrays.hashCode((Object[]) array);
        java.lang.reflect.Type[] array2 = this.getLowerBounds();
        int value2 = java.util.Arrays.hashCode((Object[]) array2);
        return (value ^ value2);
    }

    public String toString() {
        return this.getTypeName();
    }
}
