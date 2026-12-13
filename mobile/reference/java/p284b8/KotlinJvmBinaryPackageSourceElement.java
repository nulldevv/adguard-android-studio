package p284b8;

import p098J7.InterfaceC1011c0;
import p098J7.SourceElement;
import p228W7.LazyJavaPackageFragment;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: b8.u, reason: use source file name */
/* JADX INFO: compiled from: KotlinJvmBinaryPackageSourceElement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class KotlinJvmBinaryPackageSourceElement implements SourceElement {

    /* JADX INFO: renamed from: b */
    public final LazyJavaPackageFragment f14430b;

    public KotlinJvmBinaryPackageSourceElement(LazyJavaPackageFragment packageFragment) {
        Intrinsics3.m34267g(packageFragment, "packageFragment");
        this.f14430b = packageFragment;
    }

    @Override // p098J7.SourceElement
    /* JADX INFO: renamed from: a */
    public InterfaceC1011c0 mo6905a() {
        InterfaceC1011c0 NO_SOURCE_FILE = InterfaceC1011c0.f5864a;
        Intrinsics3.m34266f(NO_SOURCE_FILE, "NO_SOURCE_FILE");
        return NO_SOURCE_FILE;
    }

    public String toString() {
        return this.f14430b + ": " + this.f14430b.m13250K0().keySet();
    }
}
