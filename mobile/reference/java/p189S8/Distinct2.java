package p189S8;

import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: S8.k, reason: use source file name */
/* JADX INFO: compiled from: Distinct.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u001a#\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0002\u0010\u0003\u001aY\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u001c\u0010\t\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000b\"$\u0010\r\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\f\"*\u0010\u000f\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000e¨\u0006\u0010"}, m34209d2 = {"T", "LS8/e;", "a", "(LS8/e;)LS8/e;", "Lkotlin/Function1;", "", "keySelector", "Lkotlin/Function2;", "", "areEquivalent", "b", "(LS8/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)LS8/e;", "Lkotlin/jvm/functions/Function1;", "defaultKeySelector", "Lkotlin/jvm/functions/Function2;", "defaultAreEquivalent", "kotlinx-coroutines-core"}, m34210k = 5, m34211mv = {1, 8, 0}, m34214xs = "kotlinx/coroutines/flow/FlowKt")
public final /* synthetic */ class Distinct2 {

    /* JADX INFO: renamed from: a */
    public static final Function1<Object, Object> f9579a = b.f9582e;

    /* JADX INFO: renamed from: b */
    public static final Function2<Object, Object, Boolean> f9580b = a.f9581e;

    /* JADX INFO: renamed from: S8.k$a */
    /* JADX INFO: compiled from: Distinct.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "old", "new", "", "a", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class a extends Lambda implements Function2<Object, Object, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final a f9581e = new a();

        public a() {
            super(2);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean mo40893invoke(Object obj, Object obj2) {
            return Boolean.valueOf(Intrinsics3.m34262b(obj, obj2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final <T> Flow3<T> m11051a(Flow3<? extends T> flow3) {
        return flow3 instanceof StateFlow2 ? flow3 : m11052b(flow3, f9579a, f9580b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static final <T> Flow3<T> m11052b(Flow3<? extends T> flow3, Function1<? super T, ? extends Object> function1, Function2<Object, Object, Boolean> function2) {
        if (flow3 instanceof Distinct) {
            Distinct distinct = (Distinct) flow3;
            if (distinct.keySelector == function1 && distinct.areEquivalent == function2) {
                return flow3;
            }
        }
        return new Distinct(flow3, function1, function2);
    }

    /* JADX INFO: renamed from: S8.k$b */
    /* JADX INFO: compiled from: Distinct.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "it", "invoke"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = 48)
    public static final class b extends Lambda implements Function1<Object, Object> {

        /* JADX INFO: renamed from: e */
        public static final b f9582e = new b();

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return obj;
        }
    }
}
