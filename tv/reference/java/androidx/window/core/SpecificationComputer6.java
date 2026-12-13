package androidx.window.core;

import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.window.core.WindowStrictModeException, reason: use source file name */
/* JADX INFO: compiled from: SpecificationComputer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, m19802d2 = {"Landroidx/window/core/WindowStrictModeException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "(Ljava/lang/String;)V", "window_release"}, m19803k = 1, m19804mv = {1, 6, 0}, m19806xi = 48)
public final class SpecificationComputer6 extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpecificationComputer6(String message) {
        super(message);
        Intrinsics.m19859f(message, "message");
    }
}
