package lowered.k8;

/** LazyField.java (k8.l) */
public final class LazyField {
    /** Lk8/q; */
    public Object e;

    /** e()Lk8/q; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k8.LazyField) self).e;
        o0 = ((api.k8.LazyFieldLite) self).c(o0);
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.k8.LazyField) self).e();
        iA1 = ((api.java.lang.Object) o0).$equals(arg1);
        return iA1;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.k8.LazyField) self).e();
        i0 = ((api.java.lang.Object) o0).$hashCode();
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.k8.LazyField) self).e();
        o0 = ((api.java.lang.Object) o0).$toString();
        return o0;
    }
}
