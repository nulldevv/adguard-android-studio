package p418n3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p323e7.Unit;
import p374j3.CacheBox;
import p407m3.Commons2;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: n3.d, reason: use source file name */
/* JADX INFO: compiled from: SimpleButler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000 \u001e*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0002:\u0001\u0016B'\b\u0016\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB'\b\u0016\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000eJ-\u0010\u0012\u001a\u00020\u00102\u001e\u0010\u0011\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00028\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0010¢\u0006\u0004\b\u0018\u0010\u0017R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\"\u0010\r\u001a\u00020\f8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R&\u0010$\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\"\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010#¨\u0006%"}, m34209d2 = {"Ln3/d;", "T", "", "R", "Lj3/a;", "data", "Ln3/a;", "busType", "Lm3/N;", "threading", "<init>", "(Lj3/a;Ln3/a;Lm3/N;)V", "Ln3/b;", "busWrapper", "(Lj3/a;Ln3/b;Lm3/N;)V", "Lkotlin/Function1;", "Le7/E;", "processLambda", "h", "(Lkotlin/jvm/functions/Function1;)V", "g", "(Ljava/lang/Object;)V", "b", "()V", "c", "a", "Lj3/a;", "e", "()Lj3/a;", "Ln3/b;", DateTokenConverter.CONVERTER_KEY, "()Ln3/b;", "setBusWrapper", "(Ln3/b;)V", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function1;", "runSafely", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class SimpleButler<T, R> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e */
    public static final Logger2 f37551e = LoggerFactory.f756a.m1215b(Reflection.m34216b(SimpleButler.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final CacheBox<T> data;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public BusWrapper busWrapper;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Function1<InterfaceC10177a<Unit>, Unit> runSafely;

    /* JADX INFO: renamed from: n3.d$a */
    /* JADX INFO: compiled from: SimpleButler.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m34209d2 = {"T", "", "R", "Lkotlin/Function0;", "Le7/E;", "block", "a", "(Lt7/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<InterfaceC10177a<? extends Unit>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Threading f37555e;

        /* JADX INFO: renamed from: n3.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SimpleButler.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"T", "", "R", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11614a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC10177a<Unit> f37556e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C11614a(InterfaceC10177a<Unit> interfaceC10177a) {
                super(0);
                this.f37556e = interfaceC10177a;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Logger2 logger2M35376f = SimpleButler.m35376f();
                try {
                    this.f37556e.invoke();
                } catch (Throwable th) {
                    logger2M35376f.error("Error occurred while method running safe, custom message: Error occurred while data processing in the simple butler", th);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Threading threading) {
            super(1);
            this.f37555e = threading;
        }

        /* JADX INFO: renamed from: a */
        public final void m35383a(InterfaceC10177a<Unit> block) {
            Intrinsics3.m34267g(block, "block");
            this.f37555e.getBackground().mo34931d(new C11614a(block));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC10177a<? extends Unit> interfaceC10177a) {
            m35383a(interfaceC10177a);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: n3.d$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SimpleButler.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0004X\u0085\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"Ln3/d$b;", "", "<init>", "()V", "LC3/n;", "LOG", "LC3/n;", "a", "()LC3/n;", "getLOG$annotations", "", "PROCESSING_FAILURE", "Ljava/lang/String;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final Logger2 m35384a() {
            return SimpleButler.f37551e;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: n3.d$c */
    /* JADX INFO: compiled from: SimpleButler.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"T", "", "R", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SimpleButler<T, R> f37557e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function1<SimpleButler<T, R>, Unit> f37558i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(SimpleButler<T, R> simpleButler, Function1<? super SimpleButler<T, R>, Unit> function1) {
            super(0);
            this.f37557e = simpleButler;
            this.f37558i = function1;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (this.f37557e.getBusWrapper().m35365a()) {
                this.f37558i.invoke(this.f37557e);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SimpleButler(CacheBox<T> data, BusType busType, Threading threading) {
        this(data, new BusWrapper(busType), threading);
        Intrinsics3.m34267g(data, "data");
        Intrinsics3.m34267g(busType, "busType");
        Intrinsics3.m34267g(threading, "threading");
    }

    /* JADX INFO: renamed from: f */
    public static final Logger2 m35376f() {
        return INSTANCE.m35384a();
    }

    /* JADX INFO: renamed from: b */
    public final void m35377b() {
        this.busWrapper.m35366b().mo9693c(Commons2.m35024b());
        this.busWrapper.m35371g(State4.Finished);
    }

    /* JADX INFO: renamed from: c */
    public final void m35378c() {
        this.data.m33053b();
        m35377b();
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final BusWrapper getBusWrapper() {
        return this.busWrapper;
    }

    /* JADX INFO: renamed from: e */
    public final CacheBox<T> m35380e() {
        return this.data;
    }

    /* JADX INFO: renamed from: g */
    public final void m35381g(R data) {
        Intrinsics3.m34267g(data, "data");
        this.busWrapper.m35366b().mo9693c(data);
    }

    /* JADX INFO: renamed from: h */
    public final void m35382h(Function1<? super SimpleButler<T, R>, Unit> processLambda) {
        Intrinsics3.m34267g(processLambda, "processLambda");
        this.runSafely.invoke(new c(this, processLambda));
    }

    public SimpleButler(CacheBox<T> data, BusWrapper busWrapper, Threading threading) {
        Intrinsics3.m34267g(data, "data");
        Intrinsics3.m34267g(busWrapper, "busWrapper");
        Intrinsics3.m34267g(threading, "threading");
        this.data = data;
        this.busWrapper = busWrapper;
        this.runSafely = new a(threading);
    }
}
