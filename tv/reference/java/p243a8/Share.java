package p243a8;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p376m6.Result3;
import p376m6.Unit;
import p426r6.Continuation;
import p436s6.Intrinsics3;
import p446t6.ContinuationImpl3;
import p446t6.DebugMetadata;
import p520b8.SafeCollector3;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: a8.A, reason: use source file name */
/* JADX INFO: compiled from: Share.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002J\u001b\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u0000H\u0096Aø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\u0007\u001a\u00020\u0004H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR9\u0010\u0011\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f8\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, m19802d2 = {"La8/A;", "T", "La8/f;", "value", "Lm6/E;", "emit", "(Ljava/lang/Object;Lr6/d;)Ljava/lang/Object;", "b", "(Lr6/d;)Ljava/lang/Object;", "e", "La8/f;", "collector", "Lkotlin/Function2;", "Lr6/d;", "", IntegerTokenConverter.CONVERTER_KEY, "Lkotlin/jvm/functions/Function2;", "action", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class Share<T> implements FlowCollector<T> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final FlowCollector<T> collector;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Function2<FlowCollector<? super T>, Continuation<? super Unit>, Object> action;

    /* JADX INFO: renamed from: a8.A$a */
    /* JADX INFO: compiled from: Share.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
    @DebugMetadata(m24784c = "kotlinx.coroutines.flow.SubscribedFlowCollector", m24785f = "Share.kt", m24786l = {419, TypedValues.Cycle.TYPE_WAVE_PERIOD}, m24787m = "onSubscription")
    public static final class a extends ContinuationImpl3 {

        /* JADX INFO: renamed from: e */
        public Object f7112e;

        /* JADX INFO: renamed from: i */
        public Object f7113i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f7114j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Share<T> f7115k;

        /* JADX INFO: renamed from: l */
        public int f7116l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Share<T> share, Continuation<? super a> continuation) {
            super(continuation);
            this.f7115k = share;
        }

        @Override // p446t6.ContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f7114j = obj;
            this.f7116l |= Integer.MIN_VALUE;
            return this.f7115k.m8902b(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [b8.p] */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
    /* JADX INFO: renamed from: b */
    public final Object m8902b(Continuation<? super Unit> continuation) throws Throwable {
        a aVar;
        SafeCollector3 safeCollector3;
        Share<T> share;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i9 = aVar.f7116l;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                aVar.f7116l = i9 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, continuation);
            }
        } else {
            aVar = new a(this, continuation);
        }
        Object obj = aVar.f7114j;
        Object objM23916d = Intrinsics3.m23916d();
        ?? r9 = aVar.f7116l;
        try {
            if (r9 != 0) {
                if (r9 == 1) {
                    safeCollector3 = (SafeCollector3) aVar.f7113i;
                    share = (Share) aVar.f7112e;
                    Result3.m21617b(obj);
                } else {
                    if (r9 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Result3.m21617b(obj);
                }
                return Unit.f18551a;
            }
            Result3.m21617b(obj);
            safeCollector3 = new SafeCollector3(this.collector, aVar.getContext());
            Function2<FlowCollector<? super T>, Continuation<? super Unit>, Object> function2 = this.action;
            aVar.f7112e = this;
            aVar.f7113i = safeCollector3;
            aVar.f7116l = 1;
            if (function2.mo26418invoke(safeCollector3, aVar) == objM23916d) {
                return objM23916d;
            }
            share = this;
            safeCollector3.releaseIntercepted();
            FlowCollector<T> flowCollector = share.collector;
            r9 = flowCollector instanceof Share;
            if (r9 == 0) {
                return Unit.f18551a;
            }
            aVar.f7112e = null;
            aVar.f7113i = null;
            aVar.f7116l = 2;
            if (((Share) flowCollector).m8902b(aVar) == objM23916d) {
                return objM23916d;
            }
            return Unit.f18551a;
        } catch (Throwable th) {
            r9.releaseIntercepted();
            throw th;
        }
    }

    @Override // p243a8.FlowCollector
    public Object emit(T t9, Continuation<? super Unit> continuation) {
        return this.collector.emit(t9, continuation);
    }
}
