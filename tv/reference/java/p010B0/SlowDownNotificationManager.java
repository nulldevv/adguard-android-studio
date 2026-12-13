package p010B0;

import android.content.Context;
import android.content.Intent;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import com.adguard.android.storage.LogLevel;
import java.util.List;
import p012B2.StringExtensions2;
import p085J3.NotificationBuilderPackager;
import p094K3.ActionButtonPackager;
import p094K3.PendingIntentReceiver;
import p118N0.ProtectionManager;
import p118N0.StateInfo;
import p181U0.SettingsManager;
import p289e.C5309d;
import p289e.C5313h;
import p289e.C5315j;
import p294e4.TextHolder;
import p301f1.VpnSettingsManager;
import p319h.LogLevelManager;
import p323h3.StorageChanged;
import p323h3.StorageKey;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6._Collections;
import p391o1.StorageKey2;
import p402p2.Bus;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p512P3.NotificationId;
import p512P3.NotificationManager2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: B0.e, reason: use source file name */
/* JADX INFO: compiled from: SlowDownNotificationManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 22\u00020\u0001:\u0002\u001f\u0013B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010\"\u001a\u00020\u00122\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010(R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010)R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010*R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010+R\u0014\u0010-\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010,R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00063"}, m19802d2 = {"LB0/e;", "", "LU0/a;", "settingsManager", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "Lf1/a;", "vpnSettingsManager", "LB0/c;", "notificationManager", "LN0/g;", "protectionManager", "Lh/g;", "logLevelManager", "Lp2/e;", "bus", "<init>", "(LU0/a;Lcom/adguard/android/management/filtering/a;Lf1/a;LB0/c;LN0/g;Lh/g;Lp2/e;)V", "Lm6/E;", DateTokenConverter.CONVERTER_KEY, "()V", "Lh3/b;", NotificationCompat.CATEGORY_EVENT, "f", "(Lh3/b;)V", "LN0/i;", "stateInfo", "e", "(LN0/i;)V", "", "LB0/e$d;", "c", "()Ljava/util/List;", "reasons", "g", "(Ljava/util/List;)V", "a", "LU0/a;", "b", "Lcom/adguard/android/management/filtering/a;", "Lf1/a;", "LB0/c;", "LN0/g;", "Lh/g;", "Ljava/lang/Object;", "sync", "LP3/e;", "h", "LP3/e;", "notificationId", IntegerTokenConverter.CONVERTER_KEY, "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class SlowDownNotificationManager {

    /* JADX INFO: renamed from: j */
    public static final Logger2 f200j = LoggerFactory.f1319a.m1582b(Reflection.m19809b(SlowDownNotificationManager.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final VpnSettingsManager vpnSettingsManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final NotificationManager notificationManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final ProtectionManager protectionManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final LogLevelManager logLevelManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Object sync;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public NotificationId notificationId;

    /* JADX INFO: renamed from: B0.e$a */
    /* JADX INFO: compiled from: SlowDownNotificationManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<StorageChanged, Unit> {
        public a(Object obj) {
            super(1, obj, SlowDownNotificationManager.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StorageChanged storageChanged) {
            m258t(storageChanged);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m258t(StorageChanged p9) {
            Intrinsics.m19859f(p9, "p0");
            ((SlowDownNotificationManager) this.receiver).m256f(p9);
        }
    }

    /* JADX INFO: renamed from: B0.e$b */
    /* JADX INFO: compiled from: SlowDownNotificationManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<StateInfo, Unit> {
        public b(Object obj) {
            super(1, obj, SlowDownNotificationManager.class, "onProtectionStateChanged", "onProtectionStateChanged(Lcom/adguard/android/management/protection/StateInfo;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StateInfo stateInfo) {
            m259t(stateInfo);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m259t(StateInfo p9) {
            Intrinsics.m19859f(p9, "p0");
            ((SlowDownNotificationManager) this.receiver).m255e(p9);
        }
    }

    /* JADX INFO: renamed from: B0.e$d */
    /* JADX INFO: compiled from: SlowDownNotificationManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m19802d2 = {"LB0/e$d;", "", "<init>", "(Ljava/lang/String;I)V", "DebugLogLevel", "HarCapturing", "PcapCapturing", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum d {
        DebugLogLevel,
        HarCapturing,
        PcapCapturing;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

        public static EnumEntries<d> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: B0.e$e */
    /* JADX INFO: compiled from: SlowDownNotificationManager.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LJ3/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lm6/E;", "a", "(LJ3/a;Landroid/content/Context;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements Function2<NotificationBuilderPackager, Context, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<d> f209e;

        /* JADX INFO: renamed from: B0.e$e$a */
        /* JADX INFO: compiled from: SlowDownNotificationManager.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LK3/a;", "Landroid/content/Context;", "it", "Lm6/E;", "a", "(LK3/a;Landroid/content/Context;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function2<ActionButtonPackager, Context, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Context f210e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ List<d> f211i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Context context, List<? extends d> list) {
                super(2);
                this.f210e = context;
                this.f211i = list;
            }

            /* JADX INFO: renamed from: a */
            public final void m261a(ActionButtonPackager button, Context it) {
                Intrinsics.m19859f(button, "$this$button");
                Intrinsics.m19859f(it, "it");
                button.getText().m14502g(StringExtensions2.m292a(this.f210e, C5313h.f12505b, this.f211i.size(), 0));
                button.m3319h(new Intent("com.adguard.android.manager.notification.SLOW_DOWN_NOTIFICATION_TAP").setPackage(this.f210e.getPackageName()));
                button.m3318g(BasicMeasure.EXACTLY);
            }

            @Override // p522kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo26418invoke(ActionButtonPackager actionButtonPackager, Context context) {
                m261a(actionButtonPackager, context);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: B0.e$e$b */
        /* JADX INFO: compiled from: SlowDownNotificationManager.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"LB0/e$d;", "it", "", "a", "(LB0/e$d;)Ljava/lang/CharSequence;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<d, CharSequence> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Context f212e;

            /* JADX INFO: renamed from: B0.e$e$b$a */
            /* JADX INFO: compiled from: SlowDownNotificationManager.kt */
            @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
            public /* synthetic */ class a {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f213a;

                static {
                    int[] iArr = new int[d.values().length];
                    try {
                        iArr[d.DebugLogLevel.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[d.HarCapturing.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[d.PcapCapturing.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f213a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Context context) {
                super(1);
                this.f212e = context;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(d it) {
                Intrinsics.m19859f(it, "it");
                int i9 = a.f213a[it.ordinal()];
                if (i9 == 1) {
                    String string = this.f212e.getString(C5315j.f12606P1);
                    Intrinsics.m19858e(string, "getString(...)");
                    return string;
                }
                if (i9 == 2) {
                    String string2 = this.f212e.getString(C5315j.f12612Q1);
                    Intrinsics.m19858e(string2, "getString(...)");
                    return string2;
                }
                if (i9 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                String string3 = this.f212e.getString(C5315j.f12618R1);
                Intrinsics.m19858e(string3, "getString(...)");
                return string3;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(List<? extends d> list) {
            super(2);
            this.f209e = list;
        }

        /* JADX INFO: renamed from: a */
        public final void m260a(NotificationBuilderPackager notificationBuilderPackager, Context context) {
            Intrinsics.m19859f(notificationBuilderPackager, "$this$null");
            Intrinsics.m19859f(context, "context");
            List<d> list = this.f209e;
            String string = context.getString(C5315j.f12627T0);
            Intrinsics.m19858e(string, "getString(...)");
            String strM21932v0 = _Collections.m21932v0(list, string, null, null, 0, null, new b(context), 30, null);
            notificationBuilderPackager.getTitle().m14501f(C5315j.f12628T1);
            TextHolder message = notificationBuilderPackager.getMessage();
            String string2 = context.getString(C5315j.f12623S1, strM21932v0);
            Intrinsics.m19858e(string2, "getString(...)");
            message.m14502g(string2);
            notificationBuilderPackager.m2941w(C5309d.f12208b);
            notificationBuilderPackager.m2923e(PendingIntentReceiver.BroadcastReceiver, new a(context, this.f209e));
            notificationBuilderPackager.m2940v(true);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(NotificationBuilderPackager notificationBuilderPackager, Context context) {
            m260a(notificationBuilderPackager, context);
            return Unit.f18551a;
        }
    }

    public SlowDownNotificationManager(SettingsManager settingsManager, FilteringManager filteringManager, VpnSettingsManager vpnSettingsManager, NotificationManager notificationManager, ProtectionManager protectionManager, LogLevelManager logLevelManager, Bus bus) {
        Intrinsics.m19859f(settingsManager, "settingsManager");
        Intrinsics.m19859f(filteringManager, "filteringManager");
        Intrinsics.m19859f(vpnSettingsManager, "vpnSettingsManager");
        Intrinsics.m19859f(notificationManager, "notificationManager");
        Intrinsics.m19859f(protectionManager, "protectionManager");
        Intrinsics.m19859f(logLevelManager, "logLevelManager");
        Intrinsics.m19859f(bus, "bus");
        this.settingsManager = settingsManager;
        this.filteringManager = filteringManager;
        this.vpnSettingsManager = vpnSettingsManager;
        this.notificationManager = notificationManager;
        this.protectionManager = protectionManager;
        this.logLevelManager = logLevelManager;
        this.sync = new Object();
        bus.mo23021c(Reflection.m19809b(StorageChanged.class), false, false, true, new a(this));
        bus.mo23021c(Reflection.m19809b(StateInfo.class), false, false, true, new b(this));
        f200j.debug("SlowDownNotificationManager has been initialized");
    }

    /* JADX INFO: renamed from: c */
    public final List<d> m253c() {
        d dVar = d.DebugLogLevel;
        if (this.settingsManager.mo6430F() != LogLevel.Debug) {
            dVar = null;
        }
        d dVar2 = d.PcapCapturing;
        if (!this.vpnSettingsManager.mo14799X()) {
            dVar2 = null;
        }
        return Collections5.m22330r(dVar, dVar2, this.filteringManager.mo10474E() ? d.HarCapturing : null);
    }

    /* JADX INFO: renamed from: d */
    public final void m254d() {
        this.vpnSettingsManager.mo14800f1(false);
        this.filteringManager.mo10501w1(false);
        this.logLevelManager.mo15320a(LogLevel.Default);
    }

    /* JADX INFO: renamed from: e */
    public final void m255e(StateInfo stateInfo) {
        synchronized (this.sync) {
            try {
                List<d> listM253c = m253c();
                if (!this.protectionManager.m4432y0() && (!listM253c.isEmpty())) {
                    m257g(listM253c);
                } else if (this.protectionManager.m4432y0()) {
                    NotificationId notificationId = this.notificationId;
                    if (notificationId != null) {
                        this.notificationManager.m5095k(notificationId);
                    }
                    this.notificationId = null;
                }
                Unit unit = Unit.f18551a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m256f(StorageChanged event) {
        synchronized (this.sync) {
            try {
                StorageKey storageKey = event.getStorageKey();
                if (storageKey == StorageKey2.LogLevel || storageKey == StorageKey2.WriteHAR || storageKey == StorageKey2.WritePcap) {
                    List<d> listM253c = m253c();
                    if (this.protectionManager.m4432y0() || !(!listM253c.isEmpty())) {
                        NotificationId notificationId = this.notificationId;
                        if (notificationId != null) {
                            this.notificationManager.m5095k(notificationId);
                        }
                        this.notificationId = null;
                    } else {
                        m257g(listM253c);
                    }
                }
                Unit unit = Unit.f18551a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m257g(List<? extends d> reasons) {
        e eVar = new e(reasons);
        NotificationId notificationId = this.notificationId;
        if (notificationId != null) {
            NotificationManager2.a.m5123c(this.notificationManager, ChannelInfo.Protection, notificationId, eVar, null, 8, null);
        } else {
            this.notificationId = NotificationManager2.a.m5122b(this.notificationManager, ChannelInfo.Protection, eVar, null, 4, null);
        }
    }
}
