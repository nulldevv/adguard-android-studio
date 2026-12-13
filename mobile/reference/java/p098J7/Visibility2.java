package p098J7;

import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: J7.o0, reason: use source file name */
/* JADX INFO: compiled from: Visibility.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Visibility2 {

    /* JADX INFO: renamed from: a */
    public final String f5882a;

    /* JADX INFO: renamed from: b */
    public final boolean f5883b;

    public Visibility2(String name, boolean z9) {
        Intrinsics3.m34267g(name, "name");
        this.f5882a = name;
        this.f5883b = z9;
    }

    /* JADX INFO: renamed from: a */
    public Integer mo6953a(Visibility2 visibility) {
        Intrinsics3.m34267g(visibility, "visibility");
        return Visibilities.f5870a.m6940a(this, visibility);
    }

    /* JADX INFO: renamed from: b */
    public String mo6942b() {
        return this.f5882a;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m6954c() {
        return this.f5883b;
    }

    public final String toString() {
        return mo6942b();
    }

    /* JADX INFO: renamed from: d */
    public Visibility2 mo6955d() {
        return this;
    }
}
