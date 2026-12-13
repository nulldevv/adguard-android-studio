package androidx.p515activity;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import p016B6.InterfaceC0107a;
import p233Z7.Produce;
import p233Z7.Produce3;
import p376m6.Result3;
import p376m6.Unit;
import p426r6.Continuation;
import p436s6.Intrinsics3;
import p446t6.ContinuationImpl6;
import p446t6.DebugMetadata;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1, reason: use source file name */
/* JADX INFO: compiled from: PipHintTracker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"LZ7/r;", "Landroid/graphics/Rect;", "Lm6/E;", "<anonymous>", "(LZ7/r;)V"}, m19803k = 3, m19804mv = {1, 8, 0})
@DebugMetadata(m24784c = "androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1", m24785f = "PipHintTracker.kt", m24786l = {85}, m24787m = "invokeSuspend")
public final class PipHintTracker4 extends ContinuationImpl6 implements Function2<Produce3<? super Rect>, Continuation<? super Unit>, Object> {
    final /* synthetic */ View $view;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1$1 */
    /* JADX INFO: compiled from: PipHintTracker.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class C21361 extends Lambda implements InterfaceC0107a<Unit> {
        final /* synthetic */ PipHintTracker5 $attachStateChangeListener;
        final /* synthetic */ View.OnLayoutChangeListener $layoutChangeListener;
        final /* synthetic */ ViewTreeObserver.OnScrollChangedListener $scrollChangeListener;
        final /* synthetic */ View $view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21361(View view, ViewTreeObserver.OnScrollChangedListener onScrollChangedListener, View.OnLayoutChangeListener onLayoutChangeListener, PipHintTracker5 pipHintTracker5) {
            super(0);
            this.$view = view;
            this.$scrollChangeListener = onScrollChangedListener;
            this.$layoutChangeListener = onLayoutChangeListener;
            this.$attachStateChangeListener = pipHintTracker5;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.$view.getViewTreeObserver().removeOnScrollChangedListener(this.$scrollChangeListener);
            this.$view.removeOnLayoutChangeListener(this.$layoutChangeListener);
            this.$view.removeOnAttachStateChangeListener(this.$attachStateChangeListener);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PipHintTracker4(View view, Continuation<? super PipHintTracker4> continuation) {
        super(2, continuation);
        this.$view = view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(Produce3 produce3, View view, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        if (i9 == i13 && i11 == i15 && i10 == i14 && i12 == i16) {
            return;
        }
        produce3.mo8554l(Activity.trackPipAnimationHintView$positionInWindow(view));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$1(Produce3 produce3, View view) {
        produce3.mo8554l(Activity.trackPipAnimationHintView$positionInWindow(view));
    }

    @Override // p446t6.ContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PipHintTracker4 pipHintTracker4 = new PipHintTracker4(this.$view, continuation);
        pipHintTracker4.L$0 = obj;
        return pipHintTracker4;
    }

    @Override // p522kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo26418invoke(Produce3<? super Rect> produce3, Continuation<? super Unit> continuation) {
        return ((PipHintTracker4) create(produce3, continuation)).invokeSuspend(Unit.f18551a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.view.View$OnAttachStateChangeListener, androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1$attachStateChangeListener$1] */
    @Override // p446t6.ContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM23916d = Intrinsics3.m23916d();
        int i9 = this.label;
        if (i9 == 0) {
            Result3.m21617b(obj);
            final Produce3 produce3 = (Produce3) this.L$0;
            final View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: androidx.activity.l
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                    PipHintTracker4.invokeSuspend$lambda$0(produce3, view, i10, i11, i12, i13, i14, i15, i16, i17);
                }
            };
            final View view = this.$view;
            final ViewTreeObserver.OnScrollChangedListener onScrollChangedListener = new ViewTreeObserver.OnScrollChangedListener() { // from class: androidx.activity.m
                @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                public final void onScrollChanged() {
                    PipHintTracker4.invokeSuspend$lambda$1(produce3, view);
                }
            };
            final View view2 = this.$view;
            ?? r9 = new View.OnAttachStateChangeListener() { // from class: androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1$attachStateChangeListener$1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View v9) {
                    produce3.mo8554l(Activity.trackPipAnimationHintView$positionInWindow(view2));
                    view2.getViewTreeObserver().addOnScrollChangedListener(onScrollChangedListener);
                    view2.addOnLayoutChangeListener(onLayoutChangeListener);
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View v9) {
                    v9.getViewTreeObserver().removeOnScrollChangedListener(onScrollChangedListener);
                    v9.removeOnLayoutChangeListener(onLayoutChangeListener);
                }
            };
            if (PipHintTracker.INSTANCE.isAttachedToWindow(this.$view)) {
                produce3.mo8554l(Activity.trackPipAnimationHintView$positionInWindow(this.$view));
                this.$view.getViewTreeObserver().addOnScrollChangedListener(onScrollChangedListener);
                this.$view.addOnLayoutChangeListener(onLayoutChangeListener);
            }
            this.$view.addOnAttachStateChangeListener(r9);
            C21361 c21361 = new C21361(this.$view, onScrollChangedListener, onLayoutChangeListener, r9);
            this.label = 1;
            if (Produce.m8652a(produce3, c21361, this) == objM23916d) {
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
