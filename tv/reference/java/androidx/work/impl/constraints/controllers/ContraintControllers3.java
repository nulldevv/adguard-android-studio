package androidx.work.impl.constraints.controllers;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.work.impl.constraints.ConstraintListener;
import androidx.work.impl.constraints.WorkConstraintsTracker2;
import androidx.work.impl.constraints.trackers.ConstraintTracker;
import androidx.work.impl.model.WorkSpec;
import p016B6.InterfaceC0107a;
import p233Z7.Produce;
import p233Z7.Produce3;
import p243a8.C2057g;
import p243a8.Flow3;
import p376m6.Result3;
import p376m6.Unit;
import p426r6.Continuation;
import p436s6.Intrinsics3;
import p446t6.ContinuationImpl6;
import p446t6.DebugMetadata;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.work.impl.constraints.controllers.ConstraintController, reason: use source file name */
/* JADX INFO: compiled from: ContraintControllers.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00028\u0000H&¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0013R\u001a\u0010\u0019\u001a\u00020\u00148&X¦\u0004¢\u0006\f\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, m19802d2 = {"Landroidx/work/impl/constraints/controllers/ConstraintController;", "T", "", "Landroidx/work/impl/constraints/trackers/ConstraintTracker;", "tracker", "<init>", "(Landroidx/work/impl/constraints/trackers/ConstraintTracker;)V", "Landroidx/work/impl/model/WorkSpec;", "workSpec", "", "hasConstraint", "(Landroidx/work/impl/model/WorkSpec;)Z", "value", "isConstrained", "(Ljava/lang/Object;)Z", "La8/e;", "Landroidx/work/impl/constraints/ConstraintsState;", "track", "()La8/e;", "Landroidx/work/impl/constraints/trackers/ConstraintTracker;", "", "getReason", "()I", "getReason$annotations", "()V", "reason", "work-runtime_release"}, m19803k = 1, m19804mv = {1, 8, 0})
public abstract class ContraintControllers3<T> {
    private final ConstraintTracker<T> tracker;

    /* JADX INFO: renamed from: androidx.work.impl.constraints.controllers.ConstraintController$track$1 */
    /* JADX INFO: compiled from: ContraintControllers.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00020\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"T", "LZ7/r;", "Landroidx/work/impl/constraints/ConstraintsState;", "Lm6/E;", "<anonymous>", "(LZ7/r;)V"}, m19803k = 3, m19804mv = {1, 8, 0})
    @DebugMetadata(m24784c = "androidx.work.impl.constraints.controllers.ConstraintController$track$1", m24785f = "ContraintControllers.kt", m24786l = {ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE}, m24787m = "invokeSuspend")
    public static final class C32781 extends ContinuationImpl6 implements Function2<Produce3<? super WorkConstraintsTracker2>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ ContraintControllers3<T> this$0;

        /* JADX INFO: renamed from: androidx.work.impl.constraints.controllers.ConstraintController$track$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: ContraintControllers.kt */
        @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"T", "Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 8, 0})
        public static final class AnonymousClass1 extends Lambda implements InterfaceC0107a<Unit> {
            final /* synthetic */ ContraintControllers4 $listener;
            final /* synthetic */ ContraintControllers3<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ContraintControllers3 contraintControllers3, ContraintControllers4 contraintControllers4) {
                super(0);
                this.this$0 = contraintControllers3;
                this.$listener = contraintControllers4;
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ((ContraintControllers3) this.this$0).tracker.removeListener(this.$listener);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C32781(ContraintControllers3<T> contraintControllers3, Continuation<? super C32781> continuation) {
            super(2, continuation);
            this.this$0 = contraintControllers3;
        }

        @Override // p446t6.ContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C32781 c32781 = new C32781(this.this$0, continuation);
            c32781.L$0 = obj;
            return c32781;
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo26418invoke(Produce3<? super WorkConstraintsTracker2> produce3, Continuation<? super Unit> continuation) {
            return ((C32781) create(produce3, continuation)).invokeSuspend(Unit.f18551a);
        }

        @Override // p446t6.ContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM23916d = Intrinsics3.m23916d();
            int i9 = this.label;
            if (i9 == 0) {
                Result3.m21617b(obj);
                final Produce3 produce3 = (Produce3) this.L$0;
                final ContraintControllers3<T> contraintControllers3 = this.this$0;
                ConstraintListener<T> constraintListener = new ConstraintListener<T>() { // from class: androidx.work.impl.constraints.controllers.ConstraintController$track$1$listener$1
                    @Override // androidx.work.impl.constraints.ConstraintListener
                    public void onConstraintChanged(T newValue) {
                        produce3.mo8656N().mo8554l(contraintControllers3.isConstrained(newValue) ? new WorkConstraintsTracker2.ConstraintsNotMet(contraintControllers3.getReason()) : WorkConstraintsTracker2.ConstraintsMet.INSTANCE);
                    }
                };
                ((ContraintControllers3) this.this$0).tracker.addListener(constraintListener);
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, constraintListener);
                this.label = 1;
                if (Produce.m8652a(produce3, anonymousClass1, this) == objM23916d) {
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

    public ContraintControllers3(ConstraintTracker<T> tracker) {
        Intrinsics.m19859f(tracker, "tracker");
        this.tracker = tracker;
    }

    public abstract int getReason();

    public abstract boolean hasConstraint(WorkSpec workSpec);

    public final boolean isConstrained(WorkSpec workSpec) {
        Intrinsics.m19859f(workSpec, "workSpec");
        return hasConstraint(workSpec) && isConstrained(this.tracker.readSystemState());
    }

    public abstract boolean isConstrained(T value);

    public final Flow3<WorkConstraintsTracker2> track() {
        return C2057g.m8909c(new C32781(this, null));
    }

    public static /* synthetic */ void getReason$annotations() {
    }
}
