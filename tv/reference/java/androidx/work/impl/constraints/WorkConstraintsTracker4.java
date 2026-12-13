package androidx.work.impl.constraints;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.work.Logger;
import androidx.work.impl.model.WorkSpec;
import p215X7.C1827i;
import p215X7.CompletableJob;
import p215X7.CoroutineDispatcher;
import p215X7.CoroutineScope;
import p215X7.CoroutineScope2;
import p215X7.Job3;
import p215X7.Job5;
import p243a8.Flow3;
import p243a8.FlowCollector;
import p376m6.Result3;
import p376m6.Unit;
import p426r6.Continuation;
import p436s6.Intrinsics3;
import p446t6.ContinuationImpl6;
import p446t6.DebugMetadata;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.work.impl.constraints.WorkConstraintsTrackerKt, reason: use source file name */
/* JADX INFO: compiled from: WorkConstraintsTracker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a)\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t\"\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m19802d2 = {"Landroidx/work/impl/constraints/WorkConstraintsTracker;", "Landroidx/work/impl/model/WorkSpec;", "spec", "LX7/D;", "dispatcher", "Landroidx/work/impl/constraints/OnConstraintsStateChangedListener;", "listener", "LX7/n0;", "listen", "(Landroidx/work/impl/constraints/WorkConstraintsTracker;Landroidx/work/impl/model/WorkSpec;LX7/D;Landroidx/work/impl/constraints/OnConstraintsStateChangedListener;)LX7/n0;", "", "TAG", "Ljava/lang/String;", "work-runtime_release"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class WorkConstraintsTracker4 {
    private static final String TAG;

    /* JADX INFO: renamed from: androidx.work.impl.constraints.WorkConstraintsTrackerKt$listen$1 */
    /* JADX INFO: compiled from: WorkConstraintsTracker.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LX7/G;", "Lm6/E;", "<anonymous>", "(LX7/G;)V"}, m19803k = 3, m19804mv = {1, 8, 0})
    @DebugMetadata(m24784c = "androidx.work.impl.constraints.WorkConstraintsTrackerKt$listen$1", m24785f = "WorkConstraintsTracker.kt", m24786l = {ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE}, m24787m = "invokeSuspend")
    public static final class C32771 extends ContinuationImpl6 implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WorkConstraintsTracker3 $listener;
        final /* synthetic */ WorkSpec $spec;
        final /* synthetic */ WorkConstraintsTracker $this_listen;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C32771(WorkConstraintsTracker workConstraintsTracker, WorkSpec workSpec, WorkConstraintsTracker3 workConstraintsTracker3, Continuation<? super C32771> continuation) {
            super(2, continuation);
            this.$this_listen = workConstraintsTracker;
            this.$spec = workSpec;
            this.$listener = workConstraintsTracker3;
        }

        @Override // p446t6.ContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C32771(this.$this_listen, this.$spec, this.$listener, continuation);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo26418invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C32771) create(coroutineScope, continuation)).invokeSuspend(Unit.f18551a);
        }

        @Override // p446t6.ContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM23916d = Intrinsics3.m23916d();
            int i9 = this.label;
            if (i9 == 0) {
                Result3.m21617b(obj);
                Flow3<WorkConstraintsTracker2> flow3Track = this.$this_listen.track(this.$spec);
                final WorkConstraintsTracker3 workConstraintsTracker3 = this.$listener;
                final WorkSpec workSpec = this.$spec;
                FlowCollector<? super WorkConstraintsTracker2> flowCollector = new FlowCollector() { // from class: androidx.work.impl.constraints.WorkConstraintsTrackerKt.listen.1.1
                    public final Object emit(WorkConstraintsTracker2 workConstraintsTracker2, Continuation<? super Unit> continuation) {
                        workConstraintsTracker3.onConstraintsStateChanged(workSpec, workConstraintsTracker2);
                        return Unit.f18551a;
                    }

                    @Override // p243a8.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((WorkConstraintsTracker2) obj2, (Continuation<? super Unit>) continuation);
                    }
                };
                this.label = 1;
                if (flow3Track.collect(flowCollector, this) == objM23916d) {
                    return objM23916d;
                }
            } else {
                if (i9 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Result3.m21617b(obj);
            }
            return Unit.f18551a;
        }
    }

    static {
        String strTagWithPrefix = Logger.tagWithPrefix("WorkConstraintsTracker");
        Intrinsics.m19858e(strTagWithPrefix, "tagWithPrefix(\"WorkConstraintsTracker\")");
        TAG = strTagWithPrefix;
    }

    public static final Job3 listen(WorkConstraintsTracker workConstraintsTracker, WorkSpec spec, CoroutineDispatcher dispatcher, WorkConstraintsTracker3 listener) {
        Intrinsics.m19859f(workConstraintsTracker, "<this>");
        Intrinsics.m19859f(spec, "spec");
        Intrinsics.m19859f(dispatcher, "dispatcher");
        Intrinsics.m19859f(listener, "listener");
        CompletableJob completableJobM8011b = Job5.m8011b(null, 1, null);
        C1827i.m7948b(CoroutineScope2.m7834a(dispatcher.plus(completableJobM8011b)), null, null, new C32771(workConstraintsTracker, spec, listener, null), 3, null);
        return completableJobM8011b;
    }
}
