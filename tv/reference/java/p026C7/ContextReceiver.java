package p026C7;

import p080I7.KotlinType2;
import p160R6.CallableDescriptor;
import p417q7.Name2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: C7.c, reason: use source file name */
/* JADX INFO: compiled from: ContextReceiver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ContextReceiver extends AbstractReceiverValue implements ImplicitReceiver {

    /* JADX INFO: renamed from: c */
    public final CallableDescriptor f520c;

    /* JADX INFO: renamed from: d */
    public final Name2 f521d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContextReceiver(CallableDescriptor declarationDescriptor, KotlinType2 receiverType, Name2 name2, ReceiverValue receiverValue) {
        super(receiverType, receiverValue);
        Intrinsics.m19859f(declarationDescriptor, "declarationDescriptor");
        Intrinsics.m19859f(receiverType, "receiverType");
        this.f520c = declarationDescriptor;
        this.f521d = name2;
    }

    @Override // p026C7.ImplicitReceiver
    /* JADX INFO: renamed from: a */
    public Name2 mo673a() {
        return this.f521d;
    }

    /* JADX INFO: renamed from: d */
    public CallableDescriptor m674d() {
        return this.f520c;
    }

    public String toString() {
        return "Cxt { " + m674d() + " }";
    }
}
