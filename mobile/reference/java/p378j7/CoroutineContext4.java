package p378j7;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: j7.g, reason: use source file name */
/* JADX INFO: compiled from: CoroutineContext.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\bg\u0018\u00002\u00020\u0001:\u0002\u0013\u0014J*\u0010\u0006\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H¦\u0002¢\u0006\u0004\b\u0006\u0010\u0007J7\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\u0006\u0010\t\u001a\u00028\u00002\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\nH&¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0011\u001a\u00020\u00002\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, m34209d2 = {"Lj7/g;", "", "Lj7/g$b;", "E", "Lj7/g$c;", Action.KEY_ATTRIBUTE, "get", "(Lj7/g$c;)Lj7/g$b;", "R", "initial", "Lkotlin/Function2;", "operation", "fold", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", CoreConstants.CONTEXT_SCOPE_VALUE, "plus", "(Lj7/g;)Lj7/g;", "minusKey", "(Lj7/g$c;)Lj7/g;", "b", "c", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface CoroutineContext4 {

    /* JADX INFO: renamed from: j7.g$a */
    /* JADX INFO: compiled from: CoroutineContext.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: j7.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CoroutineContext.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lj7/g;", "acc", "Lj7/g$b;", "element", "a", "(Lj7/g;Lj7/g$b;)Lj7/g;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11597a extends Lambda implements Function2<CoroutineContext4, b, CoroutineContext4> {

            /* JADX INFO: renamed from: e */
            public static final C11597a f36106e = new C11597a();

            public C11597a() {
                super(2);
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CoroutineContext4 mo40893invoke(CoroutineContext4 acc, b element) {
                CoroutineContextImpl3 coroutineContextImpl3;
                Intrinsics3.m34267g(acc, "acc");
                Intrinsics3.m34267g(element, "element");
                CoroutineContext4 coroutineContext4MinusKey = acc.minusKey(element.getKey());
                CoroutineContextImpl4 coroutineContextImpl4 = CoroutineContextImpl4.f36107e;
                if (coroutineContext4MinusKey == coroutineContextImpl4) {
                    return element;
                }
                ContinuationInterceptor.Companion bVar = ContinuationInterceptor.INSTANCE;
                ContinuationInterceptor continuationInterceptor = (ContinuationInterceptor) coroutineContext4MinusKey.get(bVar);
                if (continuationInterceptor == null) {
                    coroutineContextImpl3 = new CoroutineContextImpl3(coroutineContext4MinusKey, element);
                } else {
                    CoroutineContext4 coroutineContext4MinusKey2 = coroutineContext4MinusKey.minusKey(bVar);
                    if (coroutineContext4MinusKey2 == coroutineContextImpl4) {
                        return new CoroutineContextImpl3(element, continuationInterceptor);
                    }
                    coroutineContextImpl3 = new CoroutineContextImpl3(new CoroutineContextImpl3(coroutineContext4MinusKey2, element), continuationInterceptor);
                }
                return coroutineContextImpl3;
            }
        }

        /* JADX INFO: renamed from: a */
        public static CoroutineContext4 m33164a(CoroutineContext4 coroutineContext4, CoroutineContext4 context) {
            Intrinsics3.m34267g(context, "context");
            return context == CoroutineContextImpl4.f36107e ? coroutineContext4 : (CoroutineContext4) context.fold(coroutineContext4, C11597a.f36106e);
        }
    }

    /* JADX INFO: renamed from: j7.g$b */
    /* JADX INFO: compiled from: CoroutineContext.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J*\u0010\u0005\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0002*\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lj7/g$b;", "Lj7/g;", "E", "Lj7/g$c;", Action.KEY_ATTRIBUTE, "get", "(Lj7/g$c;)Lj7/g$b;", "getKey", "()Lj7/g$c;", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface b extends CoroutineContext4 {

        /* JADX INFO: renamed from: j7.g$b$a */
        /* JADX INFO: compiled from: CoroutineContext.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class a {
            /* JADX INFO: renamed from: a */
            public static <R> R m33166a(b bVar, R r10, Function2<? super R, ? super b, ? extends R> operation) {
                Intrinsics3.m34267g(operation, "operation");
                return operation.mo40893invoke(r10, bVar);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: b */
            public static <E extends b> E m33167b(b bVar, c<E> key) {
                Intrinsics3.m34267g(key, "key");
                if (!Intrinsics3.m34262b(bVar.getKey(), key)) {
                    return null;
                }
                Intrinsics3.m34265e(bVar, "null cannot be cast to non-null type E of kotlin.coroutines.CoroutineContext.Element.get");
                return bVar;
            }

            /* JADX INFO: renamed from: c */
            public static CoroutineContext4 m33168c(b bVar, c<?> key) {
                Intrinsics3.m34267g(key, "key");
                return Intrinsics3.m34262b(bVar.getKey(), key) ? CoroutineContextImpl4.f36107e : bVar;
            }

            /* JADX INFO: renamed from: d */
            public static CoroutineContext4 m33169d(b bVar, CoroutineContext4 context) {
                Intrinsics3.m34267g(context, "context");
                return a.m33164a(bVar, context);
            }
        }

        @Override // p378j7.CoroutineContext4
        <E extends b> E get(c<E> key);

        c<?> getKey();
    }

    /* JADX INFO: renamed from: j7.g$c */
    /* JADX INFO: compiled from: CoroutineContext.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003¨\u0006\u0004"}, m34209d2 = {"Lj7/g$c;", "Lj7/g$b;", "E", "", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface c<E extends b> {
    }

    <R> R fold(R initial, Function2<? super R, ? super b, ? extends R> operation);

    <E extends b> E get(c<E> key);

    CoroutineContext4 minusKey(c<?> key);

    CoroutineContext4 plus(CoroutineContext4 context);
}
