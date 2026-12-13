package androidx.work.impl;

import android.content.Context;
import androidx.work.Configuration;
import androidx.work.impl.constraints.trackers.Trackers;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import java.util.List;
import p016B6.InterfaceC0124r;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.work.impl.WorkManagerImplExtKt$WorkManagerImpl$1, reason: use source file name */
/* JADX INFO: compiled from: WorkManagerImplExt.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
public /* synthetic */ class WorkManagerImplExt2 extends FunctionReferenceImpl implements InterfaceC0124r<Context, Configuration, TaskExecutor, WorkDatabase, Trackers, Processor, List<? extends Scheduler>> {
    public static final WorkManagerImplExt2 INSTANCE = new WorkManagerImplExt2();

    public WorkManagerImplExt2() {
        super(6, WorkManagerImplExt.class, "createSchedulers", "createSchedulers(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/Trackers;Landroidx/work/impl/Processor;)Ljava/util/List;", 1);
    }

    @Override // p016B6.InterfaceC0124r
    public final List<Scheduler> invoke(Context p9, Configuration p10, TaskExecutor p11, WorkDatabase p12, Trackers p13, Processor p14) {
        Intrinsics.m19859f(p9, "p0");
        Intrinsics.m19859f(p10, "p1");
        Intrinsics.m19859f(p11, "p2");
        Intrinsics.m19859f(p12, "p3");
        Intrinsics.m19859f(p13, "p4");
        Intrinsics.m19859f(p14, "p5");
        return WorkManagerImplExt.createSchedulers(p9, p10, p11, p12, p13, p14);
    }
}
