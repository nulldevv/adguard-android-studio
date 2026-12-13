package p209U8;

import ch.qos.logback.core.CoreConstants;
import p159P8.CoroutineExceptionHandler2;
import p323e7.C8050b;
import p323e7.Unit;
import p378j7.CoroutineContext4;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: U8.x, reason: use source file name */
/* JADX INFO: compiled from: OnUndeliveredElement.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\u001aE\u0010\u0007\u001a\u0004\u0018\u00010\u0005\"\u0004\b\u0000\u0010\u0000*\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00028\u0000`\u00032\u0006\u0010\u0004\u001a\u00028\u00002\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a?\u0010\u000b\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00028\u0000`\u00032\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001aK\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00020\u0001\"\u0004\b\u0000\u0010\u0000*\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00028\u0000`\u00032\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000e\u0010\u000f**\b\u0000\u0010\u0010\u001a\u0004\b\u0000\u0010\u0000\"\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0011"}, m34209d2 = {"E", "Lkotlin/Function1;", "Le7/E;", "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "element", "LU8/Q;", "undeliveredElementException", "c", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;LU8/Q;)LU8/Q;", "Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "b", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Lj7/g;)V", "", "a", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Lj7/g;)Lkotlin/jvm/functions/Function1;", "OnUndeliveredElement", "kotlinx-coroutines-core"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class OnUndeliveredElement2 {

    /* JADX INFO: renamed from: U8.x$a */
    /* JADX INFO: compiled from: OnUndeliveredElement.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"E", "", "<anonymous parameter 0>", "Le7/E;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class a extends Lambda implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1<E, Unit> f10549e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ E f10550i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ CoroutineContext4 f10551j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super E, Unit> function1, E e10, CoroutineContext4 coroutineContext4) {
            super(1);
            this.f10549e = function1;
            this.f10550i = e10;
            this.f10551j = coroutineContext4;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            invoke2(th);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th) {
            OnUndeliveredElement2.m12020b(this.f10549e, this.f10550i, this.f10551j);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <E> Function1<Throwable, Unit> m12019a(Function1<? super E, Unit> function1, E e10, CoroutineContext4 coroutineContext4) {
        return new a(function1, e10, coroutineContext4);
    }

    /* JADX INFO: renamed from: b */
    public static final <E> void m12020b(Function1<? super E, Unit> function1, E e10, CoroutineContext4 coroutineContext4) {
        OnUndeliveredElement onUndeliveredElementM12021c = m12021c(function1, e10, null);
        if (onUndeliveredElementM12021c != null) {
            CoroutineExceptionHandler2.m9837a(coroutineContext4, onUndeliveredElementM12021c);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static final <E> OnUndeliveredElement m12021c(Function1<? super E, Unit> function1, E e10, OnUndeliveredElement onUndeliveredElement) {
        try {
            function1.invoke(e10);
        } catch (Throwable th) {
            if (onUndeliveredElement == null || onUndeliveredElement.getCause() == th) {
                return new OnUndeliveredElement("Exception in undelivered element handler for " + e10, th);
            }
            C8050b.m27653a(onUndeliveredElement, th);
        }
        return onUndeliveredElement;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ OnUndeliveredElement m12022d(Function1 function1, Object obj, OnUndeliveredElement onUndeliveredElement, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            onUndeliveredElement = null;
        }
        return m12021c(function1, obj, onUndeliveredElement);
    }
}
