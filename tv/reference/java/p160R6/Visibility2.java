package p160R6;

import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: R6.o0, reason: use source file name */
/* JADX INFO: compiled from: Visibility.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Visibility2 {

    /* JADX INFO: renamed from: a */
    public final String f5119a;

    /* JADX INFO: renamed from: b */
    public final boolean f5120b;

    public Visibility2(String name, boolean z9) {
        Intrinsics.m19859f(name, "name");
        this.f5119a = name;
        this.f5120b = z9;
    }

    /* JADX INFO: renamed from: a */
    public Integer mo5832a(Visibility2 visibility) {
        Intrinsics.m19859f(visibility, "visibility");
        return Visibilities.f5107a.m5819a(this, visibility);
    }

    /* JADX INFO: renamed from: b */
    public String mo5821b() {
        return this.f5119a;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m5833c() {
        return this.f5120b;
    }

    public final String toString() {
        return mo5821b();
    }

    /* JADX INFO: renamed from: d */
    public Visibility2 mo5834d() {
        return this;
    }
}
