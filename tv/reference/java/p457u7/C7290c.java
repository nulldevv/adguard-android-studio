package p457u7;

import p080I7.TypeConstructor;
import p089J7.KotlinTypeChecker;
import p160R6.CallableDescriptor;

/* JADX INFO: renamed from: u7.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7290c implements KotlinTypeChecker.a {

    /* JADX INFO: renamed from: a */
    public final boolean f21011a;

    /* JADX INFO: renamed from: b */
    public final CallableDescriptor f21012b;

    /* JADX INFO: renamed from: c */
    public final CallableDescriptor f21013c;

    public C7290c(boolean z9, CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2) {
        this.f21011a = z9;
        this.f21012b = callableDescriptor;
        this.f21013c = callableDescriptor2;
    }

    @Override // p089J7.KotlinTypeChecker.a
    /* JADX INFO: renamed from: a */
    public boolean mo3046a(TypeConstructor typeConstructor, TypeConstructor typeConstructor2) {
        return DescriptorEquivalenceForOverrides.m25262d(this.f21011a, this.f21012b, this.f21013c, typeConstructor, typeConstructor2);
    }
}
