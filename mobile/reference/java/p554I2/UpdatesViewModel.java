package p554I2;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import p020C.Extension;
import p020C.ExtensionsManager;
import p026C5.Holder;
import p026C5.OptionalHolder;
import p094J3.EventsManager;
import p101K0.PlusManager;
import p121M0.PlusStateExtensions;
import p124M3.UpdateState;
import p126M5.TelemetryViewModel;
import p262a1.SettingsManager;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.Maps2;
import p343g5.RealTimeLiveData;
import p359i.ApkDownloadingProgress;
import p359i.AppBackendUpdateInfo;
import p359i.ApplicationUpdateManager;
import p372j1.UiSettingsManager;
import p383k1.Finished;
import p383k1.InProgress;
import p383k1.UpdateManager2;
import p407m3.ScheduledWork;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p425o.AndroidPermissionManager;
import p427o1.DnsFilterWithMeta;
import p437p0.LocalizationManager;
import p438p1.Filter2;
import p438p1.FilterWithMeta;
import p449q1.LocalizationInfo;
import p488t7.InterfaceC10177a;
import p524x.DistributionManager;
import p534y.DnsFilteringManager;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: I2.d0, reason: use source file name */
/* JADX INFO: compiled from: UpdatesViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0094\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b6\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\u0007\u0018\u0000 :2\u00020\u0001:\nº\u0001NRVZ^bfjBw\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010$J'\u0010)\u001a\u00020(2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020(H\u0002¢\u0006\u0004\b+\u0010,J5\u00104\u001a\u00020(2\u0006\u0010.\u001a\u00020-2\u000e\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001000/2\f\u00103\u001a\b\u0012\u0004\u0012\u00020(02H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u00020(2\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020(2\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b:\u00109J\u001f\u0010=\u001a\u00020(2\u0006\u0010;\u001a\u00020\"2\b\u0010<\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b=\u0010>J\r\u0010?\u001a\u00020(¢\u0006\u0004\b?\u0010,J\r\u0010@\u001a\u00020(¢\u0006\u0004\b@\u0010,J\r\u0010A\u001a\u00020(¢\u0006\u0004\bA\u0010,J\r\u0010B\u001a\u00020(¢\u0006\u0004\bB\u0010,J\r\u0010C\u001a\u00020(¢\u0006\u0004\bC\u0010,J\r\u0010D\u001a\u00020(¢\u0006\u0004\bD\u0010,J\r\u0010E\u001a\u00020(¢\u0006\u0004\bE\u0010,J\u001d\u0010J\u001a\u00020(2\u0006\u0010G\u001a\u00020F2\u0006\u0010I\u001a\u00020H¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020(H\u0014¢\u0006\u0004\bL\u0010,J\r\u0010M\u001a\u00020(¢\u0006\u0004\bM\u0010,R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010aR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010eR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\bf\u0010g\u001a\u0004\bh\u0010iR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010mR\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\bn\u0010o\u001a\u0004\bp\u0010qR\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bt\u0010uR\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bv\u0010w\u001a\u0004\bx\u0010yR\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\bx\u0010z\u001a\u0004\b{\u0010|R\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R#\u0010\u0084\u0001\u001a\t\u0012\u0005\u0012\u00030\u0080\u00010\u007f8\u0006¢\u0006\u0010\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0081\u0001\u0010\u0083\u0001R\"\u0010\u0087\u0001\u001a\t\u0012\u0005\u0012\u00030\u0085\u00010\u007f8\u0006¢\u0006\u000f\n\u0005\bT\u0010\u0082\u0001\u001a\u0006\b\u0086\u0001\u0010\u0083\u0001R#\u0010\u008b\u0001\u001a\t\u0012\u0005\u0012\u00030\u0088\u00010\u007f8\u0006¢\u0006\u0010\n\u0006\b\u0089\u0001\u0010\u0082\u0001\u001a\u0006\b\u008a\u0001\u0010\u0083\u0001R\"\u0010\u008e\u0001\u001a\t\u0012\u0005\u0012\u00030\u008c\u00010\u007f8\u0006¢\u0006\u000f\n\u0005\b{\u0010\u0082\u0001\u001a\u0006\b\u008d\u0001\u0010\u0083\u0001R\"\u0010\u0091\u0001\u001a\t\u0012\u0005\u0012\u00030\u008f\u00010\u007f8\u0006¢\u0006\u000f\n\u0005\b\\\u0010\u0082\u0001\u001a\u0006\b\u0090\u0001\u0010\u0083\u0001R\"\u0010\u0093\u0001\u001a\t\u0012\u0005\u0012\u00030\u0092\u00010\u007f8\u0006¢\u0006\u000f\n\u0006\b\u008d\u0001\u0010\u0082\u0001\u001a\u0005\b}\u0010\u0083\u0001R*\u0010\u0097\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0095\u00010\u0094\u00010\u007f8\u0006¢\u0006\u0010\n\u0006\b\u0090\u0001\u0010\u0082\u0001\u001a\u0006\b\u0096\u0001\u0010\u0083\u0001R)\u0010\u009a\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0099\u00010\u0098\u00010\u007f8\u0006¢\u0006\u000f\n\u0005\b`\u0010\u0082\u0001\u001a\u0006\b\u0089\u0001\u0010\u0083\u0001R(\u0010 \u0001\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bX\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u0006\b\u009e\u0001\u0010\u009f\u0001R\u001f\u0010¢\u0001\u001a\n\u0012\u0005\u0012\u00030\u0095\u00010\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010¡\u0001R\u0017\u0010¥\u0001\u001a\u00030£\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b#\u0010¤\u0001R\u001e\u0010§\u0001\u001a\n\u0012\u0005\u0012\u00030\u0099\u00010\u0098\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bp\u0010¦\u0001R\u0018\u0010«\u0001\u001a\u00030¨\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R\u001e\u0010®\u0001\u001a\t\u0012\u0004\u0012\u0002060¬\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u00ad\u0001R\u0018\u0010¯\u0001\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0096\u0001\u0010AR \u0010±\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001000/8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bh\u0010°\u0001R\u001e\u0010²\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001000/8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bJ\u0010°\u0001R\u001f\u0010³\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001000/8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0001\u0010°\u0001R8\u0010¹\u0001\u001a\t\u0012\u0004\u0012\u00020\"0´\u00012\u000e\u0010µ\u0001\u001a\t\u0012\u0004\u0012\u00020\"0´\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b©\u0001\u0010¶\u0001\"\u0006\b·\u0001\u0010¸\u0001¨\u0006»\u0001"}, m34209d2 = {"LI2/d0;", "LM5/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Li/d;", "applicationUpdateManager", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "Ly/c;", "dnsFilteringManager", "LC/d;", "extensionsManager", "Lp0/a;", "localizationManager", "Lk1/d;", "updateManager", "Lj1/c;", "uiSettingsManager", "LK0/a;", "plusManager", "La1/a;", "settingsManager", "Lo/a;", "androidPermissionManager", "Lx/a;", "distributionManager", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(Landroid/content/Context;Li/d;Lcom/adguard/android/management/filtering/a;Ly/c;LC/d;Lp0/a;Lk1/d;Lj1/c;LK0/a;La1/a;Lo/a;Lx/a;LJ3/t;Lm3/N;)V", "", "id", "", "y", "(I)Ljava/lang/String;", "", "checkUpdatesEnabled", "updateAppEnabled", "Le7/E;", "V", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "P", "()V", "", "startTimeMs", "Ljava/util/concurrent/atomic/AtomicReference;", "Lm3/H;", "taskId", "Lkotlin/Function0;", "action", "Q", "(JLjava/util/concurrent/atomic/AtomicReference;Lt7/a;)V", "LI2/d0$i;", "updateType", "I", "(LI2/d0$i;)V", "G", "url", "version", "T", "(Ljava/lang/String;Ljava/lang/String;)V", "U", "K", "J", "N", "O", "L", "M", "Landroid/app/Activity;", "activity", "Landroid/net/Uri;", "uri", "E", "(Landroid/app/Activity;Landroid/net/Uri;)V", "onCleared", "H", "b", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "c", "Li/d;", "p", "()Li/d;", DateTokenConverter.CONVERTER_KEY, "Lcom/adguard/android/management/filtering/a;", "w", "()Lcom/adguard/android/management/filtering/a;", "e", "Ly/c;", "s", "()Ly/c;", "f", "LC/d;", "v", "()LC/d;", "g", "Lp0/a;", "getLocalizationManager", "()Lp0/a;", "h", "Lk1/d;", "D", "()Lk1/d;", IntegerTokenConverter.CONVERTER_KEY, "Lj1/c;", "getUiSettingsManager", "()Lj1/c;", "j", "LK0/a;", "z", "()LK0/a;", "k", "La1/a;", "getSettingsManager", "()La1/a;", "l", "Lo/a;", "m", "()Lo/a;", "Lx/a;", "r", "()Lx/a;", "n", "Lm3/N;", "Lg5/l;", "LI2/d0$a;", "o", "Lg5/l;", "()Lg5/l;", "appUpdateLiveData", "LI2/d0$f;", "x", "filtersLiveData", "LI2/d0$g;", "q", "B", "safebrowsingLiveData", "LI2/d0$d;", "t", "dnsFiltersLiveData", "LI2/d0$e;", "u", "extensionsLiveData", "Li/a;", "apkDownloadingLiveData", "LC5/b;", "LI2/d0$h;", "C", "snackLiveData", "LC5/a;", "LI2/d0$b;", "buttonsStateLiveData", "Z", "F", "()Z", "R", "(Z)V", "isFixAutoUpdatesSnackShown", "LC5/b;", "snackConfigurationHolder", "Lm3/L;", "Lm3/L;", "singleThreadForSnack", "LC5/a;", "buttonsStateHolder", "", "A", "Ljava/lang/Object;", "sync", "", "Ljava/util/Set;", "pendingChecks", "checkStartTime", "Ljava/util/concurrent/atomic/AtomicReference;", "buttonReEnableTaskId", "appUpdateDelayTaskId", "extensionsUpdateDelayTaskId", "", "value", "()Ljava/util/Set;", "S", "(Ljava/util/Set;)V", "processedFiltersUpdatesProblemsSnacks", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class UpdatesViewModel extends TelemetryViewModel {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public final Object sync;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final Set<i> pendingChecks;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public long checkStartTime;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public AtomicReference<ScheduledWork> buttonReEnableTaskId;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final AtomicReference<ScheduledWork> appUpdateDelayTaskId;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final AtomicReference<ScheduledWork> extensionsUpdateDelayTaskId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ApplicationUpdateManager applicationUpdateManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final ExtensionsManager extensionsManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final LocalizationManager localizationManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final UpdateManager2 updateManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final UiSettingsManager uiSettingsManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final AndroidPermissionManager androidPermissionManager;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final DistributionManager distributionManager;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final RealTimeLiveData<a> appUpdateLiveData;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final RealTimeLiveData<f> filtersLiveData;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final RealTimeLiveData<g> safebrowsingLiveData;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final RealTimeLiveData<d> dnsFiltersLiveData;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final RealTimeLiveData<e> extensionsLiveData;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final RealTimeLiveData<ApkDownloadingProgress> apkDownloadingLiveData;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<h>> snackLiveData;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final RealTimeLiveData<Holder<ButtonsState>> buttonsStateLiveData;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public boolean isFixAutoUpdatesSnackShown;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final OptionalHolder<h> snackConfigurationHolder;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThreadForSnack;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public final Holder<ButtonsState> buttonsStateHolder;

    /* JADX INFO: renamed from: I2.d0$a */
    /* JADX INFO: compiled from: UpdatesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m34209d2 = {"LI2/d0$a;", "", "<init>", "()V", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "LI2/d0$a$a;", "LI2/d0$a$b;", "LI2/d0$a$c;", "LI2/d0$a$d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class a {

        /* JADX INFO: renamed from: I2.d0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: UpdatesViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/d0$a$a;", "LI2/d0$a;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class C10920a extends a {

            /* JADX INFO: renamed from: a */
            public static final C10920a f4558a = new C10920a();

            public C10920a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: I2.d0$a$b */
        /* JADX INFO: compiled from: UpdatesViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/d0$a$b;", "LI2/d0$a;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b extends a {

            /* JADX INFO: renamed from: a */
            public static final b f4559a = new b();

            public b() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: I2.d0$a$c */
        /* JADX INFO: compiled from: UpdatesViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/d0$a$c;", "LI2/d0$a;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class c extends a {

            /* JADX INFO: renamed from: a */
            public static final c f4560a = new c();

            public c() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: I2.d0$a$d */
        /* JADX INFO: compiled from: UpdatesViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"LI2/d0$a$d;", "LI2/d0$a;", "Li/c;", "applicationUpdateResponse", "<init>", "(Li/c;)V", "a", "Li/c;", "()Li/c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class d extends a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final AppBackendUpdateInfo applicationUpdateResponse;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(AppBackendUpdateInfo applicationUpdateResponse) {
                super(null);
                Intrinsics3.m34267g(applicationUpdateResponse, "applicationUpdateResponse");
                this.applicationUpdateResponse = applicationUpdateResponse;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final AppBackendUpdateInfo getApplicationUpdateResponse() {
                return this.applicationUpdateResponse;
            }
        }

        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: I2.d0$b, reason: from toString */
    /* JADX INFO: compiled from: UpdatesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J$\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, m34209d2 = {"LI2/d0$b;", "", "", "checkUpdatesEnabled", "updateAppEnabled", "<init>", "(ZZ)V", "a", "(ZZ)LI2/d0$b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "b", "()Z", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class ButtonsState {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean checkUpdatesEnabled;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean updateAppEnabled;

        public ButtonsState(boolean z9, boolean z10) {
            this.checkUpdatesEnabled = z9;
            this.updateAppEnabled = z10;
        }

        /* JADX INFO: renamed from: a */
        public final ButtonsState m5609a(boolean checkUpdatesEnabled, boolean updateAppEnabled) {
            return new ButtonsState(checkUpdatesEnabled, updateAppEnabled);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getCheckUpdatesEnabled() {
            return this.checkUpdatesEnabled;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getUpdateAppEnabled() {
            return this.updateAppEnabled;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ButtonsState)) {
                return false;
            }
            ButtonsState buttonsState = (ButtonsState) other;
            return this.checkUpdatesEnabled == buttonsState.checkUpdatesEnabled && this.updateAppEnabled == buttonsState.updateAppEnabled;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.checkUpdatesEnabled) * 31) + Boolean.hashCode(this.updateAppEnabled);
        }

        public String toString() {
            return "ButtonsState(checkUpdatesEnabled=" + this.checkUpdatesEnabled + ", updateAppEnabled=" + this.updateAppEnabled + ")";
        }
    }

    /* JADX INFO: renamed from: I2.d0$d */
    /* JADX INFO: compiled from: UpdatesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m34209d2 = {"LI2/d0$d;", "", "<init>", "()V", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "LI2/d0$d$a;", "LI2/d0$d$b;", "LI2/d0$d$c;", "LI2/d0$d$d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class d {

        /* JADX INFO: renamed from: I2.d0$d$a */
        /* JADX INFO: compiled from: UpdatesViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/d0$d$a;", "LI2/d0$d;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a extends d {

            /* JADX INFO: renamed from: a */
            public static final a f4564a = new a();

            public a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: I2.d0$d$b */
        /* JADX INFO: compiled from: UpdatesViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0002¢\u0006\u0004\b\u0007\u0010\bR)\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b¨\u0006\f"}, m34209d2 = {"LI2/d0$d$b;", "LI2/d0$d;", "", "Le7/n;", "", "", "filters", "<init>", "(Ljava/util/List;)V", "a", "Ljava/util/List;", "()Ljava/util/List;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b extends d {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final List<Tuples<String, Boolean>> filters;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(List<Tuples<String, Boolean>> filters) {
                super(null);
                Intrinsics3.m34267g(filters, "filters");
                this.filters = filters;
            }

            /* JADX INFO: renamed from: a */
            public final List<Tuples<String, Boolean>> m5612a() {
                return this.filters;
            }
        }

        /* JADX INFO: renamed from: I2.d0$d$c */
        /* JADX INFO: compiled from: UpdatesViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/d0$d$c;", "LI2/d0$d;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class c extends d {

            /* JADX INFO: renamed from: a */
            public static final c f4566a = new c();

            public c() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: I2.d0$d$d, reason: collision with other inner class name */
        /* JADX INFO: compiled from: UpdatesViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0002¢\u0006\u0004\b\u0007\u0010\bR)\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b¨\u0006\f"}, m34209d2 = {"LI2/d0$d$d;", "LI2/d0$d;", "", "Le7/n;", "", "", "filters", "<init>", "(Ljava/util/List;)V", "a", "Ljava/util/List;", "()Ljava/util/List;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class C10921d extends d {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final List<Tuples<String, Boolean>> filters;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C10921d(List<Tuples<String, Boolean>> filters) {
                super(null);
                Intrinsics3.m34267g(filters, "filters");
                this.filters = filters;
            }

            /* JADX INFO: renamed from: a */
            public final List<Tuples<String, Boolean>> m5613a() {
                return this.filters;
            }
        }

        public d() {
        }

        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: I2.d0$e */
    /* JADX INFO: compiled from: UpdatesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m34209d2 = {"LI2/d0$e;", "", "<init>", "()V", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "LI2/d0$e$a;", "LI2/d0$e$b;", "LI2/d0$e$c;", "LI2/d0$e$d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class e {

        /* JADX INFO: renamed from: I2.d0$e$a */
        /* JADX INFO: compiled from: UpdatesViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\u000b"}, m34209d2 = {"LI2/d0$e$a;", "LI2/d0$e;", "", "", "", "extensions", "<init>", "(Ljava/util/Map;)V", "a", "Ljava/util/Map;", "()Ljava/util/Map;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a extends e {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final Map<String, Boolean> extensions;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Map<String, Boolean> extensions) {
                super(null);
                Intrinsics3.m34267g(extensions, "extensions");
                this.extensions = extensions;
            }

            /* JADX INFO: renamed from: a */
            public final Map<String, Boolean> m5614a() {
                return this.extensions;
            }
        }

        /* JADX INFO: renamed from: I2.d0$e$b */
        /* JADX INFO: compiled from: UpdatesViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/d0$e$b;", "LI2/d0$e;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b extends e {

            /* JADX INFO: renamed from: a */
            public static final b f4569a = new b();

            public b() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: I2.d0$e$c */
        /* JADX INFO: compiled from: UpdatesViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/d0$e$c;", "LI2/d0$e;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class c extends e {

            /* JADX INFO: renamed from: a */
            public static final c f4570a = new c();

            public c() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: I2.d0$e$d */
        /* JADX INFO: compiled from: UpdatesViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\u000b"}, m34209d2 = {"LI2/d0$e$d;", "LI2/d0$e;", "", "", "", "extensions", "<init>", "(Ljava/util/Map;)V", "a", "Ljava/util/Map;", "()Ljava/util/Map;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class d extends e {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final Map<String, Boolean> extensions;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(Map<String, Boolean> extensions) {
                super(null);
                Intrinsics3.m34267g(extensions, "extensions");
                this.extensions = extensions;
            }

            /* JADX INFO: renamed from: a */
            public final Map<String, Boolean> m5615a() {
                return this.extensions;
            }
        }

        public e() {
        }

        public /* synthetic */ e(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: I2.d0$f */
    /* JADX INFO: compiled from: UpdatesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m34209d2 = {"LI2/d0$f;", "", "<init>", "()V", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "LI2/d0$f$a;", "LI2/d0$f$b;", "LI2/d0$f$c;", "LI2/d0$f$d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class f {

        /* JADX INFO: renamed from: I2.d0$f$a */
        /* JADX INFO: compiled from: UpdatesViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0002¢\u0006\u0004\b\u0007\u0010\bR)\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b¨\u0006\f"}, m34209d2 = {"LI2/d0$f$a;", "LI2/d0$f;", "", "Le7/n;", "", "", "filters", "<init>", "(Ljava/util/List;)V", "a", "Ljava/util/List;", "()Ljava/util/List;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a extends f {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final List<Tuples<String, Boolean>> filters;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<Tuples<String, Boolean>> filters) {
                super(null);
                Intrinsics3.m34267g(filters, "filters");
                this.filters = filters;
            }

            /* JADX INFO: renamed from: a */
            public final List<Tuples<String, Boolean>> m5616a() {
                return this.filters;
            }
        }

        /* JADX INFO: renamed from: I2.d0$f$b */
        /* JADX INFO: compiled from: UpdatesViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/d0$f$b;", "LI2/d0$f;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b extends f {

            /* JADX INFO: renamed from: a */
            public static final b f4573a = new b();

            public b() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: I2.d0$f$c */
        /* JADX INFO: compiled from: UpdatesViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/d0$f$c;", "LI2/d0$f;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class c extends f {

            /* JADX INFO: renamed from: a */
            public static final c f4574a = new c();

            public c() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: I2.d0$f$d */
        /* JADX INFO: compiled from: UpdatesViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0002¢\u0006\u0004\b\u0007\u0010\bR)\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b¨\u0006\f"}, m34209d2 = {"LI2/d0$f$d;", "LI2/d0$f;", "", "Le7/n;", "", "", "filters", "<init>", "(Ljava/util/List;)V", "a", "Ljava/util/List;", "()Ljava/util/List;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class d extends f {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final List<Tuples<String, Boolean>> filters;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(List<Tuples<String, Boolean>> filters) {
                super(null);
                Intrinsics3.m34267g(filters, "filters");
                this.filters = filters;
            }

            /* JADX INFO: renamed from: a */
            public final List<Tuples<String, Boolean>> m5617a() {
                return this.filters;
            }
        }

        public f() {
        }

        public /* synthetic */ f(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: I2.d0$g */
    /* JADX INFO: compiled from: UpdatesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, m34209d2 = {"LI2/d0$g;", "", "<init>", "()V", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "LI2/d0$g$a;", "LI2/d0$g$b;", "LI2/d0$g$c;", "LI2/d0$g$d;", "LI2/d0$g$e;", "LI2/d0$g$f;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class g {

        /* JADX INFO: renamed from: I2.d0$g$a */
        /* JADX INFO: compiled from: UpdatesViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/d0$g$a;", "LI2/d0$g;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a extends g {

            /* JADX INFO: renamed from: a */
            public static final a f4576a = new a();

            public a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: I2.d0$g$b */
        /* JADX INFO: compiled from: UpdatesViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/d0$g$b;", "LI2/d0$g;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b extends g {

            /* JADX INFO: renamed from: a */
            public static final b f4577a = new b();

            public b() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: I2.d0$g$c */
        /* JADX INFO: compiled from: UpdatesViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/d0$g$c;", "LI2/d0$g;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class c extends g {

            /* JADX INFO: renamed from: a */
            public static final c f4578a = new c();

            public c() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: I2.d0$g$d */
        /* JADX INFO: compiled from: UpdatesViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/d0$g$d;", "LI2/d0$g;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class d extends g {

            /* JADX INFO: renamed from: a */
            public static final d f4579a = new d();

            public d() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: I2.d0$g$e */
        /* JADX INFO: compiled from: UpdatesViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/d0$g$e;", "LI2/d0$g;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class e extends g {

            /* JADX INFO: renamed from: a */
            public static final e f4580a = new e();

            public e() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: I2.d0$g$f */
        /* JADX INFO: compiled from: UpdatesViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/d0$g$f;", "LI2/d0$g;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class f extends g {

            /* JADX INFO: renamed from: a */
            public static final f f4581a = new f();

            public f() {
                super(null);
            }
        }

        public g() {
        }

        public /* synthetic */ g(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: I2.d0$h */
    /* JADX INFO: compiled from: UpdatesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\u0007\u0010\n¨\u0006\u000b"}, m34209d2 = {"LI2/d0$h;", "", "", "isNeedShowFixAutoUpdatesSnack", "isNeedShowDisableShowFixAutoUpdatesSnack", "<init>", "(ZZ)V", "a", "Z", "b", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class h {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final boolean isNeedShowFixAutoUpdatesSnack;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final boolean isNeedShowDisableShowFixAutoUpdatesSnack;

        public h(boolean z9, boolean z10) {
            this.isNeedShowFixAutoUpdatesSnack = z9;
            this.isNeedShowDisableShowFixAutoUpdatesSnack = z10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getIsNeedShowDisableShowFixAutoUpdatesSnack() {
            return this.isNeedShowDisableShowFixAutoUpdatesSnack;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getIsNeedShowFixAutoUpdatesSnack() {
            return this.isNeedShowFixAutoUpdatesSnack;
        }
    }

    /* JADX INFO: renamed from: I2.d0$i */
    /* JADX INFO: compiled from: UpdatesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m34209d2 = {"LI2/d0$i;", "", "<init>", "(Ljava/lang/String;I)V", "Application", "Filters", "Safebrowsing", "DnsFilters", "Extensions", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum i {
        Application,
        Filters,
        Safebrowsing,
        DnsFilters,
        Extensions;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<i> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: I2.d0$j */
    /* JADX INFO: compiled from: UpdatesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC10177a<Unit> {
        public j() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            boolean z9 = false;
            boolean z10 = UpdatesViewModel.this.getAndroidPermissionManager().mo35461a() && UpdatesViewModel.this.getAndroidPermissionManager().mo35462b();
            boolean z11 = !UpdatesViewModel.this.m5572A().contains("snack about updating filters");
            boolean z12 = (UpdatesViewModel.this.getIsFixAutoUpdatesSnackShown() || z10 || !z11) ? false : true;
            if (UpdatesViewModel.this.getIsFixAutoUpdatesSnackShown() && !z10 && z11) {
                z9 = true;
            }
            UpdatesViewModel.this.snackConfigurationHolder.m1367e(new h(z12, z9));
            UpdatesViewModel.this.m5574C().postValue(UpdatesViewModel.this.snackConfigurationHolder);
        }
    }

    /* JADX INFO: renamed from: I2.d0$k */
    /* JADX INFO: compiled from: UpdatesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: I2.d0$k$a */
        /* JADX INFO: compiled from: UpdatesViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LM3/d;", "it", "Le7/E;", "a", "(LM3/d;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<UpdateState, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdatesViewModel f4586e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ long f4587i;

            /* JADX INFO: renamed from: I2.d0$k$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: UpdatesViewModel.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10922a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ UpdatesViewModel f4588e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ a f4589i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C10922a(UpdatesViewModel updatesViewModel, a aVar) {
                    super(0);
                    this.f4588e = updatesViewModel;
                    this.f4589i = aVar;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f4588e.m5596o().postValue(this.f4589i);
                    this.f4588e.m5578G(i.Application);
                    UpdatesViewModel.m5561W(this.f4588e, null, Boolean.valueOf(this.f4589i instanceof a.d), 1, null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(UpdatesViewModel updatesViewModel, long j10) {
                super(1);
                this.f4586e = updatesViewModel;
                this.f4587i = j10;
            }

            /* JADX INFO: renamed from: a */
            public final void m5620a(UpdateState it) {
                a dVar;
                Intrinsics3.m34267g(it, "it");
                ApplicationUpdateManager.b bVar = it instanceof ApplicationUpdateManager.b ? (ApplicationUpdateManager.b) it : null;
                if (bVar == null) {
                    dVar = a.b.f4559a;
                } else {
                    if (bVar instanceof ApplicationUpdateManager.b.C11593b) {
                        return;
                    }
                    if (!(bVar instanceof ApplicationUpdateManager.b.Finished)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    ApplicationUpdateManager.d updateInfo = ((ApplicationUpdateManager.b.Finished) bVar).getUpdateInfo();
                    if (Intrinsics3.m34262b(updateInfo, ApplicationUpdateManager.d.b.f32897a)) {
                        dVar = a.C10920a.f4558a;
                    } else if (Intrinsics3.m34262b(updateInfo, ApplicationUpdateManager.d.a.f32896a)) {
                        dVar = a.b.f4559a;
                    } else {
                        if (!(updateInfo instanceof ApplicationUpdateManager.d.UpdateAvailable)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        dVar = new a.d(((ApplicationUpdateManager.d.UpdateAvailable) updateInfo).getAppBackendUpdateInfo());
                    }
                }
                UpdatesViewModel updatesViewModel = this.f4586e;
                updatesViewModel.m5588Q(this.f4587i, updatesViewModel.appUpdateDelayTaskId, new C10922a(this.f4586e, dVar));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(UpdateState updateState) {
                m5620a(updateState);
                return Unit.f31232a;
            }
        }

        public k() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            UpdatesViewModel.this.m5580I(i.Application);
            long jCurrentTimeMillis = System.currentTimeMillis();
            UpdatesViewModel.this.m5596o().postValue(a.c.f4560a);
            UpdatesViewModel.this.getUpdateManager().m7850c("application", new a(UpdatesViewModel.this, jCurrentTimeMillis));
        }
    }

    /* JADX INFO: renamed from: I2.d0$l */
    /* JADX INFO: compiled from: UpdatesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: I2.d0$l$a */
        /* JADX INFO: compiled from: UpdatesViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LM3/d;", "it", "Le7/E;", "a", "(LM3/d;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<UpdateState, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdatesViewModel f4591e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(UpdatesViewModel updatesViewModel) {
                super(1);
                this.f4591e = updatesViewModel;
            }

            /* JADX INFO: renamed from: a */
            public final void m5621a(UpdateState it) {
                Object objM27680a;
                d bVar;
                Filter2 filter;
                Intrinsics3.m34267g(it, "it");
                if (it instanceof InProgress) {
                    bVar = d.c.f4566a;
                } else if (it instanceof Finished) {
                    Finished finished = (Finished) it;
                    Map<Integer, Boolean> mapM33736b = finished.m33736b();
                    UpdatesViewModel updatesViewModel = this.f4591e;
                    ArrayList arrayList = new ArrayList();
                    Iterator<Map.Entry<Integer, Boolean>> it2 = mapM33736b.entrySet().iterator();
                    while (true) {
                        objM27680a = null;
                        if (!it2.hasNext()) {
                            break;
                        }
                        Map.Entry<Integer, Boolean> next = it2.next();
                        int iIntValue = next.getKey().intValue();
                        Boolean value = next.getValue();
                        value.booleanValue();
                        DnsFilterWithMeta dnsFilterWithMetaMo40051L3 = updatesViewModel.getDnsFilteringManager().mo40051L3(iIntValue);
                        String str = (dnsFilterWithMetaMo40051L3 == null || (filter = dnsFilterWithMetaMo40051L3.getFilter()) == null) ? null : filter.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String();
                        objM27680a = str != null ? Tuples3.m27680a(str, value) : null;
                        if (objM27680a != null) {
                            arrayList.add(objM27680a);
                        }
                    }
                    if (finished.getFailure()) {
                        bVar = new d.b(arrayList);
                    } else {
                        for (Object obj : arrayList) {
                            if (((Boolean) ((Tuples) obj).m27667d()).booleanValue()) {
                                objM27680a = obj;
                                break;
                            }
                        }
                        bVar = (objM27680a == null && (arrayList.isEmpty() ^ true)) ? new d.b(arrayList) : new d.C10921d(arrayList);
                    }
                } else {
                    bVar = new d.b(Collections4.m28624m());
                }
                this.f4591e.m5601t().postValue(bVar);
                if (bVar instanceof d.c) {
                    return;
                }
                this.f4591e.m5578G(i.DnsFilters);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(UpdateState updateState) {
                m5621a(updateState);
                return Unit.f31232a;
            }
        }

        public l() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Object next;
            if (UpdatesViewModel.this.getDnsFilteringManager().mo40089d2() && UpdatesViewModel.this.getDnsFilteringManager().mo40103i3()) {
                Iterator<T> it = UpdatesViewModel.this.getDnsFilteringManager().mo40073V5().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!((DnsFilterWithMeta) next).getMeta().getEnabled());
                if (next != null) {
                    UpdatesViewModel.this.m5580I(i.DnsFilters);
                    UpdatesViewModel.this.m5601t().postValue(d.c.f4566a);
                    UpdatesViewModel.this.getUpdateManager().m7850c("dns-filters-forced-with-locales", new a(UpdatesViewModel.this));
                    return;
                }
            }
            UpdatesViewModel.this.m5601t().postValue(d.a.f4564a);
        }
    }

    /* JADX INFO: renamed from: I2.d0$m */
    /* JADX INFO: compiled from: UpdatesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class m extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: I2.d0$m$a */
        /* JADX INFO: compiled from: UpdatesViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LM3/d;", "updateState", "Le7/E;", "a", "(LM3/d;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<UpdateState, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdatesViewModel f4593e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ long f4594i;

            /* JADX INFO: renamed from: I2.d0$m$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: UpdatesViewModel.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10923a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ UpdatesViewModel f4595e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ e f4596i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C10923a(UpdatesViewModel updatesViewModel, e eVar) {
                    super(0);
                    this.f4595e = updatesViewModel;
                    this.f4596i = eVar;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f4595e.m5602u().postValue(this.f4596i);
                    this.f4595e.m5578G(i.Extensions);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(UpdatesViewModel updatesViewModel, long j10) {
                super(1);
                this.f4593e = updatesViewModel;
                this.f4594i = j10;
            }

            /* JADX INFO: renamed from: a */
            public final void m5622a(UpdateState updateState) {
                e dVar;
                Intrinsics3.m34267g(updateState, "updateState");
                if (updateState instanceof p020C.InProgress) {
                    return;
                }
                if (updateState instanceof p020C.Finished) {
                    p020C.Finished finished = (p020C.Finished) updateState;
                    dVar = (finished.m1050a().containsValue(Boolean.TRUE) || !(finished.m1050a().isEmpty() ^ true)) ? new e.d(finished.m1050a()) : new e.a(finished.m1050a());
                } else {
                    dVar = new e.a(Maps2.m28278h());
                }
                UpdatesViewModel updatesViewModel = this.f4593e;
                updatesViewModel.m5588Q(this.f4594i, updatesViewModel.extensionsUpdateDelayTaskId, new C10923a(this.f4593e, dVar));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(UpdateState updateState) {
                m5622a(updateState);
                return Unit.f31232a;
            }
        }

        public m() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Object obj = null;
            if (PlusStateExtensions.m7806a(PlusManager.b.m7019a(UpdatesViewModel.this.getPlusManager(), null, null, 3, null)) && UpdatesViewModel.this.getExtensionsManager().mo1038V0()) {
                for (Object obj2 : UpdatesViewModel.this.getExtensionsManager().mo1037U8()) {
                    if (((Extension) obj2).getEnabled()) {
                        obj = obj2;
                        break;
                    }
                }
                if (obj != null) {
                    UpdatesViewModel.this.m5580I(i.Extensions);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    UpdatesViewModel.this.m5602u().postValue(e.c.f4570a);
                    UpdatesViewModel.this.getUpdateManager().m7850c("userscripts", new a(UpdatesViewModel.this, jCurrentTimeMillis));
                    return;
                }
            }
            UpdatesViewModel.this.m5602u().postValue(e.b.f4569a);
        }
    }

    /* JADX INFO: renamed from: I2.d0$n */
    /* JADX INFO: compiled from: UpdatesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class n extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: I2.d0$n$a */
        /* JADX INFO: compiled from: UpdatesViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LM3/d;", "it", "Le7/E;", "a", "(LM3/d;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<UpdateState, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdatesViewModel f4598e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(UpdatesViewModel updatesViewModel) {
                super(1);
                this.f4598e = updatesViewModel;
            }

            /* JADX INFO: renamed from: a */
            public final void m5623a(UpdateState it) {
                Object objM27680a;
                f aVar;
                Filter2 filter;
                Intrinsics3.m34267g(it, "it");
                if (it instanceof InProgress) {
                    aVar = f.c.f4574a;
                } else if (it instanceof Finished) {
                    Finished finished = (Finished) it;
                    Map<Integer, Boolean> mapM33736b = finished.m33736b();
                    UpdatesViewModel updatesViewModel = this.f4598e;
                    ArrayList arrayList = new ArrayList();
                    Iterator<Map.Entry<Integer, Boolean>> it2 = mapM33736b.entrySet().iterator();
                    while (true) {
                        objM27680a = null;
                        if (!it2.hasNext()) {
                            break;
                        }
                        Map.Entry<Integer, Boolean> next = it2.next();
                        int iIntValue = next.getKey().intValue();
                        Boolean value = next.getValue();
                        value.booleanValue();
                        String strM5606y = updatesViewModel.m5606y(iIntValue);
                        if (strM5606y == null) {
                            FilterWithMeta filterWithMetaMo16488L3 = updatesViewModel.getFilteringManager().mo16488L3(iIntValue);
                            strM5606y = (filterWithMetaMo16488L3 == null || (filter = filterWithMetaMo16488L3.getFilter()) == null) ? null : filter.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String();
                        }
                        objM27680a = strM5606y != null ? Tuples3.m27680a(strM5606y, value) : null;
                        if (objM27680a != null) {
                            arrayList.add(objM27680a);
                        }
                    }
                    if (finished.getFailure()) {
                        aVar = new f.a(arrayList);
                    } else {
                        for (Object obj : arrayList) {
                            if (((Boolean) ((Tuples) obj).m27667d()).booleanValue()) {
                                objM27680a = obj;
                                break;
                            }
                        }
                        aVar = (objM27680a == null && (arrayList.isEmpty() ^ true)) ? new f.a(arrayList) : new f.d(arrayList);
                    }
                } else {
                    aVar = new f.a(Collections4.m28624m());
                }
                this.f4598e.m5605x().postValue(aVar);
                if (aVar instanceof f.c) {
                    return;
                }
                this.f4598e.m5578G(i.Filters);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(UpdateState updateState) {
                m5623a(updateState);
                return Unit.f31232a;
            }
        }

        public n() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (!UpdatesViewModel.this.getFilteringManager().mo16534f8()) {
                UpdatesViewModel.this.m5605x().postValue(f.b.f4573a);
                return;
            }
            UpdatesViewModel.this.m5580I(i.Filters);
            UpdatesViewModel.this.m5605x().postValue(f.c.f4574a);
            UpdatesViewModel.this.getUpdateManager().m7850c("filters-forced-with-locales", new a(UpdatesViewModel.this));
        }
    }

    /* JADX INFO: renamed from: I2.d0$o */
    /* JADX INFO: compiled from: UpdatesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class o extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: I2.d0$o$a */
        /* JADX INFO: compiled from: UpdatesViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LM3/d;", "it", "Le7/E;", "a", "(LM3/d;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<UpdateState, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdatesViewModel f4600e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(UpdatesViewModel updatesViewModel) {
                super(1);
                this.f4600e = updatesViewModel;
            }

            /* JADX INFO: renamed from: a */
            public final void m5624a(UpdateState it) {
                g gVar;
                Intrinsics3.m34267g(it, "it");
                FilteringManager.f fVar = it instanceof FilteringManager.f ? (FilteringManager.f) it : null;
                if (fVar == null) {
                    gVar = g.a.f4576a;
                } else if (fVar instanceof FilteringManager.f.b) {
                    gVar = g.c.f4578a;
                } else {
                    if (!(fVar instanceof FilteringManager.f.Finished)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    FilteringManager.e safebrowsingDBUpdate = ((FilteringManager.f.Finished) fVar).getSafebrowsingDBUpdate();
                    if (safebrowsingDBUpdate instanceof FilteringManager.e.Success) {
                        gVar = g.e.f4580a;
                    } else if (safebrowsingDBUpdate instanceof FilteringManager.e.UpToDate) {
                        gVar = g.f.f4581a;
                    } else {
                        if (!Intrinsics3.m34262b(safebrowsingDBUpdate, FilteringManager.e.a.f15592a)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        gVar = g.a.f4576a;
                    }
                }
                this.f4600e.m5573B().postValue(gVar);
                if (gVar instanceof g.c) {
                    return;
                }
                this.f4600e.m5578G(i.Safebrowsing);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(UpdateState updateState) {
                m5624a(updateState);
                return Unit.f31232a;
            }
        }

        public o() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (UpdatesViewModel.this.getDistributionManager().mo39725a()) {
                UpdatesViewModel.this.m5573B().postValue(g.b.f4577a);
            } else if (!PlusStateExtensions.m7806a(PlusManager.b.m7019a(UpdatesViewModel.this.getPlusManager(), null, null, 3, null)) || !UpdatesViewModel.this.getFilteringManager().mo16549j3()) {
                UpdatesViewModel.this.m5573B().postValue(g.d.f4579a);
            } else {
                UpdatesViewModel.this.m5580I(i.Safebrowsing);
                UpdatesViewModel.this.getUpdateManager().m7850c("safebrowsing", new a(UpdatesViewModel.this));
            }
        }
    }

    /* JADX INFO: renamed from: I2.d0$p */
    /* JADX INFO: compiled from: UpdatesViewModel.kt */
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
            Object obj = UpdatesViewModel.this.sync;
            UpdatesViewModel updatesViewModel = UpdatesViewModel.this;
            synchronized (obj) {
                try {
                    if (updatesViewModel.pendingChecks.isEmpty()) {
                        UpdatesViewModel.m5561W(updatesViewModel, Boolean.TRUE, null, 2, null);
                        updatesViewModel.buttonReEnableTaskId.set(null);
                    }
                    Unit unit = Unit.f31232a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: I2.d0$q */
    /* JADX INFO: compiled from: UpdatesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class q extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a<Unit> f4602e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AtomicReference<ScheduledWork> f4603i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(InterfaceC10177a<Unit> interfaceC10177a, AtomicReference<ScheduledWork> atomicReference) {
            super(0);
            this.f4602e = interfaceC10177a;
            this.f4603i = atomicReference;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f4602e.invoke();
            this.f4603i.set(null);
        }
    }

    /* JADX INFO: renamed from: I2.d0$r */
    /* JADX INFO: compiled from: UpdatesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class r extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f4605i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f4606j;

        /* JADX INFO: renamed from: I2.d0$r$a */
        /* JADX INFO: compiled from: UpdatesViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Li/a;", "it", "Le7/E;", "a", "(Li/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ApkDownloadingProgress, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdatesViewModel f4607e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(UpdatesViewModel updatesViewModel) {
                super(1);
                this.f4607e = updatesViewModel;
            }

            /* JADX INFO: renamed from: a */
            public final void m5625a(ApkDownloadingProgress it) {
                Intrinsics3.m34267g(it, "it");
                this.f4607e.m5595n().postValue(it);
                UpdatesViewModel.m5561W(this.f4607e, null, Boolean.valueOf(!(it instanceof ApkDownloadingProgress.c)), 1, null);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ApkDownloadingProgress apkDownloadingProgress) {
                m5625a(apkDownloadingProgress);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(String str, String str2) {
            super(0);
            this.f4605i = str;
            this.f4606j = str2;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            UpdatesViewModel.this.getApplicationUpdateManager().m29680Cb(this.f4605i, this.f4606j, true, new a(UpdatesViewModel.this));
        }
    }

    /* JADX INFO: renamed from: I2.d0$s */
    /* JADX INFO: compiled from: UpdatesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class s extends Lambda implements InterfaceC10177a<Unit> {
        public s() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            UpdatesViewModel.this.getApplicationUpdateManager().m29690yb();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdatesViewModel(Context context, ApplicationUpdateManager applicationUpdateManager, FilteringManager filteringManager, DnsFilteringManager dnsFilteringManager, ExtensionsManager extensionsManager, LocalizationManager localizationManager, UpdateManager2 updateManager, UiSettingsManager uiSettingsManager, PlusManager plusManager, SettingsManager settingsManager, AndroidPermissionManager androidPermissionManager, DistributionManager distributionManager, EventsManager eventsManager, Threading threading) {
        super(eventsManager);
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(applicationUpdateManager, "applicationUpdateManager");
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics3.m34267g(extensionsManager, "extensionsManager");
        Intrinsics3.m34267g(localizationManager, "localizationManager");
        Intrinsics3.m34267g(updateManager, "updateManager");
        Intrinsics3.m34267g(uiSettingsManager, "uiSettingsManager");
        Intrinsics3.m34267g(plusManager, "plusManager");
        Intrinsics3.m34267g(settingsManager, "settingsManager");
        Intrinsics3.m34267g(androidPermissionManager, "androidPermissionManager");
        Intrinsics3.m34267g(distributionManager, "distributionManager");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.context = context;
        this.applicationUpdateManager = applicationUpdateManager;
        this.filteringManager = filteringManager;
        this.dnsFilteringManager = dnsFilteringManager;
        this.extensionsManager = extensionsManager;
        this.localizationManager = localizationManager;
        this.updateManager = updateManager;
        this.uiSettingsManager = uiSettingsManager;
        this.plusManager = plusManager;
        this.settingsManager = settingsManager;
        this.androidPermissionManager = androidPermissionManager;
        this.distributionManager = distributionManager;
        this.threading = threading;
        this.appUpdateLiveData = new RealTimeLiveData<>();
        this.filtersLiveData = new RealTimeLiveData<>();
        this.safebrowsingLiveData = new RealTimeLiveData<>();
        this.dnsFiltersLiveData = new RealTimeLiveData<>();
        this.extensionsLiveData = new RealTimeLiveData<>();
        this.apkDownloadingLiveData = new RealTimeLiveData<>();
        this.snackLiveData = new RealTimeLiveData<>();
        this.buttonsStateLiveData = new RealTimeLiveData<>();
        this.snackConfigurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThreadForSnack = threading.mo34954b("update-snack");
        this.buttonsStateHolder = new Holder<>(new ButtonsState(false, false));
        this.sync = new Object();
        this.pendingChecks = new LinkedHashSet();
        this.buttonReEnableTaskId = new AtomicReference<>(null);
        this.appUpdateDelayTaskId = new AtomicReference<>(null);
        this.extensionsUpdateDelayTaskId = new AtomicReference<>(null);
    }

    /* JADX INFO: renamed from: W */
    public static /* synthetic */ void m5561W(UpdatesViewModel updatesViewModel, Boolean bool, Boolean bool2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = null;
        }
        if ((i10 & 2) != 0) {
            bool2 = null;
        }
        updatesViewModel.m5593V(bool, bool2);
    }

    /* JADX INFO: renamed from: A */
    public final Set<String> m5572A() {
        return this.uiSettingsManager.mo32985X2();
    }

    /* JADX INFO: renamed from: B */
    public final RealTimeLiveData<g> m5573B() {
        return this.safebrowsingLiveData;
    }

    /* JADX INFO: renamed from: C */
    public final RealTimeLiveData<OptionalHolder<h>> m5574C() {
        return this.snackLiveData;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final UpdateManager2 getUpdateManager() {
        return this.updateManager;
    }

    /* JADX INFO: renamed from: E */
    public final void m5576E(Activity activity, Uri uri) {
        Intrinsics3.m34267g(activity, "activity");
        Intrinsics3.m34267g(uri, "uri");
        this.applicationUpdateManager.m29684Gb(activity, uri);
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final boolean getIsFixAutoUpdatesSnackShown() {
        return this.isFixAutoUpdatesSnackShown;
    }

    /* JADX INFO: renamed from: G */
    public final void m5578G(i updateType) {
        synchronized (this.sync) {
            try {
                this.pendingChecks.remove(updateType);
                if (this.pendingChecks.isEmpty()) {
                    m5587P();
                }
                Unit unit = Unit.f31232a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m5579H() {
        this.singleThreadForSnack.mo34931d(new j());
    }

    /* JADX INFO: renamed from: I */
    public final void m5580I(i updateType) {
        synchronized (this.sync) {
            try {
                if (!this.pendingChecks.contains(updateType)) {
                    boolean zIsEmpty = this.pendingChecks.isEmpty();
                    this.pendingChecks.add(updateType);
                    if (zIsEmpty) {
                        ScheduledWork andSet = this.buttonReEnableTaskId.getAndSet(null);
                        if (andSet != null) {
                            andSet.cancel();
                        }
                        this.checkStartTime = System.currentTimeMillis();
                        m5561W(this, Boolean.FALSE, null, 2, null);
                    }
                }
                Unit unit = Unit.f31232a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m5581J() {
        this.threading.getBackground().mo34931d(new k());
    }

    /* JADX INFO: renamed from: K */
    public final void m5582K() {
        m5581J();
        m5584M();
        m5585N();
        m5583L();
        m5586O();
    }

    /* JADX INFO: renamed from: L */
    public final void m5583L() {
        this.threading.getBackground().mo34931d(new l());
    }

    /* JADX INFO: renamed from: M */
    public final void m5584M() {
        this.threading.getBackground().mo34931d(new m());
    }

    /* JADX INFO: renamed from: N */
    public final void m5585N() {
        this.threading.getBackground().mo34931d(new n());
    }

    /* JADX INFO: renamed from: O */
    public final void m5586O() {
        this.threading.getBackground().mo34931d(new o());
    }

    /* JADX INFO: renamed from: P */
    public final void m5587P() {
        long jCurrentTimeMillis = 2000 - (System.currentTimeMillis() - this.checkStartTime);
        if (jCurrentTimeMillis <= 0) {
            m5561W(this, Boolean.TRUE, null, 2, null);
            this.buttonReEnableTaskId.set(null);
            return;
        }
        ScheduledWork scheduledWork = this.buttonReEnableTaskId.get();
        if (scheduledWork != null) {
            scheduledWork.cancel();
        }
        this.buttonReEnableTaskId.set(this.threading.getBackground().mo34930a(jCurrentTimeMillis, new p()));
    }

    /* JADX INFO: renamed from: Q */
    public final void m5588Q(long startTimeMs, AtomicReference<ScheduledWork> taskId, InterfaceC10177a<Unit> action) {
        long jCurrentTimeMillis = 1000 - (System.currentTimeMillis() - startTimeMs);
        if (jCurrentTimeMillis <= 0) {
            action.invoke();
            taskId.set(null);
        } else {
            ScheduledWork scheduledWork = taskId.get();
            if (scheduledWork != null) {
                scheduledWork.cancel();
            }
            taskId.set(this.threading.getBackground().mo34930a(jCurrentTimeMillis, new q(action, taskId)));
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m5589R(boolean z9) {
        this.isFixAutoUpdatesSnackShown = z9;
    }

    /* JADX INFO: renamed from: S */
    public final void m5590S(Set<String> value) {
        Intrinsics3.m34267g(value, "value");
        this.uiSettingsManager.mo33012q1(value);
    }

    /* JADX INFO: renamed from: T */
    public final void m5591T(String url, String version) {
        Intrinsics3.m34267g(url, "url");
        this.threading.getBackground().mo34931d(new r(url, version));
    }

    /* JADX INFO: renamed from: U */
    public final void m5592U() {
        this.threading.getBackground().mo34931d(new s());
    }

    /* JADX INFO: renamed from: V */
    public final void m5593V(Boolean checkUpdatesEnabled, Boolean updateAppEnabled) {
        synchronized (this.sync) {
            try {
                ButtonsState buttonsStateM1361a = this.buttonsStateHolder.m1361a();
                this.buttonsStateHolder.m1362b(buttonsStateM1361a.m5609a(checkUpdatesEnabled != null ? checkUpdatesEnabled.booleanValue() : buttonsStateM1361a.getCheckUpdatesEnabled(), updateAppEnabled != null ? updateAppEnabled.booleanValue() : buttonsStateM1361a.getUpdateAppEnabled()));
                this.buttonsStateLiveData.postValue(this.buttonsStateHolder);
                Unit unit = Unit.f31232a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final AndroidPermissionManager getAndroidPermissionManager() {
        return this.androidPermissionManager;
    }

    /* JADX INFO: renamed from: n */
    public final RealTimeLiveData<ApkDownloadingProgress> m5595n() {
        return this.apkDownloadingLiveData;
    }

    /* JADX INFO: renamed from: o */
    public final RealTimeLiveData<a> m5596o() {
        return this.appUpdateLiveData;
    }

    @Override // p126M5.C1230c, androidx.p562lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        ScheduledWork andSet = this.buttonReEnableTaskId.getAndSet(null);
        if (andSet != null) {
            andSet.cancel();
        }
        ScheduledWork andSet2 = this.appUpdateDelayTaskId.getAndSet(null);
        if (andSet2 != null) {
            andSet2.cancel();
        }
        ScheduledWork andSet3 = this.extensionsUpdateDelayTaskId.getAndSet(null);
        if (andSet3 != null) {
            andSet3.cancel();
        }
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final ApplicationUpdateManager getApplicationUpdateManager() {
        return this.applicationUpdateManager;
    }

    /* JADX INFO: renamed from: q */
    public final RealTimeLiveData<Holder<ButtonsState>> m5598q() {
        return this.buttonsStateLiveData;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final DistributionManager getDistributionManager() {
        return this.distributionManager;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final DnsFilteringManager getDnsFilteringManager() {
        return this.dnsFilteringManager;
    }

    /* JADX INFO: renamed from: t */
    public final RealTimeLiveData<d> m5601t() {
        return this.dnsFiltersLiveData;
    }

    /* JADX INFO: renamed from: u */
    public final RealTimeLiveData<e> m5602u() {
        return this.extensionsLiveData;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final ExtensionsManager getExtensionsManager() {
        return this.extensionsManager;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final FilteringManager getFilteringManager() {
        return this.filteringManager;
    }

    /* JADX INFO: renamed from: x */
    public final RealTimeLiveData<f> m5605x() {
        return this.filtersLiveData;
    }

    /* JADX INFO: renamed from: y */
    public final String m5606y(int id) {
        LocalizationInfo localizationInfoMo37175P0 = this.localizationManager.mo37175P0(id);
        if (localizationInfoMo37175P0 != null) {
            return localizationInfoMo37175P0.getName();
        }
        return null;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final PlusManager getPlusManager() {
        return this.plusManager;
    }
}
