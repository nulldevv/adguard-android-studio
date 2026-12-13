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
import com.adguard.android.p269ui.activity.BackgroundLauncherActivity;
import com.adguard.mobile.multikit.common.p274ui.extension.ServiceExtensions;
import java.io.Serializable;
import java.util.Arrays;
import p010B0.ChannelInfo;
import p010B0.NotificationManager;
import p012B2.ColorExtensions;
import p014B4.Localization;
import p016B6.InterfaceC0107a;
import p019C0.OutboundProxyManager;
import p085J3.NotificationBuilderPackager;
import p094K3.ActionButtonPackager;
import p094K3.PendingIntentPackager;
import p094K3.PendingIntentReceiver;
import p111M2.EventEntity;
import p111M2.EventsManager;
import p118N0.ProtectionManager;
import p118N0.ProtectionStarter;
import p118N0.StateInfo;
import p146Q1.NotificationIntentFactory;
import p146Q1.NotificationRoute;
import p191V1.ContextExtensions;
import p228Z2.Respawner;
import p236a1.CurrentProtectionSessionStrategy;
import p238a3.JsonSerializer2;
import p289e.C5307b;
import p289e.C5309d;
import p289e.C5315j;
import p292e2.DataConverters;
import p294e4.ColorHolder;
import p294e4.TextHolder;
import p309g.TupleDoubleDataUnitExtensions;
import p313g3.AbstractServiceCompanion;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Tuples;
import p376m6.Tuples3;
import p376m6.Unit;
import p382n2.AndroidVersion;
import p402p2.Threading;
import p454u4.DataConverter;
import p459v.DistributionManager;
import p464v4.InformationQuantityConverter;
import p479x.EventName;
import p479x.EventRefererPage;
import p492y2.DI;
import p512P3.NotificationManager2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: ProtectionStateForegroundService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 N2\u00020\u0001:\u0002ijB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\r\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\n\u0010\u0017\u001a\u00060\u0015j\u0002`\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010\u001c\u001a\u00060\u0015j\u0002`\u00162\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ;\u0010!\u001a\u0014\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\f0\u001e2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010%\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J+\u0010(\u001a\u00020\f*\u00020\u001f2\u0006\u0010'\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b(\u0010)J+\u0010*\u001a\u00020\f*\u00020\u001f2\u0006\u0010'\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b*\u0010)J5\u0010+\u001a\u00020\f*\u00020\u001f2\u0006\u0010'\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b+\u0010,J#\u0010-\u001a\u00020\f*\u00020\u001f2\u0006\u0010'\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b-\u0010.J\u001b\u0010/\u001a\u00020\f*\u00020\u001f2\u0006\u0010'\u001a\u00020 H\u0002¢\u0006\u0004\b/\u00100J\u001b\u00101\u001a\u00020\f*\u00020\u001f2\u0006\u0010'\u001a\u00020 H\u0002¢\u0006\u0004\b1\u00100J\u000f\u00102\u001a\u00020\fH\u0016¢\u0006\u0004\b2\u0010\u0003J)\u00108\u001a\u0002052\b\u00104\u001a\u0004\u0018\u0001032\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u000205H\u0016¢\u0006\u0004\b8\u00109J\u001b\u0010;\u001a\u0004\u0018\u00010:2\b\u00104\u001a\u0004\u0018\u000103H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\fH\u0016¢\u0006\u0004\b=\u0010\u0003R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u001b\u0010G\u001a\u00020B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u001b\u0010L\u001a\u00020H8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010D\u001a\u0004\bJ\u0010KR\u001b\u0010P\u001a\u00020M8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010D\u001a\u0004\bN\u0010OR\u001b\u0010T\u001a\u00020Q8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010D\u001a\u0004\bR\u0010SR\u001b\u0010X\u001a\u00020U8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bR\u0010D\u001a\u0004\bV\u0010WR\u001b\u0010]\u001a\u00020Y8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010D\u001a\u0004\b[\u0010\\R\u001b\u0010a\u001a\u00020^8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b[\u0010D\u001a\u0004\b_\u0010`R\u001b\u0010d\u001a\u00020b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b_\u0010D\u001a\u0004\bZ\u0010cR\u001b\u0010h\u001a\u00020e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010D\u001a\u0004\bf\u0010g¨\u0006k"}, m19802d2 = {"Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;", "Landroid/app/Service;", "<init>", "()V", "", "action", "Lcom/adguard/android/service/protectionstate/c;", "state", "La1/a$a;", "dataChanged", "Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;", "proxyState", "Lm6/E;", "z", "(Ljava/lang/String;Lcom/adguard/android/service/protectionstate/c;La1/a$a;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;)V", "G", "y", "Lx/d;", "eventName", "C", "(Lx/d;)V", "Landroidx/core/app/NotificationCompat$Builder;", "Lcom/adguard/android/management/notification/NotificationBuilder;", "builder", "A", "(Lcom/adguard/android/service/protectionstate/c;Landroidx/core/app/NotificationCompat$Builder;)V", "B", "(Lcom/adguard/android/service/protectionstate/c;)V", "l", "(Lcom/adguard/android/service/protectionstate/c;La1/a$a;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;)Landroidx/core/app/NotificationCompat$Builder;", "Lkotlin/Function2;", "LJ3/a;", "Landroid/content/Context;", "v", "(Lcom/adguard/android/service/protectionstate/c;La1/a$a;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;)Lkotlin/jvm/functions/Function2;", "Le4/a;", TypedValues.Custom.S_COLOR, "D", "(Lcom/adguard/android/service/protectionstate/c;Le4/a;)V", CoreConstants.CONTEXT_SCOPE_VALUE, "H", "(LJ3/a;Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;)V", "k", "w", "(LJ3/a;Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;La1/a$a;)V", "x", "(LJ3/a;Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;)V", "E", "(LJ3/a;Landroid/content/Context;)V", "F", "onCreate", "Landroid/content/Intent;", "intent", "", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "onDestroy", "", "e", "Z", "started", "LB0/c;", IntegerTokenConverter.CONVERTER_KEY, "Lm6/g;", "q", "()LB0/c;", "notificationManager", "LN0/g;", "j", "s", "()LN0/g;", "protectionManager", "LC0/d;", "r", "()LC0/d;", "outboundProxyManager", "Lv/a;", "m", "()Lv/a;", "distributionManager", "Lcom/adguard/android/service/protectionstate/b;", "t", "()Lcom/adguard/android/service/protectionstate/b;", "supporter", "LB4/f;", "n", "o", "()LB4/f;", "localization", "LQ1/h;", "p", "()LQ1/h;", "notificationIntentFactory", "LM2/s;", "()LM2/s;", "eventsManager", "Lp2/M;", "u", "()Lp2/M;", "threading", "a", "b", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ProtectionStateForegroundService extends Service {

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: s */
    public static final Lazy5<JsonSerializer2> f9452s;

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
    @Metadata(m19801d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004JA\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0014JK\u0010\u0017\u001a\u00020\u0016*\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010 R\u0014\u0010\"\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010 R\u0014\u0010#\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010 R\u0014\u0010$\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010 R\u0014\u0010%\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010 R\u0014\u0010&\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010 R\u0014\u0010'\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010 R\u0014\u0010(\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010 R\u0014\u0010)\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010 R\u0014\u0010*\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010 R\u0014\u0010+\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b+\u0010 ¨\u0006,"}, m19802d2 = {"Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;", "Lg3/a;", "Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lcom/adguard/android/service/protectionstate/c;", "state", "La1/a$a;", "dataChanged", "", "proxyServerName", "", "outboundProxyEnabled", "integrationEnabled", "Lm6/E;", "s", "(Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;La1/a$a;Ljava/lang/String;ZZ)V", "t", "(Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;)V", "action", "Landroid/content/Intent;", "q", "(Landroid/content/Context;Ljava/lang/String;Lcom/adguard/android/service/protectionstate/c;La1/a$a;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)Landroid/content/Intent;", "La3/c;", "jsonSerializer$delegate", "Lm6/g;", "r", "()La3/c;", "jsonSerializer", "ACTION_DISABLE_FROM_PAUSE", "Ljava/lang/String;", "ACTION_DISABLE_OUTBOUND_PROXY", "ACTION_ENABLE_NOW_FROM_PAUSE", "ACTION_ENABLE_OUTBOUND_PROXY", "ACTION_PAUSE_PROTECTION", "ACTION_PAUSE_PROTECTION_TIMER", "ACTION_START_PROTECTION", "EXTRA_DATA_CHANGED_EVENT", "EXTRA_INTEGRATION_ENABLED", "EXTRA_OUTBOUND_PROXY_ENABLED", "EXTRA_OUTBOUND_PROXY_NAME", "EXTRA_STATE", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion extends AbstractServiceCompanion<ProtectionStateForegroundService> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: q */
        public final Intent m10864q(Context context, String str, State2 state2, CurrentProtectionSessionStrategy.DataChanged dataChanged, String str2, Boolean bool, Boolean bool2) {
            Intent intentM15091c = m15091c(context, str);
            String strMo8708c = ProtectionStateForegroundService.INSTANCE.m10865r().mo8708c(state2);
            if (strMo8708c != null) {
                intentM15091c.putExtra("service state", strMo8708c);
            }
            if (dataChanged != null) {
                intentM15091c.putExtra("data changed event", dataChanged);
            }
            if (str2 != null) {
                intentM15091c.putExtra("outbound proxy name", str2);
            }
            if (bool != null) {
                intentM15091c.putExtra("outbound proxy enabled", bool.booleanValue());
            }
            if (bool2 != null) {
                intentM15091c.putExtra("integration enabled", bool2.booleanValue());
            }
            return intentM15091c;
        }

        /* JADX INFO: renamed from: r */
        public final JsonSerializer2 m10865r() {
            return (JsonSerializer2) ProtectionStateForegroundService.f9452s.getValue();
        }

        /* JADX INFO: renamed from: s */
        public final void m10866s(Context context, State2 state, CurrentProtectionSessionStrategy.DataChanged dataChanged, String proxyServerName, boolean outboundProxyEnabled, boolean integrationEnabled) {
            Intrinsics.m19859f(context, "context");
            Intrinsics.m19859f(state, "state");
            m15097i(context, m10864q(context, getACTION_START(), state, dataChanged, proxyServerName, Boolean.valueOf(outboundProxyEnabled), Boolean.valueOf(integrationEnabled)));
        }

        /* JADX INFO: renamed from: t */
        public final void m10867t(Context context, State2 state) {
            Intrinsics.m19859f(context, "context");
            Intrinsics.m19859f(state, "state");
            m15094f(context, m10864q(context, getACTION_STOP(), state, null, null, null, null));
        }

        public Companion() {
            super(Reflection.m19809b(ProtectionStateForegroundService.class));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$b */
    /* JADX INFO: compiled from: ProtectionStateForegroundService.kt */
    @Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m19802d2 = {"Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;", "", "<init>", "()V", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b$a;", "Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b$b;", "Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b$c;", "Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b$d;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static abstract class AbstractC3620b {

        /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$b$a */
        /* JADX INFO: compiled from: ProtectionStateForegroundService.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b$a;", "Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class a extends AbstractC3620b {

            /* JADX INFO: renamed from: a */
            public static final a f9463a = new a();

            public a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$b$b */
        /* JADX INFO: compiled from: ProtectionStateForegroundService.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b$b;", "Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class b extends AbstractC3620b {

            /* JADX INFO: renamed from: a */
            public static final b f9464a = new b();

            public b() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$b$c */
        /* JADX INFO: compiled from: ProtectionStateForegroundService.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b$c;", "Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class c extends AbstractC3620b {

            /* JADX INFO: renamed from: a */
            public static final c f9465a = new c();

            public c() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$b$d */
        /* JADX INFO: compiled from: ProtectionStateForegroundService.kt */
        @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m19802d2 = {"Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b$d;", "Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;", "", "proxyServerName", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class d extends AbstractC3620b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final String proxyServerName;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(String proxyServerName) {
                super(null);
                Intrinsics.m19859f(proxyServerName, "proxyServerName");
                this.proxyServerName = proxyServerName;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getProxyServerName() {
                return this.proxyServerName;
            }
        }

        public AbstractC3620b() {
        }

        public /* synthetic */ AbstractC3620b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$c */
    /* JADX INFO: compiled from: ProtectionStateForegroundService.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C3621c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f9467a;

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
            f9467a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$d */
    /* JADX INFO: compiled from: ProtectionStateForegroundService.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LK3/a;", "Landroid/content/Context;", "it", "Lm6/E;", "a", "(LK3/a;Landroid/content/Context;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3622d extends Lambda implements Function2<ActionButtonPackager, Context, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f9468e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ProtectionStateForegroundService f9469i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3622d(Context context, ProtectionStateForegroundService protectionStateForegroundService) {
            super(2);
            this.f9468e = context;
            this.f9469i = protectionStateForegroundService;
        }

        /* JADX INFO: renamed from: a */
        public final void m10869a(ActionButtonPackager button, Context it) {
            Intrinsics.m19859f(button, "$this$button");
            Intrinsics.m19859f(it, "it");
            TextHolder text = button.getText();
            String string = this.f9468e.getString(this.f9469i.m10845m().mo25415b() ? C5315j.f12704h0 : C5315j.f12716j0);
            Intrinsics.m19858e(string, "getString(...)");
            text.m14502g(string);
            Companion companion = ProtectionStateForegroundService.INSTANCE;
            Context applicationContext = this.f9469i.getApplicationContext();
            Intrinsics.m19858e(applicationContext, "getApplicationContext(...)");
            button.m3319h(companion.m15091c(applicationContext, this.f9469i.m10845m().mo25415b() ? "Pause protection" : "Pause protection with timer"));
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(ActionButtonPackager actionButtonPackager, Context context) {
            m10869a(actionButtonPackager, context);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$e */
    /* JADX INFO: compiled from: ProtectionStateForegroundService.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LK3/a;", "Landroid/content/Context;", "it", "Lm6/E;", "a", "(LK3/a;Landroid/content/Context;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3623e extends Lambda implements Function2<ActionButtonPackager, Context, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f9470e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Intent f9471i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3623e(Context context, Intent intent) {
            super(2);
            this.f9470e = context;
            this.f9471i = intent;
        }

        /* JADX INFO: renamed from: a */
        public final void m10870a(ActionButtonPackager button, Context it) {
            Intrinsics.m19859f(button, "$this$button");
            Intrinsics.m19859f(it, "it");
            TextHolder text = button.getText();
            String string = this.f9470e.getString(C5315j.f12698g0);
            Intrinsics.m19858e(string, "getString(...)");
            text.m14502g(string);
            button.m3319h(this.f9471i);
            button.m3318g(268435456);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(ActionButtonPackager actionButtonPackager, Context context) {
            m10870a(actionButtonPackager, context);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$f */
    /* JADX INFO: compiled from: ProtectionStateForegroundService.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LK3/a;", "Landroid/content/Context;", "it", "Lm6/E;", "a", "(LK3/a;Landroid/content/Context;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3624f extends Lambda implements Function2<ActionButtonPackager, Context, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f9472e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ProtectionStateForegroundService f9473i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3624f(Context context, ProtectionStateForegroundService protectionStateForegroundService) {
            super(2);
            this.f9472e = context;
            this.f9473i = protectionStateForegroundService;
        }

        /* JADX INFO: renamed from: a */
        public final void m10871a(ActionButtonPackager button, Context it) {
            Intrinsics.m19859f(button, "$this$button");
            Intrinsics.m19859f(it, "it");
            TextHolder text = button.getText();
            String string = this.f9472e.getString(C5315j.f12710i0);
            Intrinsics.m19858e(string, "getString(...)");
            text.m14502g(string);
            Companion companion = ProtectionStateForegroundService.INSTANCE;
            Context applicationContext = this.f9473i.getApplicationContext();
            Intrinsics.m19858e(applicationContext, "getApplicationContext(...)");
            button.m3319h(companion.m15091c(applicationContext, "Enable protection now from pause"));
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(ActionButtonPackager actionButtonPackager, Context context) {
            m10871a(actionButtonPackager, context);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$g */
    /* JADX INFO: compiled from: ProtectionStateForegroundService.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LK3/a;", "Landroid/content/Context;", "it", "Lm6/E;", "a", "(LK3/a;Landroid/content/Context;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3625g extends Lambda implements Function2<ActionButtonPackager, Context, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f9474e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ProtectionStateForegroundService f9475i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3625g(Context context, ProtectionStateForegroundService protectionStateForegroundService) {
            super(2);
            this.f9474e = context;
            this.f9475i = protectionStateForegroundService;
        }

        /* JADX INFO: renamed from: a */
        public final void m10872a(ActionButtonPackager button, Context it) {
            Intrinsics.m19859f(button, "$this$button");
            Intrinsics.m19859f(it, "it");
            TextHolder text = button.getText();
            String string = this.f9474e.getString(C5315j.f12704h0);
            Intrinsics.m19858e(string, "getString(...)");
            text.m14502g(string);
            Companion companion = ProtectionStateForegroundService.INSTANCE;
            Context applicationContext = this.f9475i.getApplicationContext();
            Intrinsics.m19858e(applicationContext, "getApplicationContext(...)");
            button.m3319h(companion.m15091c(applicationContext, "Disable protection from pause"));
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(ActionButtonPackager actionButtonPackager, Context context) {
            m10872a(actionButtonPackager, context);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$h */
    /* JADX INFO: compiled from: ProtectionStateForegroundService.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LJ3/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lm6/E;", "a", "(LJ3/a;Landroid/content/Context;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3626h extends Lambda implements Function2<NotificationBuilderPackager, Context, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ State2 f9477i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ AbstractC3620b f9478j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ CurrentProtectionSessionStrategy.DataChanged f9479k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3626h(State2 state2, AbstractC3620b abstractC3620b, CurrentProtectionSessionStrategy.DataChanged dataChanged) {
            super(2);
            this.f9477i = state2;
            this.f9478j = abstractC3620b;
            this.f9479k = dataChanged;
        }

        /* JADX INFO: renamed from: a */
        public final void m10873a(NotificationBuilderPackager notificationBuilderPackager, Context context) {
            int i9;
            Intrinsics.m19859f(notificationBuilderPackager, "$this$null");
            Intrinsics.m19859f(context, "context");
            ProtectionStateForegroundService.this.m10842H(notificationBuilderPackager, context, this.f9477i, this.f9478j);
            ProtectionStateForegroundService.this.m10855w(notificationBuilderPackager, context, this.f9477i, this.f9478j, this.f9479k);
            ProtectionStateForegroundService.this.m10843k(notificationBuilderPackager, context, this.f9477i, this.f9478j);
            ProtectionStateForegroundService.this.m10856x(notificationBuilderPackager, context, this.f9477i);
            State2 state2 = this.f9477i;
            if (Intrinsics.m19854a(state2, State2.i.f9542e) || Intrinsics.m19854a(state2, State2.c.f9536e)) {
                i9 = C5309d.f12209c;
            } else if (Intrinsics.m19854a(state2, State2.h.f9541e) || Intrinsics.m19854a(state2, State2.f.f9539e)) {
                i9 = C5309d.f12211e;
            } else if (state2 instanceof State2.PausedTimer) {
                i9 = C5309d.f12212f;
            } else {
                i9 = Intrinsics.m19854a(state2, State2.d.f9537e) ? C5309d.f12213g : C5309d.f12208b;
            }
            notificationBuilderPackager.m2941w(i9);
            ProtectionStateForegroundService.this.m10838D(this.f9477i, notificationBuilderPackager.getAndroidx.constraintlayout.core.motion.utils.TypedValues.Custom.S_COLOR java.lang.String());
            if (AndroidVersion.f18740a.m21836i()) {
                notificationBuilderPackager.m2940v(true);
            }
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(NotificationBuilderPackager notificationBuilderPackager, Context context) {
            m10873a(notificationBuilderPackager, context);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$i */
    /* JADX INFO: compiled from: ProtectionStateForegroundService.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LK3/b;", "Landroid/content/Context;", "it", "Lm6/E;", "a", "(LK3/b;Landroid/content/Context;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3627i extends Lambda implements Function2<PendingIntentPackager, Context, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Context f9481i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3627i(Context context) {
            super(2);
            this.f9481i = context;
        }

        /* JADX INFO: renamed from: a */
        public final void m10874a(PendingIntentPackager onClick, Context it) {
            Intrinsics.m19859f(onClick, "$this$onClick");
            Intrinsics.m19859f(it, "it");
            onClick.m3319h(ProtectionStateForegroundService.this.m10848p().mo5368a(this.f9481i).setFlags(131072));
            onClick.m3318g(134217728);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(PendingIntentPackager pendingIntentPackager, Context context) {
            m10874a(pendingIntentPackager, context);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$j */
    /* JADX INFO: compiled from: ProtectionStateForegroundService.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LK3/b;", "Landroid/content/Context;", "it", "Lm6/E;", "a", "(LK3/b;Landroid/content/Context;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3628j extends Lambda implements Function2<PendingIntentPackager, Context, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f9482e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3628j(Context context) {
            super(2);
            this.f9482e = context;
        }

        /* JADX INFO: renamed from: a */
        public final void m10875a(PendingIntentPackager onClick, Context it) {
            Intrinsics.m19859f(onClick, "$this$onClick");
            Intrinsics.m19859f(it, "it");
            Intent intent = new Intent(this.f9482e, (Class<?>) BackgroundLauncherActivity.class);
            intent.putExtra("START_PROTECTION_FROM_NOTIFICATION", true);
            intent.addFlags(276824064);
            onClick.m3319h(intent);
            onClick.m3318g(134217728);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(PendingIntentPackager pendingIntentPackager, Context context) {
            m10875a(pendingIntentPackager, context);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$k */
    /* JADX INFO: compiled from: ProtectionStateForegroundService.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LK3/b;", "Landroid/content/Context;", "it", "Lm6/E;", "a", "(LK3/b;Landroid/content/Context;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3629k extends Lambda implements Function2<PendingIntentPackager, Context, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f9483e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3629k(Context context) {
            super(2);
            this.f9483e = context;
        }

        /* JADX INFO: renamed from: a */
        public final void m10876a(PendingIntentPackager onClick, Context it) {
            Intrinsics.m19859f(onClick, "$this$onClick");
            Intrinsics.m19859f(it, "it");
            onClick.m3319h(ProtectionStateForegroundService.INSTANCE.m15091c(this.f9483e, "Start protection"));
            onClick.m3318g(134217728);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(PendingIntentPackager pendingIntentPackager, Context context) {
            m10876a(pendingIntentPackager, context);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$l */
    /* JADX INFO: compiled from: ProtectionStateForegroundService.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3630l extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Intent f9485i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f9486j;

        /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$l$a */
        /* JADX INFO: compiled from: ProtectionStateForegroundService.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Intent f9487e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f9488i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ProtectionStateForegroundService f9489j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Intent intent, int i9, ProtectionStateForegroundService protectionStateForegroundService) {
                super(0);
                this.f9487e = intent;
                this.f9488i = i9;
                this.f9489j = protectionStateForegroundService;
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AbstractC3620b dVar;
                String stringExtra;
                Intent intent = this.f9487e;
                String action = intent != null ? intent.getAction() : null;
                Intent intent2 = this.f9487e;
                State2 state2 = (intent2 == null || (stringExtra = intent2.getStringExtra("service state")) == null) ? null : (State2) ProtectionStateForegroundService.INSTANCE.m10865r().mo8706a(stringExtra, State2.INSTANCE);
                Intent intent3 = this.f9487e;
                Serializable serializableExtra = intent3 != null ? intent3.getSerializableExtra("data changed event") : null;
                CurrentProtectionSessionStrategy.DataChanged dataChanged = serializableExtra instanceof CurrentProtectionSessionStrategy.DataChanged ? (CurrentProtectionSessionStrategy.DataChanged) serializableExtra : null;
                Intent intent4 = this.f9487e;
                Boolean boolValueOf = intent4 != null ? Boolean.valueOf(intent4.getBooleanExtra("outbound proxy enabled", false)) : null;
                Intent intent5 = this.f9487e;
                Serializable serializableExtra2 = intent5 != null ? intent5.getSerializableExtra("outbound proxy name") : null;
                String str = serializableExtra2 instanceof String ? (String) serializableExtra2 : null;
                Intent intent6 = this.f9487e;
                Boolean boolValueOf2 = intent6 != null ? Boolean.valueOf(intent6.getBooleanExtra("integration enabled", false)) : null;
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.m19854a(boolValueOf2, bool)) {
                    dVar = AbstractC3620b.a.f9463a;
                } else if (str == null || str.length() == 0) {
                    dVar = AbstractC3620b.b.f9464a;
                } else {
                    dVar = !Intrinsics.m19854a(boolValueOf, bool) ? AbstractC3620b.c.f9465a : new AbstractC3620b.d(str);
                }
                ProtectionStateForegroundService.INSTANCE.getLOG().info("Received command: action=" + action + " state=" + state2 + " startId=" + this.f9488i);
                this.f9489j.m10858z(action, state2, dataChanged, dVar);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3630l(Intent intent, int i9) {
            super(0);
            this.f9485i = intent;
            this.f9486j = i9;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Respawner.f6781a.m8434g(ContextExtensions.m6944a(ProtectionStateForegroundService.this));
            ProtectionStateForegroundService.this.m10852t().getSingleThread().mo22949a(new a(this.f9485i, this.f9486j, ProtectionStateForegroundService.this));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$m */
    /* JADX INFO: compiled from: ProtectionStateForegroundService.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LK3/a;", "Landroid/content/Context;", "it", "Lm6/E;", "a", "(LK3/a;Landroid/content/Context;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3631m extends Lambda implements Function2<ActionButtonPackager, Context, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f9490e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ProtectionStateForegroundService f9491i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3631m(Context context, ProtectionStateForegroundService protectionStateForegroundService) {
            super(2);
            this.f9490e = context;
            this.f9491i = protectionStateForegroundService;
        }

        /* JADX INFO: renamed from: a */
        public final void m10877a(ActionButtonPackager button, Context it) {
            Intrinsics.m19859f(button, "$this$button");
            Intrinsics.m19859f(it, "it");
            TextHolder text = button.getText();
            String string = this.f9490e.getString(C5315j.f12782u0);
            Intrinsics.m19858e(string, "getString(...)");
            text.m14502g(string);
            Companion companion = ProtectionStateForegroundService.INSTANCE;
            Context applicationContext = this.f9491i.getApplicationContext();
            Intrinsics.m19858e(applicationContext, "getApplicationContext(...)");
            button.m3319h(companion.m15091c(applicationContext, "Disable outbound proxy"));
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(ActionButtonPackager actionButtonPackager, Context context) {
            m10877a(actionButtonPackager, context);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$n */
    /* JADX INFO: compiled from: ProtectionStateForegroundService.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LK3/a;", "Landroid/content/Context;", "it", "Lm6/E;", "a", "(LK3/a;Landroid/content/Context;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3632n extends Lambda implements Function2<ActionButtonPackager, Context, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f9492e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ProtectionStateForegroundService f9493i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3632n(Context context, ProtectionStateForegroundService protectionStateForegroundService) {
            super(2);
            this.f9492e = context;
            this.f9493i = protectionStateForegroundService;
        }

        /* JADX INFO: renamed from: a */
        public final void m10878a(ActionButtonPackager button, Context it) {
            Intrinsics.m19859f(button, "$this$button");
            Intrinsics.m19859f(it, "it");
            TextHolder text = button.getText();
            String string = this.f9492e.getString(C5315j.f12788v0);
            Intrinsics.m19858e(string, "getString(...)");
            text.m14502g(string);
            Companion companion = ProtectionStateForegroundService.INSTANCE;
            Context applicationContext = this.f9493i.getApplicationContext();
            Intrinsics.m19858e(applicationContext, "getApplicationContext(...)");
            button.m3319h(companion.m15091c(applicationContext, "Enable outbound proxy"));
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(ActionButtonPackager actionButtonPackager, Context context) {
            m10878a(actionButtonPackager, context);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$o */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3633o extends Lambda implements InterfaceC0107a<JsonSerializer2> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9494e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3633o(String str) {
            super(0);
            this.f9494e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [a3.c, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final JsonSerializer2 invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(JsonSerializer2.class), this.f9494e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$p */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3634p extends Lambda implements InterfaceC0107a<NotificationManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9495e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3634p(String str) {
            super(0);
            this.f9495e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [B0.c, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final NotificationManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(NotificationManager.class), this.f9495e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$q */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3635q extends Lambda implements InterfaceC0107a<ProtectionManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9496e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3635q(String str) {
            super(0);
            this.f9496e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [N0.g, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final ProtectionManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(ProtectionManager.class), this.f9496e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$r */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3636r extends Lambda implements InterfaceC0107a<OutboundProxyManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9497e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3636r(String str) {
            super(0);
            this.f9497e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [C0.d, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final OutboundProxyManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(OutboundProxyManager.class), this.f9497e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$s */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3637s extends Lambda implements InterfaceC0107a<DistributionManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9498e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3637s(String str) {
            super(0);
            this.f9498e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, v.a] */
        @Override // p016B6.InterfaceC0107a
        public final DistributionManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(DistributionManager.class), this.f9498e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$t */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3638t extends Lambda implements InterfaceC0107a<ProtectionStateServiceSupporter> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9499e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3638t(String str) {
            super(0);
            this.f9499e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [com.adguard.android.service.protectionstate.b, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final ProtectionStateServiceSupporter invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(ProtectionStateServiceSupporter.class), this.f9499e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$u */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3639u extends Lambda implements InterfaceC0107a<Localization> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9500e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3639u(String str) {
            super(0);
            this.f9500e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [B4.f, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final Localization invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Localization.class), this.f9500e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$v */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3640v extends Lambda implements InterfaceC0107a<NotificationIntentFactory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9501e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3640v(String str) {
            super(0);
            this.f9501e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [Q1.h, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final NotificationIntentFactory invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(NotificationIntentFactory.class), this.f9501e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$w */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3641w extends Lambda implements InterfaceC0107a<EventsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9502e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3641w(String str) {
            super(0);
            this.f9502e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [M2.s, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final EventsManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(EventsManager.class), this.f9502e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.protectionstate.ProtectionStateForegroundService$x */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3642x extends Lambda implements InterfaceC0107a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9503e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3642x(String str) {
            super(0);
            this.f9503e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, p2.M] */
        @Override // p016B6.InterfaceC0107a
        public final Threading invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Threading.class), this.f9503e);
        }
    }

    static {
        DI di = DI.f21784a;
        f9452s = LazyJVM.m21605a(new C3633o(null));
    }

    public ProtectionStateForegroundService() {
        DI di = DI.f21784a;
        this.notificationManager = LazyJVM.m21605a(new C3634p(null));
        this.protectionManager = LazyJVM.m21605a(new C3635q(null));
        this.outboundProxyManager = LazyJVM.m21605a(new C3636r(null));
        this.distributionManager = LazyJVM.m21605a(new C3637s(null));
        this.supporter = LazyJVM.m21605a(new C3638t(null));
        this.localization = LazyJVM.m21605a(new C3639u(null));
        this.notificationIntentFactory = LazyJVM.m21605a(new C3640v(null));
        this.eventsManager = LazyJVM.m21605a(new C3641w(null));
        this.threading = LazyJVM.m21605a(new C3642x(null));
    }

    /* JADX INFO: renamed from: A */
    public final void m10835A(State2 state, NotificationCompat.Builder builder) {
        INSTANCE.getLOG().info("Request 'process the protection state service is starting' received, the state: " + state);
        int i9 = AndroidVersion.f18740a.m21837j() ? BasicMeasure.EXACTLY : 1;
        int value = NotificationManager.c.f174b.getValue();
        Notification notificationBuild = builder.build();
        Intrinsics.m19858e(notificationBuild, "build(...)");
        ServiceExtensions.m12057a(this, value, notificationBuild, i9);
        this.started = true;
    }

    /* JADX INFO: renamed from: B */
    public final void m10836B(State2 state) {
        INSTANCE.getLOG().info("Request 'process the protection state service is stopping' received");
        if (state != null) {
            if (this.started) {
                stopForeground(false);
            }
            NotificationManager2.a.m5123c(m10849q(), ChannelInfo.Protection, NotificationManager.c.f174b, m10854v(state, null, AbstractC3620b.b.f9464a), null, 8, null);
        } else if (this.started) {
            stopForeground(false);
            m10849q().m5095k(NotificationManager.c.f174b);
        }
        this.started = false;
    }

    /* JADX INFO: renamed from: C */
    public final void m10837C(EventName eventName) {
        m10846n().mo4042b(new EventEntity(eventName.getEventName(), EventRefererPage.ProtectionStateNotification.getTitle()));
    }

    /* JADX INFO: renamed from: D */
    public final void m10838D(State2 state, ColorHolder color) {
        if (Intrinsics.m19854a(state, State2.i.f9542e) || Intrinsics.m19854a(state, State2.c.f9536e) || (state instanceof State2.PausedTimer)) {
            Context applicationContext = getApplicationContext();
            Intrinsics.m19858e(applicationContext, "getApplicationContext(...)");
            color.m26199d(Integer.valueOf(ColorExtensions.m275a(applicationContext, C5307b.f12194c)));
        } else if (Intrinsics.m19854a(state, State2.d.f9537e)) {
            Context applicationContext2 = getApplicationContext();
            Intrinsics.m19858e(applicationContext2, "getApplicationContext(...)");
            color.m26199d(Integer.valueOf(ColorExtensions.m275a(applicationContext2, C5307b.f12192a)));
        } else {
            if (AndroidVersion.f18740a.m21835h()) {
                color.m26198c();
                return;
            }
            Context applicationContext3 = getApplicationContext();
            Intrinsics.m19858e(applicationContext3, "getApplicationContext(...)");
            color.m26199d(Integer.valueOf(ColorExtensions.m275a(applicationContext3, C5307b.f12193b)));
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m10839E(NotificationBuilderPackager notificationBuilderPackager, Context context) {
        notificationBuilderPackager.m2923e(PendingIntentReceiver.Service, new C3631m(context, this));
    }

    /* JADX INFO: renamed from: F */
    public final void m10840F(NotificationBuilderPackager notificationBuilderPackager, Context context) {
        notificationBuilderPackager.m2923e(PendingIntentReceiver.Service, new C3632n(context, this));
    }

    /* JADX INFO: renamed from: G */
    public final void m10841G() {
        INSTANCE.getLOG().info("A user is starting the Protection from the notification");
        Unit unit = Unit.f18551a;
        ProtectionStarter.a.m4492a(m10851s(), null, 1, null);
    }

    /* JADX INFO: renamed from: H */
    public final void m10842H(NotificationBuilderPackager notificationBuilderPackager, Context context, State2 state2, AbstractC3620b abstractC3620b) {
        String string;
        int i9;
        int i10 = abstractC3620b instanceof AbstractC3620b.d ? C5315j.f12758q0 : C5315j.f12752p0;
        TextHolder title = notificationBuilderPackager.getTitle();
        if (Intrinsics.m19854a(state2, State2.h.f9541e)) {
            string = context.getString(C5315j.f12764r0);
        } else if (Intrinsics.m19854a(state2, State2.g.f9540e)) {
            string = context.getString(i10);
        } else if (Intrinsics.m19854a(state2, State2.f.f9539e)) {
            string = context.getString(C5315j.f12746o0);
        } else if (Intrinsics.m19854a(state2, State2.i.f9542e)) {
            string = context.getString(C5315j.f12770s0);
        } else if (state2 instanceof State2.PausedTimer) {
            int i11 = C3621c.f9467a[((State2.PausedTimer) state2).getDuration().ordinal()];
            if (i11 == 1) {
                i9 = C5315j.f12734m0;
            } else if (i11 == 2) {
                i9 = C5315j.f12728l0;
            } else {
                if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                i9 = C5315j.f12740n0;
            }
            string = context.getString(i9);
        } else {
            if (!Intrinsics.m19854a(state2, State2.c.f9536e) && !Intrinsics.m19854a(state2, State2.d.f9537e)) {
                throw new NoWhenBranchMatchedException();
            }
            string = context.getString(C5315j.f12722k0);
        }
        Intrinsics.m19856c(string);
        title.m14502g(string);
    }

    /* JADX INFO: renamed from: k */
    public final void m10843k(NotificationBuilderPackager notificationBuilderPackager, Context context, State2 state2, AbstractC3620b abstractC3620b) {
        if (!Intrinsics.m19854a(state2, State2.g.f9540e)) {
            if (Intrinsics.m19854a(state2, State2.h.f9541e) || Intrinsics.m19854a(state2, State2.i.f9542e) || Intrinsics.m19854a(state2, State2.c.f9536e) || Intrinsics.m19854a(state2, State2.f.f9539e) || Intrinsics.m19854a(state2, State2.d.f9537e) || !(state2 instanceof State2.PausedTimer)) {
                return;
            }
            PendingIntentReceiver pendingIntentReceiver = PendingIntentReceiver.Service;
            notificationBuilderPackager.m2923e(pendingIntentReceiver, new C3624f(context, this));
            notificationBuilderPackager.m2923e(pendingIntentReceiver, new C3625g(context, this));
            return;
        }
        notificationBuilderPackager.m2923e(PendingIntentReceiver.Service, new C3622d(context, this));
        if (abstractC3620b instanceof AbstractC3620b.d) {
            m10839E(notificationBuilderPackager, context);
        } else if (abstractC3620b instanceof AbstractC3620b.c) {
            m10840F(notificationBuilderPackager, context);
        } else if (!(abstractC3620b instanceof AbstractC3620b.a)) {
            boolean z9 = abstractC3620b instanceof AbstractC3620b.b;
        }
        Intent intentMo5369b = m10848p().mo5369b(context, NotificationRoute.Assistant);
        if (intentMo5369b != null) {
            notificationBuilderPackager.m2923e(PendingIntentReceiver.Activity, new C3623e(context, intentMo5369b));
        }
    }

    /* JADX INFO: renamed from: l */
    public final NotificationCompat.Builder m10844l(State2 state, CurrentProtectionSessionStrategy.DataChanged dataChanged, AbstractC3620b proxyState) {
        return NotificationManager2.a.m5121a(m10849q(), ChannelInfo.Protection, NotificationManager.c.f174b, m10854v(state, dataChanged, proxyState), null, 8, null);
    }

    /* JADX INFO: renamed from: m */
    public final DistributionManager m10845m() {
        return (DistributionManager) this.distributionManager.getValue();
    }

    /* JADX INFO: renamed from: n */
    public final EventsManager m10846n() {
        return (EventsManager) this.eventsManager.getValue();
    }

    /* JADX INFO: renamed from: o */
    public final Localization m10847o() {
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
        m10849q().m5095k(NotificationManager.c.f174b);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        m10853u().getBackground().mo22949a(new C3630l(intent, startId));
        return 2;
    }

    /* JADX INFO: renamed from: p */
    public final NotificationIntentFactory m10848p() {
        return (NotificationIntentFactory) this.notificationIntentFactory.getValue();
    }

    /* JADX INFO: renamed from: q */
    public final NotificationManager m10849q() {
        return (NotificationManager) this.notificationManager.getValue();
    }

    /* JADX INFO: renamed from: r */
    public final OutboundProxyManager m10850r() {
        return (OutboundProxyManager) this.outboundProxyManager.getValue();
    }

    /* JADX INFO: renamed from: s */
    public final ProtectionManager m10851s() {
        return (ProtectionManager) this.protectionManager.getValue();
    }

    /* JADX INFO: renamed from: t */
    public final ProtectionStateServiceSupporter m10852t() {
        return (ProtectionStateServiceSupporter) this.supporter.getValue();
    }

    /* JADX INFO: renamed from: u */
    public final Threading m10853u() {
        return (Threading) this.threading.getValue();
    }

    /* JADX INFO: renamed from: v */
    public final Function2<NotificationBuilderPackager, Context, Unit> m10854v(State2 state, CurrentProtectionSessionStrategy.DataChanged dataChanged, AbstractC3620b proxyState) {
        return new C3626h(state, proxyState, dataChanged);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00cc  */
    /* JADX INFO: renamed from: w */
    public final void m10855w(NotificationBuilderPackager notificationBuilderPackager, Context context, State2 state2, AbstractC3620b abstractC3620b, CurrentProtectionSessionStrategy.DataChanged dataChanged) {
        CharSequence string;
        TextHolder message = notificationBuilderPackager.getMessage();
        if (Intrinsics.m19854a(state2, State2.h.f9541e) || Intrinsics.m19854a(state2, State2.f.f9539e)) {
            string = context.getString(C5315j.f12812z0);
        } else if (Intrinsics.m19854a(state2, State2.g.f9540e)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (dataChanged == null) {
                spannableStringBuilder.append((CharSequence) context.getString(C5315j.f12794w0));
            } else {
                CurrentProtectionSessionStrategy.DataChanged dataChanged2 = (dataChanged.getSaved() == 0 || (dataChanged.getBlockedAdsCount() == 0 && dataChanged.getBlockedTrackersCount() == 0 && dataChanged.getBlockedThreatsCount() == 0)) ? null : dataChanged;
                if (dataChanged2 != null) {
                    Tuples tuplesM21624a = Tuples3.m21624a(TupleDoubleDataUnitExtensions.m15007e(DataConverter.m25125b(DataConverters.m14482b(DataConverters.f12864a, m10847o(), null, 2, null), dataChanged2.getBlockedThreatsCount() + dataChanged2.getBlockedAdsCount() + dataChanged2.getBlockedTrackersCount(), 0, 2, null), context), TupleDoubleDataUnitExtensions.m15003a(DataConverter.m25125b(new InformationQuantityConverter(), dataChanged.getSaved(), 0, 2, null), context));
                    if (tuplesM21624a != null) {
                        String str = (String) tuplesM21624a.m21608a();
                        String str2 = (String) tuplesM21624a.m21609b();
                        spannableStringBuilder.append((CharSequence) context.getString(C5315j.f12521B0, str));
                        Intrinsics.m19858e(spannableStringBuilder.append('\n'), "append(...)");
                        spannableStringBuilder.append((CharSequence) context.getString(C5315j.f12527C0, str2));
                    } else {
                        spannableStringBuilder.append((CharSequence) context.getString(C5315j.f12794w0));
                    }
                } else {
                    spannableStringBuilder.append((CharSequence) context.getString(C5315j.f12794w0));
                }
            }
            if (abstractC3620b instanceof AbstractC3620b.d) {
                String proxyServerName = ((AbstractC3620b.d) abstractC3620b).getProxyServerName();
                Intrinsics.m19858e(spannableStringBuilder.append('\n'), "append(...)");
                Intrinsics.m19858e(spannableStringBuilder.append('\n'), "append(...)");
                int i9 = C5315j.f12800x0;
                spannableStringBuilder.append((CharSequence) (i9 != 0 ? HtmlCompat.fromHtml(context.getString(i9, Arrays.copyOf(new Object[]{proxyServerName}, 1)), 63) : null));
            }
            string = spannableStringBuilder.subSequence(0, spannableStringBuilder.length());
        } else if (state2 instanceof State2.PausedTimer) {
            string = "";
        } else if (Intrinsics.m19854a(state2, State2.d.f9537e)) {
            string = context.getString(C5315j.f12806y0);
        } else {
            if (!Intrinsics.m19854a(state2, State2.i.f9542e) && !Intrinsics.m19854a(state2, State2.c.f9536e)) {
                throw new NoWhenBranchMatchedException();
            }
            string = context.getString(C5315j.f12515A0);
        }
        Intrinsics.m19856c(string);
        message.m14502g(string);
    }

    /* JADX INFO: renamed from: x */
    public final void m10856x(NotificationBuilderPackager notificationBuilderPackager, Context context, State2 state2) {
        if (Intrinsics.m19854a(state2, State2.h.f9541e) || Intrinsics.m19854a(state2, State2.g.f9540e) || Intrinsics.m19854a(state2, State2.f.f9539e)) {
            notificationBuilderPackager.m2935q(PendingIntentReceiver.Activity, new C3627i(context));
            return;
        }
        if (Intrinsics.m19854a(state2, State2.c.f9536e) || (state2 instanceof State2.PausedTimer) || Intrinsics.m19854a(state2, State2.i.f9542e) || Intrinsics.m19854a(state2, State2.d.f9537e)) {
            if (AndroidVersion.f18740a.m21835h()) {
                notificationBuilderPackager.m2935q(PendingIntentReceiver.Activity, new C3628j(context));
            } else {
                notificationBuilderPackager.m2935q(PendingIntentReceiver.Service, new C3629k(context));
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m10857y() {
        INSTANCE.getLOG().info("A user is pausing the Protection from the notification");
        Unit unit = Unit.f18551a;
        m10851s().m4379I0(StateInfo.c.b.f3760a);
    }

    /* JADX INFO: renamed from: z */
    public final void m10858z(String action, State2 state, CurrentProtectionSessionStrategy.DataChanged dataChanged, AbstractC3620b proxyState) {
        Companion companion = INSTANCE;
        if (Intrinsics.m19854a(action, companion.getACTION_START())) {
            if (state == null) {
                companion.getLOG().info("Do nothing, state is null");
                return;
            }
            m10835A(state, m10844l(state, dataChanged, proxyState));
            if (m10852t().getPausedTimerEventTracker().m10879a(state)) {
                m10837C(EventName.ForegroundServiceProtectionStateTitlePausedTimer);
                return;
            }
            return;
        }
        if (Intrinsics.m19854a(action, companion.getACTION_STOP())) {
            m10852t().getPausedTimerEventTracker().m10880b();
            m10836B(state);
            return;
        }
        if (Intrinsics.m19854a(action, "Start protection")) {
            m10841G();
            return;
        }
        if (Intrinsics.m19854a(action, "Pause protection")) {
            m10857y();
            return;
        }
        if (Intrinsics.m19854a(action, "Enable protection now from pause")) {
            m10837C(EventName.NotificationEnableNowClick);
            m10841G();
            return;
        }
        if (Intrinsics.m19854a(action, "Disable protection from pause")) {
            m10837C(EventName.NotificationDisableClick);
            m10857y();
            return;
        }
        if (Intrinsics.m19854a(action, "Pause protection with timer")) {
            companion.getLOG().info("A user is pausing the Protection with a timer from the notification");
            Unit unit = Unit.f18551a;
            if (m10845m().mo25415b()) {
                companion.getLOG().info("The pause feature is disabled by distribution settings, pausing without a timer");
                m10851s().m4379I0(StateInfo.c.b.f3760a);
                return;
            } else {
                m10837C(EventName.NotificationPauseTimerClick);
                m10851s().m4381K0();
                return;
            }
        }
        if (Intrinsics.m19854a(action, "Disable outbound proxy")) {
            companion.getLOG().info("A user is disabling the outbound proxy from the notification");
            Unit unit2 = Unit.f18551a;
            m10850r().mo522s1(false);
        } else {
            if (!Intrinsics.m19854a(action, "Enable outbound proxy")) {
                companion.getLOG().info("Do nothing, unknown action: " + action);
                return;
            }
            companion.getLOG().info("A user is enabling the outbound proxy from the notification");
            Unit unit3 = Unit.f18551a;
            if (m10850r().mo518E0() != null) {
                m10850r().mo522s1(true);
            } else {
                companion.getLOG().warn("Cannot enable outbound proxy: no proxy selected");
            }
        }
    }
}
