package p412q2;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p016B6.InterfaceC0107a;
import p204W5.AndroidSchedulers;
import p241a6.Consumer2;
import p372m2.CacheBox;
import p372m2.CacheExpire;
import p376m6.Unit;
import p402p2.Commons4;
import p402p2.Threading;
import p462v2.CleverSubscriber;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: q2.c, reason: use source file name */
/* JADX INFO: compiled from: Butler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0002B'\b\u0016\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB!\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000eJA\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\b\b\u0001\u0010\u000f*\u00020\u00032\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00110\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m19802d2 = {"Lq2/c;", "T", "Lq2/d;", "", "Lm2/a;", "data", "Lp2/M;", "threading", "Lq2/a;", "busType", "<init>", "(Lm2/a;Lp2/M;Lq2/a;)V", "Lm2/b;", "cacheExpire", "(Lp2/M;Lm2/b;Lq2/a;)V", "R", "Lkotlin/Function1;", "Lm6/E;", "lambda", "", "onUiThread", IntegerTokenConverter.CONVERTER_KEY, "(Lkotlin/jvm/functions/Function1;Z)Lq2/d;", "f", "Ljava/lang/Object;", "sync", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Butler<T> extends SimpleButler<T, Object> {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Object sync;

    /* JADX INFO: renamed from: q2.c$a */
    /* JADX INFO: compiled from: Butler.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "T", "invoke", "()Ljava/lang/Object;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class a extends Lambda implements InterfaceC0107a<T> {

        /* JADX INFO: renamed from: e */
        public static final a f19646e = new a();

        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final T invoke() {
            return null;
        }
    }

    /* JADX INFO: renamed from: q2.c$b */
    /* JADX INFO: compiled from: Butler.kt */
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u0004\b\u0001\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m19802d2 = {"", "R", "T", "", "it", "Lm6/E;", "a", "(Ljava/lang/Throwable;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b<T> implements Consumer2 {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1<R, Unit> f19647e;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super R, Unit> function1) {
            this.f19647e = function1;
        }

        @Override // p241a6.Consumer2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable it) {
            Intrinsics.m19859f(it, "it");
            SimpleButler.m23344f().error("Uncaught error inside Butler Observable. The subscriber's lambda class is " + this.f19647e.getClass().getName(), it);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Butler(CacheBox<T> data, Threading threading, BusType busType) {
        super(data, busType, threading);
        Intrinsics.m19859f(data, "data");
        Intrinsics.m19859f(threading, "threading");
        Intrinsics.m19859f(busType, "busType");
        this.sync = new Object();
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ SimpleButler m23340j(Butler butler, Function1 function1, boolean z9, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            z9 = false;
        }
        return butler.m23341i(function1, z9);
    }

    /* JADX INFO: renamed from: i */
    public final <R> SimpleButler<T, R> m23341i(Function1<? super R, Unit> lambda, boolean onUiThread) {
        Intrinsics.m19859f(lambda, "lambda");
        synchronized (this.sync) {
            try {
                if (m23348e().m21426d() && getBusWrapper().m23336d() == State4.Finished) {
                    m23348e().m21429g();
                    getBusWrapper().m23337e();
                }
                Unit unit = Unit.f18551a;
            } catch (Throwable th) {
                throw th;
            }
        }
        CleverSubscriber cleverSubscriber = new CleverSubscriber(lambda);
        try {
            cleverSubscriber.m25423a(getBusWrapper().m23334b().m7675f(onUiThread ? AndroidSchedulers.m7355e() : Commons4.m23040a()).m7677h(cleverSubscriber, new b(lambda)));
        } catch (Throwable th2) {
            SimpleButler.m23344f().error("Error occurred while subscribing a new consumer inside butler. Perhaps, the subscriber has been disposed too quickly", th2);
        }
        Intrinsics.m19857d(this, "null cannot be cast to non-null type com.adguard.mobile.multikit.common.concurrent.butler.SimpleButler<T of com.adguard.mobile.multikit.common.concurrent.butler.Butler, R of com.adguard.mobile.multikit.common.concurrent.butler.Butler.subscribe>");
        return this;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Butler(Threading threading, CacheExpire cacheExpire, BusType busType) {
        this(new CacheBox(cacheExpire, false, false, a.f19646e, 4, null), threading, busType);
        Intrinsics.m19859f(threading, "threading");
        Intrinsics.m19859f(cacheExpire, "cacheExpire");
        Intrinsics.m19859f(busType, "busType");
    }
}
