package p500u8;

import p009A8.KotlinType2;
import p098J7.CallableDescriptor;
import p368i8.Name2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: u8.c, reason: use source file name */
/* JADX INFO: compiled from: ContextReceiver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ContextReceiver extends AbstractReceiverValue implements ImplicitReceiver {

    /* JADX INFO: renamed from: c */
    public final CallableDescriptor f40305c;

    /* JADX INFO: renamed from: d */
    public final Name2 f40306d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContextReceiver(CallableDescriptor declarationDescriptor, KotlinType2 receiverType, Name2 name2, ReceiverValue receiverValue) {
        super(receiverType, receiverValue);
        Intrinsics3.m34267g(declarationDescriptor, "declarationDescriptor");
        Intrinsics3.m34267g(receiverType, "receiverType");
        this.f40305c = declarationDescriptor;
        this.f40306d = name2;
    }

    @Override // p500u8.ImplicitReceiver
    /* JADX INFO: renamed from: a */
    public Name2 mo38470a() {
        return this.f40306d;
    }

    /* JADX INFO: renamed from: d */
    public CallableDescriptor m38471d() {
        return this.f40305c;
    }

    public String toString() {
        return "Cxt { " + m38471d() + " }";
    }
}
