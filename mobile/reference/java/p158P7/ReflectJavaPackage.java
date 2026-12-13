package p158P7;

import java.util.Collection;
import java.util.List;
import p258Z7.InterfaceC2675a;
import p258Z7.InterfaceC2681g;
import p258Z7.InterfaceC2695u;
import p334f7.Collections4;
import p368i8.FqName;
import p368i8.Name2;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: P7.w, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaPackage.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaPackage extends ReflectJavaElement implements InterfaceC2695u {

    /* JADX INFO: renamed from: a */
    public final FqName f8454a;

    public ReflectJavaPackage(FqName fqName) {
        Intrinsics3.m34267g(fqName, "fqName");
        this.f8454a = fqName;
    }

    @Override // p258Z7.InterfaceC2695u
    /* JADX INFO: renamed from: B */
    public Collection<InterfaceC2695u> mo9809B() {
        return Collections4.m28624m();
    }

    @Override // p258Z7.InterfaceC2695u
    /* JADX INFO: renamed from: d */
    public FqName mo9810d() {
        return this.f8454a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof ReflectJavaPackage) && Intrinsics3.m34262b(mo9810d(), ((ReflectJavaPackage) obj).mo9810d());
    }

    @Override // p258Z7.InterfaceC2678d
    /* JADX INFO: renamed from: f */
    public InterfaceC2675a mo9700f(FqName fqName) {
        Intrinsics3.m34267g(fqName, "fqName");
        return null;
    }

    public int hashCode() {
        return mo9810d().hashCode();
    }

    @Override // p258Z7.InterfaceC2678d
    /* JADX INFO: renamed from: o */
    public boolean mo9701o() {
        return false;
    }

    @Override // p258Z7.InterfaceC2695u
    /* JADX INFO: renamed from: s */
    public Collection<InterfaceC2681g> mo9811s(Function1<? super Name2, Boolean> nameFilter) {
        Intrinsics3.m34267g(nameFilter, "nameFilter");
        return Collections4.m28624m();
    }

    public String toString() {
        return ReflectJavaPackage.class.getName() + ": " + mo9810d();
    }

    @Override // p258Z7.InterfaceC2678d
    public List<InterfaceC2675a> getAnnotations() {
        return Collections4.m28624m();
    }
}
