package p138N7;

import p098J7.Visibilities;
import p098J7.Visibility2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: N7.a, reason: use source file name */
/* JADX INFO: compiled from: JavaVisibilities.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaVisibilities extends Visibility2 {

    /* JADX INFO: renamed from: c */
    public static final JavaVisibilities f7593c = new JavaVisibilities();

    public JavaVisibilities() {
        super("package", false);
    }

    @Override // p098J7.Visibility2
    /* JADX INFO: renamed from: a */
    public Integer mo6953a(Visibility2 visibility) {
        Intrinsics3.m34267g(visibility, "visibility");
        if (this == visibility) {
            return 0;
        }
        return Visibilities.f5870a.m6941b(visibility) ? 1 : -1;
    }

    @Override // p098J7.Visibility2
    /* JADX INFO: renamed from: b */
    public String mo6942b() {
        return "public/*package*/";
    }

    @Override // p098J7.Visibility2
    /* JADX INFO: renamed from: d */
    public Visibility2 mo6955d() {
        return Visibilities.g.f5879c;
    }
}
