package A1;

/** FilteringLogStorageImpl.kt */
public final class d$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final A1.d e;

    public d$f(A1.d item) {
        super(1);
        this.e = item;
    }

    public final String a(java.util.Set eventSet) {
        kotlin.jvm.internal.p.g((Object) eventSet, "eventSet");
        A1.d item = this.e;
        X3.c item2 = A1.d.a(item);
        A1.d$f$a item3 = new A1.d$f$a(eventSet);
        return item2.d((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        java.util.Set set = (java.util.Set) object;
        String text = this.a(set);
        return text;
    }
}
