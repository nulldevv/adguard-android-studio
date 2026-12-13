package p444t4;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.google.android.material.card.MaterialCardViewHelper;
import java.util.HashMap;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p386n6.ArrayDeque;
import p402p2.Future;
import p402p2.SerialWorkExecutor2;
import p402p2.Threading;
import p402p2.WorkExecutor;
import p494y4.OptionalHolder;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: t4.n, reason: use source file name */
/* JADX INFO: compiled from: MemCache.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 5*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0002:\u0002\u0019\u0017BO\b\u0002\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0018\u0010\u000e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0004\b\u000f\u0010\u0010B-\b\u0016\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u000f\u0010\u0013B%\b\u0016\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u000f\u0010\u0014J-\u0010\u0017\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0015\u001a\u00028\u00002\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0015\u001a\u00028\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00028\u0001H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0015\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001e\u0010\u001aJ\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001f\u0010 R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\"R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010#R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010#R&\u0010\u000e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0004\u0012\u00020\r0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010$R0\u0010)\u001a\u001e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010%j\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,RH\u00101\u001a6\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010/0.0%j\u001a\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010/0.`&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010(R\u0014\u00104\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00066"}, m19802d2 = {"Lt4/n;", "K", "", "V", "Lt4/n$c;", "defaultValueProvider", "", "capacity", "Lp2/O;", "loadExecutor", "provideExecutor", "Lkotlin/Function1;", "Lkotlin/Function0;", "Lm6/E;", "runOnMain", "<init>", "(Lt4/n$c;ILp2/O;Lp2/O;Lkotlin/jvm/functions/Function1;)V", "Lp2/M;", "threading", "(Lt4/n$c;ILp2/M;)V", "(Lt4/n$c;Lp2/M;)V", Action.KEY_ATTRIBUTE, "valueProvider", "c", "(Ljava/lang/Object;Lt4/n$c;)Ljava/lang/Object;", "b", "(Ljava/lang/Object;)Ljava/lang/Object;", "value", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/Object;Ljava/lang/Object;)V", "a", "e", "(Ljava/lang/Object;)V", "Lt4/n$c;", "I", "Lp2/O;", "Lkotlin/jvm/functions/Function1;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "f", "Ljava/util/HashMap;", "cache", "Ln6/h;", "g", "Ln6/h;", "order", "Lp2/r;", "Ly4/b;", "h", "futures", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/Object;", "sync", "j", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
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
    public final Function1<InterfaceC0107a<Unit>, Unit> runOnMain;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final HashMap<K, V> cache;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final ArrayDeque<K> order;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final HashMap<K, Future<OptionalHolder<V>>> futures;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Object sync;

    /* JADX INFO: renamed from: t4.n$a */
    /* JADX INFO: compiled from: MemCache.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m19802d2 = {"K", "", "V", "Lkotlin/Function0;", "Lm6/E;", "it", "a", "(LB6/a;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<InterfaceC0107a<? extends Unit>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Threading f20787e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Threading threading) {
            super(1);
            this.f20787e = threading;
        }

        /* JADX INFO: renamed from: a */
        public final void m24727a(InterfaceC0107a<Unit> it) {
            Intrinsics.m19859f(it, "it");
            SerialWorkExecutor2.m22971a(this.f20787e.mo22972a(), it);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC0107a<? extends Unit> interfaceC0107a) {
            m24727a(interfaceC0107a);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: t4.n$c */
    /* JADX INFO: compiled from: MemCache.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u00020\u0003J\u0019\u0010\u0005\u001a\u0004\u0018\u00018\u00032\u0006\u0010\u0004\u001a\u00028\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m19802d2 = {"Lt4/n$c;", "T", "V", "", Action.KEY_ATTRIBUTE, "a", "(Ljava/lang/Object;)Ljava/lang/Object;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public interface c<T, V> {
        /* JADX INFO: renamed from: a */
        V mo116a(T key);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MemCache(c<K, V> cVar, int i9, WorkExecutor workExecutor, WorkExecutor workExecutor2, Function1<? super InterfaceC0107a<Unit>, Unit> function1) {
        this.defaultValueProvider = cVar;
        this.capacity = i9;
        this.loadExecutor = workExecutor;
        this.provideExecutor = workExecutor2;
        this.runOnMain = function1;
        this.cache = new HashMap<>(i9);
        this.order = new ArrayDeque<>(i9);
        this.futures = new HashMap<>();
        this.sync = new Object();
    }

    /* JADX INFO: renamed from: a */
    public final V m24722a(K key) {
        V v9 = this.cache.get(key);
        if (v9 == null) {
            return null;
        }
        if (!this.cache.containsKey(key)) {
            return v9;
        }
        m24726e(key);
        return v9;
    }

    /* JADX INFO: renamed from: b */
    public final V m24723b(K key) {
        return m24724c(key, null);
    }

    /* JADX INFO: renamed from: c */
    public final V m24724c(K key, c<K, V> valueProvider) {
        V vM24722a;
        if (valueProvider == null) {
            valueProvider = this.defaultValueProvider;
        }
        synchronized (this.sync) {
            vM24722a = m24722a(key);
            if (vM24722a == null) {
                vM24722a = valueProvider.mo116a(key);
                if (vM24722a != null) {
                    m24725d(key, vM24722a);
                } else {
                    vM24722a = null;
                }
            }
        }
        return vM24722a;
    }

    /* JADX INFO: renamed from: d */
    public final void m24725d(K key, V value) {
        K kM22069s;
        if (this.cache.size() >= this.capacity && !this.cache.containsKey(key) && (kM22069s = this.order.m22069s()) != null) {
            this.cache.remove(kM22069s);
        }
        this.cache.put(key, value);
        m24726e(key);
    }

    /* JADX INFO: renamed from: e */
    public final void m24726e(K key) {
        if (this.cache.containsKey(key)) {
            this.order.remove(key);
            this.order.addLast(key);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MemCache(c<K, V> defaultValueProvider, int i9, Threading threading) {
        this(defaultValueProvider, i9, threading.mo22974c("mem-cache-loader", 2), threading.mo22974c("mem-cache-provider", 2), new a(threading));
        Intrinsics.m19859f(defaultValueProvider, "defaultValueProvider");
        Intrinsics.m19859f(threading, "threading");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MemCache(c<K, V> defaultValueProvider, Threading threading) {
        this(defaultValueProvider, MaterialCardViewHelper.DEFAULT_FADE_ANIM_DURATION, threading);
        Intrinsics.m19859f(defaultValueProvider, "defaultValueProvider");
        Intrinsics.m19859f(threading, "threading");
    }
}
