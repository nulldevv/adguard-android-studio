package E;

/** FilterAppsHandler.kt */
public final class b$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;

    public b$d(String text) {
        super(1);
        this.e = text;
    }

    public final java.util.Set a(java.util.Set set) {
        if (set == null) {
            return null;
        }
        String text = this.e;
        java.util.Set set2 = n6.V.k(set, (Object) text);
        if (set2 == null) {
            return null;
        }
        boolean flag = ((java.util.Collection) set2).isEmpty();
        if (!flag) {
            return set2;
        }
        return null;
    }

    public Object invoke(Object object) {
        java.util.Set set = (java.util.Set) object;
        java.util.Set set2 = this.a(set);
        return set2;
    }
}
