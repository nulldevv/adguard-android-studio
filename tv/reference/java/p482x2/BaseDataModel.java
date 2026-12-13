package p482x2;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p016B6.InterfaceC0107a;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p402p2.Future;
import p402p2.ReportedFailures;
import p402p2.SerialWorkExecutor;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Ref3;

/* JADX INFO: renamed from: x2.a, reason: use source file name */
/* JADX INFO: compiled from: BaseDataModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0011\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\f\u0010\rJI\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012\"\b\b\u0001\u0010\u000e*\u00020\u00012\u0014\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u00000\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00122\u0014\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u00000\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016JI\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012\"\b\b\u0001\u0010\u000e*\u00020\u00012\u0014\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u00000\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0014J+\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00122\u0014\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u00000\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0016J%\u0010\u0019\u001a\u00028\u00002\u0014\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u00000\u000fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJI\u0010\u001d\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u001c\"\b\b\u0001\u0010\u000e*\u00020\u00012\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010\u001f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001c2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u000fH\u0016¢\u0006\u0004\b\u001f\u0010 J%\u0010!\u001a\u0004\u0018\u00018\u00002\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u000fH\u0016¢\u0006\u0004\b!\u0010\u001aJ+\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\u0014\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u00000\u000fH\u0002¢\u0006\u0004\b\"\u0010 J=\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00010\u001c\"\b\b\u0001\u0010\u000e*\u00020\u0001*\b\u0012\u0004\u0012\u00028\u00000\u001c2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000fH\u0002¢\u0006\u0004\b#\u0010$J=\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012\"\b\b\u0001\u0010\u000e*\u00020\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00122\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000fH\u0002¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010'R\u0018\u0010)\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010(R\u001e\u0010,\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, m19802d2 = {"Lx2/a;", "", "T", "Lx2/d;", "Lp2/K;", "calculationSerial", "<init>", "(Lp2/K;)V", "", "customName", "executor", "(Ljava/lang/String;Lp2/K;)V", "get", "()Ljava/lang/Object;", "R", "Lkotlin/Function1;", "calculate", "convert", "Lx2/f;", "j", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lx2/f;", IntegerTokenConverter.CONVERTER_KEY, "(Lkotlin/jvm/functions/Function1;)Lx2/f;", "h", "g", "b", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "update", "Lp2/r;", "m", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lp2/r;", "l", "(Lkotlin/jvm/functions/Function1;)Lp2/r;", "a", "k", "n", "(Lp2/r;Lkotlin/jvm/functions/Function1;)Lp2/r;", "o", "(Lx2/f;Lkotlin/jvm/functions/Function1;)Lx2/f;", "Lp2/K;", "Ljava/lang/Object;", "data", "c", "Lp2/r;", "currentCalculationFuture", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class BaseDataModel<T> implements DataModel<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SerialWorkExecutor calculationSerial;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public T data;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Future<T> currentCalculationFuture;

    /* JADX INFO: renamed from: x2.a$a */
    /* JADX INFO: compiled from: BaseDataModel.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u0002H\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"<anonymous>", "T", "", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class a extends Lambda implements Function1<T, T> {

        /* JADX INFO: renamed from: e */
        public static final a f21356e = new a();

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final T invoke(T it) {
            Intrinsics.m19859f(it, "it");
            return it;
        }
    }

    /* JADX INFO: renamed from: x2.a$b */
    /* JADX INFO: compiled from: BaseDataModel.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u0002H\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"<anonymous>", "T", "", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class b extends Lambda implements Function1<T, T> {

        /* JADX INFO: renamed from: e */
        public static final b f21357e = new b();

        public b() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final T invoke(T it) {
            Intrinsics.m19859f(it, "it");
            return it;
        }
    }

    /* JADX INFO: renamed from: x2.a$c */
    /* JADX INFO: compiled from: BaseDataModel.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"<anonymous>", "T", "", "invoke", "()Ljava/lang/Object;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class c extends Lambda implements InterfaceC0107a<T> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ BaseDataModel<T> f21358e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function1<T, T> f21359i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Ref3<Future<T>> f21360j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(BaseDataModel<T> baseDataModel, Function1<? super T, ? extends T> function1, Ref3<Future<T>> ref3) {
            super(0);
            this.f21358e = baseDataModel;
            this.f21359i = function1;
            this.f21360j = ref3;
        }

        @Override // p016B6.InterfaceC0107a
        public final T invoke() {
            Object obj;
            BaseDataModel<T> baseDataModel = this.f21358e;
            synchronized (baseDataModel) {
                obj = baseDataModel.data;
            }
            T tInvoke = this.f21359i.invoke((T) obj);
            BaseDataModel<T> baseDataModel2 = this.f21358e;
            Ref3<Future<T>> ref3 = this.f21360j;
            synchronized (baseDataModel2) {
                try {
                    baseDataModel2.data = tInvoke;
                    if (baseDataModel2.currentCalculationFuture == ref3.f16745e) {
                        baseDataModel2.currentCalculationFuture = null;
                    }
                    Unit unit = Unit.f18551a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return tInvoke;
        }
    }

    /* JADX INFO: renamed from: x2.a$d */
    /* JADX INFO: compiled from: BaseDataModel.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u0002H\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"<anonymous>", "T", "", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class d extends Lambda implements Function1<T, T> {

        /* JADX INFO: renamed from: e */
        public static final d f21361e = new d();

        public d() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final T invoke(T it) {
            Intrinsics.m19859f(it, "it");
            return it;
        }
    }

    /* JADX INFO: renamed from: x2.a$e */
    /* JADX INFO: compiled from: BaseDataModel.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0001*\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u0001H\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"<anonymous>", "T", "R", "", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class e extends Lambda implements Function1<T, T> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1<T, T> f21362e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ T f21363i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(Function1<? super T, ? extends T> function1, T t9) {
            super(1);
            this.f21362e = function1;
            this.f21363i = t9;
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final T invoke(T t9) {
            return this.f21362e.invoke(this.f21363i);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: x2.a$f */
    /* JADX INFO: compiled from: BaseDataModel.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002\"\b\b\u0001\u0010\u0003*\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"<anonymous>", "R", "", "T", "invoke", "()Ljava/lang/Object;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class f<R> extends Lambda implements InterfaceC0107a<R> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Future<T> f21364e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function1<T, R> f21365i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(Future<T> future, Function1<? super T, ? extends R> function1) {
            super(0);
            this.f21364e = future;
            this.f21365i = function1;
        }

        @Override // p016B6.InterfaceC0107a
        public final R invoke() {
            return this.f21365i.invoke(this.f21364e.m23065c());
        }
    }

    public BaseDataModel(SerialWorkExecutor serialWorkExecutor) {
        this.calculationSerial = serialWorkExecutor;
    }

    @Override // p482x2.DataModel
    /* JADX INFO: renamed from: a */
    public T mo25729a(Function1<? super T, ? extends T> update) {
        Intrinsics.m19859f(update, "update");
        Future<T> futureM25736l = m25736l(update);
        if (futureM25736l != null) {
            return futureM25736l.m23065c();
        }
        return null;
    }

    @Override // p482x2.DataModel
    /* JADX INFO: renamed from: b */
    public T mo25730b(Function1<? super T, ? extends T> calculate) {
        Intrinsics.m19859f(calculate, "calculate");
        return m25733i(calculate).m25742a();
    }

    /* JADX INFO: renamed from: g */
    public RequestedData<T> m25731g(Function1<? super T, ? extends T> calculate) {
        Intrinsics.m19859f(calculate, "calculate");
        return (RequestedData<T>) m25732h(calculate, a.f21356e);
    }

    @Override // p482x2.DataModel
    public T get() {
        T t9;
        synchronized (this) {
            t9 = this.data;
        }
        return t9;
    }

    /* JADX INFO: renamed from: h */
    public <R> RequestedData<R> m25732h(Function1<? super T, ? extends T> calculate, Function1<? super T, ? extends R> convert) {
        RequestedData.a aVar;
        Intrinsics.m19859f(calculate, "calculate");
        Intrinsics.m19859f(convert, "convert");
        synchronized (this) {
            aVar = new RequestedData.a(m25735k(calculate));
        }
        return m25739o(aVar, convert);
    }

    /* JADX INFO: renamed from: i */
    public RequestedData<T> m25733i(Function1<? super T, ? extends T> calculate) {
        Intrinsics.m19859f(calculate, "calculate");
        return (RequestedData<T>) m25734j(calculate, b.f21357e);
    }

    /* JADX INFO: renamed from: j */
    public <R> RequestedData<R> m25734j(Function1<? super T, ? extends T> calculate, Function1<? super T, ? extends R> convert) {
        RequestedData<? extends T> aVar;
        Intrinsics.m19859f(calculate, "calculate");
        Intrinsics.m19859f(convert, "convert");
        synchronized (this) {
            try {
                T t9 = this.data;
                aVar = null;
                if (t9 != null && (!(t9 instanceof Cachable) || !((Cachable) t9).m25740a())) {
                    aVar = new RequestedData.b<>(t9);
                }
                if (aVar == null) {
                    Future<T> futureM25735k = this.currentCalculationFuture;
                    if (futureM25735k == null) {
                        futureM25735k = m25735k(calculate);
                    }
                    aVar = new RequestedData.a<>(futureM25735k);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return m25739o(aVar, convert);
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [T, p2.r, p2.r<T>] */
    /* JADX INFO: renamed from: k */
    public final Future<T> m25735k(Function1<? super T, ? extends T> calculate) {
        Ref3 ref3 = new Ref3();
        ?? r9 = (T) ReportedFailures.m22957b(this.calculationSerial, new c(this, calculate, ref3));
        ref3.f16745e = r9;
        this.currentCalculationFuture = r9;
        return r9;
    }

    /* JADX INFO: renamed from: l */
    public Future<T> m25736l(Function1<? super T, ? extends T> update) {
        Intrinsics.m19859f(update, "update");
        return (Future<T>) m25737m(update, d.f21361e);
    }

    /* JADX INFO: renamed from: m */
    public <R> Future<R> m25737m(Function1<? super T, ? extends T> update, Function1<? super T, ? extends R> convert) {
        Future<T> futureM25735k;
        Intrinsics.m19859f(update, "update");
        Intrinsics.m19859f(convert, "convert");
        synchronized (this) {
            T t9 = this.data;
            futureM25735k = t9 == null ? null : m25735k(new e(update, t9));
        }
        if (futureM25735k != null) {
            return m25738n(futureM25735k, convert);
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    public final <R> Future<R> m25738n(Future<T> future, Function1<? super T, ? extends R> function1) {
        return new Future<>(new f(future, function1));
    }

    /* JADX INFO: renamed from: o */
    public final <R> RequestedData<R> m25739o(RequestedData<? extends T> requestedData, Function1<? super T, ? extends R> function1) {
        if (requestedData instanceof RequestedData.b) {
            return new RequestedData.b(function1.invoke((Object) ((RequestedData.b) requestedData).m25744b()));
        }
        if (requestedData instanceof RequestedData.a) {
            return new RequestedData.a(m25738n(((RequestedData.a) requestedData).m25743b(), function1));
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseDataModel(String customName, SerialWorkExecutor executor) {
        this(executor);
        Intrinsics.m19859f(customName, "customName");
        Intrinsics.m19859f(executor, "executor");
    }
}
