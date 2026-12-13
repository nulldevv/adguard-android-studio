package p112M3;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import p016B6.InterfaceC0107a;
import p372m2.CacheBox;
import p372m2.CacheExpire;
import p376m6.Unit;
import p386n6.Collections5;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p511L3.RecyclerEntities3;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: M3.d, reason: use source file name */
/* JADX INFO: compiled from: Space.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 *2\u00020\u0001:\u0001\u001eB\u007f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0016\u0010\t\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u00070\u0006\u0012\u001e\u0010\f\u001a\u001a\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012&\u0010\u000e\u001a\"\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\r\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\r0\n\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\r¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u000f¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R$\u0010\t\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010$R,\u0010\f\u001a\u001a\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010%R6\u0010\u000e\u001a\"\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\r\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\r0\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010%R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010&R$\u0010)\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u00070'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010(¨\u0006+"}, m19802d2 = {"LM3/d;", "", "LM3/e;", "id", "", Action.NAME_ATTRIBUTE, "Lkotlin/Function0;", "", "LL3/p;", "primaryTransformFunction", "Lkotlin/Function1;", "Lm6/E;", "beforeStockSaving", "", "secondaryTransformFunction", "", "resetCacheIfRecyclerStateBecomeInactive", "<init>", "(LM3/e;Ljava/lang/String;LB6/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Z)V", "active", "f", "(Z)V", "g", "()V", DateTokenConverter.CONVERTER_KEY, "()Ljava/util/List;", "c", "()Z", "toString", "()Ljava/lang/String;", "a", "LM3/e;", "e", "()LM3/e;", "b", "Ljava/lang/String;", "LB6/a;", "Lkotlin/jvm/functions/Function1;", "Z", "Lm2/a;", "Lm2/a;", "entitiesCache", "h", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Space {

    /* JADX INFO: renamed from: i */
    public static final AsyncLoggerDecorator f3385i = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(Space.class)));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SpaceId id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String name;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final InterfaceC0107a<List<RecyclerEntities3<?>>> primaryTransformFunction;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Function1<List<RecyclerEntities3<?>>, Unit> beforeStockSaving;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Function1<? super List<? extends RecyclerEntities3<?>>, ? extends List<? extends RecyclerEntities3<?>>> secondaryTransformFunction;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final boolean resetCacheIfRecyclerStateBecomeInactive;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final CacheBox<List<RecyclerEntities3<?>>> entitiesCache;

    /* JADX INFO: renamed from: M3.d$b */
    /* JADX INFO: compiled from: Space.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class b extends Lambda implements InterfaceC0107a<String> {
        public b() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            return "Request 'check data available' received, name: '" + Space.this.name + "'";
        }
    }

    /* JADX INFO: renamed from: M3.d$c */
    /* JADX INFO: compiled from: Space.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0001\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"", "LL3/p;", "invoke", "()Ljava/util/List;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<List<RecyclerEntities3<?>>> {
        public c() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final List<RecyclerEntities3<?>> invoke() {
            return (List) Space.this.primaryTransformFunction.invoke();
        }
    }

    /* JADX INFO: renamed from: M3.d$d */
    /* JADX INFO: compiled from: Space.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class d extends Lambda implements InterfaceC0107a<String> {
        public d() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            return "Request 'get entities to show' received, name: '" + Space.this.name + "'";
        }
    }

    /* JADX INFO: renamed from: M3.d$e */
    /* JADX INFO: compiled from: Space.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class e extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ boolean f3396e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Space f3397i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z9, Space space) {
            super(0);
            this.f3396e = z9;
            this.f3397i = space;
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            return "Request 'notify the recycler state activity changed' received, is active: " + this.f3396e + ", name: " + this.f3397i.name;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Space(SpaceId id, String name, InterfaceC0107a<? extends List<RecyclerEntities3<?>>> primaryTransformFunction, Function1<? super List<RecyclerEntities3<?>>, Unit> function1, Function1<? super List<? extends RecyclerEntities3<?>>, ? extends List<? extends RecyclerEntities3<?>>> secondaryTransformFunction, boolean z9) {
        Intrinsics.m19859f(id, "id");
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(primaryTransformFunction, "primaryTransformFunction");
        Intrinsics.m19859f(secondaryTransformFunction, "secondaryTransformFunction");
        this.id = id;
        this.name = name;
        this.primaryTransformFunction = primaryTransformFunction;
        this.beforeStockSaving = function1;
        this.secondaryTransformFunction = secondaryTransformFunction;
        this.resetCacheIfRecyclerStateBecomeInactive = z9;
        this.entitiesCache = new CacheBox<>(CacheExpire.b.f18368b, false, false, new c(), 4, null);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m4096c() {
        boolean z9;
        synchronized (this) {
            f3385i.m1503v(new b());
            z9 = !this.entitiesCache.m21426d();
        }
        return z9;
    }

    /* JADX INFO: renamed from: d */
    public final List<RecyclerEntities3<?>> m4097d() {
        synchronized (this) {
            AsyncLoggerDecorator asyncLoggerDecorator = f3385i;
            asyncLoggerDecorator.m1503v(new d());
            List<RecyclerEntities3<?>> listM21424b = this.entitiesCache.m21424b();
            if (listM21424b != null) {
                return (List) this.secondaryTransformFunction.invoke(listM21424b);
            }
            List<RecyclerEntities3<?>> listM22325m = Collections5.m22325m();
            asyncLoggerDecorator.mo1497l("Can't get entities to show, the cache returned null, name: " + this.name);
            return listM22325m;
        }
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final SpaceId getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: f */
    public final void m4099f(boolean active) {
        synchronized (this) {
            try {
                f3385i.m1503v(new e(active, this));
                if (this.resetCacheIfRecyclerStateBecomeInactive && !active) {
                    this.entitiesCache.m21429g();
                }
                Unit unit = Unit.f18551a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m4100g() {
        this.entitiesCache.m21429g();
    }

    /* JADX INFO: renamed from: toString, reason: from getter */
    public String getName() {
        return this.name;
    }
}
