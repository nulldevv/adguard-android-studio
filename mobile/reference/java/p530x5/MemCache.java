package p530x5;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.google.android.material.card.MaterialCardViewHelper;
import java.util.HashMap;
import p026C5.OptionalHolder;
import p323e7.Unit;
import p334f7.ArrayDeque;
import p407m3.Future;
import p407m3.ReportedFailures;
import p407m3.SerialWorkExecutor2;
import p407m3.Threading;
import p407m3.WorkExecutor;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: x5.n, reason: use source file name */
/* JADX INFO: compiled from: MemCache.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001c*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0002:\u0002/1BO\b\u0002\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0018\u0010\u000e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0004\b\u000f\u0010\u0010B-\b\u0016\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u000f\u0010\u0013B%\b\u0016\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u000f\u0010\u0014JE\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00028\u00002\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010\f2\u0014\u0010\u0017\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0012\u0004\u0012\u00020\r0\u000b2\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010\u001c\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0015\u001a\u00028\u00002\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0015\u001a\u00028\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ3\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010!0 2\u0006\u0010\u0015\u001a\u00028\u00002\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010\fH\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010$\u001a\u00028\u0001H\u0002¢\u0006\u0004\b%\u0010&J\u0019\u0010'\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0015\u001a\u00028\u0000H\u0002¢\u0006\u0004\b'\u0010\u001fJ\u0017\u0010(\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00028\u0000H\u0002¢\u0006\u0004\b(\u0010)J7\u0010+\u001a\u00020\r2\b\u0010$\u001a\u0004\u0018\u00018\u00012\u0014\u0010*\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0012\u0004\u0012\u00020\r0\u000b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b+\u0010,R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00102R&\u0010\u000e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0004\u0012\u00020\r0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R0\u0010:\u001a\u001e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000106j\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`78\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00028\u00000;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010<RH\u0010>\u001a6\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010!0 06j\u001a\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010!0 `78\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u00109R\u0014\u0010@\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010?¨\u0006A"}, m34209d2 = {"Lx5/n;", "K", "", "V", "Lx5/n$c;", "defaultValueProvider", "", "capacity", "Lm3/P;", "loadExecutor", "provideExecutor", "Lkotlin/Function1;", "Lkotlin/Function0;", "Le7/E;", "runOnMain", "<init>", "(Lx5/n$c;ILm3/P;Lm3/P;Lkotlin/jvm/functions/Function1;)V", "Lm3/N;", "threading", "(Lx5/n$c;ILm3/N;)V", "(Lx5/n$c;Lm3/N;)V", Action.KEY_ATTRIBUTE, "valueProvider", "receiver", "", "onUiThread", "l", "(Ljava/lang/Object;Lt7/a;Lkotlin/jvm/functions/Function1;Z)V", "j", "(Ljava/lang/Object;Lx5/n$c;)Ljava/lang/Object;", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/Object;)Ljava/lang/Object;", "Lm3/s;", "LC5/b;", "k", "(Ljava/lang/Object;Lt7/a;)Lm3/s;", "value", "n", "(Ljava/lang/Object;Ljava/lang/Object;)V", "h", "o", "(Ljava/lang/Object;)V", "block", "g", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Z)V", "a", "Lx5/n$c;", "b", "I", "c", "Lm3/P;", DateTokenConverter.CONVERTER_KEY, "e", "Lkotlin/jvm/functions/Function1;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "f", "Ljava/util/HashMap;", "cache", "Lf7/h;", "Lf7/h;", "order", "futures", "Ljava/lang/Object;", "sync", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class MemCache<K, V> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final c<K, V> defaultValueProvider;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int capacity;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final WorkExecutor loadExecutor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final WorkExecutor provideExecutor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Function1<InterfaceC10177a<Unit>, Unit> runOnMain;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final HashMap<K, V> cache;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final ArrayDeque<K> order;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final HashMap<K, Future<OptionalHolder<V>>> futures;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Object sync;

    /* JADX INFO: renamed from: x5.n$a */
    /* JADX INFO: compiled from: MemCache.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m34209d2 = {"K", "", "V", "Lkotlin/Function0;", "Le7/E;", "it", "a", "(Lt7/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<InterfaceC10177a<? extends Unit>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Threading f41781e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Threading threading) {
            super(1);
            this.f41781e = threading;
        }

        /* JADX INFO: renamed from: a */
        public final void m39913a(InterfaceC10177a<Unit> it) {
            Intrinsics3.m34267g(it, "it");
            SerialWorkExecutor2.m34952a(this.f41781e.mo34953a(), it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC10177a<? extends Unit> interfaceC10177a) {
            m39913a(interfaceC10177a);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: x5.n$c */
    /* JADX INFO: compiled from: MemCache.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u00020\u0003J\u0019\u0010\u0005\u001a\u0004\u0018\u00018\u00032\u0006\u0010\u0004\u001a\u00028\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"Lx5/n$c;", "T", "V", "", Action.KEY_ATTRIBUTE, "a", "(Ljava/lang/Object;)Ljava/lang/Object;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface c<T, V> {
        /* JADX INFO: renamed from: a */
        V mo2914a(T key);
    }

    /* JADX INFO: renamed from: x5.n$d */
    /* JADX INFO: compiled from: MemCache.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"K", "", "V", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1<V, Unit> f41782e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ V f41783i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(Function1<? super V, Unit> function1, V v10) {
            super(0);
            this.f41782e = function1;
            this.f41783i = v10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f41782e.invoke(this.f41783i);
        }
    }

    /* JADX INFO: renamed from: x5.n$e */
    /* JADX INFO: compiled from: MemCache.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"K", "", "V", "LC5/b;", "a", "()LC5/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<OptionalHolder<V>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ f f41784e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC10177a<V> f41785i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(f fVar, InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f41784e = fVar;
            this.f41785i = interfaceC10177a;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final OptionalHolder<V> invoke() {
            OptionalHolder<V> optionalHolder;
            f fVar = this.f41784e;
            InterfaceC10177a<V> interfaceC10177a = this.f41785i;
            synchronized (fVar) {
                try {
                    if (!fVar.getExecuted()) {
                        fVar.m39917c(true);
                        fVar.m39918d(interfaceC10177a.invoke());
                    }
                    optionalHolder = new OptionalHolder<>(fVar.m39916b());
                } catch (Throwable th) {
                    throw th;
                }
            }
            return optionalHolder;
        }
    }

    /* JADX INFO: renamed from: x5.n$f */
    /* JADX INFO: compiled from: MemCache.kt */
    @Metadata(m34208d1 = {"\u0000\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\r*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007R$\u0010\u000e\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000f"}, m34209d2 = {"x5/n$f", "", "", "a", "Z", "()Z", "c", "(Z)V", "executed", "b", "Ljava/lang/Object;", "()Ljava/lang/Object;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/Object;)V", "result", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class f {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public boolean executed;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public V result;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getExecuted() {
            return this.executed;
        }

        /* JADX INFO: renamed from: b */
        public final V m39916b() {
            return this.result;
        }

        /* JADX INFO: renamed from: c */
        public final void m39917c(boolean z9) {
            this.executed = z9;
        }

        /* JADX INFO: renamed from: d */
        public final void m39918d(V v10) {
            this.result = v10;
        }
    }

    /* JADX INFO: renamed from: x5.n$g */
    /* JADX INFO: compiled from: MemCache.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"K", "", "V", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ MemCache<K, V> f41788e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ K f41789i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC10177a<V> f41790j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Function1<V, Unit> f41791k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ boolean f41792l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(MemCache<K, V> memCache, K k10, InterfaceC10177a<? extends V> interfaceC10177a, Function1<? super V, Unit> function1, boolean z9) {
            super(0);
            this.f41788e = memCache;
            this.f41789i = k10;
            this.f41790j = interfaceC10177a;
            this.f41791k = function1;
            this.f41792l = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Object obj = this.f41788e.sync;
            MemCache<K, V> memCache = this.f41788e;
            K k10 = this.f41789i;
            Function1<V, Unit> function1 = this.f41791k;
            boolean z9 = this.f41792l;
            synchronized (obj) {
                Object objM39906h = memCache.m39906h(k10);
                if (objM39906h != null) {
                    memCache.m39905g(objM39906h, function1, z9);
                    return;
                }
                Object objM1363a = ((OptionalHolder) this.f41788e.m39909k(this.f41789i, this.f41790j).m35048c()).m1363a();
                Object obj2 = this.f41788e.sync;
                MemCache<K, V> memCache2 = this.f41788e;
                K k11 = this.f41789i;
                Function1<V, Unit> function2 = this.f41791k;
                boolean z10 = this.f41792l;
                synchronized (obj2) {
                    if (objM1363a != null) {
                        try {
                            memCache2.m39911n(k11, objM1363a);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    memCache2.futures.remove(k11);
                    memCache2.m39905g(objM1363a, function2, z10);
                    Unit unit = Unit.f31232a;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MemCache(c<K, V> cVar, int i10, WorkExecutor workExecutor, WorkExecutor workExecutor2, Function1<? super InterfaceC10177a<Unit>, Unit> function1) {
        this.defaultValueProvider = cVar;
        this.capacity = i10;
        this.loadExecutor = workExecutor;
        this.provideExecutor = workExecutor2;
        this.runOnMain = function1;
        this.cache = new HashMap<>(i10);
        this.order = new ArrayDeque<>(i10);
        this.futures = new HashMap<>();
        this.sync = new Object();
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m39904m(MemCache memCache, Object obj, InterfaceC10177a interfaceC10177a, Function1 function1, boolean z9, int i10, Object obj2) {
        if ((i10 & 8) != 0) {
            z9 = false;
        }
        memCache.m39910l(obj, interfaceC10177a, function1, z9);
    }

    /* JADX INFO: renamed from: g */
    public final void m39905g(V value, Function1<? super V, Unit> block, boolean onUiThread) {
        if (onUiThread) {
            this.runOnMain.invoke(new d(block, value));
        } else {
            block.invoke(value);
        }
    }

    /* JADX INFO: renamed from: h */
    public final V m39906h(K key) {
        V v10 = this.cache.get(key);
        if (v10 == null) {
            return null;
        }
        if (!this.cache.containsKey(key)) {
            return v10;
        }
        m39912o(key);
        return v10;
    }

    /* JADX INFO: renamed from: i */
    public final V m39907i(K key) {
        return m39908j(key, null);
    }

    /* JADX INFO: renamed from: j */
    public final V m39908j(K key, c<K, V> valueProvider) {
        V vM39906h;
        if (valueProvider == null) {
            valueProvider = this.defaultValueProvider;
        }
        synchronized (this.sync) {
            vM39906h = m39906h(key);
            if (vM39906h == null) {
                vM39906h = valueProvider.mo2914a(key);
                if (vM39906h != null) {
                    m39911n(key, vM39906h);
                } else {
                    vM39906h = null;
                }
            }
        }
        return vM39906h;
    }

    /* JADX INFO: renamed from: k */
    public final Future<OptionalHolder<V>> m39909k(K key, InterfaceC10177a<? extends V> valueProvider) {
        synchronized (this.sync) {
            Future<OptionalHolder<V>> future = this.futures.get(key);
            if (future != null) {
                return future;
            }
            Future<OptionalHolder<V>> futureM34938b = ReportedFailures.m34938b(this.loadExecutor, new e(new f(), valueProvider));
            this.futures.put(key, futureM34938b);
            return futureM34938b;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m39910l(K key, InterfaceC10177a<? extends V> valueProvider, Function1<? super V, Unit> receiver, boolean onUiThread) {
        Intrinsics3.m34267g(valueProvider, "valueProvider");
        Intrinsics3.m34267g(receiver, "receiver");
        this.provideExecutor.mo34931d(new g(this, key, valueProvider, receiver, onUiThread));
    }

    /* JADX INFO: renamed from: n */
    public final void m39911n(K key, V value) {
        K kM28361r;
        if (this.cache.size() >= this.capacity && !this.cache.containsKey(key) && (kM28361r = this.order.m28361r()) != null) {
            this.cache.remove(kM28361r);
        }
        this.cache.put(key, value);
        m39912o(key);
    }

    /* JADX INFO: renamed from: o */
    public final void m39912o(K key) {
        if (this.cache.containsKey(key)) {
            this.order.remove(key);
            this.order.addLast(key);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MemCache(c<K, V> defaultValueProvider, int i10, Threading threading) {
        this(defaultValueProvider, i10, threading.mo34955c("mem-cache-loader", 2), threading.mo34955c("mem-cache-provider", 2), new a(threading));
        Intrinsics3.m34267g(defaultValueProvider, "defaultValueProvider");
        Intrinsics3.m34267g(threading, "threading");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MemCache(c<K, V> defaultValueProvider, Threading threading) {
        this(defaultValueProvider, MaterialCardViewHelper.DEFAULT_FADE_ANIM_DURATION, threading);
        Intrinsics3.m34267g(defaultValueProvider, "defaultValueProvider");
        Intrinsics3.m34267g(threading, "threading");
    }
}
