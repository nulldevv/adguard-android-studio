package p251b2;

import android.os.Bundle;
import androidx.p516lifecycle.ViewModel;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import p016B6.InterfaceC0107a;
import p102L2.DnsServer;
import p102L2.DnsServerType;
import p263c4.RealTimeLiveData;
import p376m6.Unit;
import p402p2.Bus;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p469w.DnsFilteringManager;
import p494y4.OptionalHolder;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: b2.h, reason: use source file name */
/* JADX INFO: compiled from: TvDialogAddCustomServerViewModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0019\u001bB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0010¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR#\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e0\u001d8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R(\u0010)\u001a\u0004\u0018\u00010\u00132\b\u0010%\u001a\u0004\u0018\u00010\u00138\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0011\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010*R\u0014\u0010.\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010-¨\u0006/"}, m19802d2 = {"Lb2/h;", "Landroidx/lifecycle/ViewModel;", "Lw/b;", "dnsFilteringManager", "Lp2/e;", "bus", "Lp2/M;", "threading", "<init>", "(Lw/b;Lp2/e;Lp2/M;)V", "", Action.NAME_ATTRIBUTE, "", "upstreams", "LL2/c;", "type", "Lm6/E;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Ljava/util/List;LL2/c;)V", "Landroid/os/Bundle;", "bundle", "h", "(Landroid/os/Bundle;)V", "e", "()V", "a", "Lw/b;", "b", "Lp2/e;", "Lc4/h;", "Ly4/b;", "Lb2/h$a;", "c", "Lc4/h;", "f", "()Lc4/h;", "configurationLiveData", "<set-?>", "Landroid/os/Bundle;", "g", "()Landroid/os/Bundle;", "savedInstanceState", "Ly4/b;", "configurationHolder", "Lp2/K;", "Lp2/K;", "singleThread", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvDialogAddCustomServerViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<a>> configurationLiveData;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Bundle savedInstanceState;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final OptionalHolder<a> configurationHolder;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: b2.h$a */
    /* JADX INFO: compiled from: TvDialogAddCustomServerViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m19802d2 = {"Lb2/h$a;", "", "a", "b", "Lb2/h$a$a;", "Lb2/h$a$b;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public interface a {

        /* JADX INFO: renamed from: b2.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TvDialogAddCustomServerViewModel.kt */
        @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m19802d2 = {"Lb2/h$a$a;", "Lb2/h$a;", "<init>", "()V", "a", "b", "Lb2/h$a$a$a;", "Lb2/h$a$a$b;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static abstract class AbstractC7758a implements a {

            /* JADX INFO: renamed from: b2.h$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TvDialogAddCustomServerViewModel.kt */
            @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lb2/h$a$a$a;", "Lb2/h$a$a;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
            public static final class C7759a extends AbstractC7758a {

                /* JADX INFO: renamed from: a */
                public static final C7759a f8021a = new C7759a();

                public C7759a() {
                    super(null);
                }
            }

            /* JADX INFO: renamed from: b2.h$a$a$b */
            /* JADX INFO: compiled from: TvDialogAddCustomServerViewModel.kt */
            @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lb2/h$a$a$b;", "Lb2/h$a$a;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
            public static final class b extends AbstractC7758a {

                /* JADX INFO: renamed from: a */
                public static final b f8022a = new b();

                public b() {
                    super(null);
                }
            }

            public AbstractC7758a() {
            }

            public /* synthetic */ AbstractC7758a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX INFO: renamed from: b2.h$a$b */
        /* JADX INFO: compiled from: TvDialogAddCustomServerViewModel.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lb2/h$a$b;", "Lb2/h$a;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class b implements a {

            /* JADX INFO: renamed from: a */
            public static final b f8023a = new b();
        }
    }

    /* JADX INFO: renamed from: b2.h$b */
    /* JADX INFO: compiled from: TvDialogAddCustomServerViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m19802d2 = {"Lb2/h$b;", "", "LL2/b;", "server", "<init>", "(LL2/b;)V", "a", "LL2/b;", "()LL2/b;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final DnsServer server;

        public b(DnsServer server) {
            Intrinsics.m19859f(server, "server");
            this.server = server;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final DnsServer getServer() {
            return this.server;
        }
    }

    /* JADX INFO: renamed from: b2.h$c */
    /* JADX INFO: compiled from: TvDialogAddCustomServerViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<String> f8025e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f8026i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ DnsServerType f8027j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ TvDialogAddCustomServerViewModel f8028k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(List<String> list, String str, DnsServerType dnsServerType, TvDialogAddCustomServerViewModel tvDialogAddCustomServerViewModel) {
            super(0);
            this.f8025e = list;
            this.f8026i = str;
            this.f8027j = dnsServerType;
            this.f8028k = tvDialogAddCustomServerViewModel;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            a aVar;
            DnsServer dnsServer = new DnsServer(this.f8025e, this.f8026i, 0, this.f8027j);
            OptionalHolder optionalHolder = this.f8028k.configurationHolder;
            if (this.f8028k.dnsFilteringManager.mo25487H0(dnsServer.getName()) != null) {
                aVar = a.AbstractC7758a.C7759a.f8021a;
            } else {
                DnsServer dnsServerMo25502k1 = this.f8028k.dnsFilteringManager.mo25502k1(dnsServer);
                if (dnsServerMo25502k1 != null) {
                    this.f8028k.bus.mo23020b(Reflection.m19809b(b.class), new b(dnsServerMo25502k1));
                    aVar = a.b.f8023a;
                } else {
                    aVar = a.AbstractC7758a.b.f8022a;
                }
            }
            optionalHolder.m26199d(aVar);
            this.f8028k.m9795f().postValue(this.f8028k.configurationHolder);
        }
    }

    public TvDialogAddCustomServerViewModel(DnsFilteringManager dnsFilteringManager, Bus bus, Threading threading) {
        Intrinsics.m19859f(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(threading, "threading");
        this.dnsFilteringManager = dnsFilteringManager;
        this.bus = bus;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo22973b("tv-add-custom-dns-server");
    }

    /* JADX INFO: renamed from: d */
    public final void m9793d(String name, List<String> upstreams, DnsServerType type) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(upstreams, "upstreams");
        Intrinsics.m19859f(type, "type");
        this.singleThread.mo22949a(new c(upstreams, name, type, this));
    }

    /* JADX INFO: renamed from: e */
    public final void m9794e() {
        this.savedInstanceState = null;
    }

    /* JADX INFO: renamed from: f */
    public final RealTimeLiveData<OptionalHolder<a>> m9795f() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Bundle getSavedInstanceState() {
        return this.savedInstanceState;
    }

    /* JADX INFO: renamed from: h */
    public final void m9797h(Bundle bundle) {
        this.savedInstanceState = bundle;
    }
}
