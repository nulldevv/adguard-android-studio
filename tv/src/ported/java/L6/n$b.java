package L6;

/** KDeclarationContainerImpl.kt */
public abstract class n$b {
    public static final I6.k[] c;
    public final L6.H$a a;
    public final L6.n b;

    static {
        Class type = L6.n$b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        kotlin.jvm.internal.B item = new kotlin.jvm.internal.B((I6.e) kClass, "moduleData", "getModuleData()Lorg/jetbrains/kotlin/descriptors/runtime/components/RuntimeModuleData;");
        I6.m item2 = kotlin.jvm.internal.G.h((kotlin.jvm.internal.A) item);
        I6.k[] array = new I6.k[1];
        array[0] = item2;
        c = array;
    }

    public n$b(L6.n item) {
        this.b = item;
        L6.n$b$a item2 = new L6.n$b$a(item);
        L6.H$a item3 = L6.H.b((B6.a) item2);
        this.a = item3;
    }

    public final W6.k a() {
        L6.H$a item = this.a;
        I6.k[] array = L6.n$b.c;
        I6.k item2 = array[0];
        Object object = ((L6.H$b) item).b((Object) this, (Object) item2);
        kotlin.jvm.internal.p.e(object, "getValue(...)");
        return (W6.k) object;
    }
}
