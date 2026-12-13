package p347j7;

import p160R6.InterfaceC1318c0;
import p160R6.SourceElement;
import p297e7.LazyJavaPackageFragment;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: j7.u, reason: use source file name */
/* JADX INFO: compiled from: KotlinJvmBinaryPackageSourceElement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class KotlinJvmBinaryPackageSourceElement implements SourceElement {

    /* JADX INFO: renamed from: b */
    public final LazyJavaPackageFragment f16395b;

    public KotlinJvmBinaryPackageSourceElement(LazyJavaPackageFragment packageFragment) {
        Intrinsics.m19859f(packageFragment, "packageFragment");
        this.f16395b = packageFragment;
    }

    @Override // p160R6.SourceElement
    /* JADX INFO: renamed from: a */
    public InterfaceC1318c0 mo5789a() {
        InterfaceC1318c0 NO_SOURCE_FILE = InterfaceC1318c0.f5101a;
        Intrinsics.m19858e(NO_SOURCE_FILE, "NO_SOURCE_FILE");
        return NO_SOURCE_FILE;
    }

    public String toString() {
        return this.f16395b + ": " + this.f16395b.m14658K0().keySet();
    }
}
