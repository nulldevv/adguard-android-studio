package s;

/** ConflictCaseManagerImpl.kt */
public final class c$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public c$b(Object object) {
        super(1, object, s.c.class, "onProtectionStateChanged", "onProtectionStateChanged(Lcom/adguard/android/management/protection/StateInfo;)V", 0);
    }

    public final void b(T0.i p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        s.c item = (s.c) object;
        s.c.fa(item, p0);
    }

    public Object invoke(Object object) {
        T0.i item = (T0.i) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
