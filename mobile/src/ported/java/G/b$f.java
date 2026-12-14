package G;

/** FilterAppsHandler.kt */
public final class b$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.util.Set e;

    public b$f(java.util.Set set) {
        super(1);
        this.e = set;
    }

    public final java.util.Set a(java.util.Set set) {
        if (set == null) {
            return null;
        }
        java.util.Set set2 = this.e;
        java.util.Set set3 = f7.q.q0((Iterable) set, (Iterable) set2);
        if (set3 == null) {
            return null;
        }
        boolean flag = ((java.util.Collection) set3).isEmpty();
        if (!flag) {
            return set3;
        }
        return null;
    }

    public Object invoke(Object object) {
        java.util.Set set = (java.util.Set) object;
        java.util.Set set2 = this.a(set);
        return set2;
    }
}
