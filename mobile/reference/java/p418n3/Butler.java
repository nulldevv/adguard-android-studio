package p418n3;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p147O6.AndroidSchedulers;
import p187S6.Consumer2;
import p323e7.Unit;
import p374j3.CacheBox;
import p374j3.CacheExpire;
import p407m3.Commons2;
import p407m3.Threading;
import p473s3.CleverSubscriber;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: n3.c, reason: use source file name */
/* JADX INFO: compiled from: Butler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0002B'\b\u0016\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB!\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000eJA\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\b\b\u0001\u0010\u000f*\u00020\u00032\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00110\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m34209d2 = {"Ln3/c;", "T", "Ln3/d;", "", "Lj3/a;", "data", "Lm3/N;", "threading", "Ln3/a;", "busType", "<init>", "(Lj3/a;Lm3/N;Ln3/a;)V", "Lj3/b;", "cacheExpire", "(Lm3/N;Lj3/b;Ln3/a;)V", "R", "Lkotlin/Function1;", "Le7/E;", "lambda", "", "onUiThread", IntegerTokenConverter.CONVERTER_KEY, "(Lkotlin/jvm/functions/Function1;Z)Ln3/d;", "f", "Ljava/lang/Object;", "sync", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Butler<T> extends SimpleButler<T, Object> {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Object sync;

    /* JADX INFO: renamed from: n3.c$a */
    /* JADX INFO: compiled from: Butler.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "T", "invoke", "()Ljava/lang/Object;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a extends Lambda implements InterfaceC10177a<T> {

        /* JADX INFO: renamed from: e */
        public static final a f37548e = new a();

        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final T invoke() {
            return null;
        }
    }

    /* JADX INFO: renamed from: n3.c$b */
    /* JADX INFO: compiled from: Butler.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u0004\b\u0001\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m34209d2 = {"", "R", "T", "", "it", "Le7/E;", "a", "(Ljava/lang/Throwable;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b<T> implements Consumer2 {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1<R, Unit> f37549e;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super R, Unit> function1) {
            this.f37549e = function1;
        }

        @Override // p187S6.Consumer2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable it) {
            Intrinsics3.m34267g(it, "it");
            SimpleButler.m35376f().error("Uncaught error inside Butler Observable. The subscriber's lambda class is " + this.f37549e.getClass().getName(), it);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Butler(CacheBox<T> data, Threading threading, BusType busType) {
        super(data, busType, threading);
        Intrinsics3.m34267g(data, "data");
        Intrinsics3.m34267g(threading, "threading");
        Intrinsics3.m34267g(busType, "busType");
        this.sync = new Object();
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ SimpleButler m35372j(Butler butler, Function1 function1, boolean z9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z9 = false;
        }
        return butler.m35373i(function1, z9);
    }

    /* JADX INFO: renamed from: i */
    public final <R> SimpleButler<T, R> m35373i(Function1<? super R, Unit> lambda, boolean onUiThread) {
        Intrinsics3.m34267g(lambda, "lambda");
        synchronized (this.sync) {
            try {
                if (m35380e().m33055d() && getBusWrapper().m35368d() == State4.Finished) {
                    m35380e().m33058g();
                    getBusWrapper().m35369e();
                }
                Unit unit = Unit.f31232a;
            } catch (Throwable th) {
                throw th;
            }
        }
        CleverSubscriber cleverSubscriber = new CleverSubscriber(lambda);
        try {
            cleverSubscriber.m37945a(getBusWrapper().m35366b().m9686f(onUiThread ? AndroidSchedulers.m9286e() : Commons2.m35023a()).m9688h(cleverSubscriber, new b(lambda)));
        } catch (Throwable th2) {
            SimpleButler.m35376f().error("Error occurred while subscribing a new consumer inside butler. Perhaps, the subscriber has been disposed too quickly", th2);
        }
        Intrinsics3.m34265e(this, "null cannot be cast to non-null type com.adguard.mobile.multikit.common.concurrent.butler.SimpleButler<T of com.adguard.mobile.multikit.common.concurrent.butler.Butler, R of com.adguard.mobile.multikit.common.concurrent.butler.Butler.subscribe>");
        return this;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Butler(Threading threading, CacheExpire cacheExpire, BusType busType) {
        this(new CacheBox(cacheExpire, false, false, a.f37548e, 4, null), threading, busType);
        Intrinsics3.m34267g(threading, "threading");
        Intrinsics3.m34267g(cacheExpire, "cacheExpire");
        Intrinsics3.m34267g(busType, "busType");
    }
}
