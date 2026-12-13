package p189S8;

import p323e7.Result3;
import p323e7.Unit;
import p378j7.Continuation;
import p389k7.Intrinsics2;
import p400l7.ContinuationImpl3;
import p400l7.DebugMetadata;
import p559T8.SafeCollector3;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: S8.a, reason: use source file name */
/* JADX INFO: compiled from: Flow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0086@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000b\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H¦@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, m34209d2 = {"LS8/a;", "T", "LS8/e;", "", "<init>", "()V", "LS8/f;", "collector", "Le7/E;", "collect", "(LS8/f;Lj7/d;)Ljava/lang/Object;", "c", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public abstract class Flow2<T> implements Flow3<T> {

    /* JADX INFO: renamed from: S8.a$a */
    /* JADX INFO: compiled from: Flow.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = 48)
    @DebugMetadata(m34385c = "kotlinx.coroutines.flow.AbstractFlow", m34386f = "Flow.kt", m34387l = {230}, m34388m = "collect")
    public static final class a extends ContinuationImpl3 {

        /* JADX INFO: renamed from: e */
        public Object f9554e;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f9555i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Flow2<T> f9556j;

        /* JADX INFO: renamed from: k */
        public int f9557k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Flow2<T> flow2, Continuation<? super a> continuation) {
            super(continuation);
            this.f9556j = flow2;
        }

        @Override // p400l7.ContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f9555i = obj;
            this.f9557k |= Integer.MIN_VALUE;
            return this.f9556j.collect(null, this);
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract Object mo11032c(FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p189S8.Flow3
    public final Object collect(FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation) throws Throwable {
        a aVar;
        Throwable th;
        SafeCollector3 safeCollector3;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f9557k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f9557k = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, continuation);
            }
        } else {
            aVar = new a(this, continuation);
        }
        Object obj = aVar.f9555i;
        Object objM33856d = Intrinsics2.m33856d();
        int i11 = aVar.f9557k;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            safeCollector3 = (SafeCollector3) aVar.f9554e;
            try {
                Result3.m27673b(obj);
                safeCollector3.releaseIntercepted();
                return Unit.f31232a;
            } catch (Throwable th2) {
                th = th2;
                safeCollector3.releaseIntercepted();
                throw th;
            }
        }
        Result3.m27673b(obj);
        SafeCollector3 safeCollector4 = new SafeCollector3(flowCollector, aVar.getContext());
        try {
            aVar.f9554e = safeCollector4;
            aVar.f9557k = 1;
            if (mo11032c(safeCollector4, aVar) == objM33856d) {
                return objM33856d;
            }
            safeCollector3 = safeCollector4;
            safeCollector3.releaseIntercepted();
            return Unit.f31232a;
        } catch (Throwable th3) {
            th = th3;
            safeCollector3 = safeCollector4;
            safeCollector3.releaseIntercepted();
            throw th;
        }
    }
}
