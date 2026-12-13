package p243a8;

import p376m6.Result3;
import p376m6.Unit;
import p426r6.Continuation;
import p436s6.Intrinsics3;
import p446t6.ContinuationImpl3;
import p446t6.DebugMetadata;
import p520b8.SafeCollector3;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: a8.a, reason: use source file name */
/* JADX INFO: compiled from: Flow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0086@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000b\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H¦@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, m19802d2 = {"La8/a;", "T", "La8/e;", "", "<init>", "()V", "La8/f;", "collector", "Lm6/E;", "collect", "(La8/f;Lr6/d;)Ljava/lang/Object;", "c", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public abstract class Flow2<T> implements Flow3<T> {

    /* JADX INFO: renamed from: a8.a$a */
    /* JADX INFO: compiled from: Flow.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
    @DebugMetadata(m24784c = "kotlinx.coroutines.flow.AbstractFlow", m24785f = "Flow.kt", m24786l = {230}, m24787m = "collect")
    public static final class a extends ContinuationImpl3 {

        /* JADX INFO: renamed from: e */
        public Object f7118e;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f7119i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Flow2<T> f7120j;

        /* JADX INFO: renamed from: k */
        public int f7121k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Flow2<T> flow2, Continuation<? super a> continuation) {
            super(continuation);
            this.f7120j = flow2;
        }

        @Override // p446t6.ContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f7119i = obj;
            this.f7121k |= Integer.MIN_VALUE;
            return this.f7120j.collect(null, this);
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract Object mo8903c(FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p243a8.Flow3
    public final Object collect(FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation) throws Throwable {
        a aVar;
        Throwable th;
        SafeCollector3 safeCollector3;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i9 = aVar.f7121k;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                aVar.f7121k = i9 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, continuation);
            }
        } else {
            aVar = new a(this, continuation);
        }
        Object obj = aVar.f7119i;
        Object objM23916d = Intrinsics3.m23916d();
        int i10 = aVar.f7121k;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            safeCollector3 = (SafeCollector3) aVar.f7118e;
            try {
                Result3.m21617b(obj);
                safeCollector3.releaseIntercepted();
                return Unit.f18551a;
            } catch (Throwable th2) {
                th = th2;
                safeCollector3.releaseIntercepted();
                throw th;
            }
        }
        Result3.m21617b(obj);
        SafeCollector3 safeCollector4 = new SafeCollector3(flowCollector, aVar.getContext());
        try {
            aVar.f7118e = safeCollector4;
            aVar.f7121k = 1;
            if (mo8903c(safeCollector4, aVar) == objM23916d) {
                return objM23916d;
            }
            safeCollector3 = safeCollector4;
            safeCollector3.releaseIntercepted();
            return Unit.f18551a;
        } catch (Throwable th3) {
            th = th3;
            safeCollector3 = safeCollector4;
            safeCollector3.releaseIntercepted();
            throw th;
        }
    }
}
