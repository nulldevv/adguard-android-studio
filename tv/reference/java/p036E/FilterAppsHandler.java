package p036E;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p016B6.InterfaceC0107a;
import p319h.AppsProvider;
import p319h.ManagedAppsProvider;
import p361l1.PackageReceiver;
import p376m6.Unit;
import p386n6.Iterables2;
import p386n6._Collections;
import p386n6._Sets;
import p402p2.Bus;
import p402p2.Threading;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: E.b, reason: use source file name */
/* JADX INFO: compiled from: FilterAppsHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\"\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001\u000fB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001cR4\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u001d2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u001d8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001f\"\u0004\b \u0010!¨\u0006#"}, m19802d2 = {"LE/b;", "", "Lp2/e;", "bus", "Lh/l;", "appsProvider", "LE/c;", "store", "Lp2/M;", "threading", "<init>", "(Lp2/e;Lh/l;LE/c;Lp2/M;)V", "Ll1/d$b;", NotificationCompat.CATEGORY_EVENT, "Lm6/E;", "c", "(Ll1/d$b;)V", "e", "()V", "", "packageName", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)V", "a", "Lp2/e;", "b", "Lh/l;", "LE/c;", "Lp2/M;", "", "value", "()Ljava/util/Set;", "setFilterApps", "(Ljava/util/Set;)V", "filterApps", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class FilterAppsHandler {

    /* JADX INFO: renamed from: f */
    public static final Logger2 f667f = LoggerFactory.f1319a.m1582b(Reflection.m19809b(FilterAppsHandler.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ManagedAppsProvider appsProvider;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final FilterAppsStore store;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: E.b$a */
    /* JADX INFO: compiled from: FilterAppsHandler.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<PackageReceiver.b, Unit> {
        public a(Object obj) {
            super(1, obj, FilterAppsHandler.class, "onPackageEvent", "onPackageEvent(Lcom/adguard/android/receiver/PackageReceiver$PackageEvent;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PackageReceiver.b bVar) {
            m846t(bVar);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m846t(PackageReceiver.b p9) {
            Intrinsics.m19859f(p9, "p0");
            ((FilterAppsHandler) this.receiver).m843c(p9);
        }
    }

    /* JADX INFO: renamed from: E.b$b */
    /* JADX INFO: compiled from: FilterAppsHandler.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<Unit> {
        public b() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            try {
                FilterAppsHandler.this.m845e();
            } catch (Throwable th) {
                FilterAppsHandler.f667f.error("Failed to reconcile filter apps", th);
            }
        }
    }

    /* JADX INFO: renamed from: E.b$d */
    /* JADX INFO: compiled from: FilterAppsHandler.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "", "stored", "a", "(Ljava/util/Set;)Ljava/util/Set;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<Set<? extends String>, Set<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f673e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(1);
            this.f673e = str;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<String> invoke(Set<String> set) {
            Set<String> setM22036k;
            if (set == null || (setM22036k = _Sets.m22036k(set, this.f673e)) == null || setM22036k.isEmpty()) {
                return null;
            }
            return setM22036k;
        }
    }

    /* JADX INFO: renamed from: E.b$e */
    /* JADX INFO: compiled from: FilterAppsHandler.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "", "stored", "a", "(Ljava/util/Set;)Ljava/util/Set;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<Set<? extends String>, Set<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Set<String> f674e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Set<String> set) {
            super(1);
            this.f674e = set;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<String> invoke(Set<String> set) {
            Set<String> setM21928r0;
            if (set == null || (setM21928r0 = _Collections.m21928r0(set, this.f674e)) == null || setM21928r0.isEmpty()) {
                return null;
            }
            return setM21928r0;
        }
    }

    public FilterAppsHandler(Bus bus, ManagedAppsProvider appsProvider, FilterAppsStore store, Threading threading) {
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(appsProvider, "appsProvider");
        Intrinsics.m19859f(store, "store");
        Intrinsics.m19859f(threading, "threading");
        this.bus = bus;
        this.appsProvider = appsProvider;
        this.store = store;
        this.threading = threading;
        bus.mo23021c(Reflection.m19809b(PackageReceiver.b.class), false, false, true, new a(this));
        threading.getBackground().mo22949a(new b());
    }

    /* JADX INFO: renamed from: b */
    public final Set<String> m842b() {
        return this.store.mo850b();
    }

    /* JADX INFO: renamed from: c */
    public final void m843c(PackageReceiver.b event) {
        Intrinsics.m19859f(event, "event");
        if (Intrinsics.m19854a(event.getAction(), "android.intent.action.PACKAGE_FULLY_REMOVED") || (Intrinsics.m19854a(event.getAction(), "android.intent.action.PACKAGE_REMOVED") && !event.getAppReplaced())) {
            try {
                m844d(event.getPackageName());
            } catch (Throwable th) {
                f667f.error("Failed to prune filter apps", th);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m844d(String packageName) {
        this.store.mo849a(new d(packageName));
    }

    /* JADX INFO: renamed from: e */
    public final void m845e() {
        List listM15327a = ManagedAppsProvider.a.m15327a(this.appsProvider, false, 1, null);
        if (listM15327a.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM15327a, 10));
        Iterator it = listM15327a.iterator();
        while (it.hasNext()) {
            arrayList.add(((AppsProvider.d) it.next()).getPackageName());
        }
        this.store.mo849a(new e(_Sets.m22038m(_Sets.m22038m(_Collections.m21910d1(arrayList), "com.adguard.system"), "com.adguard.dns")));
    }
}
