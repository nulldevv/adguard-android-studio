package p060G;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p323e7.Unit;
import p334f7.Iterables2;
import p334f7._Collections;
import p334f7._Sets;
import p348h.AppsProvider;
import p348h.ManagedAppsProvider;
import p407m3.Bus;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p493u1.PackageReceiver;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: G.b, reason: use source file name */
/* JADX INFO: compiled from: FilterAppsHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\"\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001\u000fB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001cR4\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u001d2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u001d8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001f\"\u0004\b \u0010!¨\u0006#"}, m34209d2 = {"LG/b;", "", "Lm3/e;", "bus", "Lh/l;", "appsProvider", "LG/c;", "store", "Lm3/N;", "threading", "<init>", "(Lm3/e;Lh/l;LG/c;Lm3/N;)V", "Lu1/d$b;", NotificationCompat.CATEGORY_EVENT, "Le7/E;", "c", "(Lu1/d$b;)V", "e", "()V", "", "packageName", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)V", "a", "Lm3/e;", "b", "Lh/l;", "LG/c;", "Lm3/N;", "", "value", "()Ljava/util/Set;", "f", "(Ljava/util/Set;)V", "filterApps", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FilterAppsHandler {

    /* JADX INFO: renamed from: f */
    public static final Logger2 f2161f = LoggerFactory.f756a.m1215b(Reflection.m34216b(FilterAppsHandler.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ManagedAppsProvider appsProvider;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final FilterAppsStore store;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: G.b$a */
    /* JADX INFO: compiled from: FilterAppsHandler.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<PackageReceiver.b, Unit> {
        public a(Object obj) {
            super(1, obj, FilterAppsHandler.class, "onPackageEvent", "onPackageEvent(Lcom/adguard/android/receiver/PackageReceiver$PackageEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m3340b(PackageReceiver.b p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((FilterAppsHandler) this.receiver).m3336c(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PackageReceiver.b bVar) {
            m3340b(bVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: G.b$b */
    /* JADX INFO: compiled from: FilterAppsHandler.kt */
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
            try {
                FilterAppsHandler.this.m3338e();
            } catch (Throwable th) {
                FilterAppsHandler.f2161f.error("Failed to reconcile filter apps", th);
            }
        }
    }

    /* JADX INFO: renamed from: G.b$d */
    /* JADX INFO: compiled from: FilterAppsHandler.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "", "it", "a", "(Ljava/util/Set;)Ljava/util/Set;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<Set<? extends String>, Set<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Set<String> f2167e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Set<String> set) {
            super(1);
            this.f2167e = set;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<String> invoke(Set<String> set) {
            return this.f2167e;
        }
    }

    /* JADX INFO: renamed from: G.b$e */
    /* JADX INFO: compiled from: FilterAppsHandler.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "", "stored", "a", "(Ljava/util/Set;)Ljava/util/Set;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<Set<? extends String>, Set<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f2168e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str) {
            super(1);
            this.f2168e = str;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<String> invoke(Set<String> set) {
            Set<String> setM28328k;
            if (set == null || (setM28328k = _Sets.m28328k(set, this.f2168e)) == null || setM28328k.isEmpty()) {
                return null;
            }
            return setM28328k;
        }
    }

    /* JADX INFO: renamed from: G.b$f */
    /* JADX INFO: compiled from: FilterAppsHandler.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "", "stored", "a", "(Ljava/util/Set;)Ljava/util/Set;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<Set<? extends String>, Set<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Set<String> f2169e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Set<String> set) {
            super(1);
            this.f2169e = set;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<String> invoke(Set<String> set) {
            Set<String> setM28219q0;
            if (set == null || (setM28219q0 = _Collections.m28219q0(set, this.f2169e)) == null || setM28219q0.isEmpty()) {
                return null;
            }
            return setM28219q0;
        }
    }

    public FilterAppsHandler(Bus bus, ManagedAppsProvider appsProvider, FilterAppsStore store, Threading threading) {
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(appsProvider, "appsProvider");
        Intrinsics3.m34267g(store, "store");
        Intrinsics3.m34267g(threading, "threading");
        this.bus = bus;
        this.appsProvider = appsProvider;
        this.store = store;
        this.threading = threading;
        bus.mo35002b(Reflection.m34216b(PackageReceiver.b.class), false, false, true, new a(this));
        threading.getBackground().mo34931d(new b());
    }

    /* JADX INFO: renamed from: b */
    public final Set<String> m3335b() {
        return this.store.mo3345b();
    }

    /* JADX INFO: renamed from: c */
    public final void m3336c(PackageReceiver.b event) {
        Intrinsics3.m34267g(event, "event");
        if (Intrinsics3.m34262b(event.getAction(), "android.intent.action.PACKAGE_FULLY_REMOVED") || (Intrinsics3.m34262b(event.getAction(), "android.intent.action.PACKAGE_REMOVED") && !event.getAppReplaced())) {
            try {
                m3337d(event.getPackageName());
            } catch (Throwable th) {
                f2161f.error("Failed to prune filter apps", th);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m3337d(String packageName) {
        this.store.mo3344a(new e(packageName));
    }

    /* JADX INFO: renamed from: e */
    public final void m3338e() {
        List listM29432a = ManagedAppsProvider.a.m29432a(this.appsProvider, false, 1, null);
        if (listM29432a.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM29432a, 10));
        Iterator it = listM29432a.iterator();
        while (it.hasNext()) {
            arrayList.add(((AppsProvider.d) it.next()).getPackageName());
        }
        this.store.mo3344a(new f(_Sets.m28330m(_Sets.m28330m(_Collections.m28202d1(arrayList), "com.adguard.system"), "com.adguard.dns")));
    }

    /* JADX INFO: renamed from: f */
    public final void m3339f(Set<String> set) {
        this.store.mo3344a(new d(set));
    }
}
