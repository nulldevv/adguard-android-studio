package p372m2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p016B6.InterfaceC0107a;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Unit;
import p444t4.C7179i;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: m2.a, reason: use source file name */
/* JADX INFO: compiled from: CacheBox.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u0000 \u0013*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\fB5\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u000f2\u0014\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0005¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\b2\u0014\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u0019\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0004\b\u0019\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001cR\u001c\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001dR\u0018\u0010\u001f\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001eR\u0016\u0010\"\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010!¨\u0006#"}, m19802d2 = {"Lm2/a;", "T", "", "Lm2/b;", "cacheExpire", "", "resetCacheIfResultIsNull", "atomic", "Lkotlin/Function0;", "task", "<init>", "(Lm2/b;ZZLB6/a;)V", "b", "()Ljava/lang/Object;", "Lkotlin/Function1;", "Lm6/E;", "block", "f", "(Lkotlin/jvm/functions/Function1;)V", "g", "()V", DateTokenConverter.CONVERTER_KEY, "()Z", "e", "(Lkotlin/jvm/functions/Function1;)LB6/a;", "c", "a", "Lm2/b;", "Z", "LB6/a;", "Ljava/lang/Object;", "result", "", "J", "resultTimestamp", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class CacheBox<T> {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: h */
    public static final Lazy5<Logger2> f18356h = LazyJVM.m21605a(a.f18364e);

    /* JADX INFO: renamed from: i */
    public static final CacheExpire.d f18357i = CacheExpire.d.f18370b;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public CacheExpire cacheExpire;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final boolean resetCacheIfResultIsNull;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final boolean atomic;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final InterfaceC0107a<T> task;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public T result;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public long resultTimestamp;

    /* JADX INFO: renamed from: m2.a$a */
    /* JADX INFO: compiled from: CacheBox.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"T", "LF2/n;", "a", "()LF2/n;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0107a<Logger2> {

        /* JADX INFO: renamed from: e */
        public static final a f18364e = new a();

        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Logger2 invoke() {
            return LoggerFactory.f1319a.m1582b(Reflection.m19809b(CacheBox.class));
        }
    }

    /* JADX INFO: renamed from: m2.a$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CacheBox.kt */
    @Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m19802d2 = {"Lm2/a$b;", "", "<init>", "()V", "LF2/n;", "LOG$delegate", "Lm6/g;", "b", "()LF2/n;", "LOG", "", "ASYNCHRONOUSLY_DEFAULT_VALUE", "Z", "ATOMIC_DEFAULT_VALUE", "RESET_CACHE_IF_RESULT_IS_NULL_DEFAULT_VALUE", "", "UNKNOWN_RESULT_TIMESTAMP", "J", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: b */
        public final Logger2 m21432b() {
            return (Logger2) CacheBox.f18356h.getValue();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: m2.a$c */
    /* JADX INFO: compiled from: CacheBox.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"T", "Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1<T, Unit> f18365e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ CacheBox<T> f18366i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Function1<? super T, Unit> function1, CacheBox<T> cacheBox) {
            super(0);
            this.f18365e = function1;
            this.f18366i = cacheBox;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            try {
                this.f18365e.invoke(this.f18366i.m21424b());
            } catch (Throwable th) {
                CacheBox.INSTANCE.m21432b().error("Error occurred while data processing", th);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CacheBox(CacheExpire cacheExpire, boolean z9, boolean z10, InterfaceC0107a<? extends T> task) {
        Intrinsics.m19859f(cacheExpire, "cacheExpire");
        Intrinsics.m19859f(task, "task");
        this.cacheExpire = cacheExpire;
        this.resetCacheIfResultIsNull = z9;
        this.atomic = z10;
        this.task = task;
        this.resultTimestamp = -1L;
    }

    /* JADX INFO: renamed from: b */
    public final T m21424b() {
        T tM21425c;
        if (!this.atomic) {
            return m21425c();
        }
        synchronized (this) {
            tM21425c = m21425c();
        }
        return tM21425c;
    }

    /* JADX INFO: renamed from: c */
    public final T m21425c() {
        T t9;
        synchronized (this) {
            if (m21426d()) {
                try {
                    T tInvoke = this.task.invoke();
                    this.result = tInvoke;
                    this.resultTimestamp = (tInvoke == null && this.resetCacheIfResultIsNull) ? -1L : C7179i.m24713a();
                    t9 = this.result;
                } catch (Throwable th) {
                    INSTANCE.m21432b().error("Error occurred while getting result inside the cache box", th);
                    t9 = null;
                }
            } else {
                t9 = this.result;
            }
        }
        return t9;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0040  */
    /* JADX INFO: renamed from: d */
    public final boolean m21426d() {
        boolean z9;
        synchronized (this) {
            try {
                long jM24713a = C7179i.m24713a();
                if (this.result == null && this.resetCacheIfResultIsNull) {
                    z9 = true;
                } else if (this.resultTimestamp == -1 || Intrinsics.m19854a(this.cacheExpire, CacheExpire.c.f18369b)) {
                    z9 = true;
                } else {
                    long j9 = this.resultTimestamp;
                    if (jM24713a < j9 || (jM24713a > j9 + this.cacheExpire.getValue() && !Intrinsics.m19854a(this.cacheExpire, CacheExpire.b.f18368b))) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z9;
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC0107a<Unit> m21427e(Function1<? super T, Unit> block) {
        return new c(block, this);
    }

    /* JADX INFO: renamed from: f */
    public final void m21428f(Function1<? super T, Unit> block) {
        Intrinsics.m19859f(block, "block");
        m21427e(block).invoke();
    }

    /* JADX INFO: renamed from: g */
    public final void m21429g() {
        synchronized (this) {
            this.resultTimestamp = -1L;
            this.result = null;
            Unit unit = Unit.f18551a;
        }
    }

    public /* synthetic */ CacheBox(CacheExpire cacheExpire, boolean z9, boolean z10, InterfaceC0107a interfaceC0107a, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? f18357i : cacheExpire, (i9 & 2) != 0 ? true : z9, (i9 & 4) != 0 ? true : z10, interfaceC0107a);
    }
}
