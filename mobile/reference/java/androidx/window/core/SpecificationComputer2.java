package androidx.window.core;

import android.util.Log;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: androidx.window.core.AndroidLogger, reason: use source file name */
/* JADX INFO: compiled from: SpecificationComputer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"Landroidx/window/core/AndroidLogger;", "Landroidx/window/core/Logger;", "<init>", "()V", "", "tag", "message", "Le7/E;", "debug", "(Ljava/lang/String;Ljava/lang/String;)V", "window_release"}, m34210k = 1, m34211mv = {1, 6, 0})
public final class SpecificationComputer2 implements SpecificationComputer4 {
    public static final SpecificationComputer2 INSTANCE = new SpecificationComputer2();

    private SpecificationComputer2() {
    }

    @Override // androidx.window.core.SpecificationComputer4
    public void debug(String tag, String message) {
        Intrinsics3.m34267g(tag, "tag");
        Intrinsics3.m34267g(message, "message");
        Log.d(tag, message);
    }
}
