package p131N0;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.LicenseExpirationPeriod;
import com.adguard.android.storage.PromoNotification;
import com.adguard.android.storage.TrialExpirationPeriod;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p061G0.ChannelInfo;
import p061G0.NotificationManager;
import p094J3.EventEntity2;
import p094J3.EventsManager;
import p095J4.NotificationBuilderPackager;
import p105K4.PendingIntentPackager;
import p105K4.PendingIntentReceiver;
import p111L0.ExtTrialInfo;
import p116L5.TruncateUnit;
import p194T3.PackageManagerWrapper;
import p315e.C7989e;
import p315e.C7994j;
import p315e.C7996l;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples2;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7._Collections;
import p365i5.TextHolder;
import p372j1.UiSettingsManager;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p488t7.InterfaceC10177a;
import p510v7.MathJVM;
import p530x5.Countable;
import p537y2.NotificationIntentFactory;
import p537y2.NotificationRoute;
import p538y3.StringExtensions4;
import p544z.EventName2;
import p544z.EventRefererPage;
import p546z1.CallToBuyLicenseNotification;
import p546z1.LicenseExpirationNotification;
import p546z1.TrialExpirationNotification;
import p558S4.NotificationId;
import p558S4.NotificationManager2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: N0.j, reason: use source file name */
/* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 p2\u00020\u0001:\u0002VYB7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 Je\u0010+\u001a\u00020\u0012\"\u0004\b\u0000\u0010!2\u0006\u0010\"\u001a\u00028\u00002\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0#2\u0018\u0010)\u001a\u0014\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00120'2\u0018\u0010*\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00120'H\u0002¢\u0006\u0004\b+\u0010,J\u0019\u00100\u001a\u00020/2\b\u0010.\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0004\b0\u00101J\u0019\u00104\u001a\u00020/2\b\u00103\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0004\b4\u00105J\u0011\u00106\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b6\u00107J\u001f\u0010;\u001a\u00020$2\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u000208H\u0002¢\u0006\u0004\b;\u0010<J\u0015\u0010=\u001a\u0004\u0018\u00010$*\u00020\u0019H\u0002¢\u0006\u0004\b=\u0010>J\u0015\u0010?\u001a\u0004\u0018\u00010$*\u00020\u0015H\u0002¢\u0006\u0004\b?\u0010@J-\u0010B\u001a\u00020\u0012*\u00020(2\u0006\u0010\"\u001a\u00020A2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\bB\u0010CJ#\u0010D\u001a\u00020\u0012*\u00020(2\u0006\u0010\"\u001a\u00020A2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\bD\u0010EJ+\u0010G\u001a\u00020\u0012*\u00020(2\u0006\u0010\"\u001a\u00020A2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010F\u001a\u00020$H\u0002¢\u0006\u0004\bG\u0010HJ#\u0010I\u001a\u00020\u0012*\u00020(2\u0006\u0010\"\u001a\u00020-2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\bI\u0010JJ#\u0010K\u001a\u00020\u0012*\u00020(2\u0006\u0010\"\u001a\u0002022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\bK\u0010LJ\u001b\u0010M\u001a\u00020\u0012*\u00020(2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\bM\u0010NJ\u0017\u0010Q\u001a\u00020\u00122\u0006\u0010P\u001a\u00020OH\u0002¢\u0006\u0004\bQ\u0010RJ\u001f\u0010S\u001a\u00020\u0012*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0#H\u0002¢\u0006\u0004\bS\u0010TJ\u0017\u0010V\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020UH\u0016¢\u0006\u0004\bV\u0010WJ\u0017\u0010Y\u001a\u00020\u00122\u0006\u0010X\u001a\u00020$H\u0016¢\u0006\u0004\bY\u0010ZR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010[R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010\\R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010f\u001a\u00020c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR0\u0010k\u001a\u001e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0gj\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%`h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR0\u0010m\u001a\u001e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0gj\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%`h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010jR0\u0010o\u001a\u001e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0gj\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%`h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010j¨\u0006q"}, m34209d2 = {"LN0/j;", "LN0/i;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LG0/c;", "notificationManager", "Lj1/c;", "uiSettingsManager", "LJ3/t;", "eventsManager", "Ly2/j;", "notificationIntentFactory", "Lm3/N;", "threading", "<init>", "(Landroid/content/Context;LG0/c;Lj1/c;LJ3/t;Ly2/j;Lm3/N;)V", "LL0/a;", "extTrialInfo", "Le7/E;", "D", "(LL0/a;)V", "LN0/k$s;", "plusState", "G", "(LN0/k$s;)V", "LN0/k$n;", "F", "(LN0/k$n;)V", "B", "()V", "LN0/k$j;", "C", "(LN0/k$j;)V", "T", "notification", "", "", "LS4/e;", "notificationIds", "Lkotlin/Function2;", "LJ4/a;", "inflater", "saver", "J", "(Ljava/lang/Object;Ljava/util/Map;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "Lz1/j;", "licenseExpirationNotification", "", "H", "(Lz1/j;)Z", "Lz1/r;", "trialExpirationNotification", "I", "(Lz1/r;)Z", "r", "()Ljava/lang/Integer;", "", "endTime", "startTime", "u", "(JJ)I", "s", "(LN0/k$n;)Ljava/lang/Integer;", "t", "(LN0/k$s;)Ljava/lang/Integer;", "Lcom/adguard/android/storage/PromoNotification;", "x", "(LJ4/a;Lcom/adguard/android/storage/PromoNotification;LL0/a;Landroid/content/Context;)V", "z", "(LJ4/a;Lcom/adguard/android/storage/PromoNotification;Landroid/content/Context;)V", "trialDays", "y", "(LJ4/a;Lcom/adguard/android/storage/PromoNotification;Landroid/content/Context;I)V", "w", "(LJ4/a;Lz1/j;Landroid/content/Context;)V", "A", "(LJ4/a;Lz1/r;Landroid/content/Context;)V", "v", "(LJ4/a;Landroid/content/Context;)V", "LN0/j$b;", "notificationType", "q", "(LN0/j$b;)V", "p", "(Ljava/util/Map;)V", "LN0/k;", "a", "(LN0/k;)V", "id", "b", "(I)V", "Landroid/content/Context;", "LG0/c;", "c", "Lj1/c;", DateTokenConverter.CONVERTER_KEY, "LJ3/t;", "e", "Ly2/j;", "Lm3/L;", "f", "Lm3/L;", "singleThread", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "g", "Ljava/util/HashMap;", "promoNotificationIds", "h", "trialExpirationNotificationIds", IntegerTokenConverter.CONVERTER_KEY, "licenseExpirationNotificationIds", "j", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PlusManagerNotificationAssistantImpl implements PlusManagerNotificationAssistant {

    /* JADX INFO: renamed from: k */
    public static final Logger2 f7157k = LoggerFactory.f756a.m1215b(Reflection.m34216b(PlusManagerNotificationAssistantImpl.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final NotificationManager notificationManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final UiSettingsManager uiSettingsManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final EventsManager eventsManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final NotificationIntentFactory notificationIntentFactory;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final HashMap<Integer, NotificationId> promoNotificationIds;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final HashMap<Integer, NotificationId> trialExpirationNotificationIds;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final HashMap<Integer, NotificationId> licenseExpirationNotificationIds;

    /* JADX INFO: renamed from: N0.j$b */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m34209d2 = {"LN0/j$b;", "", "<init>", "(Ljava/lang/String;I)V", "Promo", "TrialExpiration", "LicenseExpiration", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum b {
        Promo,
        TrialExpiration,
        LicenseExpiration;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: N0.j$c */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f7167a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f7168b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f7169c;

        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ int[] f7170d;

        static {
            int[] iArr = new int[PromoNotification.values().length];
            try {
                iArr[PromoNotification.FirstDay.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PromoNotification.SecondDay.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PromoNotification.FifthDay.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PromoNotification.EighthDay.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PromoNotification.TenthDay.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f7167a = iArr;
            int[] iArr2 = new int[LicenseExpirationPeriod.values().length];
            try {
                iArr2[LicenseExpirationPeriod.TwoWeeksBeforeLicenseExpiration.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[LicenseExpirationPeriod.OneDayBeforeLicenseExpiration.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[LicenseExpirationPeriod.LessThanADayBeforeLicenseExpiration.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[LicenseExpirationPeriod.AlreadyExpired.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            f7168b = iArr2;
            int[] iArr3 = new int[TrialExpirationPeriod.values().length];
            try {
                iArr3[TrialExpirationPeriod.ThreeDaysBeforeExpiration.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[TrialExpirationPeriod.OneDayBeforeExpiration.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[TrialExpirationPeriod.LessThanADayBeforeExpiration.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[TrialExpirationPeriod.AlreadyExpired.ordinal()] = 4;
            } catch (NoSuchFieldError unused13) {
            }
            f7169c = iArr3;
            int[] iArr4 = new int[b.values().length];
            try {
                iArr4[b.TrialExpiration.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr4[b.LicenseExpiration.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr4[b.Promo.ordinal()] = 3;
            } catch (NoSuchFieldError unused16) {
            }
            f7170d = iArr4;
        }
    }

    /* JADX INFO: renamed from: N0.j$d */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LK4/b;", "Landroid/content/Context;", "it", "Le7/E;", "a", "(LK4/b;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function2<PendingIntentPackager, Context, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Intent f7171e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Intent intent) {
            super(2);
            this.f7171e = intent;
        }

        /* JADX INFO: renamed from: a */
        public final void m8332a(PendingIntentPackager onClick, Context it) {
            Intrinsics3.m34267g(onClick, "$this$onClick");
            Intrinsics3.m34267g(it, "it");
            onClick.m7191h(this.f7171e);
            onClick.m7190g(134217728);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(PendingIntentPackager pendingIntentPackager, Context context) {
            m8332a(pendingIntentPackager, context);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: N0.j$e */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LK4/b;", "Landroid/content/Context;", "it", "Le7/E;", "a", "(LK4/b;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function2<PendingIntentPackager, Context, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Intent f7172e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Intent intent) {
            super(2);
            this.f7172e = intent;
        }

        /* JADX INFO: renamed from: a */
        public final void m8333a(PendingIntentPackager onClick, Context it) {
            Intrinsics3.m34267g(onClick, "$this$onClick");
            Intrinsics3.m34267g(it, "it");
            onClick.m7191h(this.f7172e);
            onClick.m7190g(134217728);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(PendingIntentPackager pendingIntentPackager, Context context) {
            m8333a(pendingIntentPackager, context);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: N0.j$f */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LK4/b;", "Landroid/content/Context;", "it", "Le7/E;", "a", "(LK4/b;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements Function2<PendingIntentPackager, Context, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Intent f7173e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Intent intent) {
            super(2);
            this.f7173e = intent;
        }

        /* JADX INFO: renamed from: a */
        public final void m8334a(PendingIntentPackager onClick, Context it) {
            Intrinsics3.m34267g(onClick, "$this$onClick");
            Intrinsics3.m34267g(it, "it");
            onClick.m7191h(this.f7173e);
            onClick.m7190g(134217728);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(PendingIntentPackager pendingIntentPackager, Context context) {
            m8334a(pendingIntentPackager, context);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: N0.j$g */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LK4/b;", "Landroid/content/Context;", "it", "Le7/E;", "a", "(LK4/b;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements Function2<PendingIntentPackager, Context, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Intent f7174e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Intent intent) {
            super(2);
            this.f7174e = intent;
        }

        /* JADX INFO: renamed from: a */
        public final void m8335a(PendingIntentPackager onClick, Context it) {
            Intrinsics3.m34267g(onClick, "$this$onClick");
            Intrinsics3.m34267g(it, "it");
            onClick.m7191h(this.f7174e);
            onClick.m7190g(134217728);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(PendingIntentPackager pendingIntentPackager, Context context) {
            m8335a(pendingIntentPackager, context);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: N0.j$h */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LK4/b;", "Landroid/content/Context;", "it", "Le7/E;", "a", "(LK4/b;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements Function2<PendingIntentPackager, Context, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Intent f7175e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Intent intent) {
            super(2);
            this.f7175e = intent;
        }

        /* JADX INFO: renamed from: a */
        public final void m8336a(PendingIntentPackager onClick, Context it) {
            Intrinsics3.m34267g(onClick, "$this$onClick");
            Intrinsics3.m34267g(it, "it");
            onClick.m7191h(this.f7175e);
            onClick.m7190g(134217728);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(PendingIntentPackager pendingIntentPackager, Context context) {
            m8336a(pendingIntentPackager, context);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: N0.j$i */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LJ4/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Le7/E;", "a", "(LJ4/a;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements Function2<NotificationBuilderPackager, Context, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ LicenseExpirationNotification f7177i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(LicenseExpirationNotification licenseExpirationNotification) {
            super(2);
            this.f7177i = licenseExpirationNotification;
        }

        /* JADX INFO: renamed from: a */
        public final void m8337a(NotificationBuilderPackager showNotificationAndSave, Context context) {
            Intrinsics3.m34267g(showNotificationAndSave, "$this$showNotificationAndSave");
            Intrinsics3.m34267g(context, "context");
            PlusManagerNotificationAssistantImpl.this.m8328w(showNotificationAndSave, this.f7177i, context);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(NotificationBuilderPackager notificationBuilderPackager, Context context) {
            m8337a(notificationBuilderPackager, context);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: N0.j$j */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lj1/c;", "Lz1/j;", "it", "Le7/E;", "a", "(Lj1/c;Lz1/j;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements Function2<UiSettingsManager, LicenseExpirationNotification, Unit> {

        /* JADX INFO: renamed from: e */
        public static final j f7178e = new j();

        public j() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m8338a(UiSettingsManager showNotificationAndSave, LicenseExpirationNotification it) {
            Intrinsics3.m34267g(showNotificationAndSave, "$this$showNotificationAndSave");
            Intrinsics3.m34267g(it, "it");
            showNotificationAndSave.mo33024z2(it);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(UiSettingsManager uiSettingsManager, LicenseExpirationNotification licenseExpirationNotification) {
            m8338a(uiSettingsManager, licenseExpirationNotification);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: N0.j$k */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LJ4/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Le7/E;", "a", "(LJ4/a;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements Function2<NotificationBuilderPackager, Context, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TrialExpirationNotification f7180i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(TrialExpirationNotification trialExpirationNotification) {
            super(2);
            this.f7180i = trialExpirationNotification;
        }

        /* JADX INFO: renamed from: a */
        public final void m8339a(NotificationBuilderPackager showNotificationAndSave, Context context) {
            Intrinsics3.m34267g(showNotificationAndSave, "$this$showNotificationAndSave");
            Intrinsics3.m34267g(context, "context");
            PlusManagerNotificationAssistantImpl.this.m8312A(showNotificationAndSave, this.f7180i, context);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(NotificationBuilderPackager notificationBuilderPackager, Context context) {
            m8339a(notificationBuilderPackager, context);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: N0.j$l */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lj1/c;", "Lz1/r;", "it", "Le7/E;", "a", "(Lj1/c;Lz1/r;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements Function2<UiSettingsManager, TrialExpirationNotification, Unit> {

        /* JADX INFO: renamed from: e */
        public static final l f7181e = new l();

        public l() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m8340a(UiSettingsManager showNotificationAndSave, TrialExpirationNotification it) {
            Intrinsics3.m34267g(showNotificationAndSave, "$this$showNotificationAndSave");
            Intrinsics3.m34267g(it, "it");
            showNotificationAndSave.mo32969K3(it);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(UiSettingsManager uiSettingsManager, TrialExpirationNotification trialExpirationNotification) {
            m8340a(uiSettingsManager, trialExpirationNotification);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: N0.j$m */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LJ4/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Le7/E;", "a", "(LJ4/a;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class m extends Lambda implements Function2<NotificationBuilderPackager, Context, Unit> {
        public m() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m8341a(NotificationBuilderPackager showNotificationAndSave, Context context) {
            Intrinsics3.m34267g(showNotificationAndSave, "$this$showNotificationAndSave");
            Intrinsics3.m34267g(context, "context");
            PlusManagerNotificationAssistantImpl.this.m8327v(showNotificationAndSave, context);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(NotificationBuilderPackager notificationBuilderPackager, Context context) {
            m8341a(notificationBuilderPackager, context);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: N0.j$n */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lj1/c;", "Lz1/b;", "it", "Le7/E;", "a", "(Lj1/c;Lz1/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class n extends Lambda implements Function2<UiSettingsManager, CallToBuyLicenseNotification, Unit> {

        /* JADX INFO: renamed from: e */
        public static final n f7183e = new n();

        public n() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m8342a(UiSettingsManager showNotificationAndSave, CallToBuyLicenseNotification it) {
            Intrinsics3.m34267g(showNotificationAndSave, "$this$showNotificationAndSave");
            Intrinsics3.m34267g(it, "it");
            showNotificationAndSave.mo33019u1(it);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(UiSettingsManager uiSettingsManager, CallToBuyLicenseNotification callToBuyLicenseNotification) {
            m8342a(uiSettingsManager, callToBuyLicenseNotification);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: N0.j$o */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LJ4/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Le7/E;", "a", "(LJ4/a;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class o extends Lambda implements Function2<NotificationBuilderPackager, Context, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PromoNotification f7185i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ExtTrialInfo f7186j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(PromoNotification promoNotification, ExtTrialInfo extTrialInfo) {
            super(2);
            this.f7185i = promoNotification;
            this.f7186j = extTrialInfo;
        }

        /* JADX INFO: renamed from: a */
        public final void m8343a(NotificationBuilderPackager showNotificationAndSave, Context context) {
            Intrinsics3.m34267g(showNotificationAndSave, "$this$showNotificationAndSave");
            Intrinsics3.m34267g(context, "context");
            PlusManagerNotificationAssistantImpl.this.m8329x(showNotificationAndSave, this.f7185i, this.f7186j, context);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(NotificationBuilderPackager notificationBuilderPackager, Context context) {
            m8343a(notificationBuilderPackager, context);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: N0.j$p */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lj1/c;", "Lcom/adguard/android/storage/PromoNotification;", "it", "Le7/E;", "a", "(Lj1/c;Lcom/adguard/android/storage/PromoNotification;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class p extends Lambda implements Function2<UiSettingsManager, PromoNotification, Unit> {

        /* JADX INFO: renamed from: e */
        public static final p f7187e = new p();

        public p() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m8344a(UiSettingsManager showNotificationAndSave, PromoNotification it) {
            Intrinsics3.m34267g(showNotificationAndSave, "$this$showNotificationAndSave");
            Intrinsics3.m34267g(it, "it");
            showNotificationAndSave.mo32978S(it);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(UiSettingsManager uiSettingsManager, PromoNotification promoNotification) {
            m8344a(uiSettingsManager, promoNotification);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: N0.j$q */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class q extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f7189i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(int i10) {
            super(0);
            this.f7189i = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PlusManagerNotificationAssistantImpl.this.promoNotificationIds.remove(Integer.valueOf(this.f7189i));
            PlusManagerNotificationAssistantImpl.this.trialExpirationNotificationIds.remove(Integer.valueOf(this.f7189i));
            PlusManagerNotificationAssistantImpl.this.licenseExpirationNotificationIds.remove(Integer.valueOf(this.f7189i));
        }
    }

    /* JADX INFO: renamed from: N0.j$r */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class r extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ PlusState f7190e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PlusManagerNotificationAssistantImpl f7191i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(PlusState plusState, PlusManagerNotificationAssistantImpl plusManagerNotificationAssistantImpl) {
            super(0);
            this.f7190e = plusState;
            this.f7191i = plusManagerNotificationAssistantImpl;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PlusManagerNotificationAssistantImpl.f7157k.debug("Request 'process plus state' received");
            PlusState plusState = this.f7190e;
            if (plusState instanceof PlusState.Free) {
                this.f7191i.m8315D(((PlusState.Free) plusState).getExtTrialInfo());
                return;
            }
            if (plusState instanceof PlusState.ExpiredTrial) {
                this.f7191i.m8314C((PlusState.ExpiredTrial) plusState);
                return;
            }
            if (plusState instanceof PlusState.ExpiredLicense) {
                this.f7191i.m8313B();
                return;
            }
            if (plusState instanceof PlusState.Trial) {
                this.f7191i.m8317G((PlusState.Trial) plusState);
                return;
            }
            if (plusState instanceof PlusState.PaidLicense) {
                this.f7191i.m8316F((PlusState.PaidLicense) plusState);
                return;
            }
            if ((plusState instanceof PlusState.CachedPaid) || (plusState instanceof PlusState.CachedTrial) || (plusState instanceof PlusState.PastDueSubscription) || (plusState instanceof PlusState.BlockedLicense) || (plusState instanceof PlusState.BlockedTrial) || (plusState instanceof PlusState.a) || (plusState instanceof PlusState.PaidSubscription) || (plusState instanceof PlusState.t)) {
                return;
            }
            boolean z9 = plusState instanceof PlusState.d;
        }
    }

    /* JADX INFO: renamed from: N0.j$s */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LJ4/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Le7/E;", "a", "(LJ4/a;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class s extends Lambda implements Function2<NotificationBuilderPackager, Context, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ LicenseExpirationNotification f7193i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(LicenseExpirationNotification licenseExpirationNotification) {
            super(2);
            this.f7193i = licenseExpirationNotification;
        }

        /* JADX INFO: renamed from: a */
        public final void m8345a(NotificationBuilderPackager showNotificationAndSave, Context context) {
            Intrinsics3.m34267g(showNotificationAndSave, "$this$showNotificationAndSave");
            Intrinsics3.m34267g(context, "context");
            PlusManagerNotificationAssistantImpl.this.m8328w(showNotificationAndSave, this.f7193i, context);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(NotificationBuilderPackager notificationBuilderPackager, Context context) {
            m8345a(notificationBuilderPackager, context);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: N0.j$t */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lj1/c;", "Lz1/j;", "it", "Le7/E;", "a", "(Lj1/c;Lz1/j;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class t extends Lambda implements Function2<UiSettingsManager, LicenseExpirationNotification, Unit> {

        /* JADX INFO: renamed from: e */
        public static final t f7194e = new t();

        public t() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m8346a(UiSettingsManager showNotificationAndSave, LicenseExpirationNotification it) {
            Intrinsics3.m34267g(showNotificationAndSave, "$this$showNotificationAndSave");
            Intrinsics3.m34267g(it, "it");
            showNotificationAndSave.mo33024z2(it);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(UiSettingsManager uiSettingsManager, LicenseExpirationNotification licenseExpirationNotification) {
            m8346a(uiSettingsManager, licenseExpirationNotification);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: N0.j$u */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LJ4/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Le7/E;", "a", "(LJ4/a;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class u extends Lambda implements Function2<NotificationBuilderPackager, Context, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TrialExpirationNotification f7196i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(TrialExpirationNotification trialExpirationNotification) {
            super(2);
            this.f7196i = trialExpirationNotification;
        }

        /* JADX INFO: renamed from: a */
        public final void m8347a(NotificationBuilderPackager showNotificationAndSave, Context context) {
            Intrinsics3.m34267g(showNotificationAndSave, "$this$showNotificationAndSave");
            Intrinsics3.m34267g(context, "context");
            PlusManagerNotificationAssistantImpl.this.m8312A(showNotificationAndSave, this.f7196i, context);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(NotificationBuilderPackager notificationBuilderPackager, Context context) {
            m8347a(notificationBuilderPackager, context);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: N0.j$v */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lj1/c;", "Lz1/r;", "it", "Le7/E;", "a", "(Lj1/c;Lz1/r;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class v extends Lambda implements Function2<UiSettingsManager, TrialExpirationNotification, Unit> {

        /* JADX INFO: renamed from: e */
        public static final v f7197e = new v();

        public v() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m8348a(UiSettingsManager showNotificationAndSave, TrialExpirationNotification it) {
            Intrinsics3.m34267g(showNotificationAndSave, "$this$showNotificationAndSave");
            Intrinsics3.m34267g(it, "it");
            showNotificationAndSave.mo32969K3(it);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(UiSettingsManager uiSettingsManager, TrialExpirationNotification trialExpirationNotification) {
            m8348a(uiSettingsManager, trialExpirationNotification);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: N0.j$w */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "LJ4/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Le7/E;", "a", "(LJ4/a;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class w extends Lambda implements Function2<NotificationBuilderPackager, Context, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function2<NotificationBuilderPackager, Context, Unit> f7198e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public w(Function2<? super NotificationBuilderPackager, ? super Context, Unit> function2) {
            super(2);
            this.f7198e = function2;
        }

        /* JADX INFO: renamed from: a */
        public final void m8349a(NotificationBuilderPackager showNotification, Context context) {
            Intrinsics3.m34267g(showNotification, "$this$showNotification");
            Intrinsics3.m34267g(context, "context");
            this.f7198e.mo40893invoke(showNotification, context);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(NotificationBuilderPackager notificationBuilderPackager, Context context) {
            m8349a(notificationBuilderPackager, context);
            return Unit.f31232a;
        }
    }

    public PlusManagerNotificationAssistantImpl(Context context, NotificationManager notificationManager, UiSettingsManager uiSettingsManager, EventsManager eventsManager, NotificationIntentFactory notificationIntentFactory, Threading threading) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(notificationManager, "notificationManager");
        Intrinsics3.m34267g(uiSettingsManager, "uiSettingsManager");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(notificationIntentFactory, "notificationIntentFactory");
        Intrinsics3.m34267g(threading, "threading");
        this.context = context;
        this.notificationManager = notificationManager;
        this.uiSettingsManager = uiSettingsManager;
        this.eventsManager = eventsManager;
        this.notificationIntentFactory = notificationIntentFactory;
        this.singleThread = threading.mo34954b("plus-manager-notification-assistant");
        this.promoNotificationIds = new HashMap<>();
        this.trialExpirationNotificationIds = new HashMap<>();
        this.licenseExpirationNotificationIds = new HashMap<>();
    }

    /* JADX INFO: renamed from: E */
    public static /* synthetic */ void m8298E(PlusManagerNotificationAssistantImpl plusManagerNotificationAssistantImpl, ExtTrialInfo extTrialInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            extTrialInfo = null;
        }
        plusManagerNotificationAssistantImpl.m8315D(extTrialInfo);
    }

    /* JADX INFO: renamed from: A */
    public final void m8312A(NotificationBuilderPackager notificationBuilderPackager, TrialExpirationNotification trialExpirationNotification, Context context) {
        TrialExpirationPeriod type = trialExpirationNotification.getType();
        int i10 = type == null ? -1 : c.f7169c[type.ordinal()];
        if (i10 != -1) {
            if (i10 == 1) {
                notificationBuilderPackager.getTitle().m29801g(C7996l.f30635xD);
                notificationBuilderPackager.getMessage().m29801g(C7996l.f30592wD);
                this.eventsManager.mo6794c(new EventEntity2(EventName2.NotificationThreeDaysTrialExpiration.getEventName(), EventRefererPage.Background.getTitle()));
            } else if (i10 == 2) {
                notificationBuilderPackager.getTitle().m29801g(C7996l.f30549vD);
                notificationBuilderPackager.getMessage().m29801g(C7996l.f30506uD);
                this.eventsManager.mo6794c(new EventEntity2(EventName2.NotificationOneDayTrialExpiration.getEventName(), EventRefererPage.Background.getTitle()));
            } else if (i10 == 3) {
                notificationBuilderPackager.getTitle().m29801g(C7996l.f30463tD);
                notificationBuilderPackager.getMessage().m29801g(C7996l.f30420sD);
                this.eventsManager.mo6794c(new EventEntity2(EventName2.NotificationTrialExpirationLessThanADay.getEventName(), EventRefererPage.Background.getTitle()));
            } else if (i10 == 4) {
                notificationBuilderPackager.getTitle().m29801g(C7996l.f30377rD);
                notificationBuilderPackager.getMessage().m29801g(C7996l.f30334qD);
                this.eventsManager.mo6794c(new EventEntity2(EventName2.NotificationTrialExpirationExpired.getEventName(), EventRefererPage.Background.getTitle()));
            }
            notificationBuilderPackager.m6850w(C7989e.f27555z);
            Intent intentMo40361b = this.notificationIntentFactory.mo40361b(context, NotificationRoute.AboutLicense);
            if (intentMo40361b != null) {
                notificationBuilderPackager.m6844q(PendingIntentReceiver.Activity, new h(intentMo40361b));
            }
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m8313B() {
        m8322q(b.LicenseExpiration);
        if (!m8318H(this.uiSettingsManager.mo33010q())) {
            f7157k.debug("No needs to show 'license expired' notification because it was shown earlier than 12 hours before");
            return;
        }
        LicenseExpirationPeriod licenseExpirationPeriod = LicenseExpirationPeriod.AlreadyExpired;
        LicenseExpirationNotification licenseExpirationNotificationMo33010q = this.uiSettingsManager.mo33010q();
        if ((licenseExpirationNotificationMo33010q != null ? licenseExpirationNotificationMo33010q.getType() : null) == licenseExpirationPeriod) {
            licenseExpirationPeriod = null;
        }
        if (licenseExpirationPeriod == null) {
            f7157k.debug("No needs to show 'license expired' notification: it has been shown previously");
            m8298E(this, null, 1, null);
        } else {
            f7157k.debug("Showing 'license expired' notification");
            LicenseExpirationNotification licenseExpirationNotification = new LicenseExpirationNotification(licenseExpirationPeriod, System.currentTimeMillis());
            m8320J(licenseExpirationNotification, this.licenseExpirationNotificationIds, new i(licenseExpirationNotification), j.f7178e);
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m8314C(PlusState.ExpiredTrial plusState) {
        m8322q(b.TrialExpiration);
        if (!m8319I(this.uiSettingsManager.mo33017t1())) {
            f7157k.debug("No needs to show 'trial expired' notification because it was shown earlier than 12 hours before");
            return;
        }
        TrialExpirationPeriod trialExpirationPeriod = TrialExpirationPeriod.AlreadyExpired;
        TrialExpirationNotification trialExpirationNotificationMo33017t1 = this.uiSettingsManager.mo33017t1();
        if ((trialExpirationNotificationMo33017t1 != null ? trialExpirationNotificationMo33017t1.getType() : null) == trialExpirationPeriod) {
            trialExpirationPeriod = null;
        }
        if (trialExpirationPeriod == null) {
            f7157k.debug("No needs to show 'trial expired' notification: it has been shown previously");
            return;
        }
        Date expirationDate = plusState.getExpirationDate();
        if (expirationDate == null) {
            f7157k.debug("No needs to show 'trial expired' notification: expiration date is unknown");
            return;
        }
        if (m8326u(System.currentTimeMillis(), expirationDate.getTime()) > 1) {
            f7157k.debug("No needs to show 'trial expired' notification: it's too late");
            m8298E(this, null, 1, null);
        } else {
            f7157k.debug("Showing 'trial expired' notification");
            TrialExpirationNotification trialExpirationNotification = new TrialExpirationNotification(trialExpirationPeriod, System.currentTimeMillis());
            m8320J(trialExpirationNotification, this.trialExpirationNotificationIds, new k(trialExpirationNotification), l.f7181e);
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m8315D(ExtTrialInfo extTrialInfo) {
        m8322q(b.Promo);
        if (this.uiSettingsManager.mo32996d3() == null) {
            this.uiSettingsManager.mo33019u1(new CallToBuyLicenseNotification(System.currentTimeMillis()));
        }
        CallToBuyLicenseNotification callToBuyLicenseNotificationMo32996d3 = this.uiSettingsManager.mo32996d3();
        if (m8326u(System.currentTimeMillis(), callToBuyLicenseNotificationMo32996d3 != null ? callToBuyLicenseNotificationMo32996d3.getTime() : 0L) >= 14) {
            m8320J(new CallToBuyLicenseNotification(System.currentTimeMillis()), this.promoNotificationIds, new m(), n.f7183e);
            return;
        }
        Integer numM8323r = m8323r();
        PromoNotification promoNotificationMo32972M = this.uiSettingsManager.mo32972M();
        int daysAfterInstallation = promoNotificationMo32972M != null ? promoNotificationMo32972M.getDaysAfterInstallation() : 0;
        if (numM8323r != null) {
            PromoNotification promoNotification = (PromoNotification) Countable.a.ofOrNull$default(PromoNotification.INSTANCE, numM8323r.intValue(), null, 2, null);
            if (promoNotification != null) {
                PromoNotification promoNotification2 = daysAfterInstallation < promoNotification.getDaysAfterInstallation() ? promoNotification : null;
                if (promoNotification2 != null) {
                    f7157k.debug("Showing 'promo' notification since " + numM8323r + " days after installation");
                    m8320J(promoNotification2, this.promoNotificationIds, new o(promoNotification2, extTrialInfo), p.f7187e);
                    return;
                }
            }
        }
        f7157k.debug("No needs to show 'promo' notification: days after installation=" + numM8323r + ", the last shown notification days=" + daysAfterInstallation);
    }

    /* JADX INFO: renamed from: F */
    public final void m8316F(PlusState.PaidLicense plusState) {
        m8322q(b.LicenseExpiration);
        if (!m8318H(this.uiSettingsManager.mo33010q())) {
            f7157k.debug("No needs to show 'license expiration' notification because it was shown earlier than 12 hours before");
            return;
        }
        if (this.uiSettingsManager.mo32996d3() != null) {
            this.uiSettingsManager.mo33019u1(null);
        }
        Integer numM8324s = m8324s(plusState);
        if (numM8324s == null) {
            f7157k.debug("No needs to show 'license expiration' notification: license is lifetime");
            this.uiSettingsManager.mo33024z2(null);
            return;
        }
        int iIntValue = numM8324s.intValue();
        if (numM8324s.intValue() > LicenseExpirationPeriod.TwoWeeksBeforeLicenseExpiration.getCode()) {
            numM8324s = null;
        }
        if (numM8324s == null) {
            f7157k.debug("No needs to show 'license expiration' notification: it's too early, days before expiration=" + m8324s(plusState));
            this.uiSettingsManager.mo33024z2(null);
            return;
        }
        LicenseExpirationPeriod licenseExpirationPeriod = (LicenseExpirationPeriod) Countable.a.ofOrNull$default(LicenseExpirationPeriod.INSTANCE, iIntValue, null, 2, null);
        if (licenseExpirationPeriod == null) {
            f7157k.debug("No needs to show 'license expiration' notification: no license expiration period found for " + iIntValue + " days before expiration");
            return;
        }
        f7157k.debug("Showing 'license expiration' notification " + iIntValue + " days before the license expires");
        LicenseExpirationNotification licenseExpirationNotification = new LicenseExpirationNotification(licenseExpirationPeriod, System.currentTimeMillis());
        m8320J(licenseExpirationNotification, this.licenseExpirationNotificationIds, new s(licenseExpirationNotification), t.f7194e);
    }

    /* JADX INFO: renamed from: G */
    public final void m8317G(PlusState.Trial plusState) {
        m8322q(b.TrialExpiration);
        if (!m8319I(this.uiSettingsManager.mo33017t1())) {
            f7157k.debug("No needs to show 'trial expiration' notification because it was shown earlier than 12 hours before");
            return;
        }
        if (this.uiSettingsManager.mo32996d3() != null) {
            this.uiSettingsManager.mo33019u1(null);
        }
        Integer numM8325t = m8325t(plusState);
        if (numM8325t != null) {
            if (numM8325t.intValue() > TrialExpirationPeriod.ThreeDaysBeforeExpiration.getCode()) {
                numM8325t = null;
            }
            if (numM8325t != null) {
                int iIntValue = numM8325t.intValue();
                TrialExpirationPeriod trialExpirationPeriod = (TrialExpirationPeriod) Countable.a.ofOrNull$default(TrialExpirationPeriod.INSTANCE, iIntValue, null, 2, null);
                if (trialExpirationPeriod == null) {
                    f7157k.debug("No needs to show 'trial expiration' notification: no trial expiration period found for " + iIntValue + " days before expiration");
                    return;
                }
                f7157k.debug("Showing 'trial expiration' notification " + iIntValue + " days before the trial expires");
                TrialExpirationNotification trialExpirationNotification = new TrialExpirationNotification(trialExpirationPeriod, System.currentTimeMillis());
                m8320J(trialExpirationNotification, this.trialExpirationNotificationIds, new u(trialExpirationNotification), v.f7197e);
                return;
            }
        }
        f7157k.debug("No needs to show 'trial expiration' notification: it's too early, days before expiration=" + m8325t(plusState));
    }

    /* JADX INFO: renamed from: H */
    public final boolean m8318H(LicenseExpirationNotification licenseExpirationNotification) {
        return System.currentTimeMillis() - (licenseExpirationNotification != null ? licenseExpirationNotification.getTime() : 0L) > 43200000;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m8319I(TrialExpirationNotification trialExpirationNotification) {
        return System.currentTimeMillis() - (trialExpirationNotification != null ? trialExpirationNotification.getTime() : 0L) > 43200000;
    }

    /* JADX INFO: renamed from: J */
    public final <T> void m8320J(T notification, Map<Integer, NotificationId> notificationIds, Function2<? super NotificationBuilderPackager, ? super Context, Unit> inflater, Function2<? super UiSettingsManager, ? super T, Unit> saver) {
        NotificationId notificationIdM10818b = NotificationManager2.a.m10818b(this.notificationManager, ChannelInfo.License, new w(inflater), null, 4, null);
        notificationIds.put(Integer.valueOf(notificationIdM10818b.getValue()), notificationIdM10818b);
        saver.mo40893invoke(this.uiSettingsManager, notification);
    }

    @Override // p131N0.PlusManagerNotificationAssistant
    /* JADX INFO: renamed from: a */
    public void mo8296a(PlusState plusState) {
        Intrinsics3.m34267g(plusState, "plusState");
        this.singleThread.mo34931d(new r(plusState, this));
    }

    @Override // p131N0.PlusManagerNotificationAssistant
    /* JADX INFO: renamed from: b */
    public void mo8297b(int id) {
        this.singleThread.mo34931d(new q(id));
    }

    /* JADX INFO: renamed from: p */
    public final void m8321p(Map<Integer, NotificationId> map) {
        Iterator<Map.Entry<Integer, NotificationId>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            this.notificationManager.m10791k(it.next().getValue());
        }
        map.clear();
    }

    /* JADX INFO: renamed from: q */
    public final void m8322q(b notificationType) {
        int i10 = c.f7170d[notificationType.ordinal()];
        if (i10 == 1) {
            m8321p(this.licenseExpirationNotificationIds);
            m8321p(this.promoNotificationIds);
        } else {
            if (i10 != 2) {
                return;
            }
            m8321p(this.trialExpirationNotificationIds);
            m8321p(this.promoNotificationIds);
        }
    }

    /* JADX INFO: renamed from: r */
    public final Integer m8323r() {
        PackageInfo packageInfoM11484e = PackageManagerWrapper.f9981a.m11484e(this.context);
        if (packageInfoM11484e == null) {
            return null;
        }
        return Integer.valueOf(m8326u(System.currentTimeMillis(), packageInfoM11484e.firstInstallTime));
    }

    /* JADX INFO: renamed from: s */
    public final Integer m8324s(PlusState.PaidLicense paidLicense) {
        PlusState.l licenseDuration = paidLicense.getLicenseDuration();
        if ((licenseDuration instanceof PlusState.l.WithNextBillingDate) || (licenseDuration instanceof PlusState.l.a) || (licenseDuration instanceof PlusState.l.b)) {
            return null;
        }
        if (licenseDuration instanceof PlusState.l.WithExpirationDate) {
            return Integer.valueOf(m8326u(((PlusState.l.WithExpirationDate) paidLicense.getLicenseDuration()).getDate().getTime(), System.currentTimeMillis()));
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: t */
    public final Integer m8325t(PlusState.Trial trial) {
        Date expirationDate = trial.getExpirationDate();
        if (expirationDate != null) {
            return Integer.valueOf(m8326u(expirationDate.getTime(), System.currentTimeMillis()));
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    public final int m8326u(long endTime, long startTime) {
        TruncateUnit truncateUnit = TruncateUnit.f6674a;
        return MathJVM.m39426c((truncateUnit.mo7713a(endTime) - truncateUnit.mo7713a(startTime)) / 8.64E7d);
    }

    /* JADX INFO: renamed from: v */
    public final void m8327v(NotificationBuilderPackager notificationBuilderPackager, Context context) {
        Tuples2 tuples2 = (Tuples2) _Collections.m28214l0(CollectionsJVM.m28617f(Collections4.m28627p(new Tuples2(Integer.valueOf(C7996l.f30024j4), Integer.valueOf(C7996l.f29982i4), EventName2.CallToBuyNotificationOne), new Tuples2(Integer.valueOf(C7996l.f30196n4), Integer.valueOf(C7996l.f30153m4), EventName2.CallToBuyNotificationTwo), new Tuples2(Integer.valueOf(C7996l.f30110l4), Integer.valueOf(C7996l.f30067k4), EventName2.CallToBuyNotificationThree), new Tuples2(Integer.valueOf(C7996l.f29939h4), Integer.valueOf(C7996l.f29896g4), EventName2.CallToBuyNotificationFour))));
        notificationBuilderPackager.getTitle().m29801g(((Number) tuples2.m27677d()).intValue());
        notificationBuilderPackager.getMessage().m29801g(((Number) tuples2.m27678e()).intValue());
        this.eventsManager.mo6794c(new EventEntity2(((EventName2) tuples2.m27679f()).getEventName(), EventRefererPage.Background.getTitle()));
        notificationBuilderPackager.m6850w(C7989e.f27555z);
        Intent intentMo40361b = this.notificationIntentFactory.mo40361b(context, NotificationRoute.CallToBuy);
        if (intentMo40361b != null) {
            notificationBuilderPackager.m6844q(PendingIntentReceiver.Activity, new d(intentMo40361b));
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m8328w(NotificationBuilderPackager notificationBuilderPackager, LicenseExpirationNotification licenseExpirationNotification, Context context) {
        LicenseExpirationPeriod type = licenseExpirationNotification.getType();
        int i10 = type == null ? -1 : c.f7168b[type.ordinal()];
        if (i10 != -1) {
            if (i10 == 1) {
                notificationBuilderPackager.getTitle().m29801g(C7996l.f28941Jf);
                notificationBuilderPackager.getMessage().m29801g(C7996l.f28899If);
                this.eventsManager.mo6794c(new EventEntity2(EventName2.NotificationLicenseExpirationTwoWeeks.getEventName(), EventRefererPage.Background.getTitle()));
            } else if (i10 == 2) {
                notificationBuilderPackager.getTitle().m29801g(C7996l.f28857Hf);
                notificationBuilderPackager.getMessage().m29801g(C7996l.f28815Gf);
                this.eventsManager.mo6794c(new EventEntity2(EventName2.NotificationLicenseExpirationOneDayTitle.getEventName(), EventRefererPage.Background.getTitle()));
            } else if (i10 == 3) {
                notificationBuilderPackager.getTitle().m29801g(C7996l.f28772Ff);
                notificationBuilderPackager.getMessage().m29801g(C7996l.f28729Ef);
                this.eventsManager.mo6794c(new EventEntity2(EventName2.NotificationLicenseExpirationLessThanADay.getEventName(), EventRefererPage.Background.getTitle()));
            } else if (i10 == 4) {
                notificationBuilderPackager.getTitle().m29801g(C7996l.f28686Df);
                notificationBuilderPackager.getMessage().m29801g(C7996l.f28643Cf);
                this.eventsManager.mo6794c(new EventEntity2(EventName2.NotificationExpiredLicenseExpiration.getEventName(), EventRefererPage.Background.getTitle()));
            }
            notificationBuilderPackager.m6850w(C7989e.f27555z);
            Intent intentMo40361b = this.notificationIntentFactory.mo40361b(context, NotificationRoute.AboutLicense);
            if (intentMo40361b != null) {
                notificationBuilderPackager.m6844q(PendingIntentReceiver.Activity, new e(intentMo40361b));
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m8329x(NotificationBuilderPackager notificationBuilderPackager, PromoNotification promoNotification, ExtTrialInfo extTrialInfo, Context context) {
        Integer durationInDays;
        boolean zM34262b = extTrialInfo != null ? Intrinsics3.m34262b(extTrialInfo.getAvailable(), Boolean.TRUE) : false;
        Integer num = null;
        if (extTrialInfo != null && (durationInDays = extTrialInfo.getDurationInDays()) != null && durationInDays.intValue() > 0) {
            num = durationInDays;
        }
        if (!zM34262b || num == null) {
            m8331z(notificationBuilderPackager, promoNotification, context);
        } else {
            m8330y(notificationBuilderPackager, promoNotification, context, num.intValue());
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m8330y(NotificationBuilderPackager notificationBuilderPackager, PromoNotification promoNotification, Context context, int i10) {
        notificationBuilderPackager.m6850w(C7989e.f27555z);
        Intent intentMo40361b = this.notificationIntentFactory.mo40361b(context, NotificationRoute.Promo);
        if (intentMo40361b != null) {
            notificationBuilderPackager.m6844q(PendingIntentReceiver.Activity, new f(intentMo40361b));
        }
        int i11 = c.f7167a[promoNotification.ordinal()];
        if (i11 == 1) {
            notificationBuilderPackager.getTitle().m29802h(StringExtensions4.m40389c(context, C7994j.f28516j, i10, 0, Integer.valueOf(i10)));
            notificationBuilderPackager.getMessage().m29801g(C7996l.f30141lt);
            this.eventsManager.mo6794c(new EventEntity2(EventName2.NotificationTrialAvailableOneDay.getEventName(), EventRefererPage.Background.getTitle()));
            return;
        }
        if (i11 == 2) {
            notificationBuilderPackager.getTitle().m29801g(C7996l.f30313pt);
            TextHolder message = notificationBuilderPackager.getMessage();
            String string = context.getString(C7996l.f30270ot, Integer.valueOf(i10));
            Intrinsics3.m34266f(string, "getString(...)");
            message.m29802h(string);
            this.eventsManager.mo6794c(new EventEntity2(EventName2.NotificationTrialAvailableTwoDays.getEventName(), EventRefererPage.Background.getTitle()));
            return;
        }
        if (i11 == 3) {
            notificationBuilderPackager.getTitle().m29801g(C7996l.f30098kt);
            TextHolder message2 = notificationBuilderPackager.getMessage();
            String string2 = context.getString(C7996l.f30055jt, Integer.valueOf(i10));
            Intrinsics3.m34266f(string2, "getString(...)");
            message2.m29802h(string2);
            this.eventsManager.mo6794c(new EventEntity2(EventName2.NotificationTrialAvailableFiveDays.getEventName(), EventRefererPage.Background.getTitle()));
            return;
        }
        if (i11 == 4) {
            notificationBuilderPackager.getTitle().m29801g(C7996l.f29970ht);
            TextHolder message3 = notificationBuilderPackager.getMessage();
            String string3 = context.getString(C7996l.f29927gt, Integer.valueOf(i10));
            Intrinsics3.m34266f(string3, "getString(...)");
            message3.m29802h(string3);
            this.eventsManager.mo6794c(new EventEntity2(EventName2.NotificationTrialAvailableEightDays.getEventName(), EventRefererPage.Background.getTitle()));
            return;
        }
        if (i11 != 5) {
            return;
        }
        notificationBuilderPackager.getTitle().m29801g(C7996l.f30227nt);
        TextHolder message4 = notificationBuilderPackager.getMessage();
        String string4 = context.getString(C7996l.f30184mt, Integer.valueOf(i10));
        Intrinsics3.m34266f(string4, "getString(...)");
        message4.m29802h(string4);
        this.eventsManager.mo6794c(new EventEntity2(EventName2.NotificationTrialAvailableTenDays.getEventName(), EventRefererPage.Background.getTitle()));
    }

    /* JADX INFO: renamed from: z */
    public final void m8331z(NotificationBuilderPackager notificationBuilderPackager, PromoNotification promoNotification, Context context) {
        notificationBuilderPackager.m6850w(C7989e.f27555z);
        Intent intentMo40361b = this.notificationIntentFactory.mo40361b(context, NotificationRoute.Promo);
        if (intentMo40361b != null) {
            notificationBuilderPackager.m6844q(PendingIntentReceiver.Activity, new g(intentMo40361b));
        }
        int i10 = c.f7167a[promoNotification.ordinal()];
        if (i10 == 1) {
            notificationBuilderPackager.getTitle().m29801g(C7996l.f30571vt);
            notificationBuilderPackager.getMessage().m29801g(C7996l.f30528ut);
            this.eventsManager.mo6794c(new EventEntity2(EventName2.NotificationTrialUnavailableOneDay.getEventName(), EventRefererPage.Background.getTitle()));
            return;
        }
        if (i10 == 2) {
            notificationBuilderPackager.getTitle().m29801g(C7996l.f30743zt);
            notificationBuilderPackager.getMessage().m29801g(C7996l.f30700yt);
            this.eventsManager.mo6794c(new EventEntity2(EventName2.NotificationTrialUnavailableTwoDays.getEventName(), EventRefererPage.Background.getTitle()));
            return;
        }
        if (i10 == 3) {
            notificationBuilderPackager.getTitle().m29801g(C7996l.f30485tt);
            notificationBuilderPackager.getMessage().m29801g(C7996l.f30442st);
            this.eventsManager.mo6794c(new EventEntity2(EventName2.NotificationTrialUnavailableFiveDays.getEventName(), EventRefererPage.Background.getTitle()));
        } else if (i10 == 4) {
            notificationBuilderPackager.getTitle().m29801g(C7996l.f30399rt);
            notificationBuilderPackager.getMessage().m29801g(C7996l.f30356qt);
            this.eventsManager.mo6794c(new EventEntity2(EventName2.NotificationTrialUnavailableEightDays.getEventName(), EventRefererPage.Background.getTitle()));
        } else {
            if (i10 != 5) {
                return;
            }
            notificationBuilderPackager.getTitle().m29801g(C7996l.f30657xt);
            notificationBuilderPackager.getMessage().m29801g(C7996l.f30614wt);
            this.eventsManager.mo6794c(new EventEntity2(EventName2.NotificationTrialUnavailableTenDays.getEventName(), EventRefererPage.Background.getTitle()));
        }
    }
}
