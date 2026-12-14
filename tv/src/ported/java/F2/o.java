package F2;

/** LoggerConfigurator.kt */
public class o {
    public final s3.a a;
    public final F2.f b;

    public o(s3.a storage, F2.f loggerFactory) {
        kotlin.jvm.internal.p.f((Object) storage, "storage");
        kotlin.jvm.internal.p.f((Object) loggerFactory, "loggerFactory");
        this.a = storage;
        this.b = loggerFactory;
    }

    public final void a() {
        F2.f item = this.b;
        s3.a item2 = this.a;
        java.util.List list = item.a(item2);
        F2.r item3 = F2.r.a;
        F2.o$a item4 = new F2.o$a(list);
        item3.k((kotlin.jvm.functions.Function1) item4);
    }

    public void b(F2.i logLevel) {
        kotlin.jvm.internal.p.f((Object) logLevel, "logLevel");
        F2.r item = F2.r.a;
        item.m(logLevel);
    }
}
