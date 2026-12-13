package p520b8;

import p016B6.InterfaceC0121o;
import p243a8.FlowCollector;
import p376m6.Unit;
import p426r6.Continuation;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: renamed from: b8.q, reason: use source file name and from Kotlin metadata */
/* JADX INFO: compiled from: SafeCollector.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\"D\u0010\t\u001a,\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00008\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\u0007\u0010\b¨\u0006\n"}, m19802d2 = {"Lkotlin/Function3;", "La8/f;", "", "Lr6/d;", "Lm6/E;", "a", "LB6/o;", "getEmitFun$annotations", "()V", "emitFun", "kotlinx-coroutines-core"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class Function3 {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC0121o<FlowCollector<Object>, Object, Continuation<? super Unit>, Object> f8398a;

    /* JADX INFO: renamed from: b8.q$a */
    /* JADX INFO: compiled from: SafeCollector.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements InterfaceC0121o<FlowCollector<? super Object>, Object, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: e */
        public static final a f8399e = new a();

        public a() {
            super(3, FlowCollector.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // p016B6.InterfaceC0121o
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final Object invoke(FlowCollector<Object> flowCollector, Object obj, Continuation<? super Unit> continuation) {
            return flowCollector.emit(obj, continuation);
        }
    }

    static {
        a aVar = a.f8399e;
        Intrinsics.m19857d(aVar, "null cannot be cast to non-null type kotlin.Function3<kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>, kotlin.Any?, kotlin.coroutines.Continuation<kotlin.Unit>, kotlin.Any?>");
        f8398a = (InterfaceC0121o) TypeIntrinsics.m19827f(aVar, 3);
    }
}
