package p233X2;

import android.net.Uri;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import com.adguard.android.storage.RoutingMode;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p026C5.OptionalHolder;
import p032D1.Links;
import p081I0.OutboundProxy;
import p081I0.OutboundProxyManager;
import p094J3.EventsManager;
import p126M5.TelemetryViewModel;
import p139N8.Charsets;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p241Y0.ProtectionSettingsManager;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7._Collections;
import p343g5.FileValidator;
import p343g5.RealTimeLiveData;
import p407m3.Bus;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p407m3.WorkExecutor2;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p440p3.Subscription2;
import p452q4.InterfaceC9980a;
import p455q7.Closeable;
import p455q7.ReadWrite2;
import p488t7.InterfaceC10177a;
import p517w3.PrivateDnsConflict;
import p517w3.PrivateDnsConflict2;
import p517w3.PrivateDnsConflictManager;
import p534y.DnsFilteringManager;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: X2.c, reason: use source file name */
/* JADX INFO: compiled from: UserRulesViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u009e\u00012\u00020\u0001:\btvxz|~\u0080\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010!\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u001aH\u0002¢\u0006\u0004\b#\u0010$J\u001b\u0010%\u001a\u00020\u001a2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b%\u0010&Jk\u00102\u001a\u0002012\u0006\u0010(\u001a\u00020'2\b\u0010)\u001a\u0004\u0018\u00010'2\u0006\u0010+\u001a\u00020*2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020'0,2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020'0,2$\u00100\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020'0,\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0,\u0012\u0004\u0012\u00020\u001a0/H\u0002¢\u0006\u0004\b2\u00103J;\u00107\u001a\u0002012\b\u00104\u001a\u0004\u0018\u00010'2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020'0,2\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u001a05H\u0002¢\u0006\u0004\b7\u00108J9\u0010;\u001a\u00020:2\u0006\u00104\u001a\u00020'2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020'0,2\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u001a05H\u0002¢\u0006\u0004\b;\u0010<Ji\u0010>\u001a\u00020\u001a2\u0006\u0010=\u001a\u00020:2\u0006\u00104\u001a\u00020'2\u0006\u0010+\u001a\u00020*2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020'0,2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020'0,2$\u00100\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020'0,\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0,\u0012\u0004\u0012\u00020\u001a0/H\u0002¢\u0006\u0004\b>\u0010?J+\u0010A\u001a\u00020@2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020'0,2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020'0,H\u0002¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\u001aH\u0014¢\u0006\u0004\bC\u0010$J\u0015\u0010D\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\bD\u0010EJ\r\u0010F\u001a\u00020\u001a¢\u0006\u0004\bF\u0010$J\r\u0010G\u001a\u00020\u001a¢\u0006\u0004\bG\u0010$J\u0017\u0010H\u001a\u0002012\b\u00104\u001a\u0004\u0018\u00010'¢\u0006\u0004\bH\u0010IJ\u0015\u0010J\u001a\u0002012\u0006\u00104\u001a\u00020'¢\u0006\u0004\bJ\u0010IJ\u001d\u0010L\u001a\u00020\u001a2\u0006\u00104\u001a\u00020'2\u0006\u0010K\u001a\u00020*¢\u0006\u0004\bL\u0010MJ\u001d\u0010N\u001a\u00020\u001a2\u0006\u00104\u001a\u00020'2\u0006\u0010K\u001a\u00020*¢\u0006\u0004\bN\u0010MJ\r\u0010O\u001a\u00020@¢\u0006\u0004\bO\u0010PJ\r\u0010Q\u001a\u00020@¢\u0006\u0004\bQ\u0010PJ\r\u0010R\u001a\u00020*¢\u0006\u0004\bR\u0010SJ\r\u0010T\u001a\u00020*¢\u0006\u0004\bT\u0010SJ\r\u0010U\u001a\u00020*¢\u0006\u0004\bU\u0010SJ\r\u0010V\u001a\u00020*¢\u0006\u0004\bV\u0010SJ\r\u0010W\u001a\u00020*¢\u0006\u0004\bW\u0010SJ\r\u0010X\u001a\u00020*¢\u0006\u0004\bX\u0010SJ\u0015\u0010Y\u001a\u00020\u001a2\u0006\u0010K\u001a\u00020*¢\u0006\u0004\bY\u0010ZJ\u0015\u0010[\u001a\u00020\u001a2\u0006\u0010K\u001a\u00020*¢\u0006\u0004\b[\u0010ZJ\u0015\u0010\\\u001a\u00020:2\u0006\u00104\u001a\u00020'¢\u0006\u0004\b\\\u0010]J\u0015\u0010^\u001a\u00020:2\u0006\u00104\u001a\u00020'¢\u0006\u0004\b^\u0010]J%\u0010_\u001a\u00020\u001a2\u0006\u0010=\u001a\u00020:2\u0006\u00104\u001a\u00020'2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b_\u0010`J%\u0010a\u001a\u00020\u001a2\u0006\u0010=\u001a\u00020:2\u0006\u00104\u001a\u00020'2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\ba\u0010`J%\u0010d\u001a\u0002012\u0006\u0010b\u001a\u00020'2\u0006\u0010c\u001a\u00020'2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\bd\u0010eJ%\u0010f\u001a\u0002012\u0006\u0010b\u001a\u00020'2\u0006\u0010c\u001a\u00020'2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\bf\u0010eJ\r\u0010g\u001a\u00020\u001a¢\u0006\u0004\bg\u0010$J\u001d\u0010k\u001a\u00020j2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010i\u001a\u00020h¢\u0006\u0004\bk\u0010lJ\u001d\u0010n\u001a\u00020m2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010i\u001a\u00020h¢\u0006\u0004\bn\u0010oJ\u0015\u0010p\u001a\u00020'2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\bp\u0010qJ\u0015\u0010r\u001a\u00020*2\u0006\u00104\u001a\u00020'¢\u0006\u0004\br\u0010sR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010}R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u0016\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u0016\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R+\u0010\u008b\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0086\u00010\u0085\u00010\u0084\u00018\u0006¢\u0006\u0010\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001f\u0010\u008e\u0001\u001a\n\u0012\u0005\u0012\u00030\u0086\u00010\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0018\u0010\u0092\u0001\u001a\u00030\u008f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001a\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001c\u0010\u0098\u0001\u001a\u00070\u0095\u0001R\u00020\u00008\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u001f\u0010\u009d\u0001\u001a\n\u0012\u0005\u0012\u00030\u009a\u00010\u0099\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001¨\u0006\u009f\u0001"}, m34209d2 = {"LX2/c;", "LM5/a;", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "Ly/c;", "dnsFilteringManager", "LY0/c;", "protectionSettingsManager", "Lw3/f;", "privateDnsConflictManager", "LD1/h;", "links", "LI0/d;", "outboundProxyManager", "Lq4/a;", "fsAdapter", "Lm3/e;", "bus", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(Lcom/adguard/android/management/filtering/a;Ly/c;LY0/c;Lw3/f;LD1/h;LI0/d;Lq4/a;Lm3/e;LJ3/t;Lm3/N;)V", "Lw3/e;", NotificationCompat.CATEGORY_EVENT, "Le7/E;", "N", "(Lw3/e;)V", "LX2/a;", "userRulesType", "Lw3/c;", "privateDnsConflict", "P", "(LX2/a;Lw3/c;)V", "T", "()V", "R", "(Lw3/c;)V", "", "old", "new", "", "enabled", "", "allRules", "disabledRules", "Lkotlin/Function2;", "replaceRules", "LX2/c$c;", "C", "(Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function2;)LX2/c$c;", "rule", "Lkotlin/Function1;", "addRule", "u", "(Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;)LX2/c$c;", "removeRule", "", "W", "(Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;)I", "idx", "Z", "(ILjava/lang/String;ZLjava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function2;)V", "LX2/c$h;", "J", "(Ljava/util/List;Ljava/util/List;)LX2/c$h;", "onCleared", "O", "(LX2/a;)V", "a0", "b0", "t", "(Ljava/lang/String;)LX2/c$c;", "s", "state", "e0", "(Ljava/lang/String;Z)V", "c0", "I", "()LX2/c$h;", "H", "E", "()Z", "D", "y", "x", "w", "v", "f0", "(Z)V", "d0", "V", "(Ljava/lang/String;)I", "U", "Y", "(ILjava/lang/String;Z)V", "X", "oldRule", "newRule", "B", "(Ljava/lang/String;Ljava/lang/String;Z)LX2/c$c;", "A", "z", "Landroid/net/Uri;", "uri", "LX2/c$e;", "F", "(LX2/a;Landroid/net/Uri;)LX2/c$e;", "LX2/c$g;", "L", "(LX2/a;Landroid/net/Uri;)LX2/c$g;", "G", "(LX2/a;)Ljava/lang/String;", "M", "(Ljava/lang/String;)Z", "b", "Lcom/adguard/android/management/filtering/a;", "c", "Ly/c;", DateTokenConverter.CONVERTER_KEY, "LY0/c;", "e", "Lw3/f;", "f", "LD1/h;", "g", "LI0/d;", "h", "Lq4/a;", IntegerTokenConverter.CONVERTER_KEY, "Lm3/e;", "Lg5/l;", "LC5/b;", "LX2/c$d;", "j", "Lg5/l;", "K", "()Lg5/l;", "configurationLiveData", "k", "LC5/b;", "configurationHolder", "Lm3/L;", "l", "Lm3/L;", "singleThread", "m", "LX2/a;", "LX2/c$f;", "n", "LX2/c$f;", "userRulesImpExAssistant", "Ljava/util/ArrayList;", "Lp3/a;", "o", "Ljava/util/ArrayList;", "subscriptions", "p", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class UserRulesViewModel extends TelemetryViewModel {

    /* JADX INFO: renamed from: q */
    public static final Logger2 f12105q = LoggerFactory.f756a.m1215b(Reflection.m34216b(UserRulesViewModel.class));

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final ProtectionSettingsManager protectionSettingsManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final PrivateDnsConflictManager privateDnsConflictManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final OutboundProxyManager outboundProxyManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final InterfaceC9980a fsAdapter;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<AbstractC11867d>> configurationLiveData;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final OptionalHolder<AbstractC11867d> configurationHolder;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public UserFilterType userRulesType;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final C11869f userRulesImpExAssistant;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: X2.c$A */
    /* JADX INFO: compiled from: UserRulesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"", "a", "()Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class A extends Lambda implements InterfaceC10177a<Integer> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f12121i;

        /* JADX INFO: renamed from: X2.c$A$a */
        /* JADX INFO: compiled from: UserRulesViewModel.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<String, Unit> {
            public a(Object obj) {
                super(1, obj, DnsFilteringManager.class, "removeUserRule", "removeUserRule(Ljava/lang/String;)V", 0);
            }

            /* JADX INFO: renamed from: b */
            public final void m13481b(String p10) {
                Intrinsics3.m34267g(p10, "p0");
                ((DnsFilteringManager) this.receiver).mo40095g3(p10);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                m13481b(str);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public A(String str) {
            super(0);
            this.f12121i = str;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            UserRulesViewModel userRulesViewModel = UserRulesViewModel.this;
            return Integer.valueOf(userRulesViewModel.m13462W(this.f12121i, userRulesViewModel.dnsFilteringManager.mo40081a(), new a(UserRulesViewModel.this.dnsFilteringManager)));
        }
    }

    /* JADX INFO: renamed from: X2.c$B */
    /* JADX INFO: compiled from: UserRulesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"", "a", "()Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class B extends Lambda implements InterfaceC10177a<Integer> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f12123i;

        /* JADX INFO: renamed from: X2.c$B$a */
        /* JADX INFO: compiled from: UserRulesViewModel.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<String, Unit> {
            public a(Object obj) {
                super(1, obj, FilteringManager.class, "removeUserRule", "removeUserRule(Ljava/lang/String;)V", 0);
            }

            /* JADX INFO: renamed from: b */
            public final void m13483b(String p10) {
                Intrinsics3.m34267g(p10, "p0");
                ((FilteringManager) this.receiver).mo16537g3(p10);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                m13483b(str);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public B(String str) {
            super(0);
            this.f12123i = str;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            UserRulesViewModel userRulesViewModel = UserRulesViewModel.this;
            return Integer.valueOf(userRulesViewModel.m13462W(this.f12123i, userRulesViewModel.filteringManager.mo16515a(), new a(UserRulesViewModel.this.filteringManager)));
        }
    }

    /* JADX INFO: renamed from: X2.c$C */
    /* JADX INFO: compiled from: UserRulesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f12125i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f12126j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f12127k;

        /* JADX INFO: renamed from: X2.c$C$a */
        /* JADX INFO: compiled from: UserRulesViewModel.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function2<List<? extends String>, List<? extends String>, Unit> {
            public a(Object obj) {
                super(2, obj, DnsFilteringManager.class, "replaceUserRules", "replaceUserRules(Ljava/util/List;Ljava/util/List;)V", 0);
            }

            /* JADX INFO: renamed from: b */
            public final void m13484b(List<String> p10, List<String> p11) {
                Intrinsics3.m34267g(p10, "p0");
                Intrinsics3.m34267g(p11, "p1");
                ((DnsFilteringManager) this.receiver).mo40084b1(p10, p11);
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(List<? extends String> list, List<? extends String> list2) {
                m13484b(list, list2);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C(int i10, String str, boolean z9) {
            super(0);
            this.f12125i = i10;
            this.f12126j = str;
            this.f12127k = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            UserRulesViewModel userRulesViewModel = UserRulesViewModel.this;
            userRulesViewModel.m13465Z(this.f12125i, this.f12126j, this.f12127k, userRulesViewModel.dnsFilteringManager.mo40081a(), UserRulesViewModel.this.dnsFilteringManager.mo40086c(), new a(UserRulesViewModel.this.dnsFilteringManager));
            UserRulesViewModel.m13426S(UserRulesViewModel.this, null, 1, null);
        }
    }

    /* JADX INFO: renamed from: X2.c$D */
    /* JADX INFO: compiled from: UserRulesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class D extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f12129i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f12130j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f12131k;

        /* JADX INFO: renamed from: X2.c$D$a */
        /* JADX INFO: compiled from: UserRulesViewModel.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function2<List<? extends String>, List<? extends String>, Unit> {
            public a(Object obj) {
                super(2, obj, FilteringManager.class, "replaceUserRules", "replaceUserRules(Ljava/util/List;Ljava/util/List;)V", 0);
            }

            /* JADX INFO: renamed from: b */
            public final void m13485b(List<String> p10, List<String> p11) {
                Intrinsics3.m34267g(p10, "p0");
                Intrinsics3.m34267g(p11, "p1");
                ((FilteringManager) this.receiver).mo16520b1(p10, p11);
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(List<? extends String> list, List<? extends String> list2) {
                m13485b(list, list2);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public D(int i10, String str, boolean z9) {
            super(0);
            this.f12129i = i10;
            this.f12130j = str;
            this.f12131k = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            UserRulesViewModel userRulesViewModel = UserRulesViewModel.this;
            userRulesViewModel.m13465Z(this.f12129i, this.f12130j, this.f12131k, userRulesViewModel.filteringManager.mo16515a(), UserRulesViewModel.this.filteringManager.mo16525c(), new a(UserRulesViewModel.this.filteringManager));
            UserRulesViewModel.this.m13459T();
        }
    }

    /* JADX INFO: renamed from: X2.c$E */
    /* JADX INFO: compiled from: UserRulesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class E extends Lambda implements InterfaceC10177a<Unit> {
        public E() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            UserRulesViewModel.this.dnsFilteringManager.mo40113m5(true);
            UserRulesViewModel.m13426S(UserRulesViewModel.this, null, 1, null);
        }
    }

    /* JADX INFO: renamed from: X2.c$F */
    /* JADX INFO: compiled from: UserRulesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class F extends Lambda implements InterfaceC10177a<Unit> {
        public F() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            UserRulesViewModel.this.dnsFilteringManager.mo40053L6(true);
            UserRulesViewModel.m13426S(UserRulesViewModel.this, null, 1, null);
        }
    }

    /* JADX INFO: renamed from: X2.c$G */
    /* JADX INFO: compiled from: UserRulesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class G extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ boolean f12134e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UserRulesViewModel f12135i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f12136j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public G(boolean z9, UserRulesViewModel userRulesViewModel, String str) {
            super(0);
            this.f12134e = z9;
            this.f12135i = userRulesViewModel;
            this.f12136j = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (this.f12134e) {
                this.f12135i.dnsFilteringManager.mo40035E1(this.f12136j);
            } else {
                this.f12135i.dnsFilteringManager.mo40106j1(this.f12136j);
            }
            UserRulesViewModel.m13426S(this.f12135i, null, 1, null);
        }
    }

    /* JADX INFO: renamed from: X2.c$H */
    /* JADX INFO: compiled from: UserRulesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class H extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f12138i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public H(boolean z9) {
            super(0);
            this.f12138i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            UserRulesViewModel.this.dnsFilteringManager.mo40107j2(this.f12138i);
            UserRulesViewModel.m13426S(UserRulesViewModel.this, null, 1, null);
        }
    }

    /* JADX INFO: renamed from: X2.c$I */
    /* JADX INFO: compiled from: UserRulesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class I extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ boolean f12139e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UserRulesViewModel f12140i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f12141j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public I(boolean z9, UserRulesViewModel userRulesViewModel, String str) {
            super(0);
            this.f12139e = z9;
            this.f12140i = userRulesViewModel;
            this.f12141j = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (this.f12139e) {
                this.f12140i.filteringManager.mo16473E1(this.f12141j);
            } else {
                this.f12140i.filteringManager.mo16547j1(this.f12141j);
            }
            this.f12140i.m13459T();
        }
    }

    /* JADX INFO: renamed from: X2.c$J */
    /* JADX INFO: compiled from: UserRulesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class J extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f12143i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public J(boolean z9) {
            super(0);
            this.f12143i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            UserRulesViewModel.this.filteringManager.mo16548j2(this.f12143i);
            UserRulesViewModel.this.m13459T();
        }
    }

    /* JADX INFO: renamed from: X2.c$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserRulesViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C11864a extends FunctionReferenceImpl implements Function1<PrivateDnsConflict2, Unit> {
        public C11864a(Object obj) {
            super(1, obj, UserRulesViewModel.class, "onPrivateDnsConflict", "onPrivateDnsConflict(Lcom/adguard/mobile/multikit/common/dns/privatedns/PrivateDnsConflictEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m13486b(PrivateDnsConflict2 p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((UserRulesViewModel) this.receiver).m13424N(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PrivateDnsConflict2 privateDnsConflict2) {
            m13486b(privateDnsConflict2);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: X2.c$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserRulesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m34209d2 = {"LX2/c$c;", "", "<init>", "()V", "a", "b", "LX2/c$c$a;", "LX2/c$c$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class AbstractC11866c {

        /* JADX INFO: renamed from: X2.c$c$a */
        /* JADX INFO: compiled from: UserRulesViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"LX2/c$c$a;", "LX2/c$c;", "LX2/c$c$a$a;", "reason", "<init>", "(LX2/c$c$a$a;)V", "a", "LX2/c$c$a$a;", "()LX2/c$c$a$a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a extends AbstractC11866c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final EnumC11011a reason;

            /* JADX INFO: renamed from: X2.c$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: UserRulesViewModel.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m34209d2 = {"LX2/c$c$a$a;", "", "<init>", "(Ljava/lang/String;I)V", "Empty", "Duplicate", "MoreThanOne", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public enum EnumC11011a {
                Empty,
                Duplicate,
                MoreThanOne;

                private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

                public static EnumEntries<EnumC11011a> getEntries() {
                    return $ENTRIES;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(EnumC11011a reason) {
                super(null);
                Intrinsics3.m34267g(reason, "reason");
                this.reason = reason;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final EnumC11011a getReason() {
                return this.reason;
            }
        }

        /* JADX INFO: renamed from: X2.c$c$b */
        /* JADX INFO: compiled from: UserRulesViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LX2/c$c$b;", "LX2/c$c;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b extends AbstractC11866c {

            /* JADX INFO: renamed from: a */
            public static final b f12145a = new b();

            public b() {
                super(null);
            }
        }

        public AbstractC11866c() {
        }

        public /* synthetic */ AbstractC11866c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: X2.c$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserRulesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u000e\u0012BI\b\u0004\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u000e\u0010\u0017R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d\u0082\u0001\u0002\u001e\u001f¨\u0006 "}, m34209d2 = {"LX2/c$d;", "", "", "highLevelFeatureEnabled", "LX4/a;", "colorStrategy", "", "", "allRules", "disabledRules", "redirectToKbLink", "userFiltersEnabled", "<init>", "(Ljava/lang/Boolean;LX4/a;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Z)V", "a", "Ljava/lang/Boolean;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/Boolean;", "b", "LX4/a;", "()LX4/a;", "c", "Ljava/util/List;", "()Ljava/util/List;", "e", "Ljava/lang/String;", "()Ljava/lang/String;", "f", "Z", "()Z", "LX2/c$d$a;", "LX2/c$d$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class AbstractC11867d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Boolean highLevelFeatureEnabled;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final List<String> allRules;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final List<String> disabledRules;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final String redirectToKbLink;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final boolean userFiltersEnabled;

        /* JADX INFO: renamed from: X2.c$d$a */
        /* JADX INFO: compiled from: UserRulesViewModel.kt */
        @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001Bo\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0016R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0017\u0010\u0016R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, m34209d2 = {"LX2/c$d$a;", "LX2/c$d;", "", "highLevelFeatureEnabled", "LX4/a;", "colorStrategy", "", "", "allRules", "disabledRules", "redirectToKbLink", "userFiltersEnabled", "dnsFilteringEnabled", "manualProxyEnabled", "privateDnsEnabled", "fakeDnsEnabled", "LI0/c;", "selectedProxy", "<init>", "(Ljava/lang/Boolean;LX4/a;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZZZZZLI0/c;)V", "g", "Z", "()Z", "h", IntegerTokenConverter.CONVERTER_KEY, "j", "k", "LI0/c;", "()LI0/c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a extends AbstractC11867d {

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            public final boolean dnsFilteringEnabled;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata */
            public final boolean manualProxyEnabled;

            /* JADX INFO: renamed from: i, reason: from kotlin metadata */
            public final boolean privateDnsEnabled;

            /* JADX INFO: renamed from: j, reason: from kotlin metadata */
            public final boolean fakeDnsEnabled;

            /* JADX INFO: renamed from: k, reason: from kotlin metadata */
            public final OutboundProxy selectedProxy;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Boolean bool, ColorStrategy colorStrategy, List<String> allRules, List<String> disabledRules, String redirectToKbLink, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, OutboundProxy outboundProxy) {
                super(bool, colorStrategy, allRules, disabledRules, redirectToKbLink, z9, null);
                Intrinsics3.m34267g(colorStrategy, "colorStrategy");
                Intrinsics3.m34267g(allRules, "allRules");
                Intrinsics3.m34267g(disabledRules, "disabledRules");
                Intrinsics3.m34267g(redirectToKbLink, "redirectToKbLink");
                this.dnsFilteringEnabled = z10;
                this.manualProxyEnabled = z11;
                this.privateDnsEnabled = z12;
                this.fakeDnsEnabled = z13;
                this.selectedProxy = outboundProxy;
            }

            /* JADX INFO: renamed from: g, reason: from getter */
            public final boolean getDnsFilteringEnabled() {
                return this.dnsFilteringEnabled;
            }

            /* JADX INFO: renamed from: h, reason: from getter */
            public final boolean getFakeDnsEnabled() {
                return this.fakeDnsEnabled;
            }

            /* JADX INFO: renamed from: i, reason: from getter */
            public final boolean getManualProxyEnabled() {
                return this.manualProxyEnabled;
            }

            /* JADX INFO: renamed from: j, reason: from getter */
            public final boolean getPrivateDnsEnabled() {
                return this.privateDnsEnabled;
            }

            /* JADX INFO: renamed from: k, reason: from getter */
            public final OutboundProxy getSelectedProxy() {
                return this.selectedProxy;
            }
        }

        /* JADX INFO: renamed from: X2.c$d$b */
        /* JADX INFO: compiled from: UserRulesViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"LX2/c$d$b;", "LX2/c$d;", "LX4/a;", "colorStrategy", "", "", "allRules", "disabledRules", "redirectToKbLink", "", "userFiltersEnabled", "<init>", "(LX4/a;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b extends AbstractC11867d {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(ColorStrategy colorStrategy, List<String> allRules, List<String> disabledRules, String redirectToKbLink, boolean z9) {
                super(null, colorStrategy, allRules, disabledRules, redirectToKbLink, z9, 1, null);
                Intrinsics3.m34267g(colorStrategy, "colorStrategy");
                Intrinsics3.m34267g(allRules, "allRules");
                Intrinsics3.m34267g(disabledRules, "disabledRules");
                Intrinsics3.m34267g(redirectToKbLink, "redirectToKbLink");
            }
        }

        public /* synthetic */ AbstractC11867d(Boolean bool, ColorStrategy colorStrategy, List list, List list2, String str, boolean z9, DefaultConstructorMarker defaultConstructorMarker) {
            this(bool, colorStrategy, list, list2, str, z9);
        }

        /* JADX INFO: renamed from: a */
        public final List<String> m13488a() {
            return this.allRules;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: c */
        public final List<String> m13490c() {
            return this.disabledRules;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final Boolean getHighLevelFeatureEnabled() {
            return this.highLevelFeatureEnabled;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getRedirectToKbLink() {
            return this.redirectToKbLink;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getUserFiltersEnabled() {
            return this.userFiltersEnabled;
        }

        public AbstractC11867d(Boolean bool, ColorStrategy colorStrategy, List<String> list, List<String> list2, String str, boolean z9) {
            this.highLevelFeatureEnabled = bool;
            this.colorStrategy = colorStrategy;
            this.allRules = list;
            this.disabledRules = list2;
            this.redirectToKbLink = str;
            this.userFiltersEnabled = z9;
        }

        public /* synthetic */ AbstractC11867d(Boolean bool, ColorStrategy colorStrategy, List list, List list2, String str, boolean z9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : bool, colorStrategy, list, list2, str, z9, null);
        }
    }

    /* JADX INFO: renamed from: X2.c$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserRulesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m34209d2 = {"LX2/c$e;", "", "a", "b", "LX2/c$e$a;", "LX2/c$e$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface InterfaceC11868e {

        /* JADX INFO: renamed from: X2.c$e$a */
        /* JADX INFO: compiled from: UserRulesViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"LX2/c$e$a;", "LX2/c$e;", "Landroid/net/Uri;", "uri", "<init>", "(Landroid/net/Uri;)V", "a", "Landroid/net/Uri;", "getUri", "()Landroid/net/Uri;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a implements InterfaceC11868e {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final Uri uri;

            public a(Uri uri) {
                Intrinsics3.m34267g(uri, "uri");
                this.uri = uri;
            }
        }

        /* JADX INFO: renamed from: X2.c$e$b */
        /* JADX INFO: compiled from: UserRulesViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LX2/c$e$b;", "LX2/c$e;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b implements InterfaceC11868e {

            /* JADX INFO: renamed from: a */
            public static final b f12158a = new b();
        }
    }

    /* JADX INFO: renamed from: X2.c$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserRulesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00152\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m34209d2 = {"LX2/c$f;", "", "<init>", "(LX2/c;)V", "LX2/a;", "type", "Landroid/net/Uri;", "uri", "LX2/c$g;", "e", "(LX2/a;Landroid/net/Uri;)LX2/c$g;", "LX2/c$e;", "b", "(LX2/a;Landroid/net/Uri;)LX2/c$e;", "", "c", "(LX2/a;)Ljava/lang/String;", "", "data", "a", "([BLandroid/net/Uri;)LX2/c$e;", "", DateTokenConverter.CONVERTER_KEY, "(Landroid/net/Uri;)Ljava/util/List;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C11869f {

        /* JADX INFO: renamed from: X2.c$f$a */
        /* JADX INFO: compiled from: UserRulesViewModel.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f12160a;

            static {
                int[] iArr = new int[UserFilterType.values().length];
                try {
                    iArr[UserFilterType.HttpsFilter.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[UserFilterType.DnsFilter.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f12160a = iArr;
            }
        }

        public C11869f() {
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC11868e m13499a(byte[] data, Uri uri) {
            try {
                OutputStream outputStreamMo9424u = UserRulesViewModel.this.fsAdapter.mo9424u(uri);
                Unit unit = null;
                if (outputStreamMo9424u != null) {
                    try {
                        outputStreamMo9424u.write(data);
                        Unit unit2 = Unit.f31232a;
                        Closeable.m37581a(outputStreamMo9424u, null);
                        unit = Unit.f31232a;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            Closeable.m37581a(outputStreamMo9424u, th);
                            throw th2;
                        }
                    }
                }
                if (unit == null) {
                    throw new IllegalArgumentException();
                }
                UserRulesViewModel.f12105q.info("Successfully export User Rules with uri=" + uri);
                return InterfaceC11868e.b.f12158a;
            } catch (Throwable unused) {
                UserRulesViewModel.f12105q.error("Failed to export User Rules with uri=" + uri);
                UserRulesViewModel.this.fsAdapter.mo9415l(uri);
                return new InterfaceC11868e.a(uri);
            }
        }

        /* JADX INFO: renamed from: b */
        public final InterfaceC11868e m13500b(UserFilterType type, Uri uri) {
            List<String> listMo16515a;
            Intrinsics3.m34267g(type, "type");
            Intrinsics3.m34267g(uri, "uri");
            int i10 = a.f12160a[type.ordinal()];
            if (i10 == 1) {
                listMo16515a = UserRulesViewModel.this.filteringManager.mo16515a();
            } else {
                if (i10 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                listMo16515a = UserRulesViewModel.this.dnsFilteringManager.mo40081a();
            }
            List<String> list = listMo16515a;
            UserRulesViewModel.f12105q.info("Start exporting " + list.size() + " User Rules for type=" + type + " with uri=" + uri);
            byte[] bytes = _Collections.m28223u0(list, "\n", null, null, 0, null, null, 62, null).getBytes(Charsets.UTF_8);
            Intrinsics3.m34266f(bytes, "getBytes(...)");
            return m13499a(bytes, uri);
        }

        /* JADX INFO: renamed from: c */
        public final String m13501c(UserFilterType type) {
            String str;
            Intrinsics3.m34267g(type, "type");
            String str2 = new SimpleDateFormat("ddMM_HHmmss", Locale.US).format(new Date());
            int i10 = a.f12160a[type.ordinal()];
            if (i10 == 1) {
                str = "user_rules";
            } else {
                if (i10 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                str = "dns_user_rules";
            }
            String str3 = "adguard_" + str + "_" + str2 + ".txt";
            Intrinsics3.m34266f(str3, "toString(...)");
            return str3;
        }

        /* JADX INFO: renamed from: d */
        public final List<String> m13502d(Uri uri) {
            try {
                InputStream inputStreamMo9406c = UserRulesViewModel.this.fsAdapter.mo9406c(uri);
                if (inputStreamMo9406c == null) {
                    return null;
                }
                try {
                    List<String> listM37625e = ReadWrite2.m37625e(new InputStreamReader(inputStreamMo9406c, Charsets.UTF_8));
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listM37625e) {
                        if (!StringsJVM.m8997y((String) obj)) {
                            arrayList.add(obj);
                        }
                    }
                    Closeable.m37581a(inputStreamMo9406c, null);
                    return arrayList;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        Closeable.m37581a(inputStreamMo9406c, th);
                        throw th2;
                    }
                }
            } catch (Throwable unused) {
                UserRulesViewModel.f12105q.error("Failed to import User Rules with uri=" + uri);
                return null;
            }
        }

        /* JADX INFO: renamed from: e */
        public final InterfaceC11870g m13503e(UserFilterType type, Uri uri) {
            Intrinsics3.m34267g(type, "type");
            Intrinsics3.m34267g(uri, "uri");
            UserRulesViewModel.f12105q.info("Start importing User Rules of type=" + type + " with uri=" + uri);
            String strMo9408e = UserRulesViewModel.this.fsAdapter.mo9408e(uri);
            try {
                FileValidator.f32340a.m29013a(strMo9408e, "txt");
                List<String> listM13502d = m13502d(uri);
                if (listM13502d == null) {
                    return new InterfaceC11870g.a(uri);
                }
                UserRulesViewModel userRulesViewModel = UserRulesViewModel.this;
                int i10 = a.f12160a[type.ordinal()];
                if (i10 == 1) {
                    userRulesViewModel.filteringManager.mo16520b1(listM13502d, Collections4.m28624m());
                } else if (i10 == 2) {
                    userRulesViewModel.dnsFilteringManager.mo40084b1(listM13502d, Collections4.m28624m());
                }
                UserRulesViewModel.f12105q.info("Successfully import " + listM13502d.size() + " rules for type=" + type + ", with uri=" + uri);
                return InterfaceC11870g.b.f12162a;
            } catch (Throwable th) {
                UserRulesViewModel.f12105q.error("Wrong import file extension", th);
                return new InterfaceC11870g.c(strMo9408e != null ? Strings2.m9029U0(strMo9408e, ".", null, 2, null) : null);
            }
        }
    }

    /* JADX INFO: renamed from: X2.c$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserRulesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, m34209d2 = {"LX2/c$g;", "", "a", "b", "c", "LX2/c$g$a;", "LX2/c$g$b;", "LX2/c$g$c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface InterfaceC11870g {

        /* JADX INFO: renamed from: X2.c$g$a */
        /* JADX INFO: compiled from: UserRulesViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"LX2/c$g$a;", "LX2/c$g;", "Landroid/net/Uri;", "uri", "<init>", "(Landroid/net/Uri;)V", "a", "Landroid/net/Uri;", "getUri", "()Landroid/net/Uri;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a implements InterfaceC11870g {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final Uri uri;

            public a(Uri uri) {
                Intrinsics3.m34267g(uri, "uri");
                this.uri = uri;
            }
        }

        /* JADX INFO: renamed from: X2.c$g$b */
        /* JADX INFO: compiled from: UserRulesViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LX2/c$g$b;", "LX2/c$g;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b implements InterfaceC11870g {

            /* JADX INFO: renamed from: a */
            public static final b f12162a = new b();
        }

        /* JADX INFO: renamed from: X2.c$g$c */
        /* JADX INFO: compiled from: UserRulesViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"LX2/c$g$c;", "LX2/c$g;", "", "fileExtension", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "getFileExtension", "()Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class c implements InterfaceC11870g {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final String fileExtension;

            public c(String str) {
                this.fileExtension = str;
            }
        }
    }

    /* JADX INFO: renamed from: X2.c$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserRulesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m34209d2 = {"LX2/c$h;", "", "<init>", "(Ljava/lang/String;I)V", "AllEnabled", "AllDisabled", "Mixed", "NoRules", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum EnumC11871h {
        AllEnabled,
        AllDisabled,
        Mixed,
        NoRules;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<EnumC11871h> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: X2.c$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserRulesViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C11872i {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f12164a;

        static {
            int[] iArr = new int[UserFilterType.values().length];
            try {
                iArr[UserFilterType.HttpsFilter.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UserFilterType.DnsFilter.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f12164a = iArr;
        }
    }

    /* JADX INFO: renamed from: X2.c$j, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserRulesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LX2/c$c;", "a", "()LX2/c$c;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11873j extends Lambda implements InterfaceC10177a<AbstractC11866c> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f12166i;

        /* JADX INFO: renamed from: X2.c$j$a */
        /* JADX INFO: compiled from: UserRulesViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<String, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UserRulesViewModel f12167e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(UserRulesViewModel userRulesViewModel) {
                super(1);
                this.f12167e = userRulesViewModel;
            }

            /* JADX INFO: renamed from: a */
            public final void m13505a(String it) {
                Intrinsics3.m34267g(it, "it");
                this.f12167e.dnsFilteringManager.mo40099h0(it);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                m13505a(str);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11873j(String str) {
            super(0);
            this.f12166i = str;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC11866c invoke() {
            UserRulesViewModel userRulesViewModel = UserRulesViewModel.this;
            return userRulesViewModel.m13474u(this.f12166i, userRulesViewModel.dnsFilteringManager.mo40081a(), new a(UserRulesViewModel.this));
        }
    }

    /* JADX INFO: renamed from: X2.c$k */
    /* JADX INFO: compiled from: UserRulesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LX2/c$c;", "a", "()LX2/c$c;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC10177a<AbstractC11866c> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f12169i;

        /* JADX INFO: renamed from: X2.c$k$a */
        /* JADX INFO: compiled from: UserRulesViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<String, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UserRulesViewModel f12170e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(UserRulesViewModel userRulesViewModel) {
                super(1);
                this.f12170e = userRulesViewModel;
            }

            /* JADX INFO: renamed from: a */
            public final void m13507a(String it) {
                Intrinsics3.m34267g(it, "it");
                this.f12170e.filteringManager.mo16541h0(it);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                m13507a(str);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str) {
            super(0);
            this.f12169i = str;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC11866c invoke() {
            UserRulesViewModel userRulesViewModel = UserRulesViewModel.this;
            return userRulesViewModel.m13474u(this.f12169i, userRulesViewModel.filteringManager.mo16515a(), new a(UserRulesViewModel.this));
        }
    }

    /* JADX INFO: renamed from: X2.c$l */
    /* JADX INFO: compiled from: UserRulesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class l extends Lambda implements InterfaceC10177a<Boolean> {
        public l() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(UserRulesViewModel.this.dnsFilteringManager.mo40032D0());
        }
    }

    /* JADX INFO: renamed from: X2.c$m */
    /* JADX INFO: compiled from: UserRulesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class m extends Lambda implements InterfaceC10177a<Boolean> {
        public m() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(UserRulesViewModel.this.filteringManager.mo16470D0());
        }
    }

    /* JADX INFO: renamed from: X2.c$n */
    /* JADX INFO: compiled from: UserRulesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class n extends Lambda implements InterfaceC10177a<Boolean> {
        public n() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(UserRulesViewModel.this.dnsFilteringManager.mo40027C0());
        }
    }

    /* JADX INFO: renamed from: X2.c$o */
    /* JADX INFO: compiled from: UserRulesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class o extends Lambda implements InterfaceC10177a<Boolean> {
        public o() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(UserRulesViewModel.this.filteringManager.mo16468C0());
        }
    }

    /* JADX INFO: renamed from: X2.c$p */
    /* JADX INFO: compiled from: UserRulesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class p extends Lambda implements InterfaceC10177a<Unit> {
        public p() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            UserFilterType userFilterType;
            OutboundProxy outboundProxyMo4578h5;
            if (!UserRulesViewModel.this.outboundProxyManager.mo4575f0() || (userFilterType = UserRulesViewModel.this.userRulesType) == null || (outboundProxyMo4578h5 = UserRulesViewModel.this.outboundProxyManager.mo4578h5()) == null) {
                return;
            }
            outboundProxyMo4578h5.getSettings().m4552n(false);
            UserRulesViewModel.this.outboundProxyManager.mo4562E7(outboundProxyMo4578h5, true);
            UserRulesViewModel.m13425Q(UserRulesViewModel.this, userFilterType, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: X2.c$q */
    /* JADX INFO: compiled from: UserRulesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LX2/c$c;", "a", "()LX2/c$c;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class q extends Lambda implements InterfaceC10177a<AbstractC11866c> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f12177i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f12178j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f12179k;

        /* JADX INFO: renamed from: X2.c$q$a */
        /* JADX INFO: compiled from: UserRulesViewModel.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function2<List<? extends String>, List<? extends String>, Unit> {
            public a(Object obj) {
                super(2, obj, DnsFilteringManager.class, "replaceUserRules", "replaceUserRules(Ljava/util/List;Ljava/util/List;)V", 0);
            }

            /* JADX INFO: renamed from: b */
            public final void m13509b(List<String> p10, List<String> p11) {
                Intrinsics3.m34267g(p10, "p0");
                Intrinsics3.m34267g(p11, "p1");
                ((DnsFilteringManager) this.receiver).mo40084b1(p10, p11);
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(List<? extends String> list, List<? extends String> list2) {
                m13509b(list, list2);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(String str, String str2, boolean z9) {
            super(0);
            this.f12177i = str;
            this.f12178j = str2;
            this.f12179k = z9;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC11866c invoke() {
            UserRulesViewModel userRulesViewModel = UserRulesViewModel.this;
            return userRulesViewModel.m13445C(this.f12177i, this.f12178j, this.f12179k, userRulesViewModel.dnsFilteringManager.mo40081a(), UserRulesViewModel.this.dnsFilteringManager.mo40086c(), new a(UserRulesViewModel.this.dnsFilteringManager));
        }
    }

    /* JADX INFO: renamed from: X2.c$r */
    /* JADX INFO: compiled from: UserRulesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LX2/c$c;", "a", "()LX2/c$c;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class r extends Lambda implements InterfaceC10177a<AbstractC11866c> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f12181i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f12182j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f12183k;

        /* JADX INFO: renamed from: X2.c$r$a */
        /* JADX INFO: compiled from: UserRulesViewModel.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function2<List<? extends String>, List<? extends String>, Unit> {
            public a(Object obj) {
                super(2, obj, FilteringManager.class, "replaceUserRules", "replaceUserRules(Ljava/util/List;Ljava/util/List;)V", 0);
            }

            /* JADX INFO: renamed from: b */
            public final void m13511b(List<String> p10, List<String> p11) {
                Intrinsics3.m34267g(p10, "p0");
                Intrinsics3.m34267g(p11, "p1");
                ((FilteringManager) this.receiver).mo16520b1(p10, p11);
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(List<? extends String> list, List<? extends String> list2) {
                m13511b(list, list2);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(String str, String str2, boolean z9) {
            super(0);
            this.f12181i = str;
            this.f12182j = str2;
            this.f12183k = z9;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC11866c invoke() {
            UserRulesViewModel userRulesViewModel = UserRulesViewModel.this;
            return userRulesViewModel.m13445C(this.f12181i, this.f12182j, this.f12183k, userRulesViewModel.filteringManager.mo16515a(), UserRulesViewModel.this.filteringManager.mo16525c(), new a(UserRulesViewModel.this.filteringManager));
        }
    }

    /* JADX INFO: renamed from: X2.c$s */
    /* JADX INFO: compiled from: UserRulesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class s extends Lambda implements InterfaceC10177a<Boolean> {
        public s() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(UserRulesViewModel.this.dnsFilteringManager.mo40111m());
        }
    }

    /* JADX INFO: renamed from: X2.c$t */
    /* JADX INFO: compiled from: UserRulesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class t extends Lambda implements InterfaceC10177a<Boolean> {
        public t() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(UserRulesViewModel.this.filteringManager.mo16558m());
        }
    }

    /* JADX INFO: renamed from: X2.c$u */
    /* JADX INFO: compiled from: UserRulesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LX2/c$e;", "a", "()LX2/c$e;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class u extends Lambda implements InterfaceC10177a<InterfaceC11868e> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UserFilterType f12187i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Uri f12188j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(UserFilterType userFilterType, Uri uri) {
            super(0);
            this.f12187i = userFilterType;
            this.f12188j = uri;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC11868e invoke() {
            return UserRulesViewModel.this.userRulesImpExAssistant.m13500b(this.f12187i, this.f12188j);
        }
    }

    /* JADX INFO: renamed from: X2.c$v */
    /* JADX INFO: compiled from: UserRulesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LX2/c$h;", "a", "()LX2/c$h;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class v extends Lambda implements InterfaceC10177a<EnumC11871h> {
        public v() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final EnumC11871h invoke() {
            UserRulesViewModel userRulesViewModel = UserRulesViewModel.this;
            return userRulesViewModel.m13452J(userRulesViewModel.dnsFilteringManager.mo40081a(), UserRulesViewModel.this.dnsFilteringManager.mo40086c());
        }
    }

    /* JADX INFO: renamed from: X2.c$w */
    /* JADX INFO: compiled from: UserRulesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LX2/c$h;", "a", "()LX2/c$h;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class w extends Lambda implements InterfaceC10177a<EnumC11871h> {
        public w() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final EnumC11871h invoke() {
            UserRulesViewModel userRulesViewModel = UserRulesViewModel.this;
            return userRulesViewModel.m13452J(userRulesViewModel.filteringManager.mo16515a(), UserRulesViewModel.this.filteringManager.mo16525c());
        }
    }

    /* JADX INFO: renamed from: X2.c$x */
    /* JADX INFO: compiled from: UserRulesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LX2/c$g;", "a", "()LX2/c$g;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class x extends Lambda implements InterfaceC10177a<InterfaceC11870g> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UserFilterType f12192i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Uri f12193j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x(UserFilterType userFilterType, Uri uri) {
            super(0);
            this.f12192i = userFilterType;
            this.f12193j = uri;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC11870g invoke() {
            InterfaceC11870g interfaceC11870gM13503e = UserRulesViewModel.this.userRulesImpExAssistant.m13503e(this.f12192i, this.f12193j);
            UserRulesViewModel.m13425Q(UserRulesViewModel.this, this.f12192i, null, 2, null);
            return interfaceC11870gM13503e;
        }
    }

    /* JADX INFO: renamed from: X2.c$y */
    /* JADX INFO: compiled from: UserRulesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class y extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PrivateDnsConflict2 f12195i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(PrivateDnsConflict2 privateDnsConflict2) {
            super(0);
            this.f12195i = privateDnsConflict2;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (UserRulesViewModel.this.userRulesType != UserFilterType.DnsFilter) {
                return;
            }
            UserRulesViewModel.this.m13458R(this.f12195i.getConflict());
        }
    }

    /* JADX INFO: renamed from: X2.c$z */
    /* JADX INFO: compiled from: UserRulesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class z extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UserFilterType f12197i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(UserFilterType userFilterType) {
            super(0);
            this.f12197i = userFilterType;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            UserRulesViewModel.this.userRulesType = this.f12197i;
            UserRulesViewModel.m13425Q(UserRulesViewModel.this, this.f12197i, null, 2, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserRulesViewModel(FilteringManager filteringManager, DnsFilteringManager dnsFilteringManager, ProtectionSettingsManager protectionSettingsManager, PrivateDnsConflictManager privateDnsConflictManager, Links links, OutboundProxyManager outboundProxyManager, InterfaceC9980a fsAdapter, Bus bus, EventsManager eventsManager, Threading threading) {
        super(eventsManager);
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics3.m34267g(protectionSettingsManager, "protectionSettingsManager");
        Intrinsics3.m34267g(privateDnsConflictManager, "privateDnsConflictManager");
        Intrinsics3.m34267g(links, "links");
        Intrinsics3.m34267g(outboundProxyManager, "outboundProxyManager");
        Intrinsics3.m34267g(fsAdapter, "fsAdapter");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.filteringManager = filteringManager;
        this.dnsFilteringManager = dnsFilteringManager;
        this.protectionSettingsManager = protectionSettingsManager;
        this.privateDnsConflictManager = privateDnsConflictManager;
        this.links = links;
        this.outboundProxyManager = outboundProxyManager;
        this.fsAdapter = fsAdapter;
        this.bus = bus;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo34954b("user-rules-view-model");
        this.userRulesImpExAssistant = new C11869f();
        ArrayList<Subscription2> arrayList = new ArrayList<>();
        this.subscriptions = arrayList;
        arrayList.add(bus.mo35002b(Reflection.m34216b(PrivateDnsConflict2.class), false, false, true, new C11864a(this)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public final void m13424N(PrivateDnsConflict2 event) {
        this.singleThread.mo34931d(new y(event));
    }

    /* JADX INFO: renamed from: Q */
    public static /* synthetic */ void m13425Q(UserRulesViewModel userRulesViewModel, UserFilterType userFilterType, PrivateDnsConflict privateDnsConflict, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            privateDnsConflict = null;
        }
        userRulesViewModel.m13457P(userFilterType, privateDnsConflict);
    }

    /* JADX INFO: renamed from: S */
    public static /* synthetic */ void m13426S(UserRulesViewModel userRulesViewModel, PrivateDnsConflict privateDnsConflict, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            privateDnsConflict = null;
        }
        userRulesViewModel.m13458R(privateDnsConflict);
    }

    /* JADX INFO: renamed from: A */
    public final AbstractC11866c m13443A(String oldRule, String newRule, boolean enabled) {
        Intrinsics3.m34267g(oldRule, "oldRule");
        Intrinsics3.m34267g(newRule, "newRule");
        return (AbstractC11866c) WorkExecutor2.m34992a(this.singleThread, new q(oldRule, newRule, enabled)).m35048c();
    }

    /* JADX INFO: renamed from: B */
    public final AbstractC11866c m13444B(String oldRule, String newRule, boolean enabled) {
        Intrinsics3.m34267g(oldRule, "oldRule");
        Intrinsics3.m34267g(newRule, "newRule");
        return (AbstractC11866c) WorkExecutor2.m34992a(this.singleThread, new r(oldRule, newRule, enabled)).m35048c();
    }

    /* JADX INFO: renamed from: C */
    public final AbstractC11866c m13445C(String old, String str, boolean enabled, List<String> allRules, List<String> disabledRules, Function2<? super List<String>, ? super List<String>, Unit> replaceRules) {
        if (str == null || StringsJVM.m8997y(str)) {
            return new AbstractC11866c.a(AbstractC11866c.a.EnumC11011a.Empty);
        }
        if (Strings2.m9057k0(str).size() > 1) {
            return new AbstractC11866c.a(AbstractC11866c.a.EnumC11011a.MoreThanOne);
        }
        if (Intrinsics3.m34262b(str, old)) {
            return AbstractC11866c.b.f12145a;
        }
        List listM28198b1 = _Collections.m28198b1(allRules);
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics3.m34266f(lowerCase, "toLowerCase(...)");
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM28198b1, 10));
        Iterator it = listM28198b1.iterator();
        while (it.hasNext()) {
            String lowerCase2 = ((String) it.next()).toLowerCase(Locale.ROOT);
            Intrinsics3.m34266f(lowerCase2, "toLowerCase(...)");
            arrayList.add(lowerCase2);
        }
        if (arrayList.contains(lowerCase) && !m13455M(str)) {
            return new AbstractC11866c.a(AbstractC11866c.a.EnumC11011a.Duplicate);
        }
        try {
            int iIndexOf = listM28198b1.indexOf(old);
            listM28198b1.remove(iIndexOf);
            listM28198b1.add(iIndexOf, str);
        } catch (Throwable unused) {
            listM28198b1.remove(old);
            listM28198b1.add(str);
        }
        if (!enabled) {
            disabledRules = _Collections.m28198b1(disabledRules);
            disabledRules.remove(old);
            if (!disabledRules.contains(str)) {
                disabledRules.add(str);
            }
        }
        replaceRules.mo40893invoke(listM28198b1, disabledRules);
        return AbstractC11866c.b.f12145a;
    }

    /* JADX INFO: renamed from: D */
    public final boolean m13446D() {
        return ((Boolean) this.singleThread.mo34949b(new s())).booleanValue();
    }

    /* JADX INFO: renamed from: E */
    public final boolean m13447E() {
        return ((Boolean) this.singleThread.mo34949b(new t())).booleanValue();
    }

    /* JADX INFO: renamed from: F */
    public final InterfaceC11868e m13448F(UserFilterType userRulesType, Uri uri) {
        Intrinsics3.m34267g(userRulesType, "userRulesType");
        Intrinsics3.m34267g(uri, "uri");
        return (InterfaceC11868e) WorkExecutor2.m34992a(this.singleThread, new u(userRulesType, uri)).m35048c();
    }

    /* JADX INFO: renamed from: G */
    public final String m13449G(UserFilterType userRulesType) {
        Intrinsics3.m34267g(userRulesType, "userRulesType");
        return this.userRulesImpExAssistant.m13501c(userRulesType);
    }

    /* JADX INFO: renamed from: H */
    public final EnumC11871h m13450H() {
        return (EnumC11871h) this.singleThread.mo34949b(new v());
    }

    /* JADX INFO: renamed from: I */
    public final EnumC11871h m13451I() {
        return (EnumC11871h) this.singleThread.mo34949b(new w());
    }

    /* JADX INFO: renamed from: J */
    public final EnumC11871h m13452J(List<String> allRules, List<String> disabledRules) {
        if (allRules.isEmpty()) {
            return EnumC11871h.NoRules;
        }
        if (disabledRules.isEmpty()) {
            return EnumC11871h.AllEnabled;
        }
        return allRules.size() == disabledRules.size() ? EnumC11871h.AllDisabled : EnumC11871h.Mixed;
    }

    /* JADX INFO: renamed from: K */
    public final RealTimeLiveData<OptionalHolder<AbstractC11867d>> m13453K() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: L */
    public final InterfaceC11870g m13454L(UserFilterType userRulesType, Uri uri) {
        Intrinsics3.m34267g(userRulesType, "userRulesType");
        Intrinsics3.m34267g(uri, "uri");
        return (InterfaceC11870g) WorkExecutor2.m34992a(this.singleThread, new x(userRulesType, uri)).m35048c();
    }

    /* JADX INFO: renamed from: M */
    public final boolean m13455M(String rule) {
        Intrinsics3.m34267g(rule, "rule");
        return StringsJVM.m8988K(rule, "!", false, 2, null);
    }

    /* JADX INFO: renamed from: O */
    public final void m13456O(UserFilterType userRulesType) {
        Intrinsics3.m34267g(userRulesType, "userRulesType");
        this.singleThread.mo34931d(new z(userRulesType));
    }

    /* JADX INFO: renamed from: P */
    public final void m13457P(UserFilterType userRulesType, PrivateDnsConflict privateDnsConflict) {
        int i10 = C11872i.f12164a[userRulesType.ordinal()];
        if (i10 == 1) {
            m13459T();
        } else {
            if (i10 != 2) {
                return;
            }
            m13458R(privateDnsConflict);
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m13458R(PrivateDnsConflict privateDnsConflict) {
        boolean z9;
        OutboundProxy.Settings settings;
        boolean z10 = false;
        if (privateDnsConflict == null) {
            privateDnsConflict = PrivateDnsConflictManager.a.m39504a(this.privateDnsConflictManager, false, 1, null);
        }
        if (privateDnsConflict instanceof PrivateDnsConflict.None) {
            z9 = false;
        } else {
            if (!(privateDnsConflict instanceof PrivateDnsConflict.Detected)) {
                throw new NoWhenBranchMatchedException();
            }
            z9 = true;
        }
        OutboundProxy outboundProxyMo4578h5 = this.outboundProxyManager.mo4578h5();
        boolean z11 = outboundProxyMo4578h5 != null && (settings = outboundProxyMo4578h5.getSettings()) != null && settings.getFakeDnsEnabled() && this.outboundProxyManager.mo4575f0();
        boolean z12 = this.protectionSettingsManager.mo13726w3() == RoutingMode.ManualProxy;
        boolean zMo40089d2 = this.dnsFilteringManager.mo40089d2();
        boolean zMo40088d = this.dnsFilteringManager.mo40088d();
        boolean zMo40103i3 = this.dnsFilteringManager.mo40103i3();
        List<String> listMo40081a = this.dnsFilteringManager.mo40081a();
        List<String> listMo40086c = this.dnsFilteringManager.mo40086c();
        String strMo1630T = this.links.mo1630T();
        if (!z11 && !z12 && !z9 && zMo40089d2 && zMo40103i3 && zMo40088d) {
            z10 = true;
        }
        this.configurationHolder.m1367e(new AbstractC11867d.a(Boolean.valueOf(zMo40089d2), ViewColorStrategyExtensions.m13529j(z10), listMo40081a, listMo40086c, strMo1630T, zMo40088d, zMo40103i3, z12, z9, z11, outboundProxyMo4578h5));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: T */
    public final void m13459T() {
        boolean zMo16530d = this.filteringManager.mo16530d();
        this.configurationHolder.m1367e(new AbstractC11867d.b(ViewColorStrategyExtensions.m13529j(zMo16530d), this.filteringManager.mo16515a(), this.filteringManager.mo16525c(), this.links.mo1641c(), zMo16530d));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: U */
    public final int m13460U(String rule) {
        Intrinsics3.m34267g(rule, "rule");
        return ((Number) this.singleThread.mo34949b(new A(rule))).intValue();
    }

    /* JADX INFO: renamed from: V */
    public final int m13461V(String rule) {
        Intrinsics3.m34267g(rule, "rule");
        return ((Number) this.singleThread.mo34949b(new B(rule))).intValue();
    }

    /* JADX INFO: renamed from: W */
    public final int m13462W(String rule, List<String> allRules, Function1<? super String, Unit> removeRule) {
        int iIndexOf = allRules.indexOf(rule);
        removeRule.invoke(rule);
        return iIndexOf;
    }

    /* JADX INFO: renamed from: X */
    public final void m13463X(int idx, String rule, boolean enabled) {
        Intrinsics3.m34267g(rule, "rule");
        this.singleThread.mo34931d(new C(idx, rule, enabled));
    }

    /* JADX INFO: renamed from: Y */
    public final void m13464Y(int idx, String rule, boolean enabled) {
        Intrinsics3.m34267g(rule, "rule");
        this.singleThread.mo34931d(new D(idx, rule, enabled));
    }

    /* JADX INFO: renamed from: Z */
    public final void m13465Z(int idx, String rule, boolean enabled, List<String> allRules, List<String> disabledRules, Function2<? super List<String>, ? super List<String>, Unit> replaceRules) {
        List listM28198b1 = _Collections.m28198b1(allRules);
        if (idx == -1 || listM28198b1.size() <= idx) {
            idx = listM28198b1.size();
        }
        listM28198b1.add(idx, rule);
        if (!enabled) {
            disabledRules = _Collections.m28175I0(disabledRules, rule);
        }
        replaceRules.mo40893invoke(listM28198b1, disabledRules);
    }

    /* JADX INFO: renamed from: a0 */
    public final void m13466a0() {
        this.singleThread.mo34931d(new E());
    }

    /* JADX INFO: renamed from: b0 */
    public final void m13467b0() {
        this.singleThread.mo34931d(new F());
    }

    /* JADX INFO: renamed from: c0 */
    public final void m13468c0(String rule, boolean state) {
        Intrinsics3.m34267g(rule, "rule");
        this.singleThread.mo34931d(new G(state, this, rule));
    }

    /* JADX INFO: renamed from: d0 */
    public final void m13469d0(boolean state) {
        this.singleThread.mo34931d(new H(state));
    }

    /* JADX INFO: renamed from: e0 */
    public final void m13470e0(String rule, boolean state) {
        Intrinsics3.m34267g(rule, "rule");
        this.singleThread.mo34931d(new I(state, this, rule));
    }

    /* JADX INFO: renamed from: f0 */
    public final void m13471f0(boolean state) {
        this.singleThread.mo34931d(new J(state));
    }

    @Override // p126M5.C1230c, androidx.p562lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        Bus.a.m35008c(this.bus, this.subscriptions, false, 2, null);
    }

    /* JADX INFO: renamed from: s */
    public final AbstractC11866c m13472s(String rule) {
        Intrinsics3.m34267g(rule, "rule");
        return (AbstractC11866c) WorkExecutor2.m34992a(this.singleThread, new C11873j(rule)).m35048c();
    }

    /* JADX INFO: renamed from: t */
    public final AbstractC11866c m13473t(String rule) {
        return (AbstractC11866c) WorkExecutor2.m34992a(this.singleThread, new k(rule)).m35048c();
    }

    /* JADX INFO: renamed from: u */
    public final AbstractC11866c m13474u(String rule, List<String> allRules, Function1<? super String, Unit> addRule) {
        if (rule == null || StringsJVM.m8997y(rule)) {
            return new AbstractC11866c.a(AbstractC11866c.a.EnumC11011a.Empty);
        }
        if (Strings2.m9057k0(rule).size() > 1) {
            return new AbstractC11866c.a(AbstractC11866c.a.EnumC11011a.MoreThanOne);
        }
        String lowerCase = rule.toLowerCase(Locale.ROOT);
        Intrinsics3.m34266f(lowerCase, "toLowerCase(...)");
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(allRules, 10));
        Iterator<T> it = allRules.iterator();
        while (it.hasNext()) {
            String lowerCase2 = ((String) it.next()).toLowerCase(Locale.ROOT);
            Intrinsics3.m34266f(lowerCase2, "toLowerCase(...)");
            arrayList.add(lowerCase2);
        }
        if (arrayList.contains(lowerCase) && !m13455M(rule)) {
            return new AbstractC11866c.a(AbstractC11866c.a.EnumC11011a.Duplicate);
        }
        addRule.invoke(rule);
        return AbstractC11866c.b.f12145a;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m13475v() {
        return ((Boolean) this.singleThread.mo34949b(new l())).booleanValue();
    }

    /* JADX INFO: renamed from: w */
    public final boolean m13476w() {
        return ((Boolean) this.singleThread.mo34949b(new m())).booleanValue();
    }

    /* JADX INFO: renamed from: x */
    public final boolean m13477x() {
        return ((Boolean) this.singleThread.mo34949b(new n())).booleanValue();
    }

    /* JADX INFO: renamed from: y */
    public final boolean m13478y() {
        return ((Boolean) this.singleThread.mo34949b(new o())).booleanValue();
    }

    /* JADX INFO: renamed from: z */
    public final void m13479z() {
        this.singleThread.mo34931d(new p());
    }
}
