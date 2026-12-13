package p026C7;

import ch.qos.logback.core.CoreConstants;
import p080I7.KotlinType4;
import p160R6.ClassDescriptor;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: C7.e, reason: use source file name */
/* JADX INFO: compiled from: ImplicitClassReceiver.kt */
/* JADX INFO: loaded from: classes3.dex */
public class ImplicitClassReceiver implements ReceiverValue, ImplicitClassReceiver2 {

    /* JADX INFO: renamed from: a */
    public final ClassDescriptor f523a;

    /* JADX INFO: renamed from: b */
    public final ImplicitClassReceiver f524b;

    /* JADX INFO: renamed from: c */
    public final ClassDescriptor f525c;

    public ImplicitClassReceiver(ClassDescriptor classDescriptor, ImplicitClassReceiver implicitClassReceiver) {
        Intrinsics.m19859f(classDescriptor, "classDescriptor");
        this.f523a = classDescriptor;
        this.f524b = implicitClassReceiver == null ? this : implicitClassReceiver;
        this.f525c = classDescriptor;
    }

    @Override // p026C7.ReceiverValue
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public KotlinType4 getType() {
        KotlinType4 kotlinType4Mo1936r = this.f523a.mo1936r();
        Intrinsics.m19858e(kotlinType4Mo1936r, "getDefaultType(...)");
        return kotlinType4Mo1936r;
    }

    public boolean equals(Object obj) {
        ClassDescriptor classDescriptor = this.f523a;
        ImplicitClassReceiver implicitClassReceiver = obj instanceof ImplicitClassReceiver ? (ImplicitClassReceiver) obj : null;
        return Intrinsics.m19854a(classDescriptor, implicitClassReceiver != null ? implicitClassReceiver.f523a : null);
    }

    public int hashCode() {
        return this.f523a.hashCode();
    }

    @Override // p026C7.ImplicitClassReceiver2
    /* JADX INFO: renamed from: p */
    public final ClassDescriptor mo677p() {
        return this.f523a;
    }

    public String toString() {
        return "Class{" + getType() + CoreConstants.CURLY_RIGHT;
    }
}
