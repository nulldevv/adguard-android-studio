package p148O7;

import ch.qos.logback.core.CoreConstants;
import java.util.Set;
import p139N8.StringsJVM;
import p158P7.ReflectJavaClass2;
import p158P7.ReflectJavaPackage;
import p188S7.JavaClassFinder;
import p258Z7.InterfaceC2681g;
import p258Z7.InterfaceC2695u;
import p368i8.ClassId;
import p368i8.FqName;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: O7.d, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaClassFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaClassFinder implements JavaClassFinder {

    /* JADX INFO: renamed from: a */
    public final ClassLoader f7964a;

    public ReflectJavaClassFinder(ClassLoader classLoader) {
        Intrinsics3.m34267g(classLoader, "classLoader");
        this.f7964a = classLoader;
    }

    @Override // p188S7.JavaClassFinder
    /* JADX INFO: renamed from: a */
    public InterfaceC2681g mo9301a(JavaClassFinder.a request) {
        Intrinsics3.m34267g(request, "request");
        ClassId classIdM10983a = request.m10983a();
        FqName fqNameM29858h = classIdM10983a.m29858h();
        Intrinsics3.m34266f(fqNameM29858h, "getPackageFqName(...)");
        String strM29865b = classIdM10983a.m29859i().m29865b();
        Intrinsics3.m34266f(strM29865b, "asString(...)");
        String strM8981D = StringsJVM.m8981D(strM29865b, CoreConstants.DOT, CoreConstants.DOLLAR, false, 4, null);
        if (!fqNameM29858h.m29867d()) {
            strM8981D = fqNameM29858h.m29865b() + CoreConstants.DOT + strM8981D;
        }
        Class<?> clsM9304a = ReflectJavaClassFinder2.m9304a(this.f7964a, strM8981D);
        if (clsM9304a != null) {
            return new ReflectJavaClass2(clsM9304a);
        }
        return null;
    }

    @Override // p188S7.JavaClassFinder
    /* JADX INFO: renamed from: b */
    public Set<String> mo9302b(FqName packageFqName) {
        Intrinsics3.m34267g(packageFqName, "packageFqName");
        return null;
    }

    @Override // p188S7.JavaClassFinder
    /* JADX INFO: renamed from: c */
    public InterfaceC2695u mo9303c(FqName fqName, boolean z9) {
        Intrinsics3.m34267g(fqName, "fqName");
        return new ReflectJavaPackage(fqName);
    }
}
