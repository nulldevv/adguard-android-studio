package com.adguard.android.service.protectionstate;

import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.text.SpannableStringBuilder;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import androidx.core.app.NotificationCompat;
import androidx.core.text.HtmlCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.protection.PauseDuration;
import com.adguard.android.p298ui.activity.BackgroundLauncherActivity;
import com.adguard.mobile.multikit.common.p300ui.extension.ServiceExtensions;
import java.io.Serializable;
import java.util.Arrays;
import p056F5.Localization;
import p061G0.ChannelInfo;
import p061G0.NotificationManager;
import p063G2.ContextExtensions;
import p081I0.OutboundProxyManager;
import p094J3.EventEntity2;
import p094J3.EventsManager;
import p095J4.NotificationBuilderPackager;
import p105K4.ActionButtonPackager;
import p105K4.PendingIntentPackager;
import p105K4.PendingIntentReceiver;
import p191T0.ProtectionManager;
import p191T0.ProtectionStarter;
import p191T0.StateInfo;
import p224W3.Respawner;
import p234X3.JsonSerializer2;
import p253Z2.DataConverters;
import p309d4.AbstractServiceCompanion;
import p315e.C7986b;
import p315e.C7989e;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p337g.TupleDoubleDataUnitExtensions;
import p339g1.CurrentProtectionSessionStrategy;
import p365i5.ColorHolder;
import p365i5.TextHolder;
import p385k3.AndroidVersion;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p524x.DistributionManager;
import p537y2.NotificationIntentFactory;
import p537y2.NotificationRoute;
import p538y3.ColorExtensions;
import p540y5.DataConverter;
import p544z.EventName2;
import p544z.EventRefererPage;
import p550z5.InformationQuantityConverter;
import p558S4.NotificationManager2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: ProtectionStateForegroundService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 N2\u00020\u0001:\u0002ijB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\r\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\n\u0010\u0017\u001a\u00060\u0015j\u0002`\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010\u001c\u001a\u00060\u0015j\u0002`\u00162\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ;\u0010!\u001a\u0014\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\f0\u001e2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010%\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J+\u0010(\u001a\u00020\f*\u00020\u001f2\u0006\u0010'\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b(\u0010)J+\u0010*\u001a\u00020\f*\u00020\u001f2\u0006\u0010'\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b*\u0010)J5\u0010+\u001a\u00020\f*\u00020\u001f2\u0006\u0010'\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b+\u0010,J#\u0010-\u001a\u00020\f*\u00020\u001f2\u0006\u0010'\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b-\u0010.J\u001b\u0010/\u001a\u00020\f*\u00020\u001f2\u0006\u0010'\u001a\u00020 H\u0002¢\u0006\u0004\b/\u00100J\u001b\u00101\u001a\u00020\f*\u00020\u001f2\u0006\u0010'\u001a\u00020 H\u0002¢\u0006\u0004\b1\u00100J\u000f\u00102\u001a\u00020\fH\u0016¢\u0006\u0004\b2\u0010\u0003J)\u00108\u001a\u0002052\b\u00104\u001a\u0004\u0018\u0001032\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u000205H\u0016¢\u0006\u0004\b8\u00109J\u001b\u0010;\u001a\u0004\u0018\u00010:2\b\u00104\u001a\u0004\u0018\u000103H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\fH\u0016¢\u0006\u0004\b=\u0010\u0003R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u001b\u0010G\u001a\u00020B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u001b\u0010L\u001a\u00020H8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010D\u001a\u0004\bJ\u0010KR\u001b\u0010P\u001a\u00020M8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010D\u001a\u0004\bN\u0010OR\u001b\u0010T\u001a\u00020Q8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010D\u001a\u0004\bR\u0010SR\u001b\u0010X\u001a\u00020U8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bR\u0010D\u001a\u0004\bV\u0010WR\u001b\u0010]\u001a\u00020Y8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010D\u001a\u0004\b[\u0010\\R\u001b\u0010a\u001a\u00020^8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b[\u0010D\u001a\u0004\b_\u0010`R\u001b\u0010d\u001a\u00020b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b_\u0010D\u001a\u0004\bZ\u0010cR\u001b\u0010h\u001a\u00020e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010D\u001a\u0004\bf\u0010g¨\u0006k"}, m34209d2 = {"Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;", "Landroid/app/Service;", "<init>", "()V", "", "action", "Lcom/adguard/android/service/protectionstate/c;", "state", "Lg1/a$a;", "dataChanged", "Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;", "proxyState", "Le7/E;", "z", "(Ljava/lang/String;Lcom/adguard/android/service/protectionstate/c;Lg1/a$a;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;)V", "G", "y", "Lz/d;", "eventName", "C", "(Lz/d;)V", "Landroidx/core/app/NotificationCompat$Builder;", "Lcom/adguard/android/management/notification/NotificationBuilder;", "builder", "A", "(Lcom/adguard/android/service/protectionstate/c;Landroidx/core/app/NotificationCompat$Builder;)V", "B", "(Lcom/adguard/android/service/protectionstate/c;)V", "l", "(Lcom/adguard/android/service/protectionstate/c;Lg1/a$a;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;)Landroidx/core/app/NotificationCompat$Builder;", "Lkotlin/Function2;", "LJ4/a;", "Landroid/content/Context;", "v", "(Lcom/adguard/android/service/protectionstate/c;Lg1/a$a;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;)Lkotlin/jvm/functions/Function2;", "Li5/a;", TypedValues.Custom.S_COLOR, "D", "(Lcom/adguard/android/service/protectionstate/c;Li5/a;)V", CoreConstants.CONTEXT_SCOPE_VALUE, "H", "(LJ4/a;Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;)V", "k", "w", "(LJ4/a;Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;Lg1/a$a;)V", "x", "(LJ4/a;Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;)V", "E", "(LJ4/a;Landroid/content/Context;)V", "F", "onCreate", "Landroid/content/Intent;", "intent", "", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "onDestroy", "", "e", "Z", "started", "LG0/c;", IntegerTokenConverter.CONVERTER_KEY, "Le7/g;", "q", "()LG0/c;", "notificationManager", "LT0/g;", "j", "s", "()LT0/g;", "protectionManager", "LI0/d;", "r", "()LI0/d;", "outboundProxyManager", "Lx/a;", "m", "()Lx/a;", "distributionManager", "Lcom/adguard/android/service/protectionstate/b;", "t", "()Lcom/adguard/android/service/protectionstate/b;", "supporter", "LF5/f;", "n", "o", "()LF5/f;", "localization", "Ly2/j;", "p", "()Ly2/j;", "notificationIntentFactory", "LJ3/t;", "()LJ3/t;", "eventsManager", "Lm3/N;", "u", "()Lm3/N;", "threading", "a", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ProtectionStateForegroundService extends Service {

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: s */
    public static final Lazy5<JsonSerializer2> f15835s;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean started;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Lazy5 notificationManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 protectionManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 outboundProxyManager;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Lazy5 distributionManager;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 supporter;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 localization;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Lazy5 notificationIntentFactory;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Lazy5 eventsManager;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Lazy5 threading;

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ProtectionStateForegroundService.kt */
    @Metadata(m34208d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004JA\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0014JK\u0010\u0017\u001a\u00020\u0016*\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010 R\u0014\u0010\"\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010 R\u0014\u0010#\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010 R\u0014\u0010$\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010 R\u0014\u0010%\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010 R\u0014\u0010&\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010 R\u0014\u0010'\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010 R\u0014\u0010(\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010 R\u0014\u0010)\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010 R\u0014\u0010*\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010 R\u0014\u0010+\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b+\u0010 ¨\u0006,"}, m34209d2 = {"Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;", "Ld4/a;", "Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lcom/adguard/android/service/protectionstate/c;", "state", "Lg1/a$a;", "dataChanged", "", "proxyServerName", "", "outboundProxyEnabled", "integrationEnabled", "Le7/E;", "s", "(Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;Lg1/a$a;Ljava/lang/String;ZZ)V", "t", "(Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;)V", "action", "Landroid/content/Intent;", "q", "(Landroid/content/Context;Ljava/lang/String;Lcom/adguard/android/service/protectionstate/c;Lg1/a$a;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)Landroid/content/Intent;", "LX3/c;", "jsonSerializer$delegate", "Le7/g;", "r", "()LX3/c;", "jsonSerializer", "ACTION_DISABLE_FROM_PAUSE", "Ljava/lang/String;", "ACTION_DISABLE_OUTBOUND_PROXY", "ACTION_ENABLE_NOW_FROM_PAUSE", "ACTION_ENABLE_OUTBOUND_PROXY", "ACTION_PAUSE_PROTECTION", "ACTION_PAUSE_PROTECTION_TIMER", "ACTION_START_PROTECTION", "EXTRA_DATA_CHANGED_EVENT", "EXTRA_INTEGRATION_ENABLED", "EXTRA_OUTBOUND_PROXY_ENABLED", "EXTRA_OUTBOUND_PROXY_NAME", "EXTRA_STATE", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion extends AbstractServiceCompanion<ProtectionStateForegroundService> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: q */
        public final Intent m16985q(Context context, String str, State2 state2, CurrentProtectionSessionStrategy.DataChanged dataChanged, String str2, Boolean bool, Boolean bool2) {
            Intent intentM26381c = m26381c(context, str);
            String strMo13518c = ProtectionStateForegroundService.INSTANCE.m16986r().mo13518c(state2);
            if (strMo13518c != null) {
                intentM26381c.putExtra("service state", strMo13518c);
            }
            if (dataChanged != null) {
                intentM26381c.putExtra("data changed event", dataChanged);
            }
            if (str2 != null) {
                intentM26381c.putExtra("outbound proxy name", str2);
            }
            if (bool != null) {
                intentM26381c.putExtra("outbound proxy enabled", bool.booleanValue());
            }
            if (bool2 != null) {
                intentM26381c.putExtra("integration enabled", bool2.booleanValue());
            }
            return intentM26381c;
        }

        /* JADX INFO: renamed from: r */
        public final JsonSerializer2 m16986r() {
            return (JsonSerializer2) ProtectionStateForegroundService.f15835s.getValue();
        }

        /* JADX INFO: renamed from: s */
        public final void m16987s(Context context, State2 state, CurrentProtectionSessionStrategy.DataChanged dataChanged, String proxyServerName, boolean outboundProxyEnabled, boolean integrationEnabled) {
            Intrinsics3.m34267g(context, "context");
            Intrinsics3.m34267g(state, "state");
            m26387i(context, m16985q(context, getACTION_START(), state, dataChanged, proxyServerName, Boolean.valueOf(outboundProxyEnabled), Boolean.valueOf(integrationEnabled)));
        }

        /* JADX INFO: renamed from: t */
        public final void m16988t(Context context, State2 state) {
            Intrinsics3.m34267g(context, "context");
            Intrinsics3.m34267g(state, "state");
            m26384f(context, m16985q(context, getACTION_STOP(), state, null, null, null, null));
        }

        public Companion() {
            super(Reflection.m34216b(ProtectionStateForegroundService.class));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$b */
    /* JADX INFO: compiled from: ProtectionStateForegroundService.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m34209d2 = {"Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;", "", "<init>", "()V", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b$a;", "Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b$b;", "Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b$c;", "Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b$d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class AbstractC4446b {

        /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$b$a */
        /* JADX INFO: compiled from: ProtectionStateForegroundService.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b$a;", "Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a extends AbstractC4446b {

            /* JADX INFO: renamed from: a */
            public static final a f15846a = new a();

            public a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$b$b */
        /* JADX INFO: compiled from: ProtectionStateForegroundService.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b$b;", "Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b extends AbstractC4446b {

            /* JADX INFO: renamed from: a */
            public static final b f15847a = new b();

            public b() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$b$c */
        /* JADX INFO: compiled from: ProtectionStateForegroundService.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b$c;", "Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class c extends AbstractC4446b {

            /* JADX INFO: renamed from: a */
            public static final c f15848a = new c();

            public c() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$b$d */
        /* JADX INFO: compiled from: ProtectionStateForegroundService.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b$d;", "Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;", "", "proxyServerName", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class d extends AbstractC4446b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final String proxyServerName;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(String proxyServerName) {
                super(null);
                Intrinsics3.m34267g(proxyServerName, "proxyServerName");
                this.proxyServerName = proxyServerName;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getProxyServerName() {
                return this.proxyServerName;
            }
        }

        public AbstractC4446b() {
        }

        public /* synthetic */ AbstractC4446b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$c */
    /* JADX INFO: compiled from: ProtectionStateForegroundService.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C4447c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f15850a;

        static {
            int[] iArr = new int[PauseDuration.values().length];
            try {
                iArr[PauseDuration.Seconds_30.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PauseDuration.Minutes_2.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PauseDuration.Minutes_5.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f15850a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$d */
    /* JADX INFO: compiled from: ProtectionStateForegroundService.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LK4/a;", "Landroid/content/Context;", "it", "Le7/E;", "a", "(LK4/a;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4448d extends Lambda implements Function2<ActionButtonPackager, Context, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f15851e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ProtectionStateForegroundService f15852i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4448d(Context context, ProtectionStateForegroundService protectionStateForegroundService) {
            super(2);
            this.f15851e = context;
            this.f15852i = protectionStateForegroundService;
        }

        /* JADX INFO: renamed from: a */
        public final void m16990a(ActionButtonPackager button, Context it) {
            Intrinsics3.m34267g(button, "$this$button");
            Intrinsics3.m34267g(it, "it");
            TextHolder text = button.getText();
            String string = this.f15851e.getString(this.f15852i.m16966m().mo39728d() ? C7996l.f29104Na : C7996l.f29188Pa);
            Intrinsics3.m34266f(string, "getString(...)");
            text.m29802h(string);
            Companion companion = ProtectionStateForegroundService.INSTANCE;
            Context applicationContext = this.f15852i.getApplicationContext();
            Intrinsics3.m34266f(applicationContext, "getApplicationContext(...)");
            button.m7191h(companion.m26381c(applicationContext, this.f15852i.m16966m().mo39728d() ? "Pause protection" : "Pause protection with timer"));
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(ActionButtonPackager actionButtonPackager, Context context) {
            m16990a(actionButtonPackager, context);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$e */
    /* JADX INFO: compiled from: ProtectionStateForegroundService.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LK4/a;", "Landroid/content/Context;", "it", "Le7/E;", "a", "(LK4/a;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4449e extends Lambda implements Function2<ActionButtonPackager, Context, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f15853e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Intent f15854i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4449e(Context context, Intent intent) {
            super(2);
            this.f15853e = context;
            this.f15854i = intent;
        }

        /* JADX INFO: renamed from: a */
        public final void m16991a(ActionButtonPackager button, Context it) {
            Intrinsics3.m34267g(button, "$this$button");
            Intrinsics3.m34267g(it, "it");
            TextHolder text = button.getText();
            String string = this.f15853e.getString(C7996l.f29062Ma);
            Intrinsics3.m34266f(string, "getString(...)");
            text.m29802h(string);
            button.m7191h(this.f15854i);
            button.m7190g(268435456);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(ActionButtonPackager actionButtonPackager, Context context) {
            m16991a(actionButtonPackager, context);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$f */
    /* JADX INFO: compiled from: ProtectionStateForegroundService.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LK4/a;", "Landroid/content/Context;", "it", "Le7/E;", "a", "(LK4/a;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4450f extends Lambda implements Function2<ActionButtonPackager, Context, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f15855e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ProtectionStateForegroundService f15856i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4450f(Context context, ProtectionStateForegroundService protectionStateForegroundService) {
            super(2);
            this.f15855e = context;
            this.f15856i = protectionStateForegroundService;
        }

        /* JADX INFO: renamed from: a */
        public final void m16992a(ActionButtonPackager button, Context it) {
            Intrinsics3.m34267g(button, "$this$button");
            Intrinsics3.m34267g(it, "it");
            TextHolder text = button.getText();
            String string = this.f15855e.getString(C7996l.f29146Oa);
            Intrinsics3.m34266f(string, "getString(...)");
            text.m29802h(string);
            Companion companion = ProtectionStateForegroundService.INSTANCE;
            Context applicationContext = this.f15856i.getApplicationContext();
            Intrinsics3.m34266f(applicationContext, "getApplicationContext(...)");
            button.m7191h(companion.m26381c(applicationContext, "Enable protection now from pause"));
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(ActionButtonPackager actionButtonPackager, Context context) {
            m16992a(actionButtonPackager, context);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$g */
    /* JADX INFO: compiled from: ProtectionStateForegroundService.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LK4/a;", "Landroid/content/Context;", "it", "Le7/E;", "a", "(LK4/a;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4451g extends Lambda implements Function2<ActionButtonPackager, Context, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f15857e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ProtectionStateForegroundService f15858i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4451g(Context context, ProtectionStateForegroundService protectionStateForegroundService) {
            super(2);
            this.f15857e = context;
            this.f15858i = protectionStateForegroundService;
        }

        /* JADX INFO: renamed from: a */
        public final void m16993a(ActionButtonPackager button, Context it) {
            Intrinsics3.m34267g(button, "$this$button");
            Intrinsics3.m34267g(it, "it");
            TextHolder text = button.getText();
            String string = this.f15857e.getString(C7996l.f29104Na);
            Intrinsics3.m34266f(string, "getString(...)");
            text.m29802h(string);
            Companion companion = ProtectionStateForegroundService.INSTANCE;
            Context applicationContext = this.f15858i.getApplicationContext();
            Intrinsics3.m34266f(applicationContext, "getApplicationContext(...)");
            button.m7191h(companion.m26381c(applicationContext, "Disable protection from pause"));
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(ActionButtonPackager actionButtonPackager, Context context) {
            m16993a(actionButtonPackager, context);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$h */
    /* JADX INFO: compiled from: ProtectionStateForegroundService.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LJ4/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Le7/E;", "a", "(LJ4/a;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4452h extends Lambda implements Function2<NotificationBuilderPackager, Context, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ State2 f15860i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ AbstractC4446b f15861j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ CurrentProtectionSessionStrategy.DataChanged f15862k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4452h(State2 state2, AbstractC4446b abstractC4446b, CurrentProtectionSessionStrategy.DataChanged dataChanged) {
            super(2);
            this.f15860i = state2;
            this.f15861j = abstractC4446b;
            this.f15862k = dataChanged;
        }

        /* JADX INFO: renamed from: a */
        public final void m16994a(NotificationBuilderPackager notificationBuilderPackager, Context context) {
            int i10;
            Intrinsics3.m34267g(notificationBuilderPackager, "$this$null");
            Intrinsics3.m34267g(context, "context");
            ProtectionStateForegroundService.this.m16963H(notificationBuilderPackager, context, this.f15860i, this.f15861j);
            ProtectionStateForegroundService.this.m16976w(notificationBuilderPackager, context, this.f15860i, this.f15861j, this.f15862k);
            ProtectionStateForegroundService.this.m16964k(notificationBuilderPackager, context, this.f15860i, this.f15861j);
            ProtectionStateForegroundService.this.m16977x(notificationBuilderPackager, context, this.f15860i);
            State2 state2 = this.f15860i;
            if (Intrinsics3.m34262b(state2, State2.i.f15925e) || Intrinsics3.m34262b(state2, State2.c.f15919e)) {
                i10 = C7989e.f27312A;
            } else if (Intrinsics3.m34262b(state2, State2.h.f15924e) || Intrinsics3.m34262b(state2, State2.f.f15922e)) {
                i10 = C7989e.f27322C;
            } else if (state2 instanceof State2.PausedTimer) {
                i10 = C7989e.f27327D;
            } else {
                i10 = Intrinsics3.m34262b(state2, State2.d.f15920e) ? C7989e.f27332E : C7989e.f27555z;
            }
            notificationBuilderPackager.m6850w(i10);
            ProtectionStateForegroundService.this.m16959D(this.f15860i, notificationBuilderPackager.getAndroidx.constraintlayout.core.motion.utils.TypedValues.Custom.S_COLOR java.lang.String());
            if (AndroidVersion.f36465a.m33752i()) {
                notificationBuilderPackager.m6849v(true);
            }
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(NotificationBuilderPackager notificationBuilderPackager, Context context) {
            m16994a(notificationBuilderPackager, context);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$i */
    /* JADX INFO: compiled from: ProtectionStateForegroundService.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LK4/b;", "Landroid/content/Context;", "it", "Le7/E;", "a", "(LK4/b;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4453i extends Lambda implements Function2<PendingIntentPackager, Context, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Context f15864i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4453i(Context context) {
            super(2);
            this.f15864i = context;
        }

        /* JADX INFO: renamed from: a */
        public final void m16995a(PendingIntentPackager onClick, Context it) {
            Intrinsics3.m34267g(onClick, "$this$onClick");
            Intrinsics3.m34267g(it, "it");
            onClick.m7191h(ProtectionStateForegroundService.this.m16969p().mo40360a(this.f15864i).setFlags(131072));
            onClick.m7190g(134217728);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(PendingIntentPackager pendingIntentPackager, Context context) {
            m16995a(pendingIntentPackager, context);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$j */
    /* JADX INFO: compiled from: ProtectionStateForegroundService.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LK4/b;", "Landroid/content/Context;", "it", "Le7/E;", "a", "(LK4/b;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4454j extends Lambda implements Function2<PendingIntentPackager, Context, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f15865e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4454j(Context context) {
            super(2);
            this.f15865e = context;
        }

        /* JADX INFO: renamed from: a */
        public final void m16996a(PendingIntentPackager onClick, Context it) {
            Intrinsics3.m34267g(onClick, "$this$onClick");
            Intrinsics3.m34267g(it, "it");
            Intent intent = new Intent(this.f15865e, (Class<?>) BackgroundLauncherActivity.class);
            intent.putExtra("START_PROTECTION_FROM_NOTIFICATION", true);
            intent.addFlags(276824064);
            onClick.m7191h(intent);
            onClick.m7190g(134217728);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(PendingIntentPackager pendingIntentPackager, Context context) {
            m16996a(pendingIntentPackager, context);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$k */
    /* JADX INFO: compiled from: ProtectionStateForegroundService.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LK4/b;", "Landroid/content/Context;", "it", "Le7/E;", "a", "(LK4/b;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4455k extends Lambda implements Function2<PendingIntentPackager, Context, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f15866e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4455k(Context context) {
            super(2);
            this.f15866e = context;
        }

        /* JADX INFO: renamed from: a */
        public final void m16997a(PendingIntentPackager onClick, Context it) {
            Intrinsics3.m34267g(onClick, "$this$onClick");
            Intrinsics3.m34267g(it, "it");
            onClick.m7191h(ProtectionStateForegroundService.INSTANCE.m26381c(this.f15866e, "Start protection"));
            onClick.m7190g(134217728);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(PendingIntentPackager pendingIntentPackager, Context context) {
            m16997a(pendingIntentPackager, context);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$l */
    /* JADX INFO: compiled from: ProtectionStateForegroundService.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4456l extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Intent f15868i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f15869j;

        /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$l$a */
        /* JADX INFO: compiled from: ProtectionStateForegroundService.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Intent f15870e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f15871i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ProtectionStateForegroundService f15872j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Intent intent, int i10, ProtectionStateForegroundService protectionStateForegroundService) {
                super(0);
                this.f15870e = intent;
                this.f15871i = i10;
                this.f15872j = protectionStateForegroundService;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AbstractC4446b dVar;
                String stringExtra;
                Intent intent = this.f15870e;
                String action = intent != null ? intent.getAction() : null;
                Intent intent2 = this.f15870e;
                State2 state2 = (intent2 == null || (stringExtra = intent2.getStringExtra("service state")) == null) ? null : (State2) ProtectionStateForegroundService.INSTANCE.m16986r().mo13517b(stringExtra, State2.INSTANCE);
                Intent intent3 = this.f15870e;
                Serializable serializableExtra = intent3 != null ? intent3.getSerializableExtra("data changed event") : null;
                CurrentProtectionSessionStrategy.DataChanged dataChanged = serializableExtra instanceof CurrentProtectionSessionStrategy.DataChanged ? (CurrentProtectionSessionStrategy.DataChanged) serializableExtra : null;
                Intent intent4 = this.f15870e;
                Boolean boolValueOf = intent4 != null ? Boolean.valueOf(intent4.getBooleanExtra("outbound proxy enabled", false)) : null;
                Intent intent5 = this.f15870e;
                Serializable serializableExtra2 = intent5 != null ? intent5.getSerializableExtra("outbound proxy name") : null;
                String str = serializableExtra2 instanceof String ? (String) serializableExtra2 : null;
                Intent intent6 = this.f15870e;
                Boolean boolValueOf2 = intent6 != null ? Boolean.valueOf(intent6.getBooleanExtra("integration enabled", false)) : null;
                Boolean bool = Boolean.TRUE;
                if (Intrinsics3.m34262b(boolValueOf2, bool)) {
                    dVar = AbstractC4446b.a.f15846a;
                } else if (str == null || str.length() == 0) {
                    dVar = AbstractC4446b.b.f15847a;
                } else {
                    dVar = !Intrinsics3.m34262b(boolValueOf, bool) ? AbstractC4446b.c.f15848a : new AbstractC4446b.d(str);
                }
                ProtectionStateForegroundService.INSTANCE.getLOG().info("Received command: action=" + action + " state=" + state2 + " startId=" + this.f15871i);
                this.f15872j.m16979z(action, state2, dataChanged, dVar);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4456l(Intent intent, int i10) {
            super(0);
            this.f15868i = intent;
            this.f15869j = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Respawner.f11701a.m12970g(ContextExtensions.m3748a(ProtectionStateForegroundService.this));
            ProtectionStateForegroundService.this.m16973t().getSingleThread().mo34931d(new a(this.f15868i, this.f15869j, ProtectionStateForegroundService.this));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$m */
    /* JADX INFO: compiled from: ProtectionStateForegroundService.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LK4/a;", "Landroid/content/Context;", "it", "Le7/E;", "a", "(LK4/a;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4457m extends Lambda implements Function2<ActionButtonPackager, Context, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f15873e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ProtectionStateForegroundService f15874i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4457m(Context context, ProtectionStateForegroundService protectionStateForegroundService) {
            super(2);
            this.f15873e = context;
            this.f15874i = protectionStateForegroundService;
        }

        /* JADX INFO: renamed from: a */
        public final void m16998a(ActionButtonPackager button, Context it) {
            Intrinsics3.m34267g(button, "$this$button");
            Intrinsics3.m34267g(it, "it");
            TextHolder text = button.getText();
            String string = this.f15873e.getString(C7996l.f29652ab);
            Intrinsics3.m34266f(string, "getString(...)");
            text.m29802h(string);
            Companion companion = ProtectionStateForegroundService.INSTANCE;
            Context applicationContext = this.f15874i.getApplicationContext();
            Intrinsics3.m34266f(applicationContext, "getApplicationContext(...)");
            button.m7191h(companion.m26381c(applicationContext, "Disable outbound proxy"));
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(ActionButtonPackager actionButtonPackager, Context context) {
            m16998a(actionButtonPackager, context);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$n */
    /* JADX INFO: compiled from: ProtectionStateForegroundService.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LK4/a;", "Landroid/content/Context;", "it", "Le7/E;", "a", "(LK4/a;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4458n extends Lambda implements Function2<ActionButtonPackager, Context, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f15875e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ProtectionStateForegroundService f15876i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4458n(Context context, ProtectionStateForegroundService protectionStateForegroundService) {
            super(2);
            this.f15875e = context;
            this.f15876i = protectionStateForegroundService;
        }

        /* JADX INFO: renamed from: a */
        public final void m16999a(ActionButtonPackager button, Context it) {
            Intrinsics3.m34267g(button, "$this$button");
            Intrinsics3.m34267g(it, "it");
            TextHolder text = button.getText();
            String string = this.f15875e.getString(C7996l.f29695bb);
            Intrinsics3.m34266f(string, "getString(...)");
            text.m29802h(string);
            Companion companion = ProtectionStateForegroundService.INSTANCE;
            Context applicationContext = this.f15876i.getApplicationContext();
            Intrinsics3.m34266f(applicationContext, "getApplicationContext(...)");
            button.m7191h(companion.m26381c(applicationContext, "Enable outbound proxy"));
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(ActionButtonPackager actionButtonPackager, Context context) {
            m16999a(actionButtonPackager, context);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$o */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4459o extends Lambda implements InterfaceC10177a<JsonSerializer2> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15877e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4459o(String str) {
            super(0);
            this.f15877e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [X3.c, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final JsonSerializer2 invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(JsonSerializer2.class), this.f15877e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$p */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4460p extends Lambda implements InterfaceC10177a<NotificationManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15878e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4460p(String str) {
            super(0);
            this.f15878e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [G0.c, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final NotificationManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(NotificationManager.class), this.f15878e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$q */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4461q extends Lambda implements InterfaceC10177a<ProtectionManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15879e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4461q(String str) {
            super(0);
            this.f15879e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T0.g, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final ProtectionManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(ProtectionManager.class), this.f15879e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$r */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4462r extends Lambda implements InterfaceC10177a<OutboundProxyManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15880e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4462r(String str) {
            super(0);
            this.f15880e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [I0.d, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final OutboundProxyManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(OutboundProxyManager.class), this.f15880e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$s */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4463s extends Lambda implements InterfaceC10177a<DistributionManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15881e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4463s(String str) {
            super(0);
            this.f15881e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, x.a] */
        @Override // p488t7.InterfaceC10177a
        public final DistributionManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(DistributionManager.class), this.f15881e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$t */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4464t extends Lambda implements InterfaceC10177a<ProtectionStateServiceSupporter> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15882e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4464t(String str) {
            super(0);
            this.f15882e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [com.adguard.android.service.protectionstate.b, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final ProtectionStateServiceSupporter invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(ProtectionStateServiceSupporter.class), this.f15882e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$u */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4465u extends Lambda implements InterfaceC10177a<Localization> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15883e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4465u(String str) {
            super(0);
            this.f15883e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [F5.f, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Localization invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Localization.class), this.f15883e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$v */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4466v extends Lambda implements InterfaceC10177a<NotificationIntentFactory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15884e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4466v(String str) {
            super(0);
            this.f15884e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, y2.j] */
        @Override // p488t7.InterfaceC10177a
        public final NotificationIntentFactory invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(NotificationIntentFactory.class), this.f15884e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$w */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4467w extends Lambda implements InterfaceC10177a<EventsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15885e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4467w(String str) {
            super(0);
            this.f15885e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [J3.t, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final EventsManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(EventsManager.class), this.f15885e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$x */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4468x extends Lambda implements InterfaceC10177a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15886e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4468x(String str) {
            super(0);
            this.f15886e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.N] */
        @Override // p488t7.InterfaceC10177a
        public final Threading invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Threading.class), this.f15886e);
        }
    }

    static {
        DI di = DI.f41138a;
        f15835s = LazyJVM.m27662b(new C4459o(null));
    }

    public ProtectionStateForegroundService() {
        DI di = DI.f41138a;
        this.notificationManager = LazyJVM.m27662b(new C4460p(null));
        this.protectionManager = LazyJVM.m27662b(new C4461q(null));
        this.outboundProxyManager = LazyJVM.m27662b(new C4462r(null));
        this.distributionManager = LazyJVM.m27662b(new C4463s(null));
        this.supporter = LazyJVM.m27662b(new C4464t(null));
        this.localization = LazyJVM.m27662b(new C4465u(null));
        this.notificationIntentFactory = LazyJVM.m27662b(new C4466v(null));
        this.eventsManager = LazyJVM.m27662b(new C4467w(null));
        this.threading = LazyJVM.m27662b(new C4468x(null));
    }

    /* JADX INFO: renamed from: A */
    public final void m16956A(State2 state, NotificationCompat.Builder builder) {
        INSTANCE.getLOG().info("Request 'process the protection state service is starting' received, the state: " + state);
        int i10 = AndroidVersion.f36465a.m33753j() ? BasicMeasure.EXACTLY : 1;
        int value = NotificationManager.c.f2473b.getValue();
        Notification notificationBuild = builder.build();
        Intrinsics3.m34266f(notificationBuild, "build(...)");
        ServiceExtensions.m24006a(this, value, notificationBuild, i10);
        this.started = true;
    }

    /* JADX INFO: renamed from: B */
    public final void m16957B(State2 state) {
        INSTANCE.getLOG().info("Request 'process the protection state service is stopping' received");
        if (state != null) {
            if (this.started) {
                stopForeground(false);
            }
            NotificationManager2.a.m10819c(m16970q(), ChannelInfo.Protection, NotificationManager.c.f2473b, m16975v(state, null, AbstractC4446b.b.f15847a), null, 8, null);
        } else if (this.started) {
            stopForeground(false);
            m16970q().m10791k(NotificationManager.c.f2473b);
        }
        this.started = false;
    }

    /* JADX INFO: renamed from: C */
    public final void m16958C(EventName2 eventName) {
        m16967n().mo6794c(new EventEntity2(eventName.getEventName(), EventRefererPage.ProtectionStateNotification.getTitle()));
    }

    /* JADX INFO: renamed from: D */
    public final void m16959D(State2 state, ColorHolder color) {
        if (Intrinsics3.m34262b(state, State2.i.f15925e) || Intrinsics3.m34262b(state, State2.c.f15919e) || (state instanceof State2.PausedTimer)) {
            Context applicationContext = getApplicationContext();
            Intrinsics3.m34266f(applicationContext, "getApplicationContext(...)");
            color.m1367e(Integer.valueOf(ColorExtensions.m40365a(applicationContext, C7986b.f27291l)));
        } else if (Intrinsics3.m34262b(state, State2.d.f15920e)) {
            Context applicationContext2 = getApplicationContext();
            Intrinsics3.m34266f(applicationContext2, "getApplicationContext(...)");
            color.m1367e(Integer.valueOf(ColorExtensions.m40365a(applicationContext2, C7986b.f27287h)));
        } else {
            if (AndroidVersion.f36465a.m33751h()) {
                color.m1366d();
                return;
            }
            Context applicationContext3 = getApplicationContext();
            Intrinsics3.m34266f(applicationContext3, "getApplicationContext(...)");
            color.m1367e(Integer.valueOf(ColorExtensions.m40365a(applicationContext3, C7986b.f27290k)));
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m16960E(NotificationBuilderPackager notificationBuilderPackager, Context context) {
        notificationBuilderPackager.m6832e(PendingIntentReceiver.Service, new C4457m(context, this));
    }

    /* JADX INFO: renamed from: F */
    public final void m16961F(NotificationBuilderPackager notificationBuilderPackager, Context context) {
        notificationBuilderPackager.m6832e(PendingIntentReceiver.Service, new C4458n(context, this));
    }

    /* JADX INFO: renamed from: G */
    public final void m16962G() {
        INSTANCE.getLOG().info("A user is starting the Protection from the notification");
        Unit unit = Unit.f31232a;
        ProtectionStarter.a.m11396a(m16972s(), null, 1, null);
    }

    /* JADX INFO: renamed from: H */
    public final void m16963H(NotificationBuilderPackager notificationBuilderPackager, Context context, State2 state2, AbstractC4446b abstractC4446b) {
        String string;
        int i10;
        int i11 = abstractC4446b instanceof AbstractC4446b.d ? C7996l.f29482Wa : C7996l.f29440Va;
        TextHolder title = notificationBuilderPackager.getTitle();
        if (Intrinsics3.m34262b(state2, State2.h.f15924e)) {
            string = context.getString(C7996l.f29524Xa);
        } else if (Intrinsics3.m34262b(state2, State2.g.f15923e)) {
            string = context.getString(i11);
        } else if (Intrinsics3.m34262b(state2, State2.f.f15922e)) {
            string = context.getString(C7996l.f29398Ua);
        } else if (Intrinsics3.m34262b(state2, State2.i.f15925e)) {
            string = context.getString(C7996l.f29566Ya);
        } else if (state2 instanceof State2.PausedTimer) {
            int i12 = C4447c.f15850a[((State2.PausedTimer) state2).getDuration().ordinal()];
            if (i12 == 1) {
                i10 = C7996l.f29314Sa;
            } else if (i12 == 2) {
                i10 = C7996l.f29272Ra;
            } else {
                if (i12 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                i10 = C7996l.f29356Ta;
            }
            string = context.getString(i10);
        } else {
            if (!Intrinsics3.m34262b(state2, State2.c.f15919e) && !Intrinsics3.m34262b(state2, State2.d.f15920e)) {
                throw new NoWhenBranchMatchedException();
            }
            string = context.getString(C7996l.f29230Qa);
        }
        Intrinsics3.m34264d(string);
        title.m29802h(string);
    }

    /* JADX INFO: renamed from: k */
    public final void m16964k(NotificationBuilderPackager notificationBuilderPackager, Context context, State2 state2, AbstractC4446b abstractC4446b) {
        if (!Intrinsics3.m34262b(state2, State2.g.f15923e)) {
            if (Intrinsics3.m34262b(state2, State2.h.f15924e) || Intrinsics3.m34262b(state2, State2.i.f15925e) || Intrinsics3.m34262b(state2, State2.c.f15919e) || Intrinsics3.m34262b(state2, State2.f.f15922e) || Intrinsics3.m34262b(state2, State2.d.f15920e) || !(state2 instanceof State2.PausedTimer)) {
                return;
            }
            PendingIntentReceiver pendingIntentReceiver = PendingIntentReceiver.Service;
            notificationBuilderPackager.m6832e(pendingIntentReceiver, new C4450f(context, this));
            notificationBuilderPackager.m6832e(pendingIntentReceiver, new C4451g(context, this));
            return;
        }
        notificationBuilderPackager.m6832e(PendingIntentReceiver.Service, new C4448d(context, this));
        if (abstractC4446b instanceof AbstractC4446b.d) {
            m16960E(notificationBuilderPackager, context);
        } else if (abstractC4446b instanceof AbstractC4446b.c) {
            m16961F(notificationBuilderPackager, context);
        } else if (!(abstractC4446b instanceof AbstractC4446b.a)) {
            boolean z9 = abstractC4446b instanceof AbstractC4446b.b;
        }
        Intent intentMo40361b = m16969p().mo40361b(context, NotificationRoute.Assistant);
        if (intentMo40361b != null) {
            notificationBuilderPackager.m6832e(PendingIntentReceiver.Activity, new C4449e(context, intentMo40361b));
        }
    }

    /* JADX INFO: renamed from: l */
    public final NotificationCompat.Builder m16965l(State2 state, CurrentProtectionSessionStrategy.DataChanged dataChanged, AbstractC4446b proxyState) {
        return NotificationManager2.a.m10817a(m16970q(), ChannelInfo.Protection, NotificationManager.c.f2473b, m16975v(state, dataChanged, proxyState), null, 8, null);
    }

    /* JADX INFO: renamed from: m */
    public final DistributionManager m16966m() {
        return (DistributionManager) this.distributionManager.getValue();
    }

    /* JADX INFO: renamed from: n */
    public final EventsManager m16967n() {
        return (EventsManager) this.eventsManager.getValue();
    }

    /* JADX INFO: renamed from: o */
    public final Localization m16968o() {
        return (Localization) this.localization.getValue();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        INSTANCE.getLOG().info("Foreground service is creating...");
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        m16970q().m10791k(NotificationManager.c.f2473b);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        m16974u().getBackground().mo34931d(new C4456l(intent, startId));
        return 2;
    }

    /* JADX INFO: renamed from: p */
    public final NotificationIntentFactory m16969p() {
        return (NotificationIntentFactory) this.notificationIntentFactory.getValue();
    }

    /* JADX INFO: renamed from: q */
    public final NotificationManager m16970q() {
        return (NotificationManager) this.notificationManager.getValue();
    }

    /* JADX INFO: renamed from: r */
    public final OutboundProxyManager m16971r() {
        return (OutboundProxyManager) this.outboundProxyManager.getValue();
    }

    /* JADX INFO: renamed from: s */
    public final ProtectionManager m16972s() {
        return (ProtectionManager) this.protectionManager.getValue();
    }

    /* JADX INFO: renamed from: t */
    public final ProtectionStateServiceSupporter m16973t() {
        return (ProtectionStateServiceSupporter) this.supporter.getValue();
    }

    /* JADX INFO: renamed from: u */
    public final Threading m16974u() {
        return (Threading) this.threading.getValue();
    }

    /* JADX INFO: renamed from: v */
    public final Function2<NotificationBuilderPackager, Context, Unit> m16975v(State2 state, CurrentProtectionSessionStrategy.DataChanged dataChanged, AbstractC4446b proxyState) {
        return new C4452h(state, proxyState, dataChanged);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00cc  */
    /* JADX INFO: renamed from: w */
    public final void m16976w(NotificationBuilderPackager notificationBuilderPackager, Context context, State2 state2, AbstractC4446b abstractC4446b, CurrentProtectionSessionStrategy.DataChanged dataChanged) {
        CharSequence string;
        TextHolder message = notificationBuilderPackager.getMessage();
        if (Intrinsics3.m34262b(state2, State2.h.f15924e) || Intrinsics3.m34262b(state2, State2.f.f15922e)) {
            string = context.getString(C7996l.f29866fb);
        } else if (Intrinsics3.m34262b(state2, State2.g.f15923e)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (dataChanged == null) {
                spannableStringBuilder.append((CharSequence) context.getString(C7996l.f29737cb));
            } else {
                CurrentProtectionSessionStrategy.DataChanged dataChanged2 = (dataChanged.getSaved() == 0 || (dataChanged.getBlockedAdsCount() == 0 && dataChanged.getBlockedTrackersCount() == 0 && dataChanged.getBlockedThreatsCount() == 0)) ? null : dataChanged;
                if (dataChanged2 != null) {
                    Tuples tuplesM27680a = Tuples3.m27680a(TupleDoubleDataUnitExtensions.m28762f(DataConverter.m40422b(DataConverters.m13956b(DataConverters.f12628a, m16968o(), null, 2, null), dataChanged2.getBlockedThreatsCount() + dataChanged2.getBlockedAdsCount() + dataChanged2.getBlockedTrackersCount(), 0, 2, null), context), TupleDoubleDataUnitExtensions.m28757a(DataConverter.m40422b(new InformationQuantityConverter(), dataChanged.getSaved(), 0, 2, null), context));
                    if (tuplesM27680a != null) {
                        String str = (String) tuplesM27680a.m27664a();
                        String str2 = (String) tuplesM27680a.m27665b();
                        spannableStringBuilder.append((CharSequence) context.getString(C7996l.f29952hb, str));
                        Intrinsics3.m34266f(spannableStringBuilder.append('\n'), "append(...)");
                        spannableStringBuilder.append((CharSequence) context.getString(C7996l.f29995ib, str2));
                    } else {
                        spannableStringBuilder.append((CharSequence) context.getString(C7996l.f29737cb));
                    }
                } else {
                    spannableStringBuilder.append((CharSequence) context.getString(C7996l.f29737cb));
                }
            }
            if (abstractC4446b instanceof AbstractC4446b.d) {
                String proxyServerName = ((AbstractC4446b.d) abstractC4446b).getProxyServerName();
                Intrinsics3.m34266f(spannableStringBuilder.append('\n'), "append(...)");
                Intrinsics3.m34266f(spannableStringBuilder.append('\n'), "append(...)");
                int i10 = C7996l.f29780db;
                spannableStringBuilder.append((CharSequence) (i10 != 0 ? HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[]{proxyServerName}, 1)), 63) : null));
            }
            string = spannableStringBuilder.subSequence(0, spannableStringBuilder.length());
        } else if (state2 instanceof State2.PausedTimer) {
            string = "";
        } else if (Intrinsics3.m34262b(state2, State2.d.f15920e)) {
            string = context.getString(C7996l.f29823eb);
        } else {
            if (!Intrinsics3.m34262b(state2, State2.i.f15925e) && !Intrinsics3.m34262b(state2, State2.c.f15919e)) {
                throw new NoWhenBranchMatchedException();
            }
            string = context.getString(C7996l.f29909gb);
        }
        Intrinsics3.m34264d(string);
        message.m29802h(string);
    }

    /* JADX INFO: renamed from: x */
    public final void m16977x(NotificationBuilderPackager notificationBuilderPackager, Context context, State2 state2) {
        if (Intrinsics3.m34262b(state2, State2.h.f15924e) || Intrinsics3.m34262b(state2, State2.g.f15923e) || Intrinsics3.m34262b(state2, State2.f.f15922e)) {
            notificationBuilderPackager.m6844q(PendingIntentReceiver.Activity, new C4453i(context));
            return;
        }
        if (Intrinsics3.m34262b(state2, State2.c.f15919e) || (state2 instanceof State2.PausedTimer) || Intrinsics3.m34262b(state2, State2.i.f15925e) || Intrinsics3.m34262b(state2, State2.d.f15920e)) {
            if (AndroidVersion.f36465a.m33751h()) {
                notificationBuilderPackager.m6844q(PendingIntentReceiver.Activity, new C4454j(context));
            } else {
                notificationBuilderPackager.m6844q(PendingIntentReceiver.Service, new C4455k(context));
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m16978y() {
        INSTANCE.getLOG().info("A user is pausing the Protection from the notification");
        Unit unit = Unit.f31232a;
        m16972s().m11283I0(StateInfo.c.b.f9919a);
    }

    /* JADX INFO: renamed from: z */
    public final void m16979z(String action, State2 state, CurrentProtectionSessionStrategy.DataChanged dataChanged, AbstractC4446b proxyState) {
        Companion companion = INSTANCE;
        if (Intrinsics3.m34262b(action, companion.getACTION_START())) {
            if (state == null) {
                companion.getLOG().info("Do nothing, state is null");
                return;
            }
            m16956A(state, m16965l(state, dataChanged, proxyState));
            if (m16973t().getPausedTimerEventTracker().m17000a(state)) {
                m16958C(EventName2.ForegroundServiceProtectionStateTitlePausedTimer);
                return;
            }
            return;
        }
        if (Intrinsics3.m34262b(action, companion.getACTION_STOP())) {
            m16973t().getPausedTimerEventTracker().m17001b();
            m16957B(state);
            return;
        }
        if (Intrinsics3.m34262b(action, "Start protection")) {
            m16962G();
            return;
        }
        if (Intrinsics3.m34262b(action, "Pause protection")) {
            m16978y();
            return;
        }
        if (Intrinsics3.m34262b(action, "Enable protection now from pause")) {
            m16958C(EventName2.NotificationEnableNowClick);
            m16962G();
            return;
        }
        if (Intrinsics3.m34262b(action, "Disable protection from pause")) {
            m16958C(EventName2.NotificationDisableClick);
            m16978y();
            return;
        }
        if (Intrinsics3.m34262b(action, "Pause protection with timer")) {
            companion.getLOG().info("A user is pausing the Protection with a timer from the notification");
            Unit unit = Unit.f31232a;
            if (m16966m().mo39728d()) {
                companion.getLOG().info("The pause feature is disabled by distribution settings, pausing without a timer");
                m16972s().m11283I0(StateInfo.c.b.f9919a);
                return;
            } else {
                m16958C(EventName2.NotificationPauseTimerClick);
                m16972s().m11285K0();
                return;
            }
        }
        if (Intrinsics3.m34262b(action, "Disable outbound proxy")) {
            companion.getLOG().info("A user is disabling the outbound proxy from the notification");
            Unit unit2 = Unit.f31232a;
            m16971r().mo4584s8(false);
        } else {
            if (!Intrinsics3.m34262b(action, "Enable outbound proxy")) {
                companion.getLOG().info("Do nothing, unknown action: " + action);
                return;
            }
            companion.getLOG().info("A user is enabling the outbound proxy from the notification");
            Unit unit3 = Unit.f31232a;
            if (m16971r().mo4578h5() != null) {
                m16971r().mo4584s8(true);
            } else {
                companion.getLOG().warn("Cannot enable outbound proxy: no proxy selected");
            }
        }
    }
}
