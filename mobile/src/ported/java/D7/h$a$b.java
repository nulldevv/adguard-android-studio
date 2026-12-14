package D7;

/** Comparisons.kt */
public final class h$a$b implements java.util.Comparator {
    public h$a$b() {}

    public final int compare(Object object, Object object2) {
        java.lang.reflect.Method method = (java.lang.reflect.Method) object;
        String text = method.getName();
        java.lang.reflect.Method method2 = (java.lang.reflect.Method) object2;
        String text2 = method2.getName();
        return i7.a.d((Comparable) text, (Comparable) text2);
    }
}
