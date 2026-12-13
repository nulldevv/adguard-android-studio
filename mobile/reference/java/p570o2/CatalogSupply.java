package p570o2;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p026C5.OptionalHolder;
import p320e4.StorageChanged;
import p323e7.Tuples;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.Sets2;
import p334f7._Collections;
import p343g5.RealTimeLiveData;
import p407m3.Bus;
import p407m3.ScheduledWork;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p415n0.IntegrationManager;
import p440p3.Subscription2;
import p488t7.InterfaceC10177a;
import p546z1.StorageKey2;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: o2.m, reason: use source file name */
/* JADX INFO: compiled from: CatalogSupply.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00192\u00020\u0001:\u00018BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0015J\r\u0010\u0017\u001a\u00020\u000e¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0015J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010#\u001a\u00020\u000e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\u001f2\b\b\u0002\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020)H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020,H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u000eH\u0002¢\u0006\u0004\b/\u0010\u0015J\u0019\u00100\u001a\u00020\u000e2\b\b\u0002\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b0\u00101J\u001f\u00104\u001a\u00020!2\u0006\u00102\u001a\u00020\n2\u0006\u00103\u001a\u00020\nH\u0002¢\u0006\u0004\b4\u00105J+\u00106\u001a\u00020!2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b6\u00107R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R \u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR)\u0010H\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0C0B8\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR \u0010K\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR0\u0010P\u001a\u001e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\n0Lj\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\n`M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0017\u0010V\u001a\u00020Q8\u0006¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u001e\u0010Y\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010]\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010a\u001a\u00020^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R$\u0010g\u001a\u0012\u0012\u0004\u0012\u00020c0bj\b\u0012\u0004\u0012\u00020c`d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010f¨\u0006h"}, m34209d2 = {"Lo2/m;", "", "Lm3/e;", "bus", "", "threadName", "Lo2/l;", "store", "Lkotlin/Function0;", "", "Lo2/k;", "seed", "Lkotlin/Function1;", "Lo2/n;", "Le7/E;", "onSupplyUpdated", "Lm3/N;", "threading", "<init>", "(Lm3/e;Ljava/lang/String;Lo2/l;Lt7/a;Lkotlin/jvm/functions/Function1;Lm3/N;)V", "w", "()V", "x", "o", "y", "n", "()Ljava/util/List;", "Lo2/A0;", Action.KEY_ATTRIBUTE, "z", "(Lo2/A0;)V", "", "keys", "", "force", "A", "(Ljava/util/Collection;Z)V", "Ln0/b$a;", NotificationCompat.CATEGORY_EVENT, "t", "(Ln0/b$a;)V", "Lo2/E0;", "u", "(Lo2/E0;)V", "Le4/b;", "v", "(Le4/b;)V", "E", "p", "(Z)V", "old", "new", "C", "(Lo2/k;Lo2/k;)Z", "D", "(Ljava/util/List;Ljava/util/List;)Z", "a", "Lm3/e;", "b", "Lo2/l;", "c", "Lt7/a;", DateTokenConverter.CONVERTER_KEY, "Lkotlin/jvm/functions/Function1;", "e", "Lm3/N;", "Lg5/l;", "LC5/b;", "f", "Lg5/l;", "r", "()Lg5/l;", "rowsLiveData", "g", "LC5/b;", "rowsHolder", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "h", "Ljava/util/LinkedHashMap;", "rows", "Lm3/L;", IntegerTokenConverter.CONVERTER_KEY, "Lm3/L;", "s", "()Lm3/L;", "singleThread", "j", "Ljava/util/List;", "lastEmitted", "Lm3/H;", "k", "Lm3/H;", "reseedTaskId", "", "l", "J", "reseedPendingSince", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", "m", "Ljava/util/ArrayList;", "subscriptions", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class CatalogSupply {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final CatalogStore store;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final InterfaceC10177a<List<CatalogRow>> seed;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Function1<CatalogSupplyUpdated, Unit> onSupplyUpdated;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<List<CatalogRow>>> rowsLiveData;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final OptionalHolder<List<CatalogRow>> rowsHolder;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final LinkedHashMap<SettingKey, CatalogRow> rows;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public List<CatalogRow> lastEmitted;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public ScheduledWork reseedTaskId;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public long reseedPendingSince;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: o2.m$b */
    /* JADX INFO: compiled from: CatalogSupply.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Unit> {
        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Bus.a.m35008c(CatalogSupply.this.bus, CatalogSupply.this.subscriptions, false, 2, null);
            ScheduledWork scheduledWork = CatalogSupply.this.reseedTaskId;
            if (scheduledWork != null) {
                scheduledWork.cancel();
            }
        }
    }

    /* JADX INFO: renamed from: o2.m$c */
    /* JADX INFO: compiled from: CatalogSupply.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ IntegrationManager.IntegrationEnabledStateSynchronizedEvent f38433i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(IntegrationManager.IntegrationEnabledStateSynchronizedEvent integrationEnabledStateSynchronizedEvent) {
            super(0);
            this.f38433i = integrationEnabledStateSynchronizedEvent;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Collection collectionValues = CatalogSupply.this.rows.values();
            Intrinsics3.m34266f(collectionValues, "<get-values>(...)");
            IntegrationManager.IntegrationEnabledStateSynchronizedEvent integrationEnabledStateSynchronizedEvent = this.f38433i;
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionValues) {
                RowDynamic dynamic = ((CatalogRow) obj).getDescriptor().getDynamic();
                Set<KClass<?>> setM36054d = dynamic != null ? dynamic.m36054d() : null;
                if (setM36054d == null) {
                    setM36054d = Sets2.m28321d();
                }
                if (setM36054d.contains(Reflection.m34216b(integrationEnabledStateSynchronizedEvent.getClass()))) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((CatalogRow) it.next()).getDescriptor().getKey());
            }
            if (!arrayList2.isEmpty()) {
                CatalogSupply.this.m36020A(arrayList2, true);
            }
        }
    }

    /* JADX INFO: renamed from: o2.m$d */
    /* JADX INFO: compiled from: CatalogSupply.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SettingRowInvalidated f38435i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(SettingRowInvalidated settingRowInvalidated) {
            super(0);
            this.f38435i = settingRowInvalidated;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            CatalogSupply.this.m36035z(this.f38435i.getKey());
        }
    }

    /* JADX INFO: renamed from: o2.m$e */
    /* JADX INFO: compiled from: CatalogSupply.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageChanged f38437i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(StorageChanged storageChanged) {
            super(0);
            this.f38437i = storageChanged;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Collection collectionValues = CatalogSupply.this.rows.values();
            Intrinsics3.m34266f(collectionValues, "<get-values>(...)");
            StorageChanged storageChanged = this.f38437i;
            ArrayList arrayList = new ArrayList();
            Iterator it = collectionValues.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                RowDynamic dynamic = ((CatalogRow) next).getDescriptor().getDynamic();
                Set<StorageKey2> setM36057g = dynamic != null ? dynamic.m36057g() : null;
                if (setM36057g == null) {
                    setM36057g = Sets2.m28321d();
                }
                if (_Collections.m28197b0(setM36057g, storageChanged.getStorageKey())) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((CatalogRow) it2.next()).getDescriptor().getKey());
            }
            if (!arrayList2.isEmpty()) {
                CatalogSupply.m36005B(CatalogSupply.this, arrayList2, false, 2, null);
            }
            CatalogSupply.this.m36023E();
        }
    }

    /* JADX INFO: renamed from: o2.m$f */
    /* JADX INFO: compiled from: CatalogSupply.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {
        public f() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            CatalogSupply.this.m36034y();
            CatalogSupply.this.m36026p(true);
        }
    }

    /* JADX INFO: renamed from: o2.m$g */
    /* JADX INFO: compiled from: CatalogSupply.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {
        public g() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            CatalogSupply.this.m36034y();
            CatalogSupply.m36019q(CatalogSupply.this, false, 1, null);
        }
    }

    /* JADX INFO: renamed from: o2.m$h */
    /* JADX INFO: compiled from: CatalogSupply.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: o2.m$h$a */
        /* JADX INFO: compiled from: CatalogSupply.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CatalogSupply f38441e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(CatalogSupply catalogSupply) {
                super(0);
                this.f38441e = catalogSupply;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f38441e.reseedTaskId = null;
                this.f38441e.m36034y();
                CatalogSupply.m36019q(this.f38441e, false, 1, null);
            }
        }

        public h() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            CatalogSupply.this.getSingleThread().mo34931d(new a(CatalogSupply.this));
        }
    }

    /* JADX INFO: renamed from: o2.m$i */
    /* JADX INFO: compiled from: CatalogSupply.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class i extends FunctionReferenceImpl implements Function1<SettingRowInvalidated, Unit> {
        public i(Object obj) {
            super(1, obj, CatalogSupply.class, "onSettingRowInvalidated", "onSettingRowInvalidated(Lcom/adguard/android/ui/preferences/catalog/SettingRowInvalidated;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m36036b(SettingRowInvalidated p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((CatalogSupply) this.receiver).m36030u(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SettingRowInvalidated settingRowInvalidated) {
            m36036b(settingRowInvalidated);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.m$j */
    /* JADX INFO: compiled from: CatalogSupply.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class j extends FunctionReferenceImpl implements Function1<StorageChanged, Unit> {
        public j(Object obj) {
            super(1, obj, CatalogSupply.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m36037b(StorageChanged p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((CatalogSupply) this.receiver).m36031v(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StorageChanged storageChanged) {
            m36037b(storageChanged);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.m$k */
    /* JADX INFO: compiled from: CatalogSupply.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class k extends FunctionReferenceImpl implements Function1<IntegrationManager.IntegrationEnabledStateSynchronizedEvent, Unit> {
        public k(Object obj) {
            super(1, obj, CatalogSupply.class, "onIntegrationStateSynchronized", "onIntegrationStateSynchronized(Lcom/adguard/android/management/integration/IntegrationManager$IntegrationEnabledStateSynchronizedEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m36038b(IntegrationManager.IntegrationEnabledStateSynchronizedEvent p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((CatalogSupply) this.receiver).m36029t(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(IntegrationManager.IntegrationEnabledStateSynchronizedEvent integrationEnabledStateSynchronizedEvent) {
            m36038b(integrationEnabledStateSynchronizedEvent);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CatalogSupply(Bus bus, String threadName, CatalogStore store, InterfaceC10177a<? extends List<CatalogRow>> seed, Function1<? super CatalogSupplyUpdated, Unit> onSupplyUpdated, Threading threading) {
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(threadName, "threadName");
        Intrinsics3.m34267g(store, "store");
        Intrinsics3.m34267g(seed, "seed");
        Intrinsics3.m34267g(onSupplyUpdated, "onSupplyUpdated");
        Intrinsics3.m34267g(threading, "threading");
        this.bus = bus;
        this.store = store;
        this.seed = seed;
        this.onSupplyUpdated = onSupplyUpdated;
        this.threading = threading;
        this.rowsLiveData = new RealTimeLiveData<>();
        this.rowsHolder = new OptionalHolder<>(null, 1, null);
        this.rows = new LinkedHashMap<>();
        this.singleThread = threading.mo34954b(threadName);
        this.subscriptions = Collections4.m28619h(bus.mo35002b(Reflection.m34216b(SettingRowInvalidated.class), false, false, true, new i(this)), bus.mo35002b(Reflection.m34216b(StorageChanged.class), false, false, true, new j(this)), bus.mo35002b(Reflection.m34216b(IntegrationManager.IntegrationEnabledStateSynchronizedEvent.class), false, false, true, new k(this)));
    }

    /* JADX INFO: renamed from: B */
    public static /* synthetic */ void m36005B(CatalogSupply catalogSupply, Collection collection, boolean z9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z9 = false;
        }
        catalogSupply.m36020A(collection, z9);
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ void m36019q(CatalogSupply catalogSupply, boolean z9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z9 = false;
        }
        catalogSupply.m36026p(z9);
    }

    /* JADX INFO: renamed from: A */
    public final void m36020A(Collection<? extends SettingKey> keys, boolean force) {
        Set setM28202d1 = _Collections.m28202d1(keys);
        Set<SettingKey> setM28200c1 = _Collections.m28200c1(setM28202d1);
        Collection<CatalogRow> collectionValues = this.rows.values();
        Intrinsics3.m34266f(collectionValues, "<get-values>(...)");
        for (CatalogRow catalogRow : collectionValues) {
            RowDynamic dynamic = catalogRow.getDescriptor().getDynamic();
            Set<SettingKey> setM36053c = dynamic != null ? dynamic.m36053c() : null;
            if (setM36053c == null) {
                setM36053c = Sets2.m28321d();
            }
            if (!(setM36053c instanceof Collection) || !setM36053c.isEmpty()) {
                Iterator<T> it = setM36053c.iterator();
                while (it.hasNext()) {
                    if (setM28202d1.contains((SettingKey) it.next())) {
                        setM28200c1.add(catalogRow.getDescriptor().getKey());
                        break;
                    }
                }
            }
        }
        boolean z9 = false;
        for (SettingKey settingKey : setM28200c1) {
            CatalogRow catalogRow2 = this.rows.get(settingKey);
            if (catalogRow2 != null) {
                Intrinsics3.m34264d(catalogRow2);
                CatalogRow catalogRow3 = new CatalogRow(catalogRow2.getDescriptor(), SettingsCatalog2.m35535a(catalogRow2.getDescriptor(), this.store));
                this.rows.put(settingKey, catalogRow3);
                if (!m36021C(catalogRow2, catalogRow3)) {
                    z9 = true;
                }
            }
        }
        if (z9 || force) {
            this.onSupplyUpdated.invoke(new CatalogSupplyUpdated(m36024n(), setM28200c1, false));
            m36026p(force);
        }
    }

    /* JADX INFO: renamed from: C */
    public final boolean m36021C(CatalogRow old, CatalogRow catalogRow) {
        return Intrinsics3.m34262b(old.getDescriptor().getKey(), catalogRow.getDescriptor().getKey()) && Intrinsics3.m34262b(old.getSnapshot(), catalogRow.getSnapshot());
    }

    /* JADX INFO: renamed from: D */
    public final boolean m36022D(List<CatalogRow> old, List<CatalogRow> list) {
        if (old.size() != list.size()) {
            return false;
        }
        List<Tuples> listM28210h1 = _Collections.m28210h1(old, list);
        if (!(listM28210h1 instanceof Collection) || !listM28210h1.isEmpty()) {
            for (Tuples tuples : listM28210h1) {
                CatalogRow catalogRow = (CatalogRow) tuples.m27664a();
                CatalogRow catalogRow2 = (CatalogRow) tuples.m27665b();
                if (!Intrinsics3.m34262b(catalogRow.getDescriptor().getKey(), catalogRow2.getDescriptor().getKey()) || !Intrinsics3.m34262b(catalogRow.getSnapshot(), catalogRow2.getSnapshot())) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: E */
    public final void m36023E() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.reseedTaskId == null) {
            this.reseedPendingSince = jCurrentTimeMillis;
        }
        long j10 = (this.reseedPendingSince + 1000) - jCurrentTimeMillis;
        long jM40820d = j10 < 200 ? _Ranges.m40820d(j10, 0L) : 200L;
        ScheduledWork scheduledWork = this.reseedTaskId;
        if (scheduledWork != null) {
            scheduledWork.cancel();
        }
        this.reseedTaskId = this.threading.getBackground().mo34930a(jM40820d, new h());
    }

    /* JADX INFO: renamed from: n */
    public final List<CatalogRow> m36024n() {
        Collection<CatalogRow> collectionValues = this.rows.values();
        Intrinsics3.m34266f(collectionValues, "<get-values>(...)");
        return _Collections.m28194Z0(collectionValues);
    }

    /* JADX INFO: renamed from: o */
    public final void m36025o() {
        this.singleThread.mo34931d(new b());
    }

    /* JADX INFO: renamed from: p */
    public final void m36026p(boolean force) {
        List<CatalogRow> listM36024n = m36024n();
        List<CatalogRow> list = this.lastEmitted;
        if (force || list == null || !m36022D(list, listM36024n)) {
            this.lastEmitted = listM36024n;
            this.rowsHolder.m1367e(listM36024n);
            this.rowsLiveData.postValue(this.rowsHolder);
        }
    }

    /* JADX INFO: renamed from: r */
    public final RealTimeLiveData<OptionalHolder<List<CatalogRow>>> m36027r() {
        return this.rowsLiveData;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final SerialWorkExecutor getSingleThread() {
        return this.singleThread;
    }

    /* JADX INFO: renamed from: t */
    public final void m36029t(IntegrationManager.IntegrationEnabledStateSynchronizedEvent event) {
        this.singleThread.mo34931d(new c(event));
    }

    /* JADX INFO: renamed from: u */
    public final void m36030u(SettingRowInvalidated event) {
        this.singleThread.mo34931d(new d(event));
    }

    /* JADX INFO: renamed from: v */
    public final void m36031v(StorageChanged event) {
        this.singleThread.mo34931d(new e(event));
    }

    /* JADX INFO: renamed from: w */
    public final void m36032w() {
        this.singleThread.mo34931d(new f());
    }

    /* JADX INFO: renamed from: x */
    public final void m36033x() {
        this.singleThread.mo34931d(new g());
    }

    /* JADX INFO: renamed from: y */
    public final void m36034y() {
        List<CatalogRow> listInvoke = this.seed.invoke();
        this.rows.clear();
        for (CatalogRow catalogRow : listInvoke) {
            this.rows.put(catalogRow.getDescriptor().getKey(), catalogRow);
        }
        this.onSupplyUpdated.invoke(new CatalogSupplyUpdated(m36024n(), new LinkedHashSet(this.rows.keySet()), true));
    }

    /* JADX INFO: renamed from: z */
    public final void m36035z(SettingKey key) {
        m36005B(this, CollectionsJVM.m28616e(key), false, 2, null);
    }
}
