package p061G0;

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
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p095J4.NotificationBuilderPackager;
import p105K4.ActionButtonPackager;
import p105K4.PendingIntentReceiver;
import p191T0.ProtectionManager;
import p191T0.StateInfo;
import p262a1.SettingsManager;
import p315e.C7989e;
import p315e.C7994j;
import p315e.C7996l;
import p320e4.StorageChanged;
import p320e4.StorageKey;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7._Collections;
import p348h.LogLevelManager;
import p365i5.TextHolder;
import p394l1.VpnSettingsManager;
import p407m3.Bus;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p538y3.StringExtensions4;
import p546z1.StorageKey2;
import p558S4.NotificationId;
import p558S4.NotificationManager2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: G0.e, reason: use source file name */
/* JADX INFO: compiled from: SlowDownNotificationManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 22\u00020\u0001:\u0002\u001f\u0013B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010\"\u001a\u00020\u00122\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010(R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010)R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010*R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010+R\u0014\u0010-\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010,R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00063"}, m34209d2 = {"LG0/e;", "", "La1/a;", "settingsManager", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "Ll1/a;", "vpnSettingsManager", "LG0/c;", "notificationManager", "LT0/g;", "protectionManager", "Lh/g;", "logLevelManager", "Lm3/e;", "bus", "<init>", "(La1/a;Lcom/adguard/android/management/filtering/a;Ll1/a;LG0/c;LT0/g;Lh/g;Lm3/e;)V", "Le7/E;", DateTokenConverter.CONVERTER_KEY, "()V", "Le4/b;", NotificationCompat.CATEGORY_EVENT, "f", "(Le4/b;)V", "LT0/i;", "stateInfo", "e", "(LT0/i;)V", "", "LG0/e$d;", "c", "()Ljava/util/List;", "reasons", "g", "(Ljava/util/List;)V", "a", "La1/a;", "b", "Lcom/adguard/android/management/filtering/a;", "Ll1/a;", "LG0/c;", "LT0/g;", "Lh/g;", "Ljava/lang/Object;", "sync", "LS4/e;", "h", "LS4/e;", "notificationId", IntegerTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SlowDownNotificationManager {

    /* JADX INFO: renamed from: j */
    public static final Logger2 f2499j = LoggerFactory.f756a.m1215b(Reflection.m34216b(SlowDownNotificationManager.class));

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

    /* JADX INFO: renamed from: G0.e$a */
    /* JADX INFO: compiled from: SlowDownNotificationManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<StorageChanged, Unit> {
        public a(Object obj) {
            super(1, obj, SlowDownNotificationManager.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m3695b(StorageChanged p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((SlowDownNotificationManager) this.receiver).m3693f(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StorageChanged storageChanged) {
            m3695b(storageChanged);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: G0.e$b */
    /* JADX INFO: compiled from: SlowDownNotificationManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<StateInfo, Unit> {
        public b(Object obj) {
            super(1, obj, SlowDownNotificationManager.class, "onProtectionStateChanged", "onProtectionStateChanged(Lcom/adguard/android/management/protection/StateInfo;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m3696b(StateInfo p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((SlowDownNotificationManager) this.receiver).m3692e(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StateInfo stateInfo) {
            m3696b(stateInfo);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: G0.e$d */
    /* JADX INFO: compiled from: SlowDownNotificationManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m34209d2 = {"LG0/e$d;", "", "<init>", "(Ljava/lang/String;I)V", "DebugLogLevel", "HarCapturing", "PcapCapturing", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum d {
        DebugLogLevel,
        HarCapturing,
        PcapCapturing;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<d> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: G0.e$e */
    /* JADX INFO: compiled from: SlowDownNotificationManager.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LJ4/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Le7/E;", "a", "(LJ4/a;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function2<NotificationBuilderPackager, Context, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<d> f2508e;

        /* JADX INFO: renamed from: G0.e$e$a */
        /* JADX INFO: compiled from: SlowDownNotificationManager.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LK4/a;", "Landroid/content/Context;", "it", "Le7/E;", "a", "(LK4/a;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function2<ActionButtonPackager, Context, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Context f2509e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ List<d> f2510i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Context context, List<? extends d> list) {
                super(2);
                this.f2509e = context;
                this.f2510i = list;
            }

            /* JADX INFO: renamed from: a */
            public final void m3698a(ActionButtonPackager button, Context it) {
                Intrinsics3.m34267g(button, "$this$button");
                Intrinsics3.m34267g(it, "it");
                button.getText().m29802h(StringExtensions4.m40388b(this.f2509e, C7994j.f28517k, this.f2510i.size(), 0));
                button.m7191h(new Intent("com.adguard.android.manager.notification.SLOW_DOWN_NOTIFICATION_TAP").setPackage(this.f2509e.getPackageName()));
                button.m7190g(BasicMeasure.EXACTLY);
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(ActionButtonPackager actionButtonPackager, Context context) {
                m3698a(actionButtonPackager, context);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: G0.e$e$b */
        /* JADX INFO: compiled from: SlowDownNotificationManager.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LG0/e$d;", "it", "", "a", "(LG0/e$d;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<d, CharSequence> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Context f2511e;

            /* JADX INFO: renamed from: G0.e$e$b$a */
            /* JADX INFO: compiled from: SlowDownNotificationManager.kt */
            @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
            public /* synthetic */ class a {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f2512a;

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
                    f2512a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Context context) {
                super(1);
                this.f2511e = context;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(d it) {
                Intrinsics3.m34267g(it, "it");
                int i10 = a.f2512a[it.ordinal()];
                if (i10 == 1) {
                    String string = this.f2511e.getString(C7996l.f30245oA);
                    Intrinsics3.m34266f(string, "getString(...)");
                    return string;
                }
                if (i10 == 2) {
                    String string2 = this.f2511e.getString(C7996l.f30288pA);
                    Intrinsics3.m34266f(string2, "getString(...)");
                    return string2;
                }
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                String string3 = this.f2511e.getString(C7996l.f30331qA);
                Intrinsics3.m34266f(string3, "getString(...)");
                return string3;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(List<? extends d> list) {
            super(2);
            this.f2508e = list;
        }

        /* JADX INFO: renamed from: a */
        public final void m3697a(NotificationBuilderPackager notificationBuilderPackager, Context context) {
            Intrinsics3.m34267g(notificationBuilderPackager, "$this$null");
            Intrinsics3.m34267g(context, "context");
            List<d> list = this.f2508e;
            String string = context.getString(C7996l.f29067Mf);
            Intrinsics3.m34266f(string, "getString(...)");
            String strM28223u0 = _Collections.m28223u0(list, string, null, null, 0, null, new b(context), 30, null);
            notificationBuilderPackager.getTitle().m29801g(C7996l.f30417sA);
            TextHolder message = notificationBuilderPackager.getMessage();
            String string2 = context.getString(C7996l.f30374rA, strM28223u0);
            Intrinsics3.m34266f(string2, "getString(...)");
            message.m29802h(string2);
            notificationBuilderPackager.m6850w(C7989e.f27555z);
            notificationBuilderPackager.m6832e(PendingIntentReceiver.BroadcastReceiver, new a(context, this.f2508e));
            notificationBuilderPackager.m6849v(true);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(NotificationBuilderPackager notificationBuilderPackager, Context context) {
            m3697a(notificationBuilderPackager, context);
            return Unit.f31232a;
        }
    }

    public SlowDownNotificationManager(SettingsManager settingsManager, FilteringManager filteringManager, VpnSettingsManager vpnSettingsManager, NotificationManager notificationManager, ProtectionManager protectionManager, LogLevelManager logLevelManager, Bus bus) {
        Intrinsics3.m34267g(settingsManager, "settingsManager");
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(vpnSettingsManager, "vpnSettingsManager");
        Intrinsics3.m34267g(notificationManager, "notificationManager");
        Intrinsics3.m34267g(protectionManager, "protectionManager");
        Intrinsics3.m34267g(logLevelManager, "logLevelManager");
        Intrinsics3.m34267g(bus, "bus");
        this.settingsManager = settingsManager;
        this.filteringManager = filteringManager;
        this.vpnSettingsManager = vpnSettingsManager;
        this.notificationManager = notificationManager;
        this.protectionManager = protectionManager;
        this.logLevelManager = logLevelManager;
        this.sync = new Object();
        bus.mo35002b(Reflection.m34216b(StorageChanged.class), false, false, true, new a(this));
        bus.mo35002b(Reflection.m34216b(StateInfo.class), false, false, true, new b(this));
        f2499j.debug("SlowDownNotificationManager has been initialized");
    }

    /* JADX INFO: renamed from: c */
    public final List<d> m3690c() {
        d dVar = d.DebugLogLevel;
        if (this.settingsManager.mo14283l1() != LogLevel.Debug) {
            dVar = null;
        }
        d dVar2 = d.PcapCapturing;
        if (!this.vpnSettingsManager.mo34322u2()) {
            dVar2 = null;
        }
        return Collections4.m28629r(dVar, dVar2, this.filteringManager.mo16554k1() ? d.HarCapturing : null);
    }

    /* JADX INFO: renamed from: d */
    public final void m3691d() {
        this.vpnSettingsManager.mo34329z7(false);
        this.filteringManager.mo16495P8(false);
        this.logLevelManager.mo29425a(LogLevel.Default);
    }

    /* JADX INFO: renamed from: e */
    public final void m3692e(StateInfo stateInfo) {
        synchronized (this.sync) {
            try {
                List<d> listM3690c = m3690c();
                if (!this.protectionManager.m11336y0() && (!listM3690c.isEmpty())) {
                    m3694g(listM3690c);
                } else if (this.protectionManager.m11336y0()) {
                    NotificationId notificationId = this.notificationId;
                    if (notificationId != null) {
                        this.notificationManager.m10791k(notificationId);
                    }
                    this.notificationId = null;
                }
                Unit unit = Unit.f31232a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m3693f(StorageChanged event) {
        synchronized (this.sync) {
            try {
                StorageKey storageKey = event.getStorageKey();
                if (storageKey == StorageKey2.LogLevel || storageKey == StorageKey2.WriteHAR || storageKey == StorageKey2.WritePcap) {
                    List<d> listM3690c = m3690c();
                    if (this.protectionManager.m11336y0() || !(!listM3690c.isEmpty())) {
                        NotificationId notificationId = this.notificationId;
                        if (notificationId != null) {
                            this.notificationManager.m10791k(notificationId);
                        }
                        this.notificationId = null;
                    } else {
                        m3694g(listM3690c);
                    }
                }
                Unit unit = Unit.f31232a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m3694g(List<? extends d> reasons) {
        e eVar = new e(reasons);
        NotificationId notificationId = this.notificationId;
        if (notificationId != null) {
            NotificationManager2.a.m10819c(this.notificationManager, ChannelInfo.Protection, notificationId, eVar, null, 8, null);
        } else {
            this.notificationId = NotificationManager2.a.m10818b(this.notificationManager, ChannelInfo.Protection, eVar, null, 4, null);
        }
    }
}
