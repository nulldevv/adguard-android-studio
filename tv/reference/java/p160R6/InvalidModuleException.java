package p160R6;

import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: R6.A, reason: use source file name */
/* JADX INFO: compiled from: InvalidModuleException.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class InvalidModuleException extends IllegalStateException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvalidModuleException(String message) {
        super(message);
        Intrinsics.m19859f(message, "message");
    }
}
