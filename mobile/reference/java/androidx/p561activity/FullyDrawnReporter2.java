package androidx.p561activity;

import ch.qos.logback.core.net.SyslogConstants;
import p323e7.Result3;
import p323e7.Unit;
import p378j7.Continuation;
import p389k7.Intrinsics2;
import p400l7.ContinuationImpl3;
import p400l7.DebugMetadata;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.InlineMarker;

/* JADX INFO: renamed from: androidx.activity.FullyDrawnReporterKt, reason: use source file name */
/* JADX INFO: compiled from: FullyDrawnReporter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a5\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u001c\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, m34209d2 = {"Landroidx/activity/FullyDrawnReporter;", "Lkotlin/Function1;", "Lj7/d;", "Le7/E;", "", "reporter", "reportWhenComplete", "(Landroidx/activity/FullyDrawnReporter;Lkotlin/jvm/functions/Function1;Lj7/d;)Ljava/lang/Object;", "activity_release"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class FullyDrawnReporter2 {

    /* JADX INFO: renamed from: androidx.activity.FullyDrawnReporterKt$reportWhenComplete$1 */
    /* JADX INFO: compiled from: FullyDrawnReporter.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = SyslogConstants.LOG_LOCAL6)
    @DebugMetadata(m34385c = "androidx.activity.FullyDrawnReporterKt", m34386f = "FullyDrawnReporter.kt", m34387l = {185}, m34388m = "reportWhenComplete")
    public static final class C28481 extends ContinuationImpl3 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C28481(Continuation<? super C28481> continuation) {
            super(continuation);
        }

        @Override // p400l7.ContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FullyDrawnReporter2.reportWhenComplete(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [e7.E, java.lang.Object] */
    public static final Object reportWhenComplete(FullyDrawnReporter fullyDrawnReporter, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super Unit> continuation) throws Throwable {
        C28481 c28481;
        FullyDrawnReporter fullyDrawnReporter2;
        if (continuation instanceof C28481) {
            c28481 = (C28481) continuation;
            int i10 = c28481.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c28481.label = i10 - Integer.MIN_VALUE;
            } else {
                c28481 = new C28481(continuation);
            }
        } else {
            c28481 = new C28481(continuation);
        }
        Object obj = c28481.result;
        Object objM33856d = Intrinsics2.m33856d();
        int i11 = c28481.label;
        try {
            if (i11 == 0) {
                Result3.m27673b(obj);
                fullyDrawnReporter.addReporter();
                if (fullyDrawnReporter.isFullyDrawnReported()) {
                    return Unit.f31232a;
                }
                c28481.L$0 = fullyDrawnReporter;
                c28481.label = 1;
                fullyDrawnReporter2 = fullyDrawnReporter;
                if (function1.invoke(c28481) == objM33856d) {
                    return objM33856d;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                FullyDrawnReporter fullyDrawnReporter3 = (FullyDrawnReporter) c28481.L$0;
                Result3.m27673b(obj);
                fullyDrawnReporter2 = fullyDrawnReporter3;
            }
            InlineMarker.m34259b(1);
            fullyDrawnReporter2.removeReporter();
            InlineMarker.m34258a(1);
            fullyDrawnReporter = Unit.f31232a;
            return fullyDrawnReporter;
        } catch (Throwable th) {
            InlineMarker.m34259b(1);
            fullyDrawnReporter.removeReporter();
            InlineMarker.m34258a(1);
            throw th;
        }
    }

    private static final Object reportWhenComplete$$forInline(FullyDrawnReporter fullyDrawnReporter, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super Unit> continuation) {
        fullyDrawnReporter.addReporter();
        if (fullyDrawnReporter.isFullyDrawnReported()) {
            return Unit.f31232a;
        }
        try {
            function1.invoke(continuation);
            return Unit.f31232a;
        } finally {
            InlineMarker.m34259b(1);
            fullyDrawnReporter.removeReporter();
            InlineMarker.m34258a(1);
        }
    }
}
