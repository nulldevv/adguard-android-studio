package p026C7;

import p080I7.KotlinType2;
import p160R6.ClassDescriptor;
import p417q7.Name2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: C7.b, reason: use source file name */
/* JADX INFO: compiled from: ContextClassReceiver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ContextClassReceiver extends AbstractReceiverValue implements ImplicitReceiver {

    /* JADX INFO: renamed from: c */
    public final ClassDescriptor f518c;

    /* JADX INFO: renamed from: d */
    public final Name2 f519d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContextClassReceiver(ClassDescriptor classDescriptor, KotlinType2 receiverType, Name2 name2, ReceiverValue receiverValue) {
        super(receiverType, receiverValue);
        Intrinsics.m19859f(classDescriptor, "classDescriptor");
        Intrinsics.m19859f(receiverType, "receiverType");
        this.f518c = classDescriptor;
        this.f519d = name2;
    }

    @Override // p026C7.ImplicitReceiver
    /* JADX INFO: renamed from: a */
    public Name2 mo673a() {
        return this.f519d;
    }

    public String toString() {
        return getType() + ": Ctx { " + this.f518c + " }";
    }
}
