package p189S8;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p323e7.Result3;
import p323e7.Unit;
import p378j7.Continuation;
import p389k7.Intrinsics2;
import p400l7.ContinuationImpl3;
import p400l7.DebugMetadata;
import p559T8.SafeCollector3;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: S8.A, reason: use source file name */
/* JADX INFO: compiled from: Share.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002J\u001b\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u0000H\u0096Aø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\u0007\u001a\u00020\u0004H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR9\u0010\u0011\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f8\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, m34209d2 = {"LS8/A;", "T", "LS8/f;", "value", "Le7/E;", "emit", "(Ljava/lang/Object;Lj7/d;)Ljava/lang/Object;", "b", "(Lj7/d;)Ljava/lang/Object;", "e", "LS8/f;", "collector", "Lkotlin/Function2;", "Lj7/d;", "", IntegerTokenConverter.CONVERTER_KEY, "Lkotlin/jvm/functions/Function2;", "action", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class Share<T> implements FlowCollector<T> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final FlowCollector<T> collector;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Function2<FlowCollector<? super T>, Continuation<? super Unit>, Object> action;

    /* JADX INFO: renamed from: S8.A$a */
    /* JADX INFO: compiled from: Share.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = 48)
    @DebugMetadata(m34385c = "kotlinx.coroutines.flow.SubscribedFlowCollector", m34386f = "Share.kt", m34387l = {419, TypedValues.Cycle.TYPE_WAVE_PERIOD}, m34388m = "onSubscription")
    public static final class a extends ContinuationImpl3 {

        /* JADX INFO: renamed from: e */
        public Object f9548e;

        /* JADX INFO: renamed from: i */
        public Object f9549i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f9550j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Share<T> f9551k;

        /* JADX INFO: renamed from: l */
        public int f9552l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Share<T> share, Continuation<? super a> continuation) {
            super(continuation);
            this.f9551k = share;
        }

        @Override // p400l7.ContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f9550j = obj;
            this.f9552l |= Integer.MIN_VALUE;
            return this.f9551k.m11031b(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [T8.p] */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
    /* JADX INFO: renamed from: b */
    public final Object m11031b(Continuation<? super Unit> continuation) throws Throwable {
        a aVar;
        SafeCollector3 safeCollector3;
        Share<T> share;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f9552l;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f9552l = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, continuation);
            }
        } else {
            aVar = new a(this, continuation);
        }
        Object obj = aVar.f9550j;
        Object objM33856d = Intrinsics2.m33856d();
        ?? r10 = aVar.f9552l;
        try {
            if (r10 != 0) {
                if (r10 == 1) {
                    safeCollector3 = (SafeCollector3) aVar.f9549i;
                    share = (Share) aVar.f9548e;
                    Result3.m27673b(obj);
                } else {
                    if (r10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Result3.m27673b(obj);
                }
                return Unit.f31232a;
            }
            Result3.m27673b(obj);
            safeCollector3 = new SafeCollector3(this.collector, aVar.getContext());
            Function2<FlowCollector<? super T>, Continuation<? super Unit>, Object> function2 = this.action;
            aVar.f9548e = this;
            aVar.f9549i = safeCollector3;
            aVar.f9552l = 1;
            if (function2.mo40893invoke(safeCollector3, aVar) == objM33856d) {
                return objM33856d;
            }
            share = this;
            safeCollector3.releaseIntercepted();
            FlowCollector<T> flowCollector = share.collector;
            r10 = flowCollector instanceof Share;
            if (r10 == 0) {
                return Unit.f31232a;
            }
            aVar.f9548e = null;
            aVar.f9549i = null;
            aVar.f9552l = 2;
            if (((Share) flowCollector).m11031b(aVar) == objM33856d) {
                return objM33856d;
            }
            return Unit.f31232a;
        } catch (Throwable th) {
            r10.releaseIntercepted();
            throw th;
        }
    }

    @Override // p189S8.FlowCollector
    public Object emit(T t10, Continuation<? super Unit> continuation) {
        return this.collector.emit(t10, continuation);
    }
}
