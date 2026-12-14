package C3;

/** LoggerConfigurator.kt */
public class o {
    public final p4.a a;
    public final C3.f b;

    public o(p4.a storage, C3.f loggerFactory) {
        kotlin.jvm.internal.p.g((Object) storage, "storage");
        kotlin.jvm.internal.p.g((Object) loggerFactory, "loggerFactory");
        this.a = storage;
        this.b = loggerFactory;
    }

    public final void a() {
        C3.f item = this.b;
        p4.a item2 = this.a;
        java.util.List list = item.a(item2);
        C3.r item3 = C3.r.a;
        C3.o$a item4 = new C3.o$a(list);
        item3.k((kotlin.jvm.functions.Function1) item4);
    }

    public void b(C3.i logLevel) {
        kotlin.jvm.internal.p.g((Object) logLevel, "logLevel");
        C3.r item = C3.r.a;
        item.m(logLevel);
    }
}
