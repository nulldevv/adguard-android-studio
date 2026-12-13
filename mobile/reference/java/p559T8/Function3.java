package p559T8;

import p189S8.FlowCollector;
import p323e7.Unit;
import p378j7.Continuation;
import p488t7.InterfaceC10191o;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: renamed from: T8.q, reason: use source file name and from Kotlin metadata */
/* JADX INFO: compiled from: SafeCollector.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\"D\u0010\t\u001a,\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00008\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\u0007\u0010\b¨\u0006\n"}, m34209d2 = {"Lkotlin/Function3;", "LS8/f;", "", "Lj7/d;", "Le7/E;", "a", "Lt7/o;", "getEmitFun$annotations", "()V", "emitFun", "kotlinx-coroutines-core"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class Function3 {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC10191o<FlowCollector<Object>, Object, Continuation<? super Unit>, Object> f10209a;

    /* JADX INFO: renamed from: T8.q$a */
    /* JADX INFO: compiled from: SafeCollector.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements InterfaceC10191o<FlowCollector<? super Object>, Object, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: e */
        public static final a f10210e = new a();

        public a() {
            super(3, FlowCollector.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // p488t7.InterfaceC10191o
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(FlowCollector<Object> flowCollector, Object obj, Continuation<? super Unit> continuation) {
            return flowCollector.emit(obj, continuation);
        }
    }

    static {
        a aVar = a.f10210e;
        Intrinsics3.m34265e(aVar, "null cannot be cast to non-null type kotlin.Function3<kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>, kotlin.Any?, kotlin.coroutines.Continuation<kotlin.Unit>, kotlin.Any?>");
        f10209a = (InterfaceC10191o) TypeIntrinsics.m34234f(aVar, 3);
    }
}
