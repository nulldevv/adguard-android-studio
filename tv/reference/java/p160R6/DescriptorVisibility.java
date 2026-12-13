package p160R6;

import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: R6.r, reason: use source file name */
/* JADX INFO: compiled from: DescriptorVisibility.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class DescriptorVisibility extends DescriptorVisibility2 {

    /* JADX INFO: renamed from: a */
    public final Visibility2 f5121a;

    public DescriptorVisibility(Visibility2 delegate) {
        Intrinsics.m19859f(delegate, "delegate");
        this.f5121a = delegate;
    }

    @Override // p160R6.DescriptorVisibility2
    /* JADX INFO: renamed from: b */
    public Visibility2 mo5835b() {
        return this.f5121a;
    }

    @Override // p160R6.DescriptorVisibility2
    /* JADX INFO: renamed from: c */
    public String mo5836c() {
        return mo5835b().mo5821b();
    }

    @Override // p160R6.DescriptorVisibility2
    /* JADX INFO: renamed from: f */
    public DescriptorVisibility2 mo5837f() {
        DescriptorVisibility2 descriptorVisibility2M5851j = DescriptorVisibilities.m5851j(mo5835b().mo5834d());
        Intrinsics.m19858e(descriptorVisibility2M5851j, "toDescriptorVisibility(...)");
        return descriptorVisibility2M5851j;
    }
}
