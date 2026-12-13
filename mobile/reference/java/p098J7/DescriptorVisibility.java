package p098J7;

import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: J7.r, reason: use source file name */
/* JADX INFO: compiled from: DescriptorVisibility.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class DescriptorVisibility extends DescriptorVisibility2 {

    /* JADX INFO: renamed from: a */
    public final Visibility2 f5884a;

    public DescriptorVisibility(Visibility2 delegate) {
        Intrinsics3.m34267g(delegate, "delegate");
        this.f5884a = delegate;
    }

    @Override // p098J7.DescriptorVisibility2
    /* JADX INFO: renamed from: b */
    public Visibility2 mo6956b() {
        return this.f5884a;
    }

    @Override // p098J7.DescriptorVisibility2
    /* JADX INFO: renamed from: c */
    public String mo6957c() {
        return mo6956b().mo6942b();
    }

    @Override // p098J7.DescriptorVisibility2
    /* JADX INFO: renamed from: f */
    public DescriptorVisibility2 mo6958f() {
        DescriptorVisibility2 descriptorVisibility2M6972j = DescriptorVisibilities.m6972j(mo6956b().mo6955d());
        Intrinsics3.m34266f(descriptorVisibility2M6972j, "toDescriptorVisibility(...)");
        return descriptorVisibility2M6972j;
    }
}
