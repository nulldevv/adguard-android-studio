package p145O4;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p323e7.Unit;
import p334f7.Collections4;
import p374j3.CacheBox;
import p374j3.CacheExpire;
import p488t7.InterfaceC10177a;
import p557N4.AbstractC1350S;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: O4.d, reason: use source file name */
/* JADX INFO: compiled from: Space.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 72\u00020\u0001:\u00015B\u007f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0016\u0010\t\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u00070\u0006\u0012\u001e\u0010\f\u001a\u001a\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012&\u0010\u000e\u001a\"\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\r\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\r0\n\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\b2\f\u0010\u0014\u001a\b\u0012\u0002\b\u0003\u0018\u00010\b¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0019\u001a\u0004\u0018\u00010\u000b2\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010\u001c\u001a\u00020\u000b2\u0010\u0010\u001b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\r2\f\u0010\u0014\u001a\b\u0012\u0002\b\u0003\u0018\u00010\b¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010\u001f\u001a\u0004\u0018\u00010\u000b2\n\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\b2\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\b¢\u0006\u0004\b\u001f\u0010\u0016J\u0019\u0010!\u001a\u00020\u00172\n\u0010 \u001a\u0006\u0012\u0002\b\u00030\b¢\u0006\u0004\b!\u0010\"J\u0019\u0010#\u001a\u00020\u00172\n\u0010 \u001a\u0006\u0012\u0002\b\u00030\b¢\u0006\u0004\b#\u0010\"J\u001f\u0010%\u001a\u00020\u000f2\u0010\u0010$\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\r¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u000f¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u000b¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\r¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\u000f¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0004H\u0016¢\u0006\u0004\b0\u00101J%\u00103\u001a\u00020\u0017*\u00020\u00172\u0010\u00102\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\rH\u0002¢\u0006\u0004\b3\u00104R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R$\u0010\t\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010;R,\u0010\f\u001a\u001a\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010<R6\u0010\u000e\u001a\"\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\r\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\r0\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010<R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010=R$\u0010@\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u00070>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010?¨\u0006A"}, m34209d2 = {"LO4/d;", "", "LO4/e;", "id", "", Action.NAME_ATTRIBUTE, "Lkotlin/Function0;", "", "LN4/S;", "primaryTransformFunction", "Lkotlin/Function1;", "Le7/E;", "beforeStockSaving", "", "secondaryTransformFunction", "", "resetCacheIfRecyclerStateBecomeInactive", "<init>", "(LO4/e;Ljava/lang/String;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Z)V", "entityToAdd", "entityToResolvePosition", "e", "(LN4/S;LN4/S;)Le7/E;", "", "position", DateTokenConverter.CONVERTER_KEY, "(LN4/S;I)Le7/E;", "entitiesToAdd", "c", "(Ljava/util/List;LN4/S;)V", "newEntity", "n", "entity", IntegerTokenConverter.CONVERTER_KEY, "(LN4/S;)I", "m", "entitiesToRemove", "l", "(Ljava/util/List;)Z", "active", "k", "(Z)V", "o", "()V", "g", "()Ljava/util/List;", "f", "()Z", "toString", "()Ljava/lang/String;", "entities", "j", "(ILjava/util/List;)I", "a", "LO4/e;", "h", "()LO4/e;", "b", "Ljava/lang/String;", "Lt7/a;", "Lkotlin/jvm/functions/Function1;", "Z", "Lj3/a;", "Lj3/a;", "entitiesCache", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Space {

    /* JADX INFO: renamed from: i */
    public static final AsyncLoggerDecorator f7772i = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(Space.class)));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SpaceId id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String name;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final InterfaceC10177a<List<AbstractC1350S<?>>> primaryTransformFunction;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Function1<List<AbstractC1350S<?>>, Unit> beforeStockSaving;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Function1<? super List<? extends AbstractC1350S<?>>, ? extends List<? extends AbstractC1350S<?>>> secondaryTransformFunction;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final boolean resetCacheIfRecyclerStateBecomeInactive;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final CacheBox<List<AbstractC1350S<?>>> entitiesCache;

    /* JADX INFO: renamed from: O4.d$b */
    /* JADX INFO: compiled from: Space.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class b extends Lambda implements InterfaceC10177a<String> {
        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return Space.this.name + ": Can't add entities, the entities cache doesn't exist";
        }
    }

    /* JADX INFO: renamed from: O4.d$c */
    /* JADX INFO: compiled from: Space.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class c extends Lambda implements InterfaceC10177a<String> {
        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return "Request 'check data available' received, name: '" + Space.this.name + "'";
        }
    }

    /* JADX INFO: renamed from: O4.d$d */
    /* JADX INFO: compiled from: Space.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0001\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"", "LN4/S;", "invoke", "()Ljava/util/List;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<List<AbstractC1350S<?>>> {
        public d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final List<AbstractC1350S<?>> invoke() {
            return (List) Space.this.primaryTransformFunction.invoke();
        }
    }

    /* JADX INFO: renamed from: O4.d$e */
    /* JADX INFO: compiled from: Space.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class e extends Lambda implements InterfaceC10177a<String> {
        public e() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return "Request 'get entities to show' received, name: '" + Space.this.name + "'";
        }
    }

    /* JADX INFO: renamed from: O4.d$f */
    /* JADX INFO: compiled from: Space.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class f extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ boolean f7784e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Space f7785i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(boolean z9, Space space) {
            super(0);
            this.f7784e = z9;
            this.f7785i = space;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return "Request 'notify the recycler state activity changed' received, is active: " + this.f7784e + ", name: " + this.f7785i.name;
        }
    }

    /* JADX INFO: renamed from: O4.d$g */
    /* JADX INFO: compiled from: Space.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class g extends Lambda implements InterfaceC10177a<String> {
        public g() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return Space.this.name + ": Can't replace an entity, the entities cache doesn't exist";
        }
    }

    /* JADX INFO: renamed from: O4.d$h */
    /* JADX INFO: compiled from: Space.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class h extends Lambda implements InterfaceC10177a<String> {
        public h() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return Space.this.name + ": Can't replace an entity, a position for the current entity not found";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Space(SpaceId id, String name, InterfaceC10177a<? extends List<AbstractC1350S<?>>> primaryTransformFunction, Function1<? super List<AbstractC1350S<?>>, Unit> function1, Function1<? super List<? extends AbstractC1350S<?>>, ? extends List<? extends AbstractC1350S<?>>> secondaryTransformFunction, boolean z9) {
        Intrinsics3.m34267g(id, "id");
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(primaryTransformFunction, "primaryTransformFunction");
        Intrinsics3.m34267g(secondaryTransformFunction, "secondaryTransformFunction");
        this.id = id;
        this.name = name;
        this.primaryTransformFunction = primaryTransformFunction;
        this.beforeStockSaving = function1;
        this.secondaryTransformFunction = secondaryTransformFunction;
        this.resetCacheIfRecyclerStateBecomeInactive = z9;
        this.entitiesCache = new CacheBox<>(CacheExpire.b.f36033b, false, false, new d(), 4, null);
    }

    /* JADX INFO: renamed from: c */
    public final void m9215c(List<? extends AbstractC1350S<?>> entitiesToAdd, AbstractC1350S<?> entityToResolvePosition) {
        Intrinsics3.m34267g(entitiesToAdd, "entitiesToAdd");
        synchronized (this) {
            List<AbstractC1350S<?>> listM33053b = this.entitiesCache.m33053b();
            if (listM33053b == null) {
                f7772i.mo1128k(new b());
                return;
            }
            listM33053b.addAll(entityToResolvePosition != null ? m9222j(listM33053b.indexOf(entityToResolvePosition) + 1, listM33053b) : 0, entitiesToAdd);
            Function1<List<AbstractC1350S<?>>, Unit> function1 = this.beforeStockSaving;
            if (function1 != null) {
                function1.invoke(listM33053b);
            }
            Unit unit = Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: d */
    public final Unit m9216d(AbstractC1350S<?> entityToAdd, int position) {
        Unit unit;
        Intrinsics3.m34267g(entityToAdd, "entityToAdd");
        synchronized (this) {
            List<AbstractC1350S<?>> listM33053b = this.entitiesCache.m33053b();
            if (listM33053b != null) {
                listM33053b.add(m9222j(position, listM33053b), entityToAdd);
                Function1<List<AbstractC1350S<?>>, Unit> function1 = this.beforeStockSaving;
                if (function1 != null) {
                    function1.invoke(listM33053b);
                    unit = Unit.f31232a;
                } else {
                    unit = null;
                }
                return unit;
            }
            f7772i.mo1130n(this.name + ": Can't add an entity, the entities cache doesn't exist");
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: e */
    public final Unit m9217e(AbstractC1350S<?> entityToAdd, AbstractC1350S<?> entityToResolvePosition) {
        Unit unit;
        Intrinsics3.m34267g(entityToAdd, "entityToAdd");
        synchronized (this) {
            List<AbstractC1350S<?>> listM33053b = this.entitiesCache.m33053b();
            if (listM33053b == null) {
                f7772i.mo1130n(this.name + ": Can't add an entity, the entities cache doesn't exist");
                return Unit.f31232a;
            }
            listM33053b.add(entityToResolvePosition != null ? m9222j(listM33053b.indexOf(entityToResolvePosition) + 1, listM33053b) : 0, entityToAdd);
            Function1<List<AbstractC1350S<?>>, Unit> function1 = this.beforeStockSaving;
            if (function1 != null) {
                function1.invoke(listM33053b);
                unit = Unit.f31232a;
            } else {
                unit = null;
            }
            return unit;
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m9218f() {
        boolean z9;
        synchronized (this) {
            f7772i.mo1131o(new c());
            z9 = !this.entitiesCache.m33055d();
        }
        return z9;
    }

    /* JADX INFO: renamed from: g */
    public final List<AbstractC1350S<?>> m9219g() {
        synchronized (this) {
            AsyncLoggerDecorator asyncLoggerDecorator = f7772i;
            asyncLoggerDecorator.mo1131o(new e());
            List<AbstractC1350S<?>> listM33053b = this.entitiesCache.m33053b();
            if (listM33053b != null) {
                return (List) this.secondaryTransformFunction.invoke(listM33053b);
            }
            List<AbstractC1350S<?>> listM28624m = Collections4.m28624m();
            asyncLoggerDecorator.mo1130n("Can't get entities to show, the cache returned null, name: " + this.name);
            return listM28624m;
        }
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final SpaceId getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: i */
    public final int m9221i(AbstractC1350S<?> entity) {
        Intrinsics3.m34267g(entity, "entity");
        synchronized (this) {
            List<AbstractC1350S<?>> listM33053b = this.entitiesCache.m33053b();
            if (listM33053b != null) {
                return listM33053b.indexOf(entity);
            }
            f7772i.mo1130n(this.name + ": Can't get an index, the entities cache doesn't exist");
            return -1;
        }
    }

    /* JADX INFO: renamed from: j */
    public final int m9222j(int i10, List<? extends AbstractC1350S<?>> list) {
        if (i10 >= list.size()) {
            return list.size();
        }
        if (i10 <= 0) {
            return 0;
        }
        return i10;
    }

    /* JADX INFO: renamed from: k */
    public final void m9223k(boolean active) {
        synchronized (this) {
            try {
                f7772i.mo1131o(new f(active, this));
                if (this.resetCacheIfRecyclerStateBecomeInactive && !active) {
                    this.entitiesCache.m33058g();
                }
                Unit unit = Unit.f31232a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final boolean m9224l(List<? extends AbstractC1350S<?>> entitiesToRemove) {
        Intrinsics3.m34267g(entitiesToRemove, "entitiesToRemove");
        synchronized (this) {
            List<AbstractC1350S<?>> listM33053b = this.entitiesCache.m33053b();
            if (listM33053b != null) {
                boolean zRemoveAll = listM33053b.removeAll(entitiesToRemove);
                Function1<List<AbstractC1350S<?>>, Unit> function1 = this.beforeStockSaving;
                if (function1 != null) {
                    function1.invoke(listM33053b);
                }
                return zRemoveAll;
            }
            f7772i.mo1130n(this.name + ": Can't remove entities, the entities cache doesn't exist");
            return false;
        }
    }

    /* JADX INFO: renamed from: m */
    public final int m9225m(AbstractC1350S<?> entity) {
        Intrinsics3.m34267g(entity, "entity");
        synchronized (this) {
            List<AbstractC1350S<?>> listM33053b = this.entitiesCache.m33053b();
            if (listM33053b == null) {
                f7772i.mo1130n(this.name + ": Can't remove an entity, the entities cache doesn't exist");
                return -1;
            }
            int iIndexOf = listM33053b.indexOf(entity);
            if (iIndexOf != -1) {
                listM33053b.remove(iIndexOf);
            }
            Function1<List<AbstractC1350S<?>>, Unit> function1 = this.beforeStockSaving;
            if (function1 != null) {
                function1.invoke(listM33053b);
            }
            return iIndexOf;
        }
    }

    /* JADX INFO: renamed from: n */
    public final Unit m9226n(AbstractC1350S<?> newEntity, AbstractC1350S<?> entityToResolvePosition) {
        Intrinsics3.m34267g(newEntity, "newEntity");
        Intrinsics3.m34267g(entityToResolvePosition, "entityToResolvePosition");
        synchronized (this) {
            List<AbstractC1350S<?>> listM33053b = this.entitiesCache.m33053b();
            if (listM33053b == null) {
                f7772i.mo1128k(new g());
                return Unit.f31232a;
            }
            Integer numValueOf = Integer.valueOf(listM33053b.indexOf(entityToResolvePosition));
            Unit unit = null;
            if (numValueOf.intValue() == -1) {
                numValueOf = null;
            }
            if (numValueOf == null) {
                f7772i.mo1124e(new h());
                return Unit.f31232a;
            }
            listM33053b.set(numValueOf.intValue(), newEntity);
            Function1<List<AbstractC1350S<?>>, Unit> function1 = this.beforeStockSaving;
            if (function1 != null) {
                function1.invoke(listM33053b);
                unit = Unit.f31232a;
            }
            return unit;
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m9227o() {
        this.entitiesCache.m33058g();
    }

    /* JADX INFO: renamed from: toString, reason: from getter */
    public String getName() {
        return this.name;
    }
}
