package p148O7;

import p098J7.ModuleDescriptor;
import p284b8.DeserializationComponentsForJava;
import p323e7.Unit;
import p522w8.context5;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: O7.k, reason: use source file name */
/* JADX INFO: compiled from: RuntimeModuleData.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class RuntimeModuleData {

    /* JADX INFO: renamed from: c */
    public static final a f7972c = new a(null);

    /* JADX INFO: renamed from: a */
    public final context5 f7973a;

    /* JADX INFO: renamed from: b */
    public final PackagePartScopeCache f7974b;

    /* JADX INFO: renamed from: O7.k$a */
    /* JADX INFO: compiled from: RuntimeModuleData.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final RuntimeModuleData m9323a(ClassLoader classLoader) {
            Intrinsics3.m34267g(classLoader, "classLoader");
            ReflectKotlinClassFinder reflectKotlinClassFinder = new ReflectKotlinClassFinder(classLoader);
            DeserializationComponentsForJava.a aVar = DeserializationComponentsForJava.f14391b;
            ClassLoader classLoader2 = Unit.class.getClassLoader();
            Intrinsics3.m34266f(classLoader2, "getClassLoader(...)");
            DeserializationComponentsForJava.a.C11091a c11091aM15794a = aVar.m15794a(reflectKotlinClassFinder, new ReflectKotlinClassFinder(classLoader2), new ReflectJavaClassFinder(classLoader), "runtime module for " + classLoader, RuntimeErrorReporter.f7971b, RuntimeSourceElementFactory.f7975a);
            return new RuntimeModuleData(c11091aM15794a.m15795a().m15793a(), new PackagePartScopeCache(c11091aM15794a.m15796b(), reflectKotlinClassFinder), null);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ RuntimeModuleData(context5 context5Var, PackagePartScopeCache packagePartScopeCache, DefaultConstructorMarker defaultConstructorMarker) {
        this(context5Var, packagePartScopeCache);
    }

    /* JADX INFO: renamed from: a */
    public final context5 m9320a() {
        return this.f7973a;
    }

    /* JADX INFO: renamed from: b */
    public final ModuleDescriptor m9321b() {
        return this.f7973a.m39662q();
    }

    /* JADX INFO: renamed from: c */
    public final PackagePartScopeCache m9322c() {
        return this.f7974b;
    }

    public RuntimeModuleData(context5 context5Var, PackagePartScopeCache packagePartScopeCache) {
        this.f7973a = context5Var;
        this.f7974b = packagePartScopeCache;
    }
}
