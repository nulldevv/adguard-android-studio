package p495u3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p407m3.Future;
import p407m3.ReportedFailures;
import p407m3.SerialWorkExecutor;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref4;

/* JADX INFO: renamed from: u3.a, reason: use source file name */
/* JADX INFO: compiled from: BaseDataModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0011\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\f\u0010\rJI\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012\"\b\b\u0001\u0010\u000e*\u00020\u00012\u0014\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u00000\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00122\u0014\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u00000\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016JI\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012\"\b\b\u0001\u0010\u000e*\u00020\u00012\u0014\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u00000\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0014J+\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00122\u0014\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u00000\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0016J%\u0010\u0019\u001a\u00028\u00002\u0014\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u00000\u000fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001b\u001a\u00028\u00002\u0014\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u00000\u000fH\u0016¢\u0006\u0004\b\u001b\u0010\u001aJI\u0010\u001e\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u001d\"\b\b\u0001\u0010\u000e*\u00020\u00012\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000fH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ+\u0010 \u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001d2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u000fH\u0016¢\u0006\u0004\b \u0010!J%\u0010\"\u001a\u0004\u0018\u00018\u00002\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u000fH\u0016¢\u0006\u0004\b\"\u0010\u001aJ+\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0014\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u00000\u000fH\u0002¢\u0006\u0004\b#\u0010!J=\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00010\u001d\"\b\b\u0001\u0010\u000e*\u00020\u0001*\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000fH\u0002¢\u0006\u0004\b$\u0010%J=\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012\"\b\b\u0001\u0010\u000e*\u00020\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00122\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000fH\u0002¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010(R\u0018\u0010*\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010)R\u001e\u0010,\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010+¨\u0006-"}, m34209d2 = {"Lu3/a;", "", "T", "Lu3/d;", "Lm3/L;", "calculationSerial", "<init>", "(Lm3/L;)V", "", "customName", "executor", "(Ljava/lang/String;Lm3/L;)V", "get", "()Ljava/lang/Object;", "R", "Lkotlin/Function1;", "calculate", "convert", "Lu3/f;", "b", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lu3/f;", "l", "(Lkotlin/jvm/functions/Function1;)Lu3/f;", "f", "k", "c", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", DateTokenConverter.CONVERTER_KEY, "update", "Lm3/s;", "e", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lm3/s;", "n", "(Lkotlin/jvm/functions/Function1;)Lm3/s;", "a", "m", "o", "(Lm3/s;Lkotlin/jvm/functions/Function1;)Lm3/s;", "p", "(Lu3/f;Lkotlin/jvm/functions/Function1;)Lu3/f;", "Lm3/L;", "Ljava/lang/Object;", "data", "Lm3/s;", "currentCalculationFuture", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class BaseDataModel<T> implements DataModel<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SerialWorkExecutor calculationSerial;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public T data;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Future<T> currentCalculationFuture;

    /* JADX INFO: renamed from: u3.a$a */
    /* JADX INFO: compiled from: BaseDataModel.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u0002H\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"<anonymous>", "T", "", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a extends Lambda implements Function1<T, T> {

        /* JADX INFO: renamed from: e */
        public static final a f40183e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public final T invoke(T it) {
            Intrinsics3.m34267g(it, "it");
            return it;
        }
    }

    /* JADX INFO: renamed from: u3.a$b */
    /* JADX INFO: compiled from: BaseDataModel.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u0002H\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"<anonymous>", "T", "", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class b extends Lambda implements Function1<T, T> {

        /* JADX INFO: renamed from: e */
        public static final b f40184e = new b();

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public final T invoke(T it) {
            Intrinsics3.m34267g(it, "it");
            return it;
        }
    }

    /* JADX INFO: renamed from: u3.a$c */
    /* JADX INFO: compiled from: BaseDataModel.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"<anonymous>", "T", "", "invoke", "()Ljava/lang/Object;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class c extends Lambda implements InterfaceC10177a<T> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ BaseDataModel<T> f40185e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function1<T, T> f40186i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Ref4<Future<T>> f40187j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(BaseDataModel<T> baseDataModel, Function1<? super T, ? extends T> function1, Ref4<Future<T>> ref4) {
            super(0);
            this.f40185e = baseDataModel;
            this.f40186i = function1;
            this.f40187j = ref4;
        }

        @Override // p488t7.InterfaceC10177a
        public final T invoke() {
            Object obj;
            BaseDataModel<T> baseDataModel = this.f40185e;
            synchronized (baseDataModel) {
                obj = baseDataModel.data;
            }
            T tInvoke = this.f40186i.invoke((T) obj);
            BaseDataModel<T> baseDataModel2 = this.f40185e;
            Ref4<Future<T>> ref4 = this.f40187j;
            synchronized (baseDataModel2) {
                try {
                    baseDataModel2.data = tInvoke;
                    if (baseDataModel2.currentCalculationFuture == ref4.f36707e) {
                        baseDataModel2.currentCalculationFuture = null;
                    }
                    Unit unit = Unit.f31232a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return tInvoke;
        }
    }

    /* JADX INFO: renamed from: u3.a$d */
    /* JADX INFO: compiled from: BaseDataModel.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u0002H\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"<anonymous>", "T", "", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class d extends Lambda implements Function1<T, T> {

        /* JADX INFO: renamed from: e */
        public static final d f40188e = new d();

        public d() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public final T invoke(T it) {
            Intrinsics3.m34267g(it, "it");
            return it;
        }
    }

    /* JADX INFO: renamed from: u3.a$e */
    /* JADX INFO: compiled from: BaseDataModel.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0001*\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u0001H\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"<anonymous>", "T", "R", "", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class e extends Lambda implements Function1<T, T> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1<T, T> f40189e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ T f40190i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(Function1<? super T, ? extends T> function1, T t10) {
            super(1);
            this.f40189e = function1;
            this.f40190i = t10;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public final T invoke(T t10) {
            return this.f40189e.invoke(this.f40190i);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: u3.a$f */
    /* JADX INFO: compiled from: BaseDataModel.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002\"\b\b\u0001\u0010\u0003*\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"<anonymous>", "R", "", "T", "invoke", "()Ljava/lang/Object;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class f<R> extends Lambda implements InterfaceC10177a<R> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Future<T> f40191e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function1<T, R> f40192i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(Future<T> future, Function1<? super T, ? extends R> function1) {
            super(0);
            this.f40191e = future;
            this.f40192i = function1;
        }

        @Override // p488t7.InterfaceC10177a
        public final R invoke() {
            return this.f40192i.invoke(this.f40191e.m35048c());
        }
    }

    public BaseDataModel(SerialWorkExecutor serialWorkExecutor) {
        this.calculationSerial = serialWorkExecutor;
    }

    @Override // p495u3.DataModel
    /* JADX INFO: renamed from: a */
    public T mo38312a(Function1<? super T, ? extends T> update) {
        Intrinsics3.m34267g(update, "update");
        Future<T> futureM38321n = m38321n(update);
        if (futureM38321n != null) {
            return futureM38321n.m35048c();
        }
        return null;
    }

    @Override // p495u3.DataModel
    /* JADX INFO: renamed from: b */
    public <R> RequestedData<R> mo38313b(Function1<? super T, ? extends T> calculate, Function1<? super T, ? extends R> convert) {
        RequestedData<? extends T> aVar;
        Intrinsics3.m34267g(calculate, "calculate");
        Intrinsics3.m34267g(convert, "convert");
        synchronized (this) {
            try {
                T t10 = this.data;
                aVar = null;
                if (t10 != null && (!(t10 instanceof Cachable) || !((Cachable) t10).m38324a())) {
                    aVar = new RequestedData.b<>(t10);
                }
                if (aVar == null) {
                    Future<T> futureM38320m = this.currentCalculationFuture;
                    if (futureM38320m == null) {
                        futureM38320m = m38320m(calculate);
                    }
                    aVar = new RequestedData.a<>(futureM38320m);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return m38323p(aVar, convert);
    }

    @Override // p495u3.DataModel
    /* JADX INFO: renamed from: c */
    public T mo38314c(Function1<? super T, ? extends T> calculate) {
        Intrinsics3.m34267g(calculate, "calculate");
        return m38319l(calculate).m38326a();
    }

    @Override // p495u3.DataModel
    /* JADX INFO: renamed from: d */
    public T mo38315d(Function1<? super T, ? extends T> calculate) {
        Intrinsics3.m34267g(calculate, "calculate");
        return m38318k(calculate).m38326a();
    }

    @Override // p495u3.DataModel
    /* JADX INFO: renamed from: e */
    public <R> Future<R> mo38316e(Function1<? super T, ? extends T> update, Function1<? super T, ? extends R> convert) {
        Future<T> futureM38320m;
        Intrinsics3.m34267g(update, "update");
        Intrinsics3.m34267g(convert, "convert");
        synchronized (this) {
            T t10 = this.data;
            futureM38320m = t10 == null ? null : m38320m(new e(update, t10));
        }
        if (futureM38320m != null) {
            return m38322o(futureM38320m, convert);
        }
        return null;
    }

    @Override // p495u3.DataModel
    /* JADX INFO: renamed from: f */
    public <R> RequestedData<R> mo38317f(Function1<? super T, ? extends T> calculate, Function1<? super T, ? extends R> convert) {
        RequestedData.a aVar;
        Intrinsics3.m34267g(calculate, "calculate");
        Intrinsics3.m34267g(convert, "convert");
        synchronized (this) {
            aVar = new RequestedData.a(m38320m(calculate));
        }
        return m38323p(aVar, convert);
    }

    @Override // p495u3.DataModel
    public T get() {
        T t10;
        synchronized (this) {
            t10 = this.data;
        }
        return t10;
    }

    /* JADX INFO: renamed from: k */
    public RequestedData<T> m38318k(Function1<? super T, ? extends T> calculate) {
        Intrinsics3.m34267g(calculate, "calculate");
        return (RequestedData<T>) mo38317f(calculate, a.f40183e);
    }

    /* JADX INFO: renamed from: l */
    public RequestedData<T> m38319l(Function1<? super T, ? extends T> calculate) {
        Intrinsics3.m34267g(calculate, "calculate");
        return (RequestedData<T>) mo38313b(calculate, b.f40184e);
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [T, m3.s, m3.s<T>] */
    /* JADX INFO: renamed from: m */
    public final Future<T> m38320m(Function1<? super T, ? extends T> calculate) {
        Ref4 ref4 = new Ref4();
        ?? r10 = (T) ReportedFailures.m34938b(this.calculationSerial, new c(this, calculate, ref4));
        ref4.f36707e = r10;
        this.currentCalculationFuture = r10;
        return r10;
    }

    /* JADX INFO: renamed from: n */
    public Future<T> m38321n(Function1<? super T, ? extends T> update) {
        Intrinsics3.m34267g(update, "update");
        return (Future<T>) mo38316e(update, d.f40188e);
    }

    /* JADX INFO: renamed from: o */
    public final <R> Future<R> m38322o(Future<T> future, Function1<? super T, ? extends R> function1) {
        return new Future<>(new f(future, function1));
    }

    /* JADX INFO: renamed from: p */
    public final <R> RequestedData<R> m38323p(RequestedData<? extends T> requestedData, Function1<? super T, ? extends R> function1) {
        if (requestedData instanceof RequestedData.b) {
            return new RequestedData.b(function1.invoke((Object) ((RequestedData.b) requestedData).m38328b()));
        }
        if (requestedData instanceof RequestedData.a) {
            return new RequestedData.a(m38322o(((RequestedData.a) requestedData).m38327b(), function1));
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseDataModel(String customName, SerialWorkExecutor executor) {
        this(executor);
        Intrinsics3.m34267g(customName, "customName");
        Intrinsics3.m34267g(executor, "executor");
    }
}
