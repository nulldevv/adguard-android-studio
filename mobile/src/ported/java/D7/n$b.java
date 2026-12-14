package D7;

/** KDeclarationContainerImpl.kt */
public abstract class n$b {
    public static final A7.k[] c;
    public final D7.H$a a;
    public final D7.n b;

    static {
        Class type = D7.n$b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        kotlin.jvm.internal.B item = new kotlin.jvm.internal.B((A7.e) kClass, "moduleData", "getModuleData()Lorg/jetbrains/kotlin/descriptors/runtime/components/RuntimeModuleData;");
        A7.m item2 = kotlin.jvm.internal.H.h((kotlin.jvm.internal.A) item);
        A7.k[] array = new A7.k[1];
        array[0] = item2;
        c = array;
    }

    public n$b(D7.n item) {
        this.b = item;
        D7.n$b$a item2 = new D7.n$b$a(item);
        D7.H$a item3 = D7.H.c((t7.a) item2);
        this.a = item3;
    }

    public final O7.k a() {
        D7.H$a item = this.a;
        A7.k[] array = D7.n$b.c;
        A7.k item2 = array[0];
        Object object = ((D7.H$b) item).b((Object) this, (Object) item2);
        kotlin.jvm.internal.p.f(object, "getValue(...)");
        return (O7.k) object;
    }
}
