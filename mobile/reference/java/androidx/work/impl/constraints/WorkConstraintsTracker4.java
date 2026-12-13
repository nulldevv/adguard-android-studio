package androidx.work.impl.constraints;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.work.Logger;
import androidx.work.impl.model.WorkSpec;
import p159P8.C1752i;
import p159P8.CompletableJob;
import p159P8.CoroutineDispatcher;
import p159P8.CoroutineScope;
import p159P8.CoroutineScope2;
import p159P8.Job3;
import p159P8.Job5;
import p189S8.Flow3;
import p189S8.FlowCollector;
import p323e7.Result3;
import p323e7.Unit;
import p378j7.Continuation;
import p389k7.Intrinsics2;
import p400l7.ContinuationImpl6;
import p400l7.DebugMetadata;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: androidx.work.impl.constraints.WorkConstraintsTrackerKt, reason: use source file name */
/* JADX INFO: compiled from: WorkConstraintsTracker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a)\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t\"\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"Landroidx/work/impl/constraints/WorkConstraintsTracker;", "Landroidx/work/impl/model/WorkSpec;", "spec", "LP8/D;", "dispatcher", "Landroidx/work/impl/constraints/OnConstraintsStateChangedListener;", "listener", "LP8/n0;", "listen", "(Landroidx/work/impl/constraints/WorkConstraintsTracker;Landroidx/work/impl/model/WorkSpec;LP8/D;Landroidx/work/impl/constraints/OnConstraintsStateChangedListener;)LP8/n0;", "", "TAG", "Ljava/lang/String;", "work-runtime_release"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class WorkConstraintsTracker4 {
    private static final String TAG;

    /* JADX INFO: renamed from: androidx.work.impl.constraints.WorkConstraintsTrackerKt$listen$1 */
    /* JADX INFO: compiled from: WorkConstraintsTracker.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LP8/G;", "Le7/E;", "<anonymous>", "(LP8/G;)V"}, m34210k = 3, m34211mv = {1, 8, 0})
    @DebugMetadata(m34385c = "androidx.work.impl.constraints.WorkConstraintsTrackerKt$listen$1", m34386f = "WorkConstraintsTracker.kt", m34387l = {ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE}, m34388m = "invokeSuspend")
    public static final class C39981 extends ContinuationImpl6 implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WorkConstraintsTracker3 $listener;
        final /* synthetic */ WorkSpec $spec;
        final /* synthetic */ WorkConstraintsTracker $this_listen;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C39981(WorkConstraintsTracker workConstraintsTracker, WorkSpec workSpec, WorkConstraintsTracker3 workConstraintsTracker3, Continuation<? super C39981> continuation) {
            super(2, continuation);
            this.$this_listen = workConstraintsTracker;
            this.$spec = workSpec;
            this.$listener = workConstraintsTracker3;
        }

        @Override // p400l7.ContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C39981(this.$this_listen, this.$spec, this.$listener, continuation);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo40893invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C39981) create(coroutineScope, continuation)).invokeSuspend(Unit.f31232a);
        }

        @Override // p400l7.ContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM33856d = Intrinsics2.m33856d();
            int i10 = this.label;
            if (i10 == 0) {
                Result3.m27673b(obj);
                Flow3<WorkConstraintsTracker2> flow3Track = this.$this_listen.track(this.$spec);
                final WorkConstraintsTracker3 workConstraintsTracker3 = this.$listener;
                final WorkSpec workSpec = this.$spec;
                FlowCollector<? super WorkConstraintsTracker2> flowCollector = new FlowCollector() { // from class: androidx.work.impl.constraints.WorkConstraintsTrackerKt.listen.1.1
                    public final Object emit(WorkConstraintsTracker2 workConstraintsTracker2, Continuation<? super Unit> continuation) {
                        workConstraintsTracker3.onConstraintsStateChanged(workSpec, workConstraintsTracker2);
                        return Unit.f31232a;
                    }

                    @Override // p189S8.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((WorkConstraintsTracker2) obj2, (Continuation<? super Unit>) continuation);
                    }
                };
                this.label = 1;
                if (flow3Track.collect(flowCollector, this) == objM33856d) {
                    return objM33856d;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Result3.m27673b(obj);
            }
            return Unit.f31232a;
        }
    }

    static {
        String strTagWithPrefix = Logger.tagWithPrefix("WorkConstraintsTracker");
        Intrinsics3.m34266f(strTagWithPrefix, "tagWithPrefix(\"WorkConstraintsTracker\")");
        TAG = strTagWithPrefix;
    }

    public static final Job3 listen(WorkConstraintsTracker workConstraintsTracker, WorkSpec spec, CoroutineDispatcher dispatcher, WorkConstraintsTracker3 listener) {
        Intrinsics3.m34267g(workConstraintsTracker, "<this>");
        Intrinsics3.m34267g(spec, "spec");
        Intrinsics3.m34267g(dispatcher, "dispatcher");
        Intrinsics3.m34267g(listener, "listener");
        CompletableJob completableJobM10022b = Job5.m10022b(null, 1, null);
        C1752i.m9959b(CoroutineScope2.m9845a(dispatcher.plus(completableJobM10022b)), null, null, new C39981(workConstraintsTracker, spec, listener, null), 3, null);
        return completableJobM10022b;
    }
}
