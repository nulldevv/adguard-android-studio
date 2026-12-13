package p098J7;

import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: J7.A, reason: use source file name */
/* JADX INFO: compiled from: InvalidModuleException.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class InvalidModuleException extends IllegalStateException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvalidModuleException(String message) {
        super(message);
        Intrinsics3.m34267g(message, "message");
    }
}
