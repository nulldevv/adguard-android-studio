package p214X6;

import java.util.Collection;
import java.util.List;
import p327h7.InterfaceC5524a;
import p327h7.InterfaceC5530g;
import p327h7.InterfaceC5544u;
import p386n6.Collections5;
import p417q7.FqName;
import p417q7.Name2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X6.w, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaPackage.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaPackage extends ReflectJavaElement implements InterfaceC5544u {

    /* JADX INFO: renamed from: a */
    public final FqName f6401a;

    public ReflectJavaPackage(FqName fqName) {
        Intrinsics.m19859f(fqName, "fqName");
        this.f6401a = fqName;
    }

    @Override // p327h7.InterfaceC5544u
    /* JADX INFO: renamed from: B */
    public Collection<InterfaceC5544u> mo7798B() {
        return Collections5.m22325m();
    }

    @Override // p327h7.InterfaceC5544u
    /* JADX INFO: renamed from: d */
    public FqName mo7799d() {
        return this.f6401a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof ReflectJavaPackage) && Intrinsics.m19854a(mo7799d(), ((ReflectJavaPackage) obj).mo7799d());
    }

    @Override // p327h7.InterfaceC5527d
    /* JADX INFO: renamed from: f */
    public InterfaceC5524a mo7689f(FqName fqName) {
        Intrinsics.m19859f(fqName, "fqName");
        return null;
    }

    public int hashCode() {
        return mo7799d().hashCode();
    }

    @Override // p327h7.InterfaceC5527d
    /* JADX INFO: renamed from: p */
    public boolean mo7690p() {
        return false;
    }

    @Override // p327h7.InterfaceC5544u
    /* JADX INFO: renamed from: s */
    public Collection<InterfaceC5530g> mo7800s(Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics.m19859f(nameFilter, "nameFilter");
        return Collections5.m22325m();
    }

    public String toString() {
        return ReflectJavaPackage.class.getName() + ": " + mo7799d();
    }

    @Override // p327h7.InterfaceC5527d
    public List<InterfaceC5524a> getAnnotations() {
        return Collections5.m22325m();
    }
}
