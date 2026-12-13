package p412q2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p016B6.InterfaceC0107a;
import p372m2.CacheBox;
import p376m6.Unit;
import p402p2.Commons4;
import p402p2.Threading;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: q2.d, reason: use source file name */
/* JADX INFO: compiled from: SimpleButler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000 \u001e*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0002:\u0001\u0016B'\b\u0016\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB'\b\u0016\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000eJ-\u0010\u0012\u001a\u00020\u00102\u001e\u0010\u0011\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00028\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0010¢\u0006\u0004\b\u0018\u0010\u0017R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\"\u0010\r\u001a\u00020\f8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R&\u0010$\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\"\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010#¨\u0006%"}, m19802d2 = {"Lq2/d;", "T", "", "R", "Lm2/a;", "data", "Lq2/a;", "busType", "Lp2/M;", "threading", "<init>", "(Lm2/a;Lq2/a;Lp2/M;)V", "Lq2/b;", "busWrapper", "(Lm2/a;Lq2/b;Lp2/M;)V", "Lkotlin/Function1;", "Lm6/E;", "processLambda", "h", "(Lkotlin/jvm/functions/Function1;)V", "g", "(Ljava/lang/Object;)V", "b", "()V", "c", "a", "Lm2/a;", "e", "()Lm2/a;", "Lq2/b;", DateTokenConverter.CONVERTER_KEY, "()Lq2/b;", "setBusWrapper", "(Lq2/b;)V", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function1;", "runSafely", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class SimpleButler<T, R> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e */
    public static final Logger2 f19649e = LoggerFactory.f1319a.m1582b(Reflection.m19809b(SimpleButler.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final CacheBox<T> data;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public BusWrapper busWrapper;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Function1<InterfaceC0107a<Unit>, Unit> runSafely;

    /* JADX INFO: renamed from: q2.d$a */
    /* JADX INFO: compiled from: SimpleButler.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m19802d2 = {"T", "", "R", "Lkotlin/Function0;", "Lm6/E;", "block", "a", "(LB6/a;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<InterfaceC0107a<? extends Unit>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Threading f19653e;

        /* JADX INFO: renamed from: q2.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SimpleButler.kt */
        @Metadata(m19801d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"T", "", "R", "Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7866a extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC0107a<Unit> f19654e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7866a(InterfaceC0107a<Unit> interfaceC0107a) {
                super(0);
                this.f19654e = interfaceC0107a;
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Logger2 logger2M23344f = SimpleButler.m23344f();
                try {
                    this.f19654e.invoke();
                } catch (Throwable th) {
                    logger2M23344f.error("Error occurred while method running safe, custom message: Error occurred while data processing in the simple butler", th);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Threading threading) {
            super(1);
            this.f19653e = threading;
        }

        /* JADX INFO: renamed from: a */
        public final void m23351a(InterfaceC0107a<Unit> block) {
            Intrinsics.m19859f(block, "block");
            this.f19653e.getBackground().mo22949a(new C7866a(block));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC0107a<? extends Unit> interfaceC0107a) {
            m23351a(interfaceC0107a);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: q2.d$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SimpleButler.kt */
    @Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0004X\u0085\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m19802d2 = {"Lq2/d$b;", "", "<init>", "()V", "LF2/n;", "LOG", "LF2/n;", "a", "()LF2/n;", "getLOG$annotations", "", "PROCESSING_FAILURE", "Ljava/lang/String;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final Logger2 m23352a() {
            return SimpleButler.f19649e;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: q2.d$c */
    /* JADX INFO: compiled from: SimpleButler.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"T", "", "R", "Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SimpleButler<T, R> f19655e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function1<SimpleButler<T, R>, Unit> f19656i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(SimpleButler<T, R> simpleButler, Function1<? super SimpleButler<T, R>, Unit> function1) {
            super(0);
            this.f19655e = simpleButler;
            this.f19656i = function1;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (this.f19655e.getBusWrapper().m23333a()) {
                this.f19656i.invoke(this.f19655e);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SimpleButler(CacheBox<T> data, BusType busType, Threading threading) {
        this(data, new BusWrapper(busType), threading);
        Intrinsics.m19859f(data, "data");
        Intrinsics.m19859f(busType, "busType");
        Intrinsics.m19859f(threading, "threading");
    }

    /* JADX INFO: renamed from: f */
    public static final Logger2 m23344f() {
        return INSTANCE.m23352a();
    }

    /* JADX INFO: renamed from: b */
    public final void m23345b() {
        this.busWrapper.m23334b().mo7682c(Commons4.m23041b());
        this.busWrapper.m23339g(State4.Finished);
    }

    /* JADX INFO: renamed from: c */
    public final void m23346c() {
        this.data.m21424b();
        m23345b();
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final BusWrapper getBusWrapper() {
        return this.busWrapper;
    }

    /* JADX INFO: renamed from: e */
    public final CacheBox<T> m23348e() {
        return this.data;
    }

    /* JADX INFO: renamed from: g */
    public final void m23349g(R data) {
        Intrinsics.m19859f(data, "data");
        this.busWrapper.m23334b().mo7682c(data);
    }

    /* JADX INFO: renamed from: h */
    public final void m23350h(Function1<? super SimpleButler<T, R>, Unit> processLambda) {
        Intrinsics.m19859f(processLambda, "processLambda");
        this.runSafely.invoke(new c(this, processLambda));
    }

    public SimpleButler(CacheBox<T> data, BusWrapper busWrapper, Threading threading) {
        Intrinsics.m19859f(data, "data");
        Intrinsics.m19859f(busWrapper, "busWrapper");
        Intrinsics.m19859f(threading, "threading");
        this.data = data;
        this.busWrapper = busWrapper;
        this.runSafely = new a(threading);
    }
}
