package p196V6;

import p160R6.Visibilities;
import p160R6.Visibility2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: V6.a, reason: use source file name */
/* JADX INFO: compiled from: JavaVisibilities.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaVisibilities extends Visibility2 {

    /* JADX INFO: renamed from: c */
    public static final JavaVisibilities f5950c = new JavaVisibilities();

    public JavaVisibilities() {
        super("package", false);
    }

    @Override // p160R6.Visibility2
    /* JADX INFO: renamed from: a */
    public Integer mo5832a(Visibility2 visibility) {
        Intrinsics.m19859f(visibility, "visibility");
        if (this == visibility) {
            return 0;
        }
        return Visibilities.f5107a.m5820b(visibility) ? 1 : -1;
    }

    @Override // p160R6.Visibility2
    /* JADX INFO: renamed from: b */
    public String mo5821b() {
        return "public/*package*/";
    }

    @Override // p160R6.Visibility2
    /* JADX INFO: renamed from: d */
    public Visibility2 mo5834d() {
        return Visibilities.g.f5116c;
    }
}
