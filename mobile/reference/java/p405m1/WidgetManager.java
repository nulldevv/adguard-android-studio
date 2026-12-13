package p405m1;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.annotation.DrawableRes;
import androidx.annotation.LayoutRes;
import androidx.core.app.NotificationCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.activity.SplashActivity;
import com.adguard.android.receiver.WidgetProvider;
import java.util.Map;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p042E1.WidgetSettingsStorage;
import p056F5.Localization;
import p191T0.ProtectionManager;
import p191T0.ProtectionStarter;
import p191T0.StateInfo;
import p253Z2.DataConverters;
import p262a1.SettingsManager;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.Maps2;
import p337g.TupleDoubleDataUnitExtensions;
import p339g1.CurrentProtectionSessionStrategy;
import p343g5.Navigation2;
import p407m3.Bus;
import p528x3.PendingIntentExtensions;
import p540y5.DataConverter;
import p550z5.InformationQuantityConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: m1.b, reason: use source file name */
/* JADX INFO: compiled from: WidgetManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0006\u0018\u0000 -2\u00020\u0001:\u000217B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0013H\u0002¢\u0006\u0004\b#\u0010\u0017J\u000f\u0010$\u001a\u00020\u0013H\u0002¢\u0006\u0004\b$\u0010\u0017J'\u0010)\u001a\u00020\u00132\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b)\u0010*J\u001f\u0010-\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010,\u001a\u00020+H\u0003¢\u0006\u0004\b-\u0010.J'\u00101\u001a\n 0*\u0004\u0018\u00010/0/2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b1\u00102J-\u00107\u001a\u00020\u00182\b\u00103\u001a\u0004\u0018\u00010 2\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020504H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0013H\u0002¢\u0006\u0004\b9\u0010\u0017J\u0013\u0010:\u001a\u00020\u0010*\u00020%H\u0003¢\u0006\u0004\b:\u0010;J\u0013\u0010<\u001a\u00020\u0010*\u00020%H\u0003¢\u0006\u0004\b<\u0010;J\u0013\u0010=\u001a\u00020\u0010*\u00020%H\u0003¢\u0006\u0004\b=\u0010;J\u0013\u0010>\u001a\u00020\u0018*\u00020%H\u0002¢\u0006\u0004\b>\u0010?J\u001b\u0010@\u001a\n 0*\u0004\u0018\u00010/0/*\u00020%H\u0002¢\u0006\u0004\b@\u0010AJ\u001f\u0010B\u001a\u0004\u0018\u00010 *\u00020%2\b\u00103\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\bB\u0010CR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010HR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010IR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010M\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010LR\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010NR\u0018\u00103\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010OR\u0014\u0010R\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010QR<\u0010X\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100S2\u0012\u0010T\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100S8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bJ\u0010U\"\u0004\bV\u0010W¨\u0006Y"}, m34209d2 = {"Lm1/b;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LE1/a0;", "storage", "LT0/g;", "protectionManager", "La1/a;", "settingsManager", "LF5/f;", "localization", "Lm3/e;", "bus", "<init>", "(Landroid/content/Context;LE1/a0;LT0/g;La1/a;LF5/f;Lm3/e;)V", "", "widgetId", "alpha", "Le7/E;", "m", "(II)V", "v", "()V", "", "action", "f", "(Ljava/lang/String;)V", "LT0/i;", NotificationCompat.CATEGORY_EVENT, IntegerTokenConverter.CONVERTER_KEY, "(LT0/i;)V", "Lg1/a$a;", "h", "(Lg1/a$a;)V", "n", "o", "Lm1/a;", "state", "Landroid/widget/RemoteViews;", "remoteViews", "k", "(Lm1/a;Landroid/widget/RemoteViews;I)V", "Landroid/os/Bundle;", "options", "j", "(ILandroid/os/Bundle;)I", "Landroid/app/PendingIntent;", "kotlin.jvm.PlatformType", "c", "(Landroid/content/Context;Ljava/lang/String;)Landroid/app/PendingIntent;", "dataChangedEvent", "Lkotlin/Function1;", "", "getCount", DateTokenConverter.CONVERTER_KEY, "(Lg1/a$a;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "g", "r", "(Lm1/a;)I", "q", "u", "p", "(Lm1/a;)Ljava/lang/String;", "s", "(Lm1/a;)Landroid/app/PendingIntent;", "t", "(Lm1/a;Lg1/a$a;)Lg1/a$a;", "a", "Landroid/content/Context;", "b", "LE1/a0;", "LT0/g;", "La1/a;", "e", "LF5/f;", "Ljava/lang/Object;", "sync", "Lm1/a;", "Lg1/a$a;", "Lm1/b$c;", "Lm1/b$c;", "assistant", "", "value", "()Ljava/util/Map;", "l", "(Ljava/util/Map;)V", "widgetAlpha", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class WidgetManager {

    /* JADX INFO: renamed from: k */
    public static final AsyncLoggerDecorator f37209k = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(WidgetManager.class)));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final WidgetSettingsStorage storage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ProtectionManager protectionManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Localization localization;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Object sync;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public State3 state;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public CurrentProtectionSessionStrategy.DataChanged dataChangedEvent;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final c assistant;

    /* JADX INFO: renamed from: m1.b$a */
    /* JADX INFO: compiled from: WidgetManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<StateInfo, Unit> {
        public a(Object obj) {
            super(1, obj, WidgetManager.class, "onProtectionStateChanged", "onProtectionStateChanged(Lcom/adguard/android/management/protection/StateInfo;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m34903b(StateInfo p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((WidgetManager) this.receiver).m34889i(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StateInfo stateInfo) {
            m34903b(stateInfo);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: m1.b$b */
    /* JADX INFO: compiled from: WidgetManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<CurrentProtectionSessionStrategy.DataChanged, Unit> {
        public b(Object obj) {
            super(1, obj, WidgetManager.class, "onCurrentSessionDataChanged", "onCurrentSessionDataChanged(Lcom/adguard/android/management/statistics/reduce/strategy/CurrentProtectionSessionStrategy$DataChanged;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m34904b(CurrentProtectionSessionStrategy.DataChanged p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((WidgetManager) this.receiver).m34888h(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(CurrentProtectionSessionStrategy.DataChanged dataChanged) {
            m34904b(dataChanged);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: m1.b$c */
    /* JADX INFO: compiled from: WidgetManager.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\n"}, m34209d2 = {"Lm1/b$c;", "", "<init>", "()V", "", "", "a", "Ljava/util/Map;", "()Ljava/util/Map;", "defaultWidgetAlpha", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Map<Integer, Integer> defaultWidgetAlpha = Maps2.m28278h();

        /* JADX INFO: renamed from: a */
        public final Map<Integer, Integer> m34905a() {
            return this.defaultWidgetAlpha;
        }
    }

    /* JADX INFO: renamed from: m1.b$e */
    /* JADX INFO: compiled from: WidgetManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class e {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f37220a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f37221b;

        static {
            int[] iArr = new int[StateInfo.d.values().length];
            try {
                iArr[StateInfo.d.Stopped.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StateInfo.d.Starting.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StateInfo.d.Started.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StateInfo.d.Restarting.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[StateInfo.d.Paused.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f37220a = iArr;
            int[] iArr2 = new int[State3.values().length];
            try {
                iArr2[State3.Started.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[State3.Stopped.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[State3.Paused.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            f37221b = iArr2;
        }
    }

    /* JADX INFO: renamed from: m1.b$f */
    /* JADX INFO: compiled from: WidgetManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lg1/a$a;", "", "a", "(Lg1/a$a;)Ljava/lang/Long;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<CurrentProtectionSessionStrategy.DataChanged, Long> {

        /* JADX INFO: renamed from: e */
        public static final f f37222e = new f();

        public f() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke(CurrentProtectionSessionStrategy.DataChanged getCountMessage) {
            Intrinsics3.m34267g(getCountMessage, "$this$getCountMessage");
            return Long.valueOf(getCountMessage.getBlockedAdsCount() + getCountMessage.getBlockedTrackersCount());
        }
    }

    /* JADX INFO: renamed from: m1.b$g */
    /* JADX INFO: compiled from: WidgetManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lg1/a$a;", "", "a", "(Lg1/a$a;)Ljava/lang/Long;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<CurrentProtectionSessionStrategy.DataChanged, Long> {

        /* JADX INFO: renamed from: e */
        public static final g f37223e = new g();

        public g() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke(CurrentProtectionSessionStrategy.DataChanged getCountMessage) {
            Intrinsics3.m34267g(getCountMessage, "$this$getCountMessage");
            return Long.valueOf(getCountMessage.getBlockedTrackersCount());
        }
    }

    /* JADX INFO: renamed from: m1.b$h */
    /* JADX INFO: compiled from: WidgetManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lg1/a$a;", "", "a", "(Lg1/a$a;)Ljava/lang/Long;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements Function1<CurrentProtectionSessionStrategy.DataChanged, Long> {

        /* JADX INFO: renamed from: e */
        public static final h f37224e = new h();

        public h() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke(CurrentProtectionSessionStrategy.DataChanged getCountMessage) {
            Intrinsics3.m34267g(getCountMessage, "$this$getCountMessage");
            return Long.valueOf(getCountMessage.getBlockedThreatsCount());
        }
    }

    /* JADX INFO: renamed from: m1.b$i */
    /* JADX INFO: compiled from: WidgetManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lg1/a$a;", "", "a", "(Lg1/a$a;)Ljava/lang/Long;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements Function1<CurrentProtectionSessionStrategy.DataChanged, Long> {

        /* JADX INFO: renamed from: e */
        public static final i f37225e = new i();

        public i() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke(CurrentProtectionSessionStrategy.DataChanged getCountMessage) {
            Intrinsics3.m34267g(getCountMessage, "$this$getCountMessage");
            return Long.valueOf(getCountMessage.getBlockedAdsCount());
        }
    }

    public WidgetManager(Context context, WidgetSettingsStorage storage, ProtectionManager protectionManager, SettingsManager settingsManager, Localization localization, Bus bus) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(storage, "storage");
        Intrinsics3.m34267g(protectionManager, "protectionManager");
        Intrinsics3.m34267g(settingsManager, "settingsManager");
        Intrinsics3.m34267g(localization, "localization");
        Intrinsics3.m34267g(bus, "bus");
        this.context = context;
        this.storage = storage;
        this.protectionManager = protectionManager;
        this.settingsManager = settingsManager;
        this.localization = localization;
        this.sync = new Object();
        this.state = State3.Stopped;
        this.assistant = new c();
        bus.mo35002b(Reflection.m34216b(StateInfo.class), false, false, true, new a(this));
        bus.mo35002b(Reflection.m34216b(CurrentProtectionSessionStrategy.DataChanged.class), false, false, true, new b(this));
        m34902v();
        f37209k.info("Widget Manager is initialized");
    }

    /* JADX INFO: renamed from: c */
    public final PendingIntent m34883c(Context context, String action) {
        return PendingIntent.getBroadcast(context, 0, new Intent(context, (Class<?>) WidgetProvider.class).setAction(action), PendingIntentExtensions.m39833a(134217728));
    }

    /* JADX INFO: renamed from: d */
    public final String m34884d(CurrentProtectionSessionStrategy.DataChanged dataChangedEvent, Function1<? super CurrentProtectionSessionStrategy.DataChanged, Long> getCount) {
        if (dataChangedEvent != null) {
            String strM28762f = TupleDoubleDataUnitExtensions.m28762f(DataConverter.m40422b(DataConverters.m13956b(DataConverters.f12628a, this.localization, null, 2, null), getCount.invoke(dataChangedEvent).longValue(), 0, 2, null), this.context);
            if (strM28762f != null) {
                return strM28762f;
            }
        }
        return "0";
    }

    /* JADX INFO: renamed from: e */
    public final Map<Integer, Integer> m34885e() {
        Map<Integer, Integer> mapMo2524a = this.storage.mo2524a();
        return mapMo2524a == null ? this.assistant.m34905a() : mapMo2524a;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0055 A[Catch: all -> 0x003f, TryCatch #0 {all -> 0x003f, blocks: (B:4:0x0008, B:22:0x0055, B:24:0x006d, B:11:0x0032, B:14:0x003b, B:17:0x0041, B:19:0x0049, B:20:0x004d, B:23:0x006a), top: B:29:0x0008 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:22:0x0055, please report this as an issue */
    /* JADX INFO: renamed from: f */
    public final void m34886f(String action) {
        Intrinsics3.m34267g(action, "action");
        synchronized (this.sync) {
            try {
                AsyncLoggerDecorator asyncLoggerDecorator = f37209k;
                asyncLoggerDecorator.debug("Start handling action " + action);
                int iHashCode = action.hashCode();
                if (iHashCode != -689938766) {
                    if (iHashCode != 1505870199) {
                        if (iHashCode == 2069130647 && action.equals("Stop protection")) {
                            m34895o();
                        } else {
                            asyncLoggerDecorator.debug("Received unknown action " + action);
                        }
                    } else if (action.equals("Start protection")) {
                        m34894n();
                    } else {
                        asyncLoggerDecorator.debug("Received unknown action " + action);
                    }
                } else if (action.equals("android.appwidget.action.APPWIDGET_UPDATE_OPTIONS")) {
                    m34902v();
                } else {
                    asyncLoggerDecorator.debug("Received unknown action " + action);
                }
                Unit unit = Unit.f31232a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m34887g() {
        f37209k.info("The application is not configured, navigate to splash activity");
        Navigation2.m29032x(Navigation2.f32346a, this.context, SplashActivity.class, null, null, null, AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL, 8, null);
    }

    /* JADX INFO: renamed from: h */
    public final void m34888h(CurrentProtectionSessionStrategy.DataChanged event) {
        synchronized (this.sync) {
            this.dataChangedEvent = event;
            m34902v();
            Unit unit = Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m34889i(StateInfo event) {
        State3 state3;
        synchronized (this.sync) {
            try {
                int i10 = e.f37220a[event.getState().ordinal()];
                if (i10 == 1) {
                    state3 = State3.Stopped;
                } else if (i10 == 2 || i10 == 3 || i10 == 4) {
                    state3 = State3.Started;
                } else {
                    if (i10 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    state3 = State3.Paused;
                }
                this.state = state3;
                m34902v();
                Unit unit = Unit.f31232a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @LayoutRes
    /* JADX INFO: renamed from: j */
    public final int m34890j(int widgetId, Bundle options) {
        int i10 = options.getInt("appWidgetMinWidth");
        int i11 = options.getInt("appWidgetMinHeight");
        int i12 = options.getInt("appWidgetMaxHeight");
        int i13 = options.getInt("appWidgetMaxWidth");
        f37209k.debug("Widget id=" + widgetId + ", min size=[" + i10 + "x" + i11 + "], max size=[" + i13 + "x" + i12 + "]");
        if (i10 < 90) {
            return C7991g.f28154C5;
        }
        if (i10 < 180) {
            return C7991g.f28147B5;
        }
        if ((i11 + 1 > 120 || 120 >= i12) && i11 <= 120) {
            return (96 > i11 || i11 >= 120) ? C7991g.f28140A5 : C7991g.f28468y5;
        }
        return C7991g.f28475z5;
    }

    /* JADX INFO: renamed from: k */
    public final void m34891k(State3 state, RemoteViews remoteViews, int widgetId) {
        CurrentProtectionSessionStrategy.DataChanged dataChangedM34900t = m34900t(state, this.dataChangedEvent);
        remoteViews.setImageViewResource(C7990f.f28130z6, m34898r(state));
        remoteViews.setImageViewResource(C7990f.f28108x6, m34897q(state));
        remoteViews.setImageViewResource(C7990f.f28001n9, m34901u(state));
        remoteViews.setContentDescription(C7990f.f28001n9, m34896p(state));
        remoteViews.setTextViewText(C7990f.f27856a9, TupleDoubleDataUnitExtensions.m28757a(DataConverter.m40422b(new InformationQuantityConverter(), dataChangedM34900t != null ? dataChangedM34900t.getSaved() : 0L, 0, 2, null), this.context));
        remoteViews.setTextViewText(C7990f.f27844Z8, m34884d(dataChangedM34900t, f.f37222e));
        remoteViews.setTextViewText(C7990f.f27880c9, m34884d(dataChangedM34900t, g.f37223e));
        remoteViews.setTextViewText(C7990f.f27868b9, m34884d(dataChangedM34900t, h.f37224e));
        remoteViews.setTextViewText(C7990f.f27833Y8, m34884d(dataChangedM34900t, i.f37225e));
        int i10 = C7990f.f28015p1;
        Integer num = m34885e().get(Integer.valueOf(widgetId));
        remoteViews.setInt(i10, "setImageAlpha", num != null ? num.intValue() : 255);
        remoteViews.setOnClickPendingIntent(C7990f.f27654I5, m34899s(state));
    }

    /* JADX INFO: renamed from: l */
    public final void m34892l(Map<Integer, Integer> value) {
        Intrinsics3.m34267g(value, "value");
        this.storage.mo2525b(value);
    }

    /* JADX INFO: renamed from: m */
    public final void m34893m(int widgetId, int alpha) {
        Map<Integer, Integer> mapM28293w = Maps2.m28293w(m34885e());
        mapM28293w.put(Integer.valueOf(widgetId), Integer.valueOf(alpha));
        m34892l(mapM28293w);
    }

    /* JADX INFO: renamed from: n */
    public final void m34894n() {
        if (this.settingsManager.mo14294r7()) {
            ProtectionStarter.a.m11396a(this.protectionManager, null, 1, null);
        } else {
            m34887g();
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m34895o() {
        if (this.settingsManager.mo14294r7()) {
            this.protectionManager.m11307d1();
        } else {
            m34887g();
        }
    }

    /* JADX INFO: renamed from: p */
    public final String m34896p(State3 state3) {
        String string;
        int i10 = e.f37221b[state3.ordinal()];
        if (i10 == 1) {
            string = this.context.getString(C7996l.f28594BF);
        } else if (i10 == 2) {
            string = this.context.getString(C7996l.f28551AF);
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            string = this.context.getString(C7996l.f28637CF);
        }
        Intrinsics3.m34264d(string);
        return string;
    }

    @DrawableRes
    /* JADX INFO: renamed from: q */
    public final int m34897q(State3 state3) {
        int i10 = e.f37221b[state3.ordinal()];
        if (i10 == 1) {
            return C7989e.f27366K3;
        }
        if (i10 == 2 || i10 == 3) {
            return C7989e.f27356I3;
        }
        throw new NoWhenBranchMatchedException();
    }

    @DrawableRes
    /* JADX INFO: renamed from: r */
    public final int m34898r(State3 state3) {
        int i10 = e.f37221b[state3.ordinal()];
        if (i10 == 1) {
            return C7989e.f27371L3;
        }
        if (i10 == 2 || i10 == 3) {
            return C7989e.f27361J3;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: s */
    public final PendingIntent m34899s(State3 state3) {
        int i10 = e.f37221b[state3.ordinal()];
        if (i10 == 1) {
            return m34883c(this.context, "Stop protection");
        }
        if (i10 == 2 || i10 == 3) {
            return m34883c(this.context, "Start protection");
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: t */
    public final CurrentProtectionSessionStrategy.DataChanged m34900t(State3 state3, CurrentProtectionSessionStrategy.DataChanged dataChanged) {
        int i10 = e.f37221b[state3.ordinal()];
        if (i10 == 1) {
            return dataChanged;
        }
        if (i10 == 2) {
            return null;
        }
        if (i10 == 3) {
            return dataChanged;
        }
        throw new NoWhenBranchMatchedException();
    }

    @DrawableRes
    /* JADX INFO: renamed from: u */
    public final int m34901u(State3 state3) {
        int i10 = e.f37221b[state3.ordinal()];
        if (i10 == 1) {
            return C7989e.f27381N3;
        }
        if (i10 == 2 || i10 == 3) {
            return C7989e.f27376M3;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: v */
    public final void m34902v() {
        synchronized (this.sync) {
            try {
                ComponentName componentName = new ComponentName(this.context, (Class<?>) WidgetProvider.class);
                AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(this.context);
                int[] appWidgetIds = appWidgetManager.getAppWidgetIds(componentName);
                Intrinsics3.m34266f(appWidgetIds, "getAppWidgetIds(...)");
                for (int i10 : appWidgetIds) {
                    Bundle appWidgetOptions = appWidgetManager.getAppWidgetOptions(i10);
                    Intrinsics3.m34264d(appWidgetOptions);
                    RemoteViews remoteViews = new RemoteViews(this.context.getPackageName(), m34890j(i10, appWidgetOptions));
                    m34891k(this.state, remoteViews, i10);
                    appWidgetManager.updateAppWidget(i10, remoteViews);
                }
                Unit unit = Unit.f31232a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
