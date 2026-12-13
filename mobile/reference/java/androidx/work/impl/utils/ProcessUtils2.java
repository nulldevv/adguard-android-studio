package androidx.work.impl.utils;

import android.app.Application;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: androidx.work.impl.utils.Api28Impl, reason: use source file name */
/* JADX INFO: compiled from: ProcessUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi(28)
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"Landroidx/work/impl/utils/Api28Impl;", "", "()V", "processName", "", "getProcessName", "()Ljava/lang/String;", "work-runtime_release"}, m34210k = 1, m34211mv = {1, 8, 0}, m34213xi = 48)
final class ProcessUtils2 {
    public static final ProcessUtils2 INSTANCE = new ProcessUtils2();

    private ProcessUtils2() {
    }

    @DoNotInline
    public final String getProcessName() {
        String processName = Application.getProcessName();
        Intrinsics3.m34266f(processName, "getProcessName()");
        return processName;
    }
}
