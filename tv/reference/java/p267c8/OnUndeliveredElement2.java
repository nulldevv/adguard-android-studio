package p267c8;

import ch.qos.logback.core.CoreConstants;
import p215X7.CoroutineExceptionHandler2;
import p376m6.C6618b;
import p376m6.Unit;
import p426r6.CoroutineContext4;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: c8.x, reason: use source file name */
/* JADX INFO: compiled from: OnUndeliveredElement.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\u001aE\u0010\u0007\u001a\u0004\u0018\u00010\u0005\"\u0004\b\u0000\u0010\u0000*\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00028\u0000`\u00032\u0006\u0010\u0004\u001a\u00028\u00002\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a?\u0010\u000b\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00028\u0000`\u00032\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001aK\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00020\u0001\"\u0004\b\u0000\u0010\u0000*\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00028\u0000`\u00032\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000e\u0010\u000f**\b\u0000\u0010\u0010\u001a\u0004\b\u0000\u0010\u0000\"\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0011"}, m19802d2 = {"E", "Lkotlin/Function1;", "Lm6/E;", "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "element", "Lc8/Q;", "undeliveredElementException", "c", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Lc8/Q;)Lc8/Q;", "Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "b", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Lr6/g;)V", "", "a", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Lr6/g;)Lkotlin/jvm/functions/Function1;", "OnUndeliveredElement", "kotlinx-coroutines-core"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class OnUndeliveredElement2 {

    /* JADX INFO: renamed from: c8.x$a */
    /* JADX INFO: compiled from: OnUndeliveredElement.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"E", "", "<anonymous parameter 0>", "Lm6/E;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class a extends Lambda implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1<E, Unit> f8626e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ E f8627i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ CoroutineContext4 f8628j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super E, Unit> function1, E e9, CoroutineContext4 coroutineContext4) {
            super(1);
            this.f8626e = function1;
            this.f8627i = e9;
            this.f8628j = coroutineContext4;
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            invoke2(th);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th) {
            OnUndeliveredElement2.m10442b(this.f8626e, this.f8627i, this.f8628j);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <E> Function1<Throwable, Unit> m10441a(Function1<? super E, Unit> function1, E e9, CoroutineContext4 coroutineContext4) {
        return new a(function1, e9, coroutineContext4);
    }

    /* JADX INFO: renamed from: b */
    public static final <E> void m10442b(Function1<? super E, Unit> function1, E e9, CoroutineContext4 coroutineContext4) {
        OnUndeliveredElement onUndeliveredElementM10443c = m10443c(function1, e9, null);
        if (onUndeliveredElementM10443c != null) {
            CoroutineExceptionHandler2.m7826a(coroutineContext4, onUndeliveredElementM10443c);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static final <E> OnUndeliveredElement m10443c(Function1<? super E, Unit> function1, E e9, OnUndeliveredElement onUndeliveredElement) {
        try {
            function1.invoke(e9);
        } catch (Throwable th) {
            if (onUndeliveredElement == null || onUndeliveredElement.getCause() == th) {
                return new OnUndeliveredElement("Exception in undelivered element handler for " + e9, th);
            }
            C6618b.m21597a(onUndeliveredElement, th);
        }
        return onUndeliveredElement;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ OnUndeliveredElement m10444d(Function1 function1, Object obj, OnUndeliveredElement onUndeliveredElement, int i9, Object obj2) {
        if ((i9 & 2) != 0) {
            onUndeliveredElement = null;
        }
        return m10443c(function1, obj, onUndeliveredElement);
    }
}
