package p522kotlin.jvm.internal;

import p079I6.KDeclarationContainer;
import p079I6.KFunction;
import p079I6.KProperty2;
import p079I6.KProperty3;
import p079I6.KProperty5;
import p079I6.KProperty6;
import p106L6.ReflectionFactoryImpl;
import p522kotlin.reflect.KClass;

/* JADX INFO: renamed from: kotlin.jvm.internal.G, reason: use source file name */
/* JADX INFO: compiled from: Reflection.java */
/* JADX INFO: loaded from: classes2.dex */
public class Reflection {

    /* JADX INFO: renamed from: a */
    public static final ReflectionFactory f16746a;

    /* JADX INFO: renamed from: b */
    public static final KClass[] f16747b;

    static {
        ReflectionFactory reflectionFactory = null;
        try {
            reflectionFactory = (ReflectionFactory) ReflectionFactoryImpl.class.newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (reflectionFactory == null) {
            reflectionFactory = new ReflectionFactory();
        }
        f16746a = reflectionFactory;
        f16747b = new KClass[0];
    }

    /* JADX INFO: renamed from: a */
    public static KFunction m19808a(FunctionReference functionReference) {
        return f16746a.mo3733a(functionReference);
    }

    /* JADX INFO: renamed from: b */
    public static KClass m19809b(Class cls) {
        return f16746a.mo3734b(cls);
    }

    /* JADX INFO: renamed from: c */
    public static KDeclarationContainer m19810c(Class cls) {
        return f16746a.mo3735c(cls, "");
    }

    /* JADX INFO: renamed from: d */
    public static KDeclarationContainer m19811d(Class cls, String str) {
        return f16746a.mo3735c(cls, str);
    }

    /* JADX INFO: renamed from: e */
    public static KProperty2 m19812e(MutablePropertyReference0 mutablePropertyReference0) {
        return f16746a.mo3736d(mutablePropertyReference0);
    }

    /* JADX INFO: renamed from: f */
    public static KProperty3 m19813f(MutablePropertyReference1 mutablePropertyReference1) {
        return f16746a.mo3737e(mutablePropertyReference1);
    }

    /* JADX INFO: renamed from: g */
    public static KProperty5 m19814g(PropertyReference0 propertyReference0) {
        return f16746a.mo3738f(propertyReference0);
    }

    /* JADX INFO: renamed from: h */
    public static KProperty6 m19815h(PropertyReference1 propertyReference1) {
        return f16746a.mo3739g(propertyReference1);
    }

    /* JADX INFO: renamed from: i */
    public static String m19816i(FunctionBase functionBase) {
        return f16746a.mo3740h(functionBase);
    }

    /* JADX INFO: renamed from: j */
    public static String m19817j(Lambda lambda) {
        return f16746a.mo3741i(lambda);
    }
}
