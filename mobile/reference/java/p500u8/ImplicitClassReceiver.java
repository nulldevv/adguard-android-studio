package p500u8;

import ch.qos.logback.core.CoreConstants;
import p009A8.KotlinType4;
import p098J7.ClassDescriptor;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: u8.e, reason: use source file name */
/* JADX INFO: compiled from: ImplicitClassReceiver.kt */
/* JADX INFO: loaded from: classes3.dex */
public class ImplicitClassReceiver implements ReceiverValue, ImplicitClassReceiver2 {

    /* JADX INFO: renamed from: a */
    public final ClassDescriptor f40308a;

    /* JADX INFO: renamed from: b */
    public final ImplicitClassReceiver f40309b;

    /* JADX INFO: renamed from: c */
    public final ClassDescriptor f40310c;

    public ImplicitClassReceiver(ClassDescriptor classDescriptor, ImplicitClassReceiver implicitClassReceiver) {
        Intrinsics3.m34267g(classDescriptor, "classDescriptor");
        this.f40308a = classDescriptor;
        this.f40309b = implicitClassReceiver == null ? this : implicitClassReceiver;
        this.f40310c = classDescriptor;
    }

    @Override // p500u8.ReceiverValue
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public KotlinType4 getType() {
        KotlinType4 kotlinType4Mo6912r = this.f40308a.mo6912r();
        Intrinsics3.m34266f(kotlinType4Mo6912r, "getDefaultType(...)");
        return kotlinType4Mo6912r;
    }

    public boolean equals(Object obj) {
        ClassDescriptor classDescriptor = this.f40308a;
        ImplicitClassReceiver implicitClassReceiver = obj instanceof ImplicitClassReceiver ? (ImplicitClassReceiver) obj : null;
        return Intrinsics3.m34262b(classDescriptor, implicitClassReceiver != null ? implicitClassReceiver.f40308a : null);
    }

    public int hashCode() {
        return this.f40308a.hashCode();
    }

    @Override // p500u8.ImplicitClassReceiver2
    /* JADX INFO: renamed from: q */
    public final ClassDescriptor mo38474q() {
        return this.f40308a;
    }

    public String toString() {
        return "Class{" + getType() + CoreConstants.CURLY_RIGHT;
    }
}
