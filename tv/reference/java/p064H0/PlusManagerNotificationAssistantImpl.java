package p064H0;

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
import p010B0.ChannelInfo;
import p010B0.NotificationManager;
import p012B2.StringExtensions2;
import p016B6.InterfaceC0107a;
import p034D6.MathJVM;
import p046F0.ExtTrialInfo;
import p068H4.TruncateUnit;
import p085J3.NotificationBuilderPackager;
import p094K3.PendingIntentPackager;
import p094K3.PendingIntentReceiver;
import p111M2.EventEntity;
import p111M2.EventsManager;
import p146Q1.NotificationIntentFactory;
import p146Q1.NotificationRoute;
import p201W2.PackageManagerWrapper;
import p281d1.UiSettingsManager;
import p289e.C5309d;
import p289e.C5313h;
import p289e.C5315j;
import p294e4.TextHolder;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Tuples2;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p386n6._Collections;
import p391o1.CallToBuyLicenseNotification;
import p391o1.LicenseExpirationNotification;
import p391o1.TrialExpirationNotification;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p444t4.Countable;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p479x.EventName;
import p479x.EventRefererPage;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p512P3.NotificationId;
import p512P3.NotificationManager2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: H0.h, reason: use source file name */
/* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 p2\u00020\u0001:\u0002YVB7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 Je\u0010+\u001a\u00020\u0012\"\u0004\b\u0000\u0010!2\u0006\u0010\"\u001a\u00028\u00002\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0#2\u0018\u0010)\u001a\u0014\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00120'2\u0018\u0010*\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00120'H\u0002¢\u0006\u0004\b+\u0010,J\u0019\u00100\u001a\u00020/2\b\u0010.\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0004\b0\u00101J\u0019\u00104\u001a\u00020/2\b\u00103\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0004\b4\u00105J\u0011\u00106\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b6\u00107J\u001f\u0010;\u001a\u00020$2\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u000208H\u0002¢\u0006\u0004\b;\u0010<J\u0015\u0010=\u001a\u0004\u0018\u00010$*\u00020\u0019H\u0002¢\u0006\u0004\b=\u0010>J\u0015\u0010?\u001a\u0004\u0018\u00010$*\u00020\u0015H\u0002¢\u0006\u0004\b?\u0010@J-\u0010B\u001a\u00020\u0012*\u00020(2\u0006\u0010\"\u001a\u00020A2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\bB\u0010CJ#\u0010D\u001a\u00020\u0012*\u00020(2\u0006\u0010\"\u001a\u00020A2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\bD\u0010EJ+\u0010G\u001a\u00020\u0012*\u00020(2\u0006\u0010\"\u001a\u00020A2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010F\u001a\u00020$H\u0002¢\u0006\u0004\bG\u0010HJ#\u0010I\u001a\u00020\u0012*\u00020(2\u0006\u0010\"\u001a\u00020-2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\bI\u0010JJ#\u0010K\u001a\u00020\u0012*\u00020(2\u0006\u0010\"\u001a\u0002022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\bK\u0010LJ\u001b\u0010M\u001a\u00020\u0012*\u00020(2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\bM\u0010NJ\u0017\u0010Q\u001a\u00020\u00122\u0006\u0010P\u001a\u00020OH\u0002¢\u0006\u0004\bQ\u0010RJ\u001f\u0010S\u001a\u00020\u0012*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0#H\u0002¢\u0006\u0004\bS\u0010TJ\u0017\u0010V\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020UH\u0016¢\u0006\u0004\bV\u0010WJ\u0017\u0010Y\u001a\u00020\u00122\u0006\u0010X\u001a\u00020$H\u0016¢\u0006\u0004\bY\u0010ZR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010[R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010\\R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010f\u001a\u00020c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR0\u0010k\u001a\u001e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0gj\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%`h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR0\u0010m\u001a\u001e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0gj\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%`h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010jR0\u0010o\u001a\u001e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0gj\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%`h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010j¨\u0006q"}, m19802d2 = {"LH0/h;", "LH0/g;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LB0/c;", "notificationManager", "Ld1/c;", "uiSettingsManager", "LM2/s;", "eventsManager", "LQ1/h;", "notificationIntentFactory", "Lp2/M;", "threading", "<init>", "(Landroid/content/Context;LB0/c;Ld1/c;LM2/s;LQ1/h;Lp2/M;)V", "LF0/a;", "extTrialInfo", "Lm6/E;", "D", "(LF0/a;)V", "LH0/i$s;", "plusState", "G", "(LH0/i$s;)V", "LH0/i$n;", "F", "(LH0/i$n;)V", "B", "()V", "LH0/i$j;", "C", "(LH0/i$j;)V", "T", "notification", "", "", "LP3/e;", "notificationIds", "Lkotlin/Function2;", "LJ3/a;", "inflater", "saver", "J", "(Ljava/lang/Object;Ljava/util/Map;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "Lo1/j;", "licenseExpirationNotification", "", "H", "(Lo1/j;)Z", "Lo1/r;", "trialExpirationNotification", "I", "(Lo1/r;)Z", "r", "()Ljava/lang/Integer;", "", "endTime", "startTime", "u", "(JJ)I", "s", "(LH0/i$n;)Ljava/lang/Integer;", "t", "(LH0/i$s;)Ljava/lang/Integer;", "Lcom/adguard/android/storage/PromoNotification;", "x", "(LJ3/a;Lcom/adguard/android/storage/PromoNotification;LF0/a;Landroid/content/Context;)V", "z", "(LJ3/a;Lcom/adguard/android/storage/PromoNotification;Landroid/content/Context;)V", "trialDays", "y", "(LJ3/a;Lcom/adguard/android/storage/PromoNotification;Landroid/content/Context;I)V", "w", "(LJ3/a;Lo1/j;Landroid/content/Context;)V", "A", "(LJ3/a;Lo1/r;Landroid/content/Context;)V", "v", "(LJ3/a;Landroid/content/Context;)V", "LH0/h$b;", "notificationType", "q", "(LH0/h$b;)V", "p", "(Ljava/util/Map;)V", "LH0/i;", "b", "(LH0/i;)V", "id", "a", "(I)V", "Landroid/content/Context;", "LB0/c;", "c", "Ld1/c;", DateTokenConverter.CONVERTER_KEY, "LM2/s;", "e", "LQ1/h;", "Lp2/K;", "f", "Lp2/K;", "singleThread", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "g", "Ljava/util/HashMap;", "promoNotificationIds", "h", "trialExpirationNotificationIds", IntegerTokenConverter.CONVERTER_KEY, "licenseExpirationNotificationIds", "j", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class PlusManagerNotificationAssistantImpl implements PlusManagerNotificationAssistant {

    /* JADX INFO: renamed from: k */
    public static final Logger2 f1737k = LoggerFactory.f1319a.m1582b(Reflection.m19809b(PlusManagerNotificationAssistantImpl.class));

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

    /* JADX INFO: renamed from: H0.h$b */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m19802d2 = {"LH0/h$b;", "", "<init>", "(Ljava/lang/String;I)V", "Promo", "TrialExpiration", "LicenseExpiration", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum b {
        Promo,
        TrialExpiration,
        LicenseExpiration;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: H0.h$c */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f1747a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f1748b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f1749c;

        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ int[] f1750d;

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
            f1747a = iArr;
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
            f1748b = iArr2;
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
            f1749c = iArr3;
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
            f1750d = iArr4;
        }
    }

    /* JADX INFO: renamed from: H0.h$d */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LK3/b;", "Landroid/content/Context;", "it", "Lm6/E;", "a", "(LK3/b;Landroid/content/Context;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements Function2<PendingIntentPackager, Context, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Intent f1751e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Intent intent) {
            super(2);
            this.f1751e = intent;
        }

        /* JADX INFO: renamed from: a */
        public final void m2120a(PendingIntentPackager onClick, Context it) {
            Intrinsics.m19859f(onClick, "$this$onClick");
            Intrinsics.m19859f(it, "it");
            onClick.m3319h(this.f1751e);
            onClick.m3318g(134217728);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(PendingIntentPackager pendingIntentPackager, Context context) {
            m2120a(pendingIntentPackager, context);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: H0.h$e */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LK3/b;", "Landroid/content/Context;", "it", "Lm6/E;", "a", "(LK3/b;Landroid/content/Context;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements Function2<PendingIntentPackager, Context, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Intent f1752e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Intent intent) {
            super(2);
            this.f1752e = intent;
        }

        /* JADX INFO: renamed from: a */
        public final void m2121a(PendingIntentPackager onClick, Context it) {
            Intrinsics.m19859f(onClick, "$this$onClick");
            Intrinsics.m19859f(it, "it");
            onClick.m3319h(this.f1752e);
            onClick.m3318g(134217728);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(PendingIntentPackager pendingIntentPackager, Context context) {
            m2121a(pendingIntentPackager, context);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: H0.h$f */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LK3/b;", "Landroid/content/Context;", "it", "Lm6/E;", "a", "(LK3/b;Landroid/content/Context;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements Function2<PendingIntentPackager, Context, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Intent f1753e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Intent intent) {
            super(2);
            this.f1753e = intent;
        }

        /* JADX INFO: renamed from: a */
        public final void m2122a(PendingIntentPackager onClick, Context it) {
            Intrinsics.m19859f(onClick, "$this$onClick");
            Intrinsics.m19859f(it, "it");
            onClick.m3319h(this.f1753e);
            onClick.m3318g(134217728);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(PendingIntentPackager pendingIntentPackager, Context context) {
            m2122a(pendingIntentPackager, context);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: H0.h$g */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LK3/b;", "Landroid/content/Context;", "it", "Lm6/E;", "a", "(LK3/b;Landroid/content/Context;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements Function2<PendingIntentPackager, Context, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Intent f1754e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Intent intent) {
            super(2);
            this.f1754e = intent;
        }

        /* JADX INFO: renamed from: a */
        public final void m2123a(PendingIntentPackager onClick, Context it) {
            Intrinsics.m19859f(onClick, "$this$onClick");
            Intrinsics.m19859f(it, "it");
            onClick.m3319h(this.f1754e);
            onClick.m3318g(134217728);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(PendingIntentPackager pendingIntentPackager, Context context) {
            m2123a(pendingIntentPackager, context);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: H0.h$h */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LK3/b;", "Landroid/content/Context;", "it", "Lm6/E;", "a", "(LK3/b;Landroid/content/Context;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class h extends Lambda implements Function2<PendingIntentPackager, Context, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Intent f1755e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Intent intent) {
            super(2);
            this.f1755e = intent;
        }

        /* JADX INFO: renamed from: a */
        public final void m2124a(PendingIntentPackager onClick, Context it) {
            Intrinsics.m19859f(onClick, "$this$onClick");
            Intrinsics.m19859f(it, "it");
            onClick.m3319h(this.f1755e);
            onClick.m3318g(134217728);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(PendingIntentPackager pendingIntentPackager, Context context) {
            m2124a(pendingIntentPackager, context);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: H0.h$i */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LJ3/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lm6/E;", "a", "(LJ3/a;Landroid/content/Context;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class i extends Lambda implements Function2<NotificationBuilderPackager, Context, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ LicenseExpirationNotification f1757i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(LicenseExpirationNotification licenseExpirationNotification) {
            super(2);
            this.f1757i = licenseExpirationNotification;
        }

        /* JADX INFO: renamed from: a */
        public final void m2125a(NotificationBuilderPackager showNotificationAndSave, Context context) {
            Intrinsics.m19859f(showNotificationAndSave, "$this$showNotificationAndSave");
            Intrinsics.m19859f(context, "context");
            PlusManagerNotificationAssistantImpl.this.m2116w(showNotificationAndSave, this.f1757i, context);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(NotificationBuilderPackager notificationBuilderPackager, Context context) {
            m2125a(notificationBuilderPackager, context);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: H0.h$j */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Ld1/c;", "Lo1/j;", "it", "Lm6/E;", "a", "(Ld1/c;Lo1/j;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class j extends Lambda implements Function2<UiSettingsManager, LicenseExpirationNotification, Unit> {

        /* JADX INFO: renamed from: e */
        public static final j f1758e = new j();

        public j() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m2126a(UiSettingsManager showNotificationAndSave, LicenseExpirationNotification it) {
            Intrinsics.m19859f(showNotificationAndSave, "$this$showNotificationAndSave");
            Intrinsics.m19859f(it, "it");
            showNotificationAndSave.mo14281q(it);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(UiSettingsManager uiSettingsManager, LicenseExpirationNotification licenseExpirationNotification) {
            m2126a(uiSettingsManager, licenseExpirationNotification);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: H0.h$k */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LJ3/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lm6/E;", "a", "(LJ3/a;Landroid/content/Context;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class k extends Lambda implements Function2<NotificationBuilderPackager, Context, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TrialExpirationNotification f1760i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(TrialExpirationNotification trialExpirationNotification) {
            super(2);
            this.f1760i = trialExpirationNotification;
        }

        /* JADX INFO: renamed from: a */
        public final void m2127a(NotificationBuilderPackager showNotificationAndSave, Context context) {
            Intrinsics.m19859f(showNotificationAndSave, "$this$showNotificationAndSave");
            Intrinsics.m19859f(context, "context");
            PlusManagerNotificationAssistantImpl.this.m2100A(showNotificationAndSave, this.f1760i, context);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(NotificationBuilderPackager notificationBuilderPackager, Context context) {
            m2127a(notificationBuilderPackager, context);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: H0.h$l */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Ld1/c;", "Lo1/r;", "it", "Lm6/E;", "a", "(Ld1/c;Lo1/r;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class l extends Lambda implements Function2<UiSettingsManager, TrialExpirationNotification, Unit> {

        /* JADX INFO: renamed from: e */
        public static final l f1761e = new l();

        public l() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m2128a(UiSettingsManager showNotificationAndSave, TrialExpirationNotification it) {
            Intrinsics.m19859f(showNotificationAndSave, "$this$showNotificationAndSave");
            Intrinsics.m19859f(it, "it");
            showNotificationAndSave.mo14276Z(it);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(UiSettingsManager uiSettingsManager, TrialExpirationNotification trialExpirationNotification) {
            m2128a(uiSettingsManager, trialExpirationNotification);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: H0.h$m */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LJ3/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lm6/E;", "a", "(LJ3/a;Landroid/content/Context;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class m extends Lambda implements Function2<NotificationBuilderPackager, Context, Unit> {
        public m() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m2129a(NotificationBuilderPackager showNotificationAndSave, Context context) {
            Intrinsics.m19859f(showNotificationAndSave, "$this$showNotificationAndSave");
            Intrinsics.m19859f(context, "context");
            PlusManagerNotificationAssistantImpl.this.m2115v(showNotificationAndSave, context);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(NotificationBuilderPackager notificationBuilderPackager, Context context) {
            m2129a(notificationBuilderPackager, context);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: H0.h$n */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Ld1/c;", "Lo1/b;", "it", "Lm6/E;", "a", "(Ld1/c;Lo1/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class n extends Lambda implements Function2<UiSettingsManager, CallToBuyLicenseNotification, Unit> {

        /* JADX INFO: renamed from: e */
        public static final n f1763e = new n();

        public n() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m2130a(UiSettingsManager showNotificationAndSave, CallToBuyLicenseNotification it) {
            Intrinsics.m19859f(showNotificationAndSave, "$this$showNotificationAndSave");
            Intrinsics.m19859f(it, "it");
            showNotificationAndSave.mo14282z(it);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(UiSettingsManager uiSettingsManager, CallToBuyLicenseNotification callToBuyLicenseNotification) {
            m2130a(uiSettingsManager, callToBuyLicenseNotification);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: H0.h$o */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LJ3/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lm6/E;", "a", "(LJ3/a;Landroid/content/Context;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class o extends Lambda implements Function2<NotificationBuilderPackager, Context, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PromoNotification f1765i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ExtTrialInfo f1766j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(PromoNotification promoNotification, ExtTrialInfo extTrialInfo) {
            super(2);
            this.f1765i = promoNotification;
            this.f1766j = extTrialInfo;
        }

        /* JADX INFO: renamed from: a */
        public final void m2131a(NotificationBuilderPackager showNotificationAndSave, Context context) {
            Intrinsics.m19859f(showNotificationAndSave, "$this$showNotificationAndSave");
            Intrinsics.m19859f(context, "context");
            PlusManagerNotificationAssistantImpl.this.m2117x(showNotificationAndSave, this.f1765i, this.f1766j, context);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(NotificationBuilderPackager notificationBuilderPackager, Context context) {
            m2131a(notificationBuilderPackager, context);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: H0.h$p */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Ld1/c;", "Lcom/adguard/android/storage/PromoNotification;", "it", "Lm6/E;", "a", "(Ld1/c;Lcom/adguard/android/storage/PromoNotification;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class p extends Lambda implements Function2<UiSettingsManager, PromoNotification, Unit> {

        /* JADX INFO: renamed from: e */
        public static final p f1767e = new p();

        public p() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m2132a(UiSettingsManager showNotificationAndSave, PromoNotification it) {
            Intrinsics.m19859f(showNotificationAndSave, "$this$showNotificationAndSave");
            Intrinsics.m19859f(it, "it");
            showNotificationAndSave.mo14280o(it);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(UiSettingsManager uiSettingsManager, PromoNotification promoNotification) {
            m2132a(uiSettingsManager, promoNotification);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: H0.h$q */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class q extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f1769i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(int i9) {
            super(0);
            this.f1769i = i9;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PlusManagerNotificationAssistantImpl.this.promoNotificationIds.remove(Integer.valueOf(this.f1769i));
            PlusManagerNotificationAssistantImpl.this.trialExpirationNotificationIds.remove(Integer.valueOf(this.f1769i));
            PlusManagerNotificationAssistantImpl.this.licenseExpirationNotificationIds.remove(Integer.valueOf(this.f1769i));
        }
    }

    /* JADX INFO: renamed from: H0.h$r */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class r extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ PlusState f1770e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PlusManagerNotificationAssistantImpl f1771i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(PlusState plusState, PlusManagerNotificationAssistantImpl plusManagerNotificationAssistantImpl) {
            super(0);
            this.f1770e = plusState;
            this.f1771i = plusManagerNotificationAssistantImpl;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PlusManagerNotificationAssistantImpl.f1737k.debug("Request 'process plus state' received");
            PlusState plusState = this.f1770e;
            if (plusState instanceof PlusState.Free) {
                this.f1771i.m2103D(((PlusState.Free) plusState).getExtTrialInfo());
                return;
            }
            if (plusState instanceof PlusState.ExpiredTrial) {
                this.f1771i.m2102C((PlusState.ExpiredTrial) plusState);
                return;
            }
            if (plusState instanceof PlusState.ExpiredLicense) {
                this.f1771i.m2101B();
                return;
            }
            if (plusState instanceof PlusState.Trial) {
                this.f1771i.m2105G((PlusState.Trial) plusState);
                return;
            }
            if (plusState instanceof PlusState.PaidLicense) {
                this.f1771i.m2104F((PlusState.PaidLicense) plusState);
                return;
            }
            if ((plusState instanceof PlusState.CachedPaid) || (plusState instanceof PlusState.CachedTrial) || (plusState instanceof PlusState.PastDueSubscription) || (plusState instanceof PlusState.BlockedLicense) || (plusState instanceof PlusState.BlockedTrial) || (plusState instanceof PlusState.a) || (plusState instanceof PlusState.PaidSubscription) || (plusState instanceof PlusState.t)) {
                return;
            }
            boolean z9 = plusState instanceof PlusState.d;
        }
    }

    /* JADX INFO: renamed from: H0.h$s */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LJ3/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lm6/E;", "a", "(LJ3/a;Landroid/content/Context;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class s extends Lambda implements Function2<NotificationBuilderPackager, Context, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ LicenseExpirationNotification f1773i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(LicenseExpirationNotification licenseExpirationNotification) {
            super(2);
            this.f1773i = licenseExpirationNotification;
        }

        /* JADX INFO: renamed from: a */
        public final void m2133a(NotificationBuilderPackager showNotificationAndSave, Context context) {
            Intrinsics.m19859f(showNotificationAndSave, "$this$showNotificationAndSave");
            Intrinsics.m19859f(context, "context");
            PlusManagerNotificationAssistantImpl.this.m2116w(showNotificationAndSave, this.f1773i, context);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(NotificationBuilderPackager notificationBuilderPackager, Context context) {
            m2133a(notificationBuilderPackager, context);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: H0.h$t */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Ld1/c;", "Lo1/j;", "it", "Lm6/E;", "a", "(Ld1/c;Lo1/j;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class t extends Lambda implements Function2<UiSettingsManager, LicenseExpirationNotification, Unit> {

        /* JADX INFO: renamed from: e */
        public static final t f1774e = new t();

        public t() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m2134a(UiSettingsManager showNotificationAndSave, LicenseExpirationNotification it) {
            Intrinsics.m19859f(showNotificationAndSave, "$this$showNotificationAndSave");
            Intrinsics.m19859f(it, "it");
            showNotificationAndSave.mo14281q(it);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(UiSettingsManager uiSettingsManager, LicenseExpirationNotification licenseExpirationNotification) {
            m2134a(uiSettingsManager, licenseExpirationNotification);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: H0.h$u */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LJ3/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lm6/E;", "a", "(LJ3/a;Landroid/content/Context;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class u extends Lambda implements Function2<NotificationBuilderPackager, Context, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TrialExpirationNotification f1776i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(TrialExpirationNotification trialExpirationNotification) {
            super(2);
            this.f1776i = trialExpirationNotification;
        }

        /* JADX INFO: renamed from: a */
        public final void m2135a(NotificationBuilderPackager showNotificationAndSave, Context context) {
            Intrinsics.m19859f(showNotificationAndSave, "$this$showNotificationAndSave");
            Intrinsics.m19859f(context, "context");
            PlusManagerNotificationAssistantImpl.this.m2100A(showNotificationAndSave, this.f1776i, context);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(NotificationBuilderPackager notificationBuilderPackager, Context context) {
            m2135a(notificationBuilderPackager, context);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: H0.h$v */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Ld1/c;", "Lo1/r;", "it", "Lm6/E;", "a", "(Ld1/c;Lo1/r;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class v extends Lambda implements Function2<UiSettingsManager, TrialExpirationNotification, Unit> {

        /* JADX INFO: renamed from: e */
        public static final v f1777e = new v();

        public v() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m2136a(UiSettingsManager showNotificationAndSave, TrialExpirationNotification it) {
            Intrinsics.m19859f(showNotificationAndSave, "$this$showNotificationAndSave");
            Intrinsics.m19859f(it, "it");
            showNotificationAndSave.mo14276Z(it);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(UiSettingsManager uiSettingsManager, TrialExpirationNotification trialExpirationNotification) {
            m2136a(uiSettingsManager, trialExpirationNotification);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: H0.h$w */
    /* JADX INFO: compiled from: PlusManagerNotificationAssistantImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"T", "LJ3/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lm6/E;", "a", "(LJ3/a;Landroid/content/Context;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class w extends Lambda implements Function2<NotificationBuilderPackager, Context, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function2<NotificationBuilderPackager, Context, Unit> f1778e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public w(Function2<? super NotificationBuilderPackager, ? super Context, Unit> function2) {
            super(2);
            this.f1778e = function2;
        }

        /* JADX INFO: renamed from: a */
        public final void m2137a(NotificationBuilderPackager showNotification, Context context) {
            Intrinsics.m19859f(showNotification, "$this$showNotification");
            Intrinsics.m19859f(context, "context");
            this.f1778e.mo26418invoke(showNotification, context);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(NotificationBuilderPackager notificationBuilderPackager, Context context) {
            m2137a(notificationBuilderPackager, context);
            return Unit.f18551a;
        }
    }

    public PlusManagerNotificationAssistantImpl(Context context, NotificationManager notificationManager, UiSettingsManager uiSettingsManager, EventsManager eventsManager, NotificationIntentFactory notificationIntentFactory, Threading threading) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(notificationManager, "notificationManager");
        Intrinsics.m19859f(uiSettingsManager, "uiSettingsManager");
        Intrinsics.m19859f(eventsManager, "eventsManager");
        Intrinsics.m19859f(notificationIntentFactory, "notificationIntentFactory");
        Intrinsics.m19859f(threading, "threading");
        this.context = context;
        this.notificationManager = notificationManager;
        this.uiSettingsManager = uiSettingsManager;
        this.eventsManager = eventsManager;
        this.notificationIntentFactory = notificationIntentFactory;
        this.singleThread = threading.mo22973b("plus-manager-notification-assistant");
        this.promoNotificationIds = new HashMap<>();
        this.trialExpirationNotificationIds = new HashMap<>();
        this.licenseExpirationNotificationIds = new HashMap<>();
    }

    /* JADX INFO: renamed from: E */
    public static /* synthetic */ void m2086E(PlusManagerNotificationAssistantImpl plusManagerNotificationAssistantImpl, ExtTrialInfo extTrialInfo, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            extTrialInfo = null;
        }
        plusManagerNotificationAssistantImpl.m2103D(extTrialInfo);
    }

    /* JADX INFO: renamed from: A */
    public final void m2100A(NotificationBuilderPackager notificationBuilderPackager, TrialExpirationNotification trialExpirationNotification, Context context) {
        TrialExpirationPeriod type = trialExpirationNotification.getType();
        int i9 = type == null ? -1 : c.f1749c[type.ordinal()];
        if (i9 != -1) {
            if (i9 == 1) {
                notificationBuilderPackager.getTitle().m14501f(C5315j.f12670b2);
                notificationBuilderPackager.getMessage().m14501f(C5315j.f12664a2);
                this.eventsManager.mo4042b(new EventEntity(EventName.NotificationThreeDaysTrialExpiration.getEventName(), EventRefererPage.Background.getTitle()));
            } else if (i9 == 2) {
                notificationBuilderPackager.getTitle().m14501f(C5315j.f12658Z1);
                notificationBuilderPackager.getMessage().m14501f(C5315j.f12653Y1);
                this.eventsManager.mo4042b(new EventEntity(EventName.NotificationOneDayTrialExpiration.getEventName(), EventRefererPage.Background.getTitle()));
            } else if (i9 == 3) {
                notificationBuilderPackager.getTitle().m14501f(C5315j.f12648X1);
                notificationBuilderPackager.getMessage().m14501f(C5315j.f12643W1);
                this.eventsManager.mo4042b(new EventEntity(EventName.NotificationTrialExpirationLessThanADay.getEventName(), EventRefererPage.Background.getTitle()));
            } else if (i9 == 4) {
                notificationBuilderPackager.getTitle().m14501f(C5315j.f12638V1);
                notificationBuilderPackager.getMessage().m14501f(C5315j.f12633U1);
                this.eventsManager.mo4042b(new EventEntity(EventName.NotificationTrialExpirationExpired.getEventName(), EventRefererPage.Background.getTitle()));
            }
            notificationBuilderPackager.m2941w(C5309d.f12208b);
            Intent intentMo5369b = this.notificationIntentFactory.mo5369b(context, NotificationRoute.AboutLicense);
            if (intentMo5369b != null) {
                notificationBuilderPackager.m2935q(PendingIntentReceiver.Activity, new h(intentMo5369b));
            }
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m2101B() {
        m2110q(b.LicenseExpiration);
        if (!m2106H(this.uiSettingsManager.mo14278i())) {
            f1737k.debug("No needs to show 'license expired' notification because it was shown earlier than 12 hours before");
            return;
        }
        LicenseExpirationPeriod licenseExpirationPeriod = LicenseExpirationPeriod.AlreadyExpired;
        LicenseExpirationNotification licenseExpirationNotificationMo14278i = this.uiSettingsManager.mo14278i();
        if ((licenseExpirationNotificationMo14278i != null ? licenseExpirationNotificationMo14278i.getType() : null) == licenseExpirationPeriod) {
            licenseExpirationPeriod = null;
        }
        if (licenseExpirationPeriod == null) {
            f1737k.debug("No needs to show 'license expired' notification: it has been shown previously");
            m2086E(this, null, 1, null);
        } else {
            f1737k.debug("Showing 'license expired' notification");
            LicenseExpirationNotification licenseExpirationNotification = new LicenseExpirationNotification(licenseExpirationPeriod, System.currentTimeMillis());
            m2108J(licenseExpirationNotification, this.licenseExpirationNotificationIds, new i(licenseExpirationNotification), j.f1758e);
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m2102C(PlusState.ExpiredTrial plusState) {
        m2110q(b.TrialExpiration);
        if (!m2107I(this.uiSettingsManager.mo14275G())) {
            f1737k.debug("No needs to show 'trial expired' notification because it was shown earlier than 12 hours before");
            return;
        }
        TrialExpirationPeriod trialExpirationPeriod = TrialExpirationPeriod.AlreadyExpired;
        TrialExpirationNotification trialExpirationNotificationMo14275G = this.uiSettingsManager.mo14275G();
        if ((trialExpirationNotificationMo14275G != null ? trialExpirationNotificationMo14275G.getType() : null) == trialExpirationPeriod) {
            trialExpirationPeriod = null;
        }
        if (trialExpirationPeriod == null) {
            f1737k.debug("No needs to show 'trial expired' notification: it has been shown previously");
            return;
        }
        Date expirationDate = plusState.getExpirationDate();
        if (expirationDate == null) {
            f1737k.debug("No needs to show 'trial expired' notification: expiration date is unknown");
            return;
        }
        if (m2114u(System.currentTimeMillis(), expirationDate.getTime()) > 1) {
            f1737k.debug("No needs to show 'trial expired' notification: it's too late");
            m2086E(this, null, 1, null);
        } else {
            f1737k.debug("Showing 'trial expired' notification");
            TrialExpirationNotification trialExpirationNotification = new TrialExpirationNotification(trialExpirationPeriod, System.currentTimeMillis());
            m2108J(trialExpirationNotification, this.trialExpirationNotificationIds, new k(trialExpirationNotification), l.f1761e);
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m2103D(ExtTrialInfo extTrialInfo) {
        m2110q(b.Promo);
        if (this.uiSettingsManager.mo14277h0() == null) {
            this.uiSettingsManager.mo14282z(new CallToBuyLicenseNotification(System.currentTimeMillis()));
        }
        CallToBuyLicenseNotification callToBuyLicenseNotificationMo14277h0 = this.uiSettingsManager.mo14277h0();
        if (m2114u(System.currentTimeMillis(), callToBuyLicenseNotificationMo14277h0 != null ? callToBuyLicenseNotificationMo14277h0.getTime() : 0L) >= 14) {
            m2108J(new CallToBuyLicenseNotification(System.currentTimeMillis()), this.promoNotificationIds, new m(), n.f1763e);
            return;
        }
        Integer numM2111r = m2111r();
        PromoNotification promoNotificationMo14279l = this.uiSettingsManager.mo14279l();
        int daysAfterInstallation = promoNotificationMo14279l != null ? promoNotificationMo14279l.getDaysAfterInstallation() : 0;
        if (numM2111r != null) {
            PromoNotification promoNotification = (PromoNotification) Countable.a.ofOrNull$default(PromoNotification.INSTANCE, numM2111r.intValue(), null, 2, null);
            if (promoNotification != null) {
                PromoNotification promoNotification2 = daysAfterInstallation < promoNotification.getDaysAfterInstallation() ? promoNotification : null;
                if (promoNotification2 != null) {
                    f1737k.debug("Showing 'promo' notification since " + numM2111r + " days after installation");
                    m2108J(promoNotification2, this.promoNotificationIds, new o(promoNotification2, extTrialInfo), p.f1767e);
                    return;
                }
            }
        }
        f1737k.debug("No needs to show 'promo' notification: days after installation=" + numM2111r + ", the last shown notification days=" + daysAfterInstallation);
    }

    /* JADX INFO: renamed from: F */
    public final void m2104F(PlusState.PaidLicense plusState) {
        m2110q(b.LicenseExpiration);
        if (!m2106H(this.uiSettingsManager.mo14278i())) {
            f1737k.debug("No needs to show 'license expiration' notification because it was shown earlier than 12 hours before");
            return;
        }
        if (this.uiSettingsManager.mo14277h0() != null) {
            this.uiSettingsManager.mo14282z(null);
        }
        Integer numM2112s = m2112s(plusState);
        if (numM2112s == null) {
            f1737k.debug("No needs to show 'license expiration' notification: license is lifetime");
            this.uiSettingsManager.mo14281q(null);
            return;
        }
        int iIntValue = numM2112s.intValue();
        if (numM2112s.intValue() > LicenseExpirationPeriod.TwoWeeksBeforeLicenseExpiration.getCode()) {
            numM2112s = null;
        }
        if (numM2112s == null) {
            f1737k.debug("No needs to show 'license expiration' notification: it's too early, days before expiration=" + m2112s(plusState));
            this.uiSettingsManager.mo14281q(null);
            return;
        }
        LicenseExpirationPeriod licenseExpirationPeriod = (LicenseExpirationPeriod) Countable.a.ofOrNull$default(LicenseExpirationPeriod.INSTANCE, iIntValue, null, 2, null);
        if (licenseExpirationPeriod == null) {
            f1737k.debug("No needs to show 'license expiration' notification: no license expiration period found for " + iIntValue + " days before expiration");
            return;
        }
        f1737k.debug("Showing 'license expiration' notification " + iIntValue + " days before the license expires");
        LicenseExpirationNotification licenseExpirationNotification = new LicenseExpirationNotification(licenseExpirationPeriod, System.currentTimeMillis());
        m2108J(licenseExpirationNotification, this.licenseExpirationNotificationIds, new s(licenseExpirationNotification), t.f1774e);
    }

    /* JADX INFO: renamed from: G */
    public final void m2105G(PlusState.Trial plusState) {
        m2110q(b.TrialExpiration);
        if (!m2107I(this.uiSettingsManager.mo14275G())) {
            f1737k.debug("No needs to show 'trial expiration' notification because it was shown earlier than 12 hours before");
            return;
        }
        if (this.uiSettingsManager.mo14277h0() != null) {
            this.uiSettingsManager.mo14282z(null);
        }
        Integer numM2113t = m2113t(plusState);
        if (numM2113t != null) {
            if (numM2113t.intValue() > TrialExpirationPeriod.ThreeDaysBeforeExpiration.getCode()) {
                numM2113t = null;
            }
            if (numM2113t != null) {
                int iIntValue = numM2113t.intValue();
                TrialExpirationPeriod trialExpirationPeriod = (TrialExpirationPeriod) Countable.a.ofOrNull$default(TrialExpirationPeriod.INSTANCE, iIntValue, null, 2, null);
                if (trialExpirationPeriod == null) {
                    f1737k.debug("No needs to show 'trial expiration' notification: no trial expiration period found for " + iIntValue + " days before expiration");
                    return;
                }
                f1737k.debug("Showing 'trial expiration' notification " + iIntValue + " days before the trial expires");
                TrialExpirationNotification trialExpirationNotification = new TrialExpirationNotification(trialExpirationPeriod, System.currentTimeMillis());
                m2108J(trialExpirationNotification, this.trialExpirationNotificationIds, new u(trialExpirationNotification), v.f1777e);
                return;
            }
        }
        f1737k.debug("No needs to show 'trial expiration' notification: it's too early, days before expiration=" + m2113t(plusState));
    }

    /* JADX INFO: renamed from: H */
    public final boolean m2106H(LicenseExpirationNotification licenseExpirationNotification) {
        return System.currentTimeMillis() - (licenseExpirationNotification != null ? licenseExpirationNotification.getTime() : 0L) > 43200000;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m2107I(TrialExpirationNotification trialExpirationNotification) {
        return System.currentTimeMillis() - (trialExpirationNotification != null ? trialExpirationNotification.getTime() : 0L) > 43200000;
    }

    /* JADX INFO: renamed from: J */
    public final <T> void m2108J(T notification, Map<Integer, NotificationId> notificationIds, Function2<? super NotificationBuilderPackager, ? super Context, Unit> inflater, Function2<? super UiSettingsManager, ? super T, Unit> saver) {
        NotificationId notificationIdM5122b = NotificationManager2.a.m5122b(this.notificationManager, ChannelInfo.License, new w(inflater), null, 4, null);
        notificationIds.put(Integer.valueOf(notificationIdM5122b.getValue()), notificationIdM5122b);
        saver.mo26418invoke(this.uiSettingsManager, notification);
    }

    @Override // p064H0.PlusManagerNotificationAssistant
    /* JADX INFO: renamed from: a */
    public void mo2084a(int id) {
        this.singleThread.mo22949a(new q(id));
    }

    @Override // p064H0.PlusManagerNotificationAssistant
    /* JADX INFO: renamed from: b */
    public void mo2085b(PlusState plusState) {
        Intrinsics.m19859f(plusState, "plusState");
        this.singleThread.mo22949a(new r(plusState, this));
    }

    /* JADX INFO: renamed from: p */
    public final void m2109p(Map<Integer, NotificationId> map) {
        Iterator<Map.Entry<Integer, NotificationId>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            this.notificationManager.m5095k(it.next().getValue());
        }
        map.clear();
    }

    /* JADX INFO: renamed from: q */
    public final void m2110q(b notificationType) {
        int i9 = c.f1750d[notificationType.ordinal()];
        if (i9 == 1) {
            m2109p(this.licenseExpirationNotificationIds);
            m2109p(this.promoNotificationIds);
        } else {
            if (i9 != 2) {
                return;
            }
            m2109p(this.trialExpirationNotificationIds);
            m2109p(this.promoNotificationIds);
        }
    }

    /* JADX INFO: renamed from: r */
    public final Integer m2111r() {
        PackageInfo packageInfoM7313e = PackageManagerWrapper.f6089a.m7313e(this.context);
        if (packageInfoM7313e == null) {
            return null;
        }
        return Integer.valueOf(m2114u(System.currentTimeMillis(), packageInfoM7313e.firstInstallTime));
    }

    /* JADX INFO: renamed from: s */
    public final Integer m2112s(PlusState.PaidLicense paidLicense) {
        PlusState.l licenseDuration = paidLicense.getLicenseDuration();
        if ((licenseDuration instanceof PlusState.l.WithNextBillingDate) || (licenseDuration instanceof PlusState.l.a) || (licenseDuration instanceof PlusState.l.b)) {
            return null;
        }
        if (licenseDuration instanceof PlusState.l.WithExpirationDate) {
            return Integer.valueOf(m2114u(((PlusState.l.WithExpirationDate) paidLicense.getLicenseDuration()).getDate().getTime(), System.currentTimeMillis()));
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: t */
    public final Integer m2113t(PlusState.Trial trial) {
        Date expirationDate = trial.getExpirationDate();
        if (expirationDate != null) {
            return Integer.valueOf(m2114u(expirationDate.getTime(), System.currentTimeMillis()));
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    public final int m2114u(long endTime, long startTime) {
        TruncateUnit truncateUnit = TruncateUnit.f1873a;
        return MathJVM.m811c((truncateUnit.mo2199a(endTime) - truncateUnit.mo2199a(startTime)) / 8.64E7d);
    }

    /* JADX INFO: renamed from: v */
    public final void m2115v(NotificationBuilderPackager notificationBuilderPackager, Context context) {
        Tuples2 tuples2 = (Tuples2) _Collections.m21923m0(CollectionsJVM.m22318f(Collections5.m22328p(new Tuples2(Integer.valueOf(C5315j.f12526C), Integer.valueOf(C5315j.f12520B), EventName.CallToBuyNotificationOne), new Tuples2(Integer.valueOf(C5315j.f12550G), Integer.valueOf(C5315j.f12544F), EventName.CallToBuyNotificationTwo), new Tuples2(Integer.valueOf(C5315j.f12538E), Integer.valueOf(C5315j.f12532D), EventName.CallToBuyNotificationThree), new Tuples2(Integer.valueOf(C5315j.f12514A), Integer.valueOf(C5315j.f12811z), EventName.CallToBuyNotificationFour))));
        notificationBuilderPackager.getTitle().m14501f(((Number) tuples2.m21621d()).intValue());
        notificationBuilderPackager.getMessage().m14501f(((Number) tuples2.m21622e()).intValue());
        this.eventsManager.mo4042b(new EventEntity(((EventName) tuples2.m21623f()).getEventName(), EventRefererPage.Background.getTitle()));
        notificationBuilderPackager.m2941w(C5309d.f12208b);
        Intent intentMo5369b = this.notificationIntentFactory.mo5369b(context, NotificationRoute.CallToBuy);
        if (intentMo5369b != null) {
            notificationBuilderPackager.m2935q(PendingIntentReceiver.Activity, new d(intentMo5369b));
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m2116w(NotificationBuilderPackager notificationBuilderPackager, LicenseExpirationNotification licenseExpirationNotification, Context context) {
        LicenseExpirationPeriod type = licenseExpirationNotification.getType();
        int i9 = type == null ? -1 : c.f1748b[type.ordinal()];
        if (i9 != -1) {
            if (i9 == 1) {
                notificationBuilderPackager.getTitle().m14501f(C5315j.f12617R0);
                notificationBuilderPackager.getMessage().m14501f(C5315j.f12611Q0);
                this.eventsManager.mo4042b(new EventEntity(EventName.NotificationLicenseExpirationTwoWeeks.getEventName(), EventRefererPage.Background.getTitle()));
            } else if (i9 == 2) {
                notificationBuilderPackager.getTitle().m14501f(C5315j.f12605P0);
                notificationBuilderPackager.getMessage().m14501f(C5315j.f12599O0);
                this.eventsManager.mo4042b(new EventEntity(EventName.NotificationLicenseExpirationOneDayTitle.getEventName(), EventRefererPage.Background.getTitle()));
            } else if (i9 == 3) {
                notificationBuilderPackager.getTitle().m14501f(C5315j.f12593N0);
                notificationBuilderPackager.getMessage().m14501f(C5315j.f12587M0);
                this.eventsManager.mo4042b(new EventEntity(EventName.NotificationLicenseExpirationLessThanADay.getEventName(), EventRefererPage.Background.getTitle()));
            } else if (i9 == 4) {
                notificationBuilderPackager.getTitle().m14501f(C5315j.f12581L0);
                notificationBuilderPackager.getMessage().m14501f(C5315j.f12575K0);
                this.eventsManager.mo4042b(new EventEntity(EventName.NotificationExpiredLicenseExpiration.getEventName(), EventRefererPage.Background.getTitle()));
            }
            notificationBuilderPackager.m2941w(C5309d.f12208b);
            Intent intentMo5369b = this.notificationIntentFactory.mo5369b(context, NotificationRoute.AboutLicense);
            if (intentMo5369b != null) {
                notificationBuilderPackager.m2935q(PendingIntentReceiver.Activity, new e(intentMo5369b));
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m2117x(NotificationBuilderPackager notificationBuilderPackager, PromoNotification promoNotification, ExtTrialInfo extTrialInfo, Context context) {
        Integer durationInDays;
        boolean zM19854a = extTrialInfo != null ? Intrinsics.m19854a(extTrialInfo.getAvailable(), Boolean.TRUE) : false;
        Integer num = null;
        if (extTrialInfo != null && (durationInDays = extTrialInfo.getDurationInDays()) != null && durationInDays.intValue() > 0) {
            num = durationInDays;
        }
        if (!zM19854a || num == null) {
            m2119z(notificationBuilderPackager, promoNotification, context);
        } else {
            m2118y(notificationBuilderPackager, promoNotification, context, num.intValue());
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m2118y(NotificationBuilderPackager notificationBuilderPackager, PromoNotification promoNotification, Context context, int i9) {
        notificationBuilderPackager.m2941w(C5309d.f12208b);
        Intent intentMo5369b = this.notificationIntentFactory.mo5369b(context, NotificationRoute.Promo);
        if (intentMo5369b != null) {
            notificationBuilderPackager.m2935q(PendingIntentReceiver.Activity, new f(intentMo5369b));
        }
        int i10 = c.f1747a[promoNotification.ordinal()];
        if (i10 == 1) {
            notificationBuilderPackager.getTitle().m14502g(StringExtensions2.m293b(context, C5313h.f12504a, i9, 0, Integer.valueOf(i9)));
            notificationBuilderPackager.getMessage().m14501f(C5315j.f12795w1);
            this.eventsManager.mo4042b(new EventEntity(EventName.NotificationTrialAvailableOneDay.getEventName(), EventRefererPage.Background.getTitle()));
            return;
        }
        if (i10 == 2) {
            notificationBuilderPackager.getTitle().m14501f(C5315j.f12516A1);
            TextHolder message = notificationBuilderPackager.getMessage();
            String string = context.getString(C5315j.f12813z1, Integer.valueOf(i9));
            Intrinsics.m19858e(string, "getString(...)");
            message.m14502g(string);
            this.eventsManager.mo4042b(new EventEntity(EventName.NotificationTrialAvailableTwoDays.getEventName(), EventRefererPage.Background.getTitle()));
            return;
        }
        if (i10 == 3) {
            notificationBuilderPackager.getTitle().m14501f(C5315j.f12789v1);
            TextHolder message2 = notificationBuilderPackager.getMessage();
            String string2 = context.getString(C5315j.f12783u1, Integer.valueOf(i9));
            Intrinsics.m19858e(string2, "getString(...)");
            message2.m14502g(string2);
            this.eventsManager.mo4042b(new EventEntity(EventName.NotificationTrialAvailableFiveDays.getEventName(), EventRefererPage.Background.getTitle()));
            return;
        }
        if (i10 == 4) {
            notificationBuilderPackager.getTitle().m14501f(C5315j.f12777t1);
            TextHolder message3 = notificationBuilderPackager.getMessage();
            String string3 = context.getString(C5315j.f12771s1, Integer.valueOf(i9));
            Intrinsics.m19858e(string3, "getString(...)");
            message3.m14502g(string3);
            this.eventsManager.mo4042b(new EventEntity(EventName.NotificationTrialAvailableEightDays.getEventName(), EventRefererPage.Background.getTitle()));
            return;
        }
        if (i10 != 5) {
            return;
        }
        notificationBuilderPackager.getTitle().m14501f(C5315j.f12807y1);
        TextHolder message4 = notificationBuilderPackager.getMessage();
        String string4 = context.getString(C5315j.f12801x1, Integer.valueOf(i9));
        Intrinsics.m19858e(string4, "getString(...)");
        message4.m14502g(string4);
        this.eventsManager.mo4042b(new EventEntity(EventName.NotificationTrialAvailableTenDays.getEventName(), EventRefererPage.Background.getTitle()));
    }

    /* JADX INFO: renamed from: z */
    public final void m2119z(NotificationBuilderPackager notificationBuilderPackager, PromoNotification promoNotification, Context context) {
        notificationBuilderPackager.m2941w(C5309d.f12208b);
        Intent intentMo5369b = this.notificationIntentFactory.mo5369b(context, NotificationRoute.Promo);
        if (intentMo5369b != null) {
            notificationBuilderPackager.m2935q(PendingIntentReceiver.Activity, new g(intentMo5369b));
        }
        int i9 = c.f1747a[promoNotification.ordinal()];
        if (i9 == 1) {
            notificationBuilderPackager.getTitle().m14501f(C5315j.f12552G1);
            notificationBuilderPackager.getMessage().m14501f(C5315j.f12546F1);
            this.eventsManager.mo4042b(new EventEntity(EventName.NotificationTrialUnavailableOneDay.getEventName(), EventRefererPage.Background.getTitle()));
            return;
        }
        if (i9 == 2) {
            notificationBuilderPackager.getTitle().m14501f(C5315j.f12576K1);
            notificationBuilderPackager.getMessage().m14501f(C5315j.f12570J1);
            this.eventsManager.mo4042b(new EventEntity(EventName.NotificationTrialUnavailableTwoDays.getEventName(), EventRefererPage.Background.getTitle()));
            return;
        }
        if (i9 == 3) {
            notificationBuilderPackager.getTitle().m14501f(C5315j.f12540E1);
            notificationBuilderPackager.getMessage().m14501f(C5315j.f12534D1);
            this.eventsManager.mo4042b(new EventEntity(EventName.NotificationTrialUnavailableFiveDays.getEventName(), EventRefererPage.Background.getTitle()));
        } else if (i9 == 4) {
            notificationBuilderPackager.getTitle().m14501f(C5315j.f12528C1);
            notificationBuilderPackager.getMessage().m14501f(C5315j.f12522B1);
            this.eventsManager.mo4042b(new EventEntity(EventName.NotificationTrialUnavailableEightDays.getEventName(), EventRefererPage.Background.getTitle()));
        } else {
            if (i9 != 5) {
                return;
            }
            notificationBuilderPackager.getTitle().m14501f(C5315j.f12564I1);
            notificationBuilderPackager.getMessage().m14501f(C5315j.f12558H1);
            this.eventsManager.mo4042b(new EventEntity(EventName.NotificationTrialUnavailableTenDays.getEventName(), EventRefererPage.Background.getTitle()));
        }
    }
}
