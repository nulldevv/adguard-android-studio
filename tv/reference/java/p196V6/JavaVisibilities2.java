package p196V6;

import p160R6.Visibilities;
import p160R6.Visibility2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: V6.b, reason: use source file name */
/* JADX INFO: compiled from: JavaVisibilities.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaVisibilities2 extends Visibility2 {

    /* JADX INFO: renamed from: c */
    public static final JavaVisibilities2 f5951c = new JavaVisibilities2();

    public JavaVisibilities2() {
        super("protected_and_package", true);
    }

    @Override // p160R6.Visibility2
    /* JADX INFO: renamed from: a */
    public Integer mo5832a(Visibility2 visibility) {
        Intrinsics.m19859f(visibility, "visibility");
        if (Intrinsics.m19854a(this, visibility)) {
            return 0;
        }
        if (visibility == Visibilities.b.f5111c) {
            return null;
        }
        return Integer.valueOf(Visibilities.f5107a.m5820b(visibility) ? 1 : -1);
    }

    @Override // p160R6.Visibility2
    /* JADX INFO: renamed from: b */
    public String mo5821b() {
        return "protected/*protected and package*/";
    }

    @Override // p160R6.Visibility2
    /* JADX INFO: renamed from: d */
    public Visibility2 mo5834d() {
        return Visibilities.g.f5116c;
    }
}
