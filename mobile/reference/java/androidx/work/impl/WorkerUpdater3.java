package androidx.work.impl;

import androidx.work.impl.model.WorkSpec;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.work.impl.WorkerUpdater$updateWorkImpl$type$1, reason: use source file name */
/* JADX INFO: compiled from: WorkerUpdater.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "", "spec", "Landroidx/work/impl/model/WorkSpec;", "invoke"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = 48)
public final class WorkerUpdater3 extends Lambda implements Function1<WorkSpec, String> {
    public static final WorkerUpdater3 INSTANCE = new WorkerUpdater3();

    public WorkerUpdater3() {
        super(1);
    }

    @Override // p568kotlin.jvm.functions.Function1
    public final String invoke(WorkSpec spec) {
        Intrinsics3.m34267g(spec, "spec");
        return spec.isPeriodic() ? "Periodic" : "OneTime";
    }
}
