package p145O4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.Iterables2;
import p488t7.InterfaceC10177a;
import p557N4.AbstractC1350S;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: O4.c, reason: use source file name */
/* JADX INFO: compiled from: RecyclerDataManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 $2\u00020\u0001:\u0001.B;\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0002¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u00042\f\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0004¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\u0010\u0010\u0015\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00032\f\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0004¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0019\u001a\u0004\u0018\u00010\u000e2\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u00042\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0019\u0010\u0010J\u0019\u0010\u001b\u001a\u00020\u00112\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u00020\u00112\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u001d\u0010\u001cJ\u001f\u0010 \u001a\u00020\u001f2\u0010\u0010\u001e\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u000e¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u001f¢\u0006\u0004\b$\u0010%J\u001b\u0010'\u001a\u00020\u000e2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003¢\u0006\u0004\b)\u0010*J#\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H\u0002¢\u0006\u0004\b,\u0010-R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00102\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u00101R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020+0\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00103R\u0018\u00106\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u00105R0\u0010:\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u000207j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0002`88\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u00109¨\u0006;"}, m34209d2 = {"LO4/c;", "", "Lkotlin/Function0;", "", "LN4/S;", "getUserEntities", "LO4/g;", "spaceSettingsList", "LO4/e;", "chooseActiveSpaceId", "<init>", "(Lt7/a;Ljava/util/List;Lt7/a;)V", "entityToAdd", "entityToResolvePosition", "Le7/E;", DateTokenConverter.CONVERTER_KEY, "(LN4/S;LN4/S;)Le7/E;", "", "position", "c", "(LN4/S;I)Le7/E;", "entitiesToAdd", "b", "(Ljava/util/List;LN4/S;)Le7/E;", "newEntity", "l", "entity", IntegerTokenConverter.CONVERTER_KEY, "(LN4/S;)I", "k", "entities", "", "j", "(Ljava/util/List;)Z", "m", "()V", "f", "()Z", "listener", "e", "(Lt7/a;)V", "h", "()Ljava/util/List;", "LO4/d;", "g", "(Ljava/util/List;)Ljava/util/List;", "a", "Lt7/a;", "LO4/a;", "LO4/a;", "dataDeliveryBlock", "Ljava/util/List;", "spaces", "LO4/d;", "activeSpace", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "spaceActivityChangedListeners", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class RecyclerDataManager {

    /* JADX INFO: renamed from: g */
    public static final AsyncLoggerDecorator f7761g = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(RecyclerDataManager.class)));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC10177a<SpaceId> chooseActiveSpaceId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final DataDeliveryBlock dataDeliveryBlock;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final List<Space> spaces;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Space activeSpace;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final ArrayList<InterfaceC10177a<Unit>> spaceActivityChangedListeners;

    /* JADX INFO: renamed from: O4.c$b */
    /* JADX INFO: compiled from: RecyclerDataManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class b extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public static final b f7767e = new b();

        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return "Request 'check active recycler state data available' received";
        }
    }

    /* JADX INFO: renamed from: O4.c$c */
    /* JADX INFO: compiled from: RecyclerDataManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class c extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Space f7768e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RecyclerDataManager f7769i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Space space, RecyclerDataManager recyclerDataManager) {
            super(0);
            this.f7768e = space;
            this.f7769i = recyclerDataManager;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return "The new active recycler state found: " + this.f7768e + ". The previous active recycler state: " + this.f7769i.activeSpace;
        }
    }

    /* JADX INFO: renamed from: O4.c$d */
    /* JADX INFO: compiled from: RecyclerDataManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class d extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public static final d f7770e = new d();

        public d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return "Request 'get entities to show' received";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RecyclerDataManager(InterfaceC10177a<? extends List<? extends AbstractC1350S<?>>> getUserEntities, List<SpaceSettings> spaceSettingsList, InterfaceC10177a<? extends SpaceId> chooseActiveSpaceId) {
        Intrinsics3.m34267g(getUserEntities, "getUserEntities");
        Intrinsics3.m34267g(spaceSettingsList, "spaceSettingsList");
        Intrinsics3.m34267g(chooseActiveSpaceId, "chooseActiveSpaceId");
        this.chooseActiveSpaceId = chooseActiveSpaceId;
        this.dataDeliveryBlock = new DataDeliveryBlock(getUserEntities);
        this.spaces = m9206g(spaceSettingsList);
        this.spaceActivityChangedListeners = new ArrayList<>();
    }

    /* JADX INFO: renamed from: b */
    public final Unit m9201b(List<? extends AbstractC1350S<?>> entitiesToAdd, AbstractC1350S<?> entityToResolvePosition) {
        Unit unit;
        Intrinsics3.m34267g(entitiesToAdd, "entitiesToAdd");
        synchronized (this) {
            Space space = this.activeSpace;
            if (space != null) {
                space.m9215c(entitiesToAdd, entityToResolvePosition);
                unit = Unit.f31232a;
            } else {
                unit = null;
            }
        }
        return unit;
    }

    /* JADX INFO: renamed from: c */
    public final Unit m9202c(AbstractC1350S<?> entityToAdd, int position) {
        Unit unitM9216d;
        Intrinsics3.m34267g(entityToAdd, "entityToAdd");
        synchronized (this) {
            Space space = this.activeSpace;
            unitM9216d = space != null ? space.m9216d(entityToAdd, position) : null;
        }
        return unitM9216d;
    }

    /* JADX INFO: renamed from: d */
    public final Unit m9203d(AbstractC1350S<?> entityToAdd, AbstractC1350S<?> entityToResolvePosition) {
        Unit unitM9217e;
        Intrinsics3.m34267g(entityToAdd, "entityToAdd");
        synchronized (this) {
            Space space = this.activeSpace;
            unitM9217e = space != null ? space.m9217e(entityToAdd, entityToResolvePosition) : null;
        }
        return unitM9217e;
    }

    /* JADX INFO: renamed from: e */
    public final void m9204e(InterfaceC10177a<Unit> listener) {
        Intrinsics3.m34267g(listener, "listener");
        this.spaceActivityChangedListeners.add(listener);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m9205f() {
        Object next;
        synchronized (this) {
            try {
                f7761g.mo1131o(b.f7767e);
                SpaceId spaceIdInvoke = this.chooseActiveSpaceId.invoke();
                Iterator<T> it = this.spaces.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics3.m34262b(((Space) next).getId(), spaceIdInvoke));
                Space space = (Space) next;
                boolean zM9218f = false;
                if (space == null) {
                    f7761g.mo1130n("Active recycler state not found by ID");
                    return false;
                }
                if (!Intrinsics3.m34262b(this.activeSpace, space)) {
                    f7761g.mo1131o(new c(space, this));
                    Space space2 = this.activeSpace;
                    if (space2 != null) {
                        space2.m9223k(false);
                    }
                    this.activeSpace = space;
                    Iterator<T> it2 = this.spaceActivityChangedListeners.iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC10177a) it2.next()).invoke();
                    }
                }
                Space space3 = this.activeSpace;
                if (space3 != null) {
                    zM9218f = space3.m9218f();
                } else {
                    f7761g.mo1130n("Active recycler state doesn't exist, return false");
                }
                return zM9218f;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final List<Space> m9206g(List<SpaceSettings> spaceSettingsList) {
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(spaceSettingsList, 10));
        for (SpaceSettings spaceSettings : spaceSettingsList) {
            arrayList.add(new Space(spaceSettings.getId(), spaceSettings.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), this.dataDeliveryBlock.m9196i(spaceSettings.getPrimaryTransformStrategy(), spaceSettings.getSynchronizeWithActualState()), spaceSettings.m9230a(), spaceSettings.m9235f(), spaceSettings.getResetCacheIfRecyclerStateBecomeInactive()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public final List<AbstractC1350S<?>> m9207h() {
        List<AbstractC1350S<?>> listM28624m;
        synchronized (this) {
            try {
                AsyncLoggerDecorator asyncLoggerDecorator = f7761g;
                asyncLoggerDecorator.mo1131o(d.f7770e);
                Space space = this.activeSpace;
                if (space == null || (listM28624m = space.m9219g()) == null) {
                    listM28624m = Collections4.m28624m();
                    asyncLoggerDecorator.mo1130n("The active recycler state doesn't exist");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return listM28624m;
    }

    /* JADX INFO: renamed from: i */
    public final int m9208i(AbstractC1350S<?> entity) {
        int iM9221i;
        Intrinsics3.m34267g(entity, "entity");
        synchronized (this) {
            Space space = this.activeSpace;
            iM9221i = space != null ? space.m9221i(entity) : -1;
        }
        return iM9221i;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m9209j(List<? extends AbstractC1350S<?>> entities) {
        boolean zM9224l;
        Intrinsics3.m34267g(entities, "entities");
        synchronized (this) {
            Space space = this.activeSpace;
            zM9224l = space != null ? space.m9224l(entities) : false;
        }
        return zM9224l;
    }

    /* JADX INFO: renamed from: k */
    public final int m9210k(AbstractC1350S<?> entity) {
        int iM9225m;
        Intrinsics3.m34267g(entity, "entity");
        synchronized (this) {
            Space space = this.activeSpace;
            iM9225m = space != null ? space.m9225m(entity) : -1;
        }
        return iM9225m;
    }

    /* JADX INFO: renamed from: l */
    public final Unit m9211l(AbstractC1350S<?> newEntity, AbstractC1350S<?> entityToResolvePosition) {
        Unit unitM9226n;
        Intrinsics3.m34267g(newEntity, "newEntity");
        Intrinsics3.m34267g(entityToResolvePosition, "entityToResolvePosition");
        synchronized (this) {
            Space space = this.activeSpace;
            unitM9226n = space != null ? space.m9226n(newEntity, entityToResolvePosition) : null;
        }
        return unitM9226n;
    }

    /* JADX INFO: renamed from: m */
    public final void m9212m() {
        synchronized (this) {
            try {
                this.dataDeliveryBlock.m9199l();
                Iterator<T> it = this.spaces.iterator();
                while (it.hasNext()) {
                    ((Space) it.next()).m9227o();
                }
                Unit unit = Unit.f31232a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
