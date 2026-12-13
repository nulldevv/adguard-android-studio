package p205W6;

import ch.qos.logback.core.CoreConstants;
import java.util.Set;
import p197V7.StringsJVM;
import p214X6.ReflectJavaClass2;
import p214X6.ReflectJavaPackage;
import p242a7.JavaClassFinder;
import p327h7.InterfaceC5530g;
import p327h7.InterfaceC5544u;
import p417q7.ClassId;
import p417q7.FqName;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: W6.d, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaClassFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaClassFinder implements JavaClassFinder {

    /* JADX INFO: renamed from: a */
    public final ClassLoader f6134a;

    public ReflectJavaClassFinder(ClassLoader classLoader) {
        Intrinsics.m19859f(classLoader, "classLoader");
        this.f6134a = classLoader;
    }

    @Override // p242a7.JavaClassFinder
    /* JADX INFO: renamed from: a */
    public Set<String> mo7370a(FqName packageFqName) {
        Intrinsics.m19859f(packageFqName, "packageFqName");
        return null;
    }

    @Override // p242a7.JavaClassFinder
    /* JADX INFO: renamed from: b */
    public InterfaceC5530g mo7371b(JavaClassFinder.a request) {
        Intrinsics.m19859f(request, "request");
        ClassId classIdM8854a = request.m8854a();
        FqName fqNameM23555h = classIdM8854a.m23555h();
        Intrinsics.m19858e(fqNameM23555h, "getPackageFqName(...)");
        String strM23562b = classIdM8854a.m23556i().m23562b();
        Intrinsics.m19858e(strM23562b, "asString(...)");
        String strM7127D = StringsJVM.m7127D(strM23562b, CoreConstants.DOT, CoreConstants.DOLLAR, false, 4, null);
        if (!fqNameM23555h.m23564d()) {
            strM7127D = fqNameM23555h.m23562b() + CoreConstants.DOT + strM7127D;
        }
        Class<?> clsM7373a = ReflectJavaClassFinder2.m7373a(this.f6134a, strM7127D);
        if (clsM7373a != null) {
            return new ReflectJavaClass2(clsM7373a);
        }
        return null;
    }

    @Override // p242a7.JavaClassFinder
    /* JADX INFO: renamed from: c */
    public InterfaceC5544u mo7372c(FqName fqName, boolean z9) {
        Intrinsics.m19859f(fqName, "fqName");
        return new ReflectJavaPackage(fqName);
    }
}
