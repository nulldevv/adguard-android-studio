package androidx.work.impl;

import android.content.Context;
import androidx.work.Configuration;
import androidx.work.impl.constraints.trackers.Trackers;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import java.util.List;
import p488t7.InterfaceC10194r;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: androidx.work.impl.WorkManagerImplExtKt$WorkManagerImpl$1, reason: use source file name */
/* JADX INFO: compiled from: WorkManagerImplExt.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = 48)
public /* synthetic */ class WorkManagerImplExt2 extends FunctionReferenceImpl implements InterfaceC10194r<Context, Configuration, TaskExecutor, WorkDatabase, Trackers, Processor, List<? extends Scheduler>> {
    public static final WorkManagerImplExt2 INSTANCE = new WorkManagerImplExt2();

    public WorkManagerImplExt2() {
        super(6, WorkManagerImplExt.class, "createSchedulers", "createSchedulers(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/Trackers;Landroidx/work/impl/Processor;)Ljava/util/List;", 1);
    }

    @Override // p488t7.InterfaceC10194r
    public final List<Scheduler> invoke(Context p10, Configuration p11, TaskExecutor p12, WorkDatabase p13, Trackers p14, Processor p15) {
        Intrinsics3.m34267g(p10, "p0");
        Intrinsics3.m34267g(p11, "p1");
        Intrinsics3.m34267g(p12, "p2");
        Intrinsics3.m34267g(p13, "p3");
        Intrinsics3.m34267g(p14, "p4");
        Intrinsics3.m34267g(p15, "p5");
        return WorkManagerImplExt.createSchedulers(p10, p11, p12, p13, p14, p15);
    }
}
