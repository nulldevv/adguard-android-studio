package Q6;

/** JvmBuiltIns.kt */
public final class f extends O6.h {
    public static final I6.k[] k;
    public final Q6.f$a h;
    public B6.a i;
    public final H7.i j;

    static {
        Class type = Q6.f.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        kotlin.jvm.internal.B item = new kotlin.jvm.internal.B((I6.e) kClass, "customizer", "getCustomizer()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer;");
        I6.m item2 = kotlin.jvm.internal.G.h((kotlin.jvm.internal.A) item);
        I6.k[] array = new I6.k[1];
        array[0] = item2;
        k = array;
    }

    public f(H7.n storageManager, Q6.f$a kind) {
        super(storageManager);
        kotlin.jvm.internal.p.f((Object) storageManager, "storageManager");
        kotlin.jvm.internal.p.f((Object) kind, "kind");
        this.h = kind;
        Q6.f$d item = new Q6.f$d(this, storageManager);
        H7.i item2 = storageManager.a((B6.a) item);
        this.j = item2;
        int[] array = Q6.f$c.a;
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

    public static final B6.a F0(Q6.f item) {
        return item.i;
    }

    public static final void G0(Q6.f item, B6.a item2) {
        item.i = item2;
    }

    public java.util.List H0() {
        Iterable iterable = super.v();
        kotlin.jvm.internal.p.e((Object) iterable, "getClassDescriptorFactories(...)");
        H7.n item = this.U();
        kotlin.jvm.internal.p.e((Object) item, "getStorageManager(...)");
        U6.x item2 = this.r();
        kotlin.jvm.internal.p.e((Object) item2, "getBuiltInsModule(...)");
        Q6.e item3 = new Q6.e(item, (R6.H) item2, (kotlin.jvm.functions.Function1) null, 4, (kotlin.jvm.internal.h) null);
        return n6.q.G0(iterable, (Object) item3);
    }

    public final Q6.i I0() {
        H7.i item = this.j;
        I6.k[] array = Q6.f.k;
        I6.k item2 = array[0];
        Object object = H7.m.a(item, (Object) this, item2);
        return (Q6.i) object;
    }

    public final void J0(R6.H moduleDescriptor, boolean flag) {
        kotlin.jvm.internal.p.f((Object) moduleDescriptor, "moduleDescriptor");
        Q6.f$e item = new Q6.f$e(moduleDescriptor, flag);
        this.K0((B6.a) item);
    }

    public final void K0(B6.a computation) {
        kotlin.jvm.internal.p.f((Object) computation, "computation");
        this.i = computation;
    }

    public T6.c M() {
        Q6.i item = this.I0();
        return item;
    }

    public T6.a g() {
        Q6.i item = this.I0();
        return item;
    }

    public Iterable v() {
        java.util.List list = this.H0();
        return list;
    }
}
