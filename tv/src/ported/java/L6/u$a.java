package L6;

/** KParameterImpl.kt */
public final class u$a implements java.lang.reflect.Type {
    public final java.lang.reflect.Type[] e;
    public final int i;

    public u$a(java.lang.reflect.Type[] types) {
        kotlin.jvm.internal.p.f((Object) types, "types");
        this.e = types;
        int value = java.util.Arrays.hashCode((Object[]) types);
        this.i = value;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof L6.u$a;
        if (!flag) {
            return false;
        }
        java.lang.reflect.Type[] array = this.e;
        L6.u$a item = (L6.u$a) object;
        java.lang.reflect.Type[] array2 = item.e;
        boolean flag2 = java.util.Arrays.equals((Object[]) array, (Object[]) array2);
        if (!flag2) {
            return false;
        }
        return true;
    }

    public String getTypeName() {
        java.lang.reflect.Type[] array = this.e;
        return n6.i.b0((Object[]) array, (CharSequence) ", ", (CharSequence) "[", (CharSequence) "]", 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 56, (Object) null);
    }

    public int hashCode() {
        return this.i;
    }

    public String toString() {
        return this.getTypeName();
    }
}
