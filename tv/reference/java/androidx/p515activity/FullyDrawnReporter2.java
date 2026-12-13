package androidx.p515activity;

import ch.qos.logback.core.net.SyslogConstants;
import p376m6.Result3;
import p376m6.Unit;
import p426r6.Continuation;
import p436s6.Intrinsics3;
import p446t6.ContinuationImpl3;
import p446t6.DebugMetadata;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.InlineMarker;

/* JADX INFO: renamed from: androidx.activity.FullyDrawnReporterKt, reason: use source file name */
/* JADX INFO: compiled from: FullyDrawnReporter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a5\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u001c\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, m19802d2 = {"Landroidx/activity/FullyDrawnReporter;", "Lkotlin/Function1;", "Lr6/d;", "Lm6/E;", "", "reporter", "reportWhenComplete", "(Landroidx/activity/FullyDrawnReporter;Lkotlin/jvm/functions/Function1;Lr6/d;)Ljava/lang/Object;", "activity_release"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class FullyDrawnReporter2 {

    /* JADX INFO: renamed from: androidx.activity.FullyDrawnReporterKt$reportWhenComplete$1 */
    /* JADX INFO: compiled from: FullyDrawnReporter.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = SyslogConstants.LOG_LOCAL6)
    @DebugMetadata(m24784c = "androidx.activity.FullyDrawnReporterKt", m24785f = "FullyDrawnReporter.kt", m24786l = {185}, m24787m = "reportWhenComplete")
    public static final class C21271 extends ContinuationImpl3 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C21271(Continuation<? super C21271> continuation) {
            super(continuation);
        }

        @Override // p446t6.ContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FullyDrawnReporter2.reportWhenComplete(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object, m6.E] */
    public static final Object reportWhenComplete(FullyDrawnReporter fullyDrawnReporter, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super Unit> continuation) throws Throwable {
        C21271 c21271;
        FullyDrawnReporter fullyDrawnReporter2;
        if (continuation instanceof C21271) {
            c21271 = (C21271) continuation;
            int i9 = c21271.label;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c21271.label = i9 - Integer.MIN_VALUE;
            } else {
                c21271 = new C21271(continuation);
            }
        } else {
            c21271 = new C21271(continuation);
        }
        Object obj = c21271.result;
        Object objM23916d = Intrinsics3.m23916d();
        int i10 = c21271.label;
        try {
            if (i10 == 0) {
                Result3.m21617b(obj);
                fullyDrawnReporter.addReporter();
                if (fullyDrawnReporter.isFullyDrawnReported()) {
                    return Unit.f18551a;
                }
                c21271.L$0 = fullyDrawnReporter;
                c21271.label = 1;
                fullyDrawnReporter2 = fullyDrawnReporter;
                if (function1.invoke(c21271) == objM23916d) {
                    return objM23916d;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                FullyDrawnReporter fullyDrawnReporter3 = (FullyDrawnReporter) c21271.L$0;
                Result3.m21617b(obj);
                fullyDrawnReporter2 = fullyDrawnReporter3;
            }
            InlineMarker.m19852b(1);
            fullyDrawnReporter2.removeReporter();
            InlineMarker.m19851a(1);
            fullyDrawnReporter = Unit.f18551a;
            return fullyDrawnReporter;
        } catch (Throwable th) {
            InlineMarker.m19852b(1);
            fullyDrawnReporter.removeReporter();
            InlineMarker.m19851a(1);
            throw th;
        }
    }

    private static final Object reportWhenComplete$$forInline(FullyDrawnReporter fullyDrawnReporter, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super Unit> continuation) {
        fullyDrawnReporter.addReporter();
        if (fullyDrawnReporter.isFullyDrawnReported()) {
            return Unit.f18551a;
        }
        try {
            function1.invoke(continuation);
            return Unit.f18551a;
        } finally {
            InlineMarker.m19852b(1);
            fullyDrawnReporter.removeReporter();
            InlineMarker.m19851a(1);
        }
    }
}
