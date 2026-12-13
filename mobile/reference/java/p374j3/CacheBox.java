package p374j3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p530x5.C10608i;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: j3.a, reason: use source file name */
/* JADX INFO: compiled from: CacheBox.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u0000 \u0013*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\fB5\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u000f2\u0014\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0005¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\b2\u0014\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u0019\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0004\b\u0019\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001cR\u001c\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001dR\u0018\u0010\u001f\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001eR\u0016\u0010\"\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010!¨\u0006#"}, m34209d2 = {"Lj3/a;", "T", "", "Lj3/b;", "cacheExpire", "", "resetCacheIfResultIsNull", "atomic", "Lkotlin/Function0;", "task", "<init>", "(Lj3/b;ZZLt7/a;)V", "b", "()Ljava/lang/Object;", "Lkotlin/Function1;", "Le7/E;", "block", "f", "(Lkotlin/jvm/functions/Function1;)V", "g", "()V", DateTokenConverter.CONVERTER_KEY, "()Z", "e", "(Lkotlin/jvm/functions/Function1;)Lt7/a;", "c", "a", "Lj3/b;", "Z", "Lt7/a;", "Ljava/lang/Object;", "result", "", "J", "resultTimestamp", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class CacheBox<T> {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: h */
    public static final Lazy5<Logger2> f36021h = LazyJVM.m27662b(a.f36029e);

    /* JADX INFO: renamed from: i */
    public static final CacheExpire.d f36022i = CacheExpire.d.f36035b;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public CacheExpire cacheExpire;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final boolean resetCacheIfResultIsNull;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final boolean atomic;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final InterfaceC10177a<T> task;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public T result;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public long resultTimestamp;

    /* JADX INFO: renamed from: j3.a$a */
    /* JADX INFO: compiled from: CacheBox.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"T", "LC3/n;", "a", "()LC3/n;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Logger2> {

        /* JADX INFO: renamed from: e */
        public static final a f36029e = new a();

        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Logger2 invoke() {
            return LoggerFactory.f756a.m1215b(Reflection.m34216b(CacheBox.class));
        }
    }

    /* JADX INFO: renamed from: j3.a$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CacheBox.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m34209d2 = {"Lj3/a$b;", "", "<init>", "()V", "LC3/n;", "LOG$delegate", "Le7/g;", "b", "()LC3/n;", "LOG", "", "ASYNCHRONOUSLY_DEFAULT_VALUE", "Z", "ATOMIC_DEFAULT_VALUE", "RESET_CACHE_IF_RESULT_IS_NULL_DEFAULT_VALUE", "", "UNKNOWN_RESULT_TIMESTAMP", "J", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: b */
        public final Logger2 m33061b() {
            return (Logger2) CacheBox.f36021h.getValue();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: j3.a$c */
    /* JADX INFO: compiled from: CacheBox.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"T", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1<T, Unit> f36030e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ CacheBox<T> f36031i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Function1<? super T, Unit> function1, CacheBox<T> cacheBox) {
            super(0);
            this.f36030e = function1;
            this.f36031i = cacheBox;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            try {
                this.f36030e.invoke(this.f36031i.m33053b());
            } catch (Throwable th) {
                CacheBox.INSTANCE.m33061b().error("Error occurred while data processing", th);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CacheBox(CacheExpire cacheExpire, boolean z9, boolean z10, InterfaceC10177a<? extends T> task) {
        Intrinsics3.m34267g(cacheExpire, "cacheExpire");
        Intrinsics3.m34267g(task, "task");
        this.cacheExpire = cacheExpire;
        this.resetCacheIfResultIsNull = z9;
        this.atomic = z10;
        this.task = task;
        this.resultTimestamp = -1L;
    }

    /* JADX INFO: renamed from: b */
    public final T m33053b() {
        T tM33054c;
        if (!this.atomic) {
            return m33054c();
        }
        synchronized (this) {
            tM33054c = m33054c();
        }
        return tM33054c;
    }

    /* JADX INFO: renamed from: c */
    public final T m33054c() {
        T t10;
        synchronized (this) {
            try {
                if (m33055d()) {
                    try {
                        T tInvoke = this.task.invoke();
                        this.result = tInvoke;
                        this.resultTimestamp = (tInvoke == null && this.resetCacheIfResultIsNull) ? -1L : C10608i.m39889a();
                        t10 = this.result;
                    } catch (Throwable th) {
                        INSTANCE.m33061b().error("Error occurred while getting result inside the cache box", th);
                        t10 = null;
                    }
                } else {
                    t10 = this.result;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return t10;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0040  */
    /* JADX INFO: renamed from: d */
    public final boolean m33055d() {
        boolean z9;
        synchronized (this) {
            try {
                long jM39889a = C10608i.m39889a();
                if (this.result == null && this.resetCacheIfResultIsNull) {
                    z9 = true;
                } else if (this.resultTimestamp == -1 || Intrinsics3.m34262b(this.cacheExpire, CacheExpire.c.f36034b)) {
                    z9 = true;
                } else {
                    long j10 = this.resultTimestamp;
                    if (jM39889a < j10 || (jM39889a > j10 + this.cacheExpire.getValue() && !Intrinsics3.m34262b(this.cacheExpire, CacheExpire.b.f36033b))) {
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
    public final InterfaceC10177a<Unit> m33056e(Function1<? super T, Unit> block) {
        return new c(block, this);
    }

    /* JADX INFO: renamed from: f */
    public final void m33057f(Function1<? super T, Unit> block) {
        Intrinsics3.m34267g(block, "block");
        m33056e(block).invoke();
    }

    /* JADX INFO: renamed from: g */
    public final void m33058g() {
        synchronized (this) {
            this.resultTimestamp = -1L;
            this.result = null;
            Unit unit = Unit.f31232a;
        }
    }

    public /* synthetic */ CacheBox(CacheExpire cacheExpire, boolean z9, boolean z10, InterfaceC10177a interfaceC10177a, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? f36022i : cacheExpire, (i10 & 2) != 0 ? true : z9, (i10 & 4) != 0 ? true : z10, interfaceC10177a);
    }
}
