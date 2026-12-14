package I7;

/** JvmBuiltIns.kt */
public final class f extends G7.h {
    public static final A7.k[] k;
    public final I7.f$a h;
    public t7.a i;
    public final z8.i j;

    static {
        Class type = I7.f.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        kotlin.jvm.internal.B item = new kotlin.jvm.internal.B((A7.e) kClass, "customizer", "getCustomizer()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer;");
        A7.m item2 = kotlin.jvm.internal.H.h((kotlin.jvm.internal.A) item);
        A7.k[] array = new A7.k[1];
        array[0] = item2;
        k = array;
    }

    public f(z8.n storageManager, I7.f$a kind) {
        super(storageManager);
        kotlin.jvm.internal.p.g((Object) storageManager, "storageManager");
        kotlin.jvm.internal.p.g((Object) kind, "kind");
        this.h = kind;
        I7.f$d item = new I7.f$d(this, storageManager);
        z8.i item2 = storageManager.f((t7.a) item);
        this.j = item2;
        int[] array = I7.f$c.a;
        int value = ((Enum) kind).ordinal();
        int value2 = array[value];
        if (value2 == 2) {
            this.f(false);
            return;
        }
        if (value2 == 3) {
            this.f(true);
            return;
        }
    }

    public static final t7.a F0(I7.f item) {
        return item.i;
    }

    public static final void G0(I7.f item, t7.a item2) {
        item.i = item2;
    }

    public java.util.List H0() {
        Iterable iterable = super.v();
        kotlin.jvm.internal.p.f((Object) iterable, "getClassDescriptorFactories(...)");
        z8.n item = this.U();
        kotlin.jvm.internal.p.f((Object) item, "getStorageManager(...)");
        M7.x item2 = this.r();
        kotlin.jvm.internal.p.f((Object) item2, "getBuiltInsModule(...)");
        I7.e item3 = new I7.e(item, (J7.H) item2, (kotlin.jvm.functions.Function1) null, 4, (kotlin.jvm.internal.h) null);
        return f7.q.G0(iterable, (Object) item3);
    }

    public final I7.i I0() {
        z8.i item = this.j;
        A7.k[] array = I7.f.k;
        A7.k item2 = array[0];
        Object object = z8.m.a(item, (Object) this, item2);
        return (I7.i) object;
    }

    public final void J0(J7.H moduleDescriptor, boolean flag) {
        kotlin.jvm.internal.p.g((Object) moduleDescriptor, "moduleDescriptor");
        I7.f$e item = new I7.f$e(moduleDescriptor, flag);
        this.K0((t7.a) item);
    }

    public final void K0(t7.a computation) {
        kotlin.jvm.internal.p.g((Object) computation, "computation");
        this.i = computation;
    }

    public L7.c M() {
        I7.i item = this.I0();
        return item;
    }

    public L7.a g() {
        I7.i item = this.I0();
        return item;
    }

    public Iterable v() {
        java.util.List list = this.H0();
        return list;
    }
}
