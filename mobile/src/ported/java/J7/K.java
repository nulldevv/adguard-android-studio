package J7;

/** NotFoundClasses.kt */
public final class K {
    public final z8.n a;
    public final J7.H b;
    public final z8.g c;
    public final z8.g d;

    public K(z8.n storageManager, J7.H module) {
        kotlin.jvm.internal.p.g((Object) storageManager, "storageManager");
        kotlin.jvm.internal.p.g((Object) module, "module");
        this.a = storageManager;
        this.b = module;
        J7.K$d item = new J7.K$d(this);
        z8.g item2 = storageManager.h((kotlin.jvm.functions.Function1) item);
        this.c = item2;
        J7.K$c item3 = new J7.K$c(this);
        z8.g item4 = storageManager.h((kotlin.jvm.functions.Function1) item3);
        this.d = item4;
    }

    public static final J7.H a(J7.K item) {
        return item.b;
    }

    public static final z8.g b(J7.K item) {
        return item.c;
    }

    public static final z8.n c(J7.K item) {
        return item.a;
    }

    public final J7.e d(i8.b classId, java.util.List typeParametersCount) {
        kotlin.jvm.internal.p.g((Object) classId, "classId");
        kotlin.jvm.internal.p.g((Object) typeParametersCount, "typeParametersCount");
        z8.g item = this.d;
        J7.K$a item2 = new J7.K$a(classId, typeParametersCount);
        Object object = ((kotlin.jvm.functions.Function1) item).invoke((Object) item2);
        return (J7.e) object;
    }
}
