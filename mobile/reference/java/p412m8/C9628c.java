package p412m8;

import p009A8.TypeConstructor;
import p019B8.KotlinTypeChecker;
import p098J7.CallableDescriptor;

/* JADX INFO: renamed from: m8.c */
/* JADX INFO: loaded from: classes3.dex */
public class C9628c implements KotlinTypeChecker.a {

    /* JADX INFO: renamed from: a */
    public final boolean f37437a;

    /* JADX INFO: renamed from: b */
    public final CallableDescriptor f37438b;

    /* JADX INFO: renamed from: c */
    public final CallableDescriptor f37439c;

    public C9628c(boolean z9, CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2) {
        this.f37437a = z9;
        this.f37438b = callableDescriptor;
        this.f37439c = callableDescriptor2;
    }

    @Override // p019B8.KotlinTypeChecker.a
    /* JADX INFO: renamed from: a */
    public boolean mo860a(TypeConstructor typeConstructor, TypeConstructor typeConstructor2) {
        return DescriptorEquivalenceForOverrides.m35135d(this.f37437a, this.f37438b, this.f37439c, typeConstructor, typeConstructor2);
    }
}
