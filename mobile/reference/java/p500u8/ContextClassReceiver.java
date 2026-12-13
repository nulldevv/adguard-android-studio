package p500u8;

import p009A8.KotlinType2;
import p098J7.ClassDescriptor;
import p368i8.Name2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: u8.b, reason: use source file name */
/* JADX INFO: compiled from: ContextClassReceiver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ContextClassReceiver extends AbstractReceiverValue implements ImplicitReceiver {

    /* JADX INFO: renamed from: c */
    public final ClassDescriptor f40303c;

    /* JADX INFO: renamed from: d */
    public final Name2 f40304d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContextClassReceiver(ClassDescriptor classDescriptor, KotlinType2 receiverType, Name2 name2, ReceiverValue receiverValue) {
        super(receiverType, receiverValue);
        Intrinsics3.m34267g(classDescriptor, "classDescriptor");
        Intrinsics3.m34267g(receiverType, "receiverType");
        this.f40303c = classDescriptor;
        this.f40304d = name2;
    }

    @Override // p500u8.ImplicitReceiver
    /* JADX INFO: renamed from: a */
    public Name2 mo38470a() {
        return this.f40304d;
    }

    public String toString() {
        return getType() + ": Ctx { " + this.f40303c + " }";
    }
}
