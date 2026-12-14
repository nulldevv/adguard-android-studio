package l1;

/** CloseSystemDialogsReceiver.kt */
public final class a$a$c extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public a$a$c(Object object) {
        super(1, object, l1.a$a.class, "onPackageEvent", "onPackageEvent(Lcom/adguard/android/receiver/PackageReceiver$PackageEvent;)V", 0);
    }

    public Object invoke(Object object) {
        l1.d$b item = (l1.d$b) object;
        this.t(item);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public final void t(l1.d$b p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        Object object = this.receiver;
        l1.a$a item = (l1.a$a) object;
        l1.a$a.a(item, p0);
    }
}
