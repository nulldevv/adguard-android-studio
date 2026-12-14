package b2;

/** TvDialogDnsServersListViewModel.kt */
public final class o$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public o$a(Object object) {
        super(1, object, b2.o.class, "onNewCustomDnsServerAddedEvent", "onNewCustomDnsServerAddedEvent(Lcom/adguard/android/ui/viewmodel/tv/TvDialogAddCustomServerViewModel$NewCustomDnsServerAddedEvent;)V", 0);
    }

    public Object invoke(Object object) {
        b2.h$b item = (b2.h$b) object;
        this.t(item);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public final void t(b2.h$b p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        Object object = this.receiver;
        b2.o item = (b2.o) object;
        b2.o.d(item, p0);
    }
}
