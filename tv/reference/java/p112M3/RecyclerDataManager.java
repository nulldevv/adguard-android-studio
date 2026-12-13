package p112M3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6.Iterables2;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p511L3.RecyclerEntities3;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: M3.c, reason: use source file name */
/* JADX INFO: compiled from: RecyclerDataManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \r2\u00020\u0001:\u0001\u001aB;\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0002¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0013\u001a\u00020\f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001dR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00170\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001fR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010!R0\u0010&\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00020#j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u0002`$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010%¨\u0006'"}, m19802d2 = {"LM3/c;", "", "Lkotlin/Function0;", "", "LL3/p;", "getUserEntities", "LM3/g;", "spaceSettingsList", "LM3/e;", "chooseActiveSpaceId", "<init>", "(LB6/a;Ljava/util/List;LB6/a;)V", "Lm6/E;", "f", "()V", "", "c", "()Z", "listener", "b", "(LB6/a;)V", "e", "()Ljava/util/List;", "LM3/d;", DateTokenConverter.CONVERTER_KEY, "(Ljava/util/List;)Ljava/util/List;", "a", "LB6/a;", "LM3/a;", "LM3/a;", "dataDeliveryBlock", "Ljava/util/List;", "spaces", "LM3/d;", "activeSpace", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "spaceActivityChangedListeners", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class RecyclerDataManager {

    /* JADX INFO: renamed from: g */
    public static final AsyncLoggerDecorator f3374g = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(RecyclerDataManager.class)));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC0107a<SpaceId> chooseActiveSpaceId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final DataDeliveryBlock dataDeliveryBlock;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final List<Space> spaces;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Space activeSpace;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final ArrayList<InterfaceC0107a<Unit>> spaceActivityChangedListeners;

    /* JADX INFO: renamed from: M3.c$b */
    /* JADX INFO: compiled from: RecyclerDataManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class b extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: e */
        public static final b f3380e = new b();

        public b() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            return "Request 'check active recycler state data available' received";
        }
    }

    /* JADX INFO: renamed from: M3.c$c */
    /* JADX INFO: compiled from: RecyclerDataManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class c extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Space f3381e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RecyclerDataManager f3382i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Space space, RecyclerDataManager recyclerDataManager) {
            super(0);
            this.f3381e = space;
            this.f3382i = recyclerDataManager;
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            return "The new active recycler state found: " + this.f3381e + ". The previous active recycler state: " + this.f3382i.activeSpace;
        }
    }

    /* JADX INFO: renamed from: M3.c$d */
    /* JADX INFO: compiled from: RecyclerDataManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class d extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: e */
        public static final d f3383e = new d();

        public d() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            return "Request 'get entities to show' received";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RecyclerDataManager(InterfaceC0107a<? extends List<? extends RecyclerEntities3<?>>> getUserEntities, List<SpaceSettings> spaceSettingsList, InterfaceC0107a<? extends SpaceId> chooseActiveSpaceId) {
        Intrinsics.m19859f(getUserEntities, "getUserEntities");
        Intrinsics.m19859f(spaceSettingsList, "spaceSettingsList");
        Intrinsics.m19859f(chooseActiveSpaceId, "chooseActiveSpaceId");
        this.chooseActiveSpaceId = chooseActiveSpaceId;
        this.dataDeliveryBlock = new DataDeliveryBlock(getUserEntities);
        this.spaces = m4091d(spaceSettingsList);
        this.spaceActivityChangedListeners = new ArrayList<>();
    }

    /* JADX INFO: renamed from: b */
    public final void m4089b(InterfaceC0107a<Unit> listener) {
        Intrinsics.m19859f(listener, "listener");
        this.spaceActivityChangedListeners.add(listener);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m4090c() {
        Object next;
        synchronized (this) {
            try {
                f3374g.m1503v(b.f3380e);
                SpaceId spaceIdInvoke = this.chooseActiveSpaceId.invoke();
                Iterator<T> it = this.spaces.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.m19854a(((Space) next).getId(), spaceIdInvoke));
                Space space = (Space) next;
                boolean zM4096c = false;
                if (space == null) {
                    f3374g.mo1497l("Active recycler state not found by ID");
                    return false;
                }
                if (!Intrinsics.m19854a(this.activeSpace, space)) {
                    f3374g.m1503v(new c(space, this));
                    Space space2 = this.activeSpace;
                    if (space2 != null) {
                        space2.m4099f(false);
                    }
                    this.activeSpace = space;
                    Iterator<T> it2 = this.spaceActivityChangedListeners.iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC0107a) it2.next()).invoke();
                    }
                }
                Space space3 = this.activeSpace;
                if (space3 != null) {
                    zM4096c = space3.m4096c();
                } else {
                    f3374g.mo1497l("Active recycler state doesn't exist, return false");
                }
                return zM4096c;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final List<Space> m4091d(List<SpaceSettings> spaceSettingsList) {
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(spaceSettingsList, 10));
        for (SpaceSettings spaceSettings : spaceSettingsList) {
            arrayList.add(new Space(spaceSettings.getId(), spaceSettings.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), this.dataDeliveryBlock.m4084i(spaceSettings.getPrimaryTransformStrategy(), spaceSettings.getSynchronizeWithActualState()), spaceSettings.m4103a(), spaceSettings.m4108f(), spaceSettings.getResetCacheIfRecyclerStateBecomeInactive()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public final List<RecyclerEntities3<?>> m4092e() {
        List<RecyclerEntities3<?>> listM22325m;
        synchronized (this) {
            try {
                AsyncLoggerDecorator asyncLoggerDecorator = f3374g;
                asyncLoggerDecorator.m1503v(d.f3383e);
                Space space = this.activeSpace;
                if (space == null || (listM22325m = space.m4097d()) == null) {
                    listM22325m = Collections5.m22325m();
                    asyncLoggerDecorator.mo1497l("The active recycler state doesn't exist");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return listM22325m;
    }

    /* JADX INFO: renamed from: f */
    public final void m4093f() {
        synchronized (this) {
            try {
                this.dataDeliveryBlock.m4087l();
                Iterator<T> it = this.spaces.iterator();
                while (it.hasNext()) {
                    ((Space) it.next()).m4100g();
                }
                Unit unit = Unit.f18551a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
