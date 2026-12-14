package R6;

/** NotFoundClasses.kt */
public final class K {
    public final H7.n a;
    public final R6.H b;
    public final H7.g c;
    public final H7.g d;

    public K(H7.n storageManager, R6.H module) {
        kotlin.jvm.internal.p.f((Object) storageManager, "storageManager");
        kotlin.jvm.internal.p.f((Object) module, "module");
        this.a = storageManager;
        this.b = module;
        R6.K$d item = new R6.K$d(this);
        H7.g item2 = storageManager.g((kotlin.jvm.functions.Function1) item);
        this.c = item2;
        R6.K$c item3 = new R6.K$c(this);
        H7.g item4 = storageManager.g((kotlin.jvm.functions.Function1) item3);
        this.d = item4;
    }

    public static final R6.H a(R6.K item) {
        return item.b;
    }

    public static final H7.g b(R6.K item) {
        return item.c;
    }

    public static final H7.n c(R6.K item) {
        return item.a;
    }

    public final R6.e d(q7.b classId, java.util.List typeParametersCount) {
        kotlin.jvm.internal.p.f((Object) classId, "classId");
        kotlin.jvm.internal.p.f((Object) typeParametersCount, "typeParametersCount");
        H7.g item = this.d;
        R6.K$a item2 = new R6.K$a(classId, typeParametersCount);
        Object object = ((kotlin.jvm.functions.Function1) item).invoke((Object) item2);
        return (R6.e) object;
    }
}
