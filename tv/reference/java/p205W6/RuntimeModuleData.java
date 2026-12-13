package p205W6;

import p044E7.context;
import p160R6.ModuleDescriptor;
import p347j7.DeserializationComponentsForJava;
import p376m6.Unit;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: W6.k, reason: use source file name */
/* JADX INFO: compiled from: RuntimeModuleData.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class RuntimeModuleData {

    /* JADX INFO: renamed from: c */
    public static final a f6142c = new a(null);

    /* JADX INFO: renamed from: a */
    public final context f6143a;

    /* JADX INFO: renamed from: b */
    public final PackagePartScopeCache f6144b;

    /* JADX INFO: renamed from: W6.k$a */
    /* JADX INFO: compiled from: RuntimeModuleData.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final RuntimeModuleData m7389a(ClassLoader classLoader) {
            Intrinsics.m19859f(classLoader, "classLoader");
            ReflectKotlinClassFinder reflectKotlinClassFinder = new ReflectKotlinClassFinder(classLoader);
            DeserializationComponentsForJava.a aVar = DeserializationComponentsForJava.f16356b;
            ClassLoader classLoader2 = Unit.class.getClassLoader();
            Intrinsics.m19858e(classLoader2, "getClassLoader(...)");
            DeserializationComponentsForJava.a.C7812a c7812aM18954a = aVar.m18954a(reflectKotlinClassFinder, new ReflectKotlinClassFinder(classLoader2), new ReflectJavaClassFinder(classLoader), "runtime module for " + classLoader, RuntimeErrorReporter.f6141b, RuntimeSourceElementFactory.f6145a);
            return new RuntimeModuleData(c7812aM18954a.m18955a().m18953a(), new PackagePartScopeCache(c7812aM18954a.m18956b(), reflectKotlinClassFinder), null);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ RuntimeModuleData(context contextVar, PackagePartScopeCache packagePartScopeCache, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextVar, packagePartScopeCache);
    }

    /* JADX INFO: renamed from: a */
    public final context m7386a() {
        return this.f6143a;
    }

    /* JADX INFO: renamed from: b */
    public final ModuleDescriptor m7387b() {
        return this.f6143a.m1298q();
    }

    /* JADX INFO: renamed from: c */
    public final PackagePartScopeCache m7388c() {
        return this.f6144b;
    }

    public RuntimeModuleData(context contextVar, PackagePartScopeCache packagePartScopeCache) {
        this.f6143a = contextVar;
        this.f6144b = packagePartScopeCache;
    }
}
