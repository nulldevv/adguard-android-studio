package p568kotlin.jvm.internal;

import p008A7.KDeclarationContainer;
import p008A7.KFunction;
import p008A7.KProperty2;
import p008A7.KProperty3;
import p008A7.KProperty5;
import p008A7.KProperty6;
import p038D7.ReflectionFactoryImpl;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: kotlin.jvm.internal.H, reason: use source file name */
/* JADX INFO: compiled from: Reflection.java */
/* JADX INFO: loaded from: classes3.dex */
public class Reflection {

    /* JADX INFO: renamed from: a */
    public static final ReflectionFactory f36708a;

    /* JADX INFO: renamed from: b */
    public static final KClass[] f36709b;

    static {
        ReflectionFactory reflectionFactory = null;
        try {
            reflectionFactory = (ReflectionFactory) ReflectionFactoryImpl.class.newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (reflectionFactory == null) {
            reflectionFactory = new ReflectionFactory();
        }
        f36708a = reflectionFactory;
        f36709b = new KClass[0];
    }

    /* JADX INFO: renamed from: a */
    public static KFunction m34215a(FunctionReference functionReference) {
        return f36708a.mo1889a(functionReference);
    }

    /* JADX INFO: renamed from: b */
    public static KClass m34216b(Class cls) {
        return f36708a.mo1890b(cls);
    }

    /* JADX INFO: renamed from: c */
    public static KDeclarationContainer m34217c(Class cls) {
        return f36708a.mo1891c(cls, "");
    }

    /* JADX INFO: renamed from: d */
    public static KDeclarationContainer m34218d(Class cls, String str) {
        return f36708a.mo1891c(cls, str);
    }

    /* JADX INFO: renamed from: e */
    public static KProperty2 m34219e(MutablePropertyReference0 mutablePropertyReference0) {
        return f36708a.mo1892d(mutablePropertyReference0);
    }

    /* JADX INFO: renamed from: f */
    public static KProperty3 m34220f(MutablePropertyReference1 mutablePropertyReference1) {
        return f36708a.mo1893e(mutablePropertyReference1);
    }

    /* JADX INFO: renamed from: g */
    public static KProperty5 m34221g(PropertyReference0 propertyReference0) {
        return f36708a.mo1894f(propertyReference0);
    }

    /* JADX INFO: renamed from: h */
    public static KProperty6 m34222h(PropertyReference1 propertyReference1) {
        return f36708a.mo1895g(propertyReference1);
    }

    /* JADX INFO: renamed from: i */
    public static String m34223i(FunctionBase functionBase) {
        return f36708a.mo1896h(functionBase);
    }

    /* JADX INFO: renamed from: j */
    public static String m34224j(Lambda lambda) {
        return f36708a.mo1897i(lambda);
    }
}
