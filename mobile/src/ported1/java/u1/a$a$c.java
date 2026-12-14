package u1;

/** CloseSystemDialogsReceiver.kt */
public final class a$a$c extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public a$a$c(Object object) {
        super(1, object, u1.a$a.class, "onPackageEvent", "onPackageEvent(Lcom/adguard/android/receiver/PackageReceiver$PackageEvent;)V", 0);
    }

    public final void b(u1.d$b p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        u1.a$a item = (u1.a$a) object;
        u1.a$a.a(item, p0);
    }

    public Object invoke(Object object) {
        u1.d$b item = (u1.d$b) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
