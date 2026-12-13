package p554I2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p026C5.OptionalHolder;
import p032D1.Links;
import p050F.FilteringPermissionsBundle;
import p070H.CustomFirewallRuleBundle;
import p070H.FirewallManager;
import p070H.GlobalFirewallRule;
import p094J3.EventsManager;
import p126M5.TelemetryViewModel;
import p161Q0.ProcessManager;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Iterables2;
import p334f7._Collections;
import p343g5.RealTimeLiveData;
import p348h.AppsProvider;
import p348h.ManagedAppsProvider;
import p362i2.FirewallIconsState;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p528x3.CollectionExtensions;
import p544z.EventName2;
import p544z.EventRefererPage;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: I2.E, reason: use source file name */
/* JADX INFO: compiled from: FirewallRuleDetailsViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 E2\u00020\u0001:\u0003F02B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0019\u001a\u00020\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u001d\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010 \u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u001d\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b \u0010\u001fJ'\u0010!\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u001d\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b!\u0010\u001fJ'\u0010\"\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u001d\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\"\u0010\u001fJ'\u0010#\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u001d\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b#\u0010\u001fJ\u001d\u0010$\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b&\u0010'J\u001d\u0010(\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b(\u0010%J\u001d\u0010)\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b)\u0010%J)\u0010*\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0019\u001a\u00020\u0014H\u0002¢\u0006\u0004\b*\u0010\u001cJ!\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010,\u001a\u00020+H\u0003¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u00108R#\u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020;0:098\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b<\u0010>R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020;0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010@R\u0014\u0010D\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010C¨\u0006G"}, m34209d2 = {"LI2/E;", "LM5/a;", "LH/x;", "firewallManager", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "Lh/d;", "appsProvider", "LQ0/a;", "processManager", "LD1/h;", "links", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(LH/x;Lcom/adguard/android/management/filtering/a;Lh/d;LQ0/a;LD1/h;LJ3/t;Lm3/N;)V", "", "uid", "", "h", "(I)Z", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "showAddRuleDialogOnRuleAbsence", "Le7/E;", IntegerTokenConverter.CONVERTER_KEY, "(Landroid/content/Context;IZ)V", "value", "t", "(Landroid/content/Context;ILjava/lang/Boolean;)V", "u", "n", "o", "s", "p", "(Landroid/content/Context;I)V", "m", "(I)V", "q", "r", "k", "", "packageName", "LI2/E$a;", "f", "(Landroid/content/Context;Ljava/lang/String;)LI2/E$a;", "b", "LH/x;", "c", "Lcom/adguard/android/management/filtering/a;", DateTokenConverter.CONVERTER_KEY, "Lh/d;", "e", "LQ0/a;", "LD1/h;", "Lg5/l;", "LC5/b;", "LI2/E$c;", "g", "Lg5/l;", "()Lg5/l;", "configurationLiveData", "LC5/b;", "configurationHolder", "Lm3/L;", "Lm3/L;", "singleThread", "j", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FirewallRuleDetailsViewModel extends TelemetryViewModel {

    /* JADX INFO: renamed from: k */
    public static final Logger2 f3626k = LoggerFactory.f756a.m1215b(Reflection.m34216b(FirewallRuleDetailsViewModel.class));

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final FirewallManager firewallManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final AppsProvider appsProvider;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final ProcessManager processManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<c>> configurationLiveData;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final OptionalHolder<c> configurationHolder;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: I2.E$a, reason: from toString */
    /* JADX INFO: compiled from: FirewallRuleDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001d\u001a\u0004\b\u001a\u0010\u000eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0015\u0010 ¨\u0006!"}, m34209d2 = {"LI2/E$a;", "", "", "uid", "targetSdk", "category", "", "versionName", "packageName", "", "buildVersion", "<init>", "(IILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;J)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "e", "b", DateTokenConverter.CONVERTER_KEY, "c", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "Ljava/lang/String;", "f", "J", "()J", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class AppInfo {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int uid;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final int targetSdk;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final Integer category;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final String versionName;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final String packageName;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final long buildVersion;

        public AppInfo(int i10, int i11, Integer num, String versionName, String packageName, long j10) {
            Intrinsics3.m34267g(versionName, "versionName");
            Intrinsics3.m34267g(packageName, "packageName");
            this.uid = i10;
            this.targetSdk = i11;
            this.category = num;
            this.versionName = versionName;
            this.packageName = packageName;
            this.buildVersion = j10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getBuildVersion() {
            return this.buildVersion;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Integer getCategory() {
            return this.category;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getTargetSdk() {
            return this.targetSdk;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getUid() {
            return this.uid;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AppInfo)) {
                return false;
            }
            AppInfo appInfo = (AppInfo) other;
            return this.uid == appInfo.uid && this.targetSdk == appInfo.targetSdk && Intrinsics3.m34262b(this.category, appInfo.category) && Intrinsics3.m34262b(this.versionName, appInfo.versionName) && Intrinsics3.m34262b(this.packageName, appInfo.packageName) && this.buildVersion == appInfo.buildVersion;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getVersionName() {
            return this.versionName;
        }

        public int hashCode() {
            int iHashCode = ((Integer.hashCode(this.uid) * 31) + Integer.hashCode(this.targetSdk)) * 31;
            Integer num = this.category;
            return ((((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.versionName.hashCode()) * 31) + this.packageName.hashCode()) * 31) + Long.hashCode(this.buildVersion);
        }

        public String toString() {
            return "AppInfo(uid=" + this.uid + ", targetSdk=" + this.targetSdk + ", category=" + this.category + ", versionName=" + this.versionName + ", packageName=" + this.packageName + ", buildVersion=" + this.buildVersion + ")";
        }
    }

    /* JADX INFO: renamed from: I2.E$c */
    /* JADX INFO: compiled from: FirewallRuleDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003 $(B³\u0001\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0004\u0012\u0006\u0010\u0011\u001a\u00020\u0004\u0012\u0006\u0010\u0012\u001a\u00020\u0004\u0012\u0006\u0010\u0013\u001a\u00020\u0004\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001a\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u0018\u0012\u0006\u0010\u001c\u001a\u00020\u0018\u0012\u0006\u0010\u001d\u001a\u00020\u0018¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b$\u0010*R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010%\u001a\u0004\b+\u0010'R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b,\u0010%\u001a\u0004\b-\u0010'R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b.\u0010%\u001a\u0004\b/\u0010'R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b0\u0010%\u001a\u0004\b1\u0010'R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b2\u0010%\u001a\u0004\b3\u0010'R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b4\u0010%\u001a\u0004\b5\u0010'R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b.\u00108R\u0017\u0010\u0010\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b9\u0010%\u001a\u0004\b(\u0010'R\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b:\u0010%\u001a\u0004\b,\u0010'R\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b;\u0010%\u001a\u0004\b<\u0010'R\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010%\u001a\u0004\b;\u0010'R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b:\u0010>R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b \u0010AR\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\b6\u0010DR\u0017\u0010\u001a\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\bE\u0010C\u001a\u0004\b0\u0010DR\u0017\u0010\u001b\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\bF\u0010C\u001a\u0004\b9\u0010DR\u0017\u0010\u001c\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\bG\u0010C\u001a\u0004\b2\u0010DR\u0017\u0010\u001d\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\bH\u0010C\u001a\u0004\b4\u0010D\u0082\u0001\u0003IJK¨\u0006L"}, m34209d2 = {"LI2/E$c;", "", "", "uid", "", "showAddRulesDialog", "LH/u;", "customFirewallRule", "filteringForAppEnabled", "wifiAllowed", "cellularAllowed", "wifiAllowedWhenScreenIsOff", "cellularAllowedWhenScreenIsOff", "roamingAllowed", "LH/B;", "globalFirewallRule", "customFirewallRulesEnabled", "firewallProtectionEnabled", "usageAccessGiven", "trafficRoutingEnabled", "", "privacyUrl", "LX4/a;", "colorStrategy", "Li2/j;", "iconForWifiInternetAccessState", "iconForCellularInternetAccessState", "iconForWifiInternetAccessWhenScreenTurnedOffState", "iconForCellularInternetAccessWhenScreenTurnedOffState", "iconForRoamingInternetState", "<init>", "(IZLH/u;ZZZZZZLH/B;ZZZZLjava/lang/String;LX4/a;Li2/j;Li2/j;Li2/j;Li2/j;Li2/j;)V", "a", "I", "n", "()I", "b", "Z", "getShowAddRulesDialog", "()Z", "c", "LH/u;", "()LH/u;", DateTokenConverter.CONVERTER_KEY, "e", "getWifiAllowed", "f", "getCellularAllowed", "g", "getWifiAllowedWhenScreenIsOff", "h", "getCellularAllowedWhenScreenIsOff", IntegerTokenConverter.CONVERTER_KEY, "getRoamingAllowed", "j", "LH/B;", "()LH/B;", "k", "l", "m", "o", "Ljava/lang/String;", "()Ljava/lang/String;", "p", "LX4/a;", "()LX4/a;", "q", "Li2/j;", "()Li2/j;", "r", "s", "t", "u", "LI2/E$c$a;", "LI2/E$c$b;", "LI2/E$c$c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int uid;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final boolean showAddRulesDialog;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final CustomFirewallRuleBundle customFirewallRule;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final boolean filteringForAppEnabled;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final boolean wifiAllowed;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final boolean cellularAllowed;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final boolean wifiAllowedWhenScreenIsOff;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final boolean cellularAllowedWhenScreenIsOff;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final boolean roamingAllowed;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final GlobalFirewallRule globalFirewallRule;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final boolean customFirewallRulesEnabled;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public final boolean firewallProtectionEnabled;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        public final boolean usageAccessGiven;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        public final boolean trafficRoutingEnabled;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        public final String privacyUrl;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        public final FirewallIconsState iconForWifiInternetAccessState;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata */
        public final FirewallIconsState iconForCellularInternetAccessState;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata */
        public final FirewallIconsState iconForWifiInternetAccessWhenScreenTurnedOffState;

        /* JADX INFO: renamed from: t, reason: from kotlin metadata */
        public final FirewallIconsState iconForCellularInternetAccessWhenScreenTurnedOffState;

        /* JADX INFO: renamed from: u, reason: from kotlin metadata */
        public final FirewallIconsState iconForRoamingInternetState;

        /* JADX INFO: renamed from: I2.E$c$a */
        /* JADX INFO: compiled from: FirewallRuleDetailsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001BÛ\u0001\u0012\u0018\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00030\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\u0006\u0010\u0010\u001a\u00020\b\u0012\u0006\u0010\u0011\u001a\u00020\b\u0012\u0006\u0010\u0012\u001a\u00020\b\u0012\u0006\u0010\u0013\u001a\u00020\b\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0016\u001a\u00020\b\u0012\u0006\u0010\u0017\u001a\u00020\b\u0012\u0006\u0010\u0018\u001a\u00020\b\u0012\u0006\u0010\u0019\u001a\u00020\b\u0012\u0006\u0010\u001a\u001a\u00020\u0004\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010\u001f\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001d\u0012\u0006\u0010!\u001a\u00020\u001d\u0012\u0006\u0010\"\u001a\u00020\u001d¢\u0006\u0004\b#\u0010$R)\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b*\u0010(¨\u0006+"}, m34209d2 = {"LI2/E$c$a;", "LI2/E$c;", "", "Le7/n;", "", "appNames", "LI2/E$a;", "appInfos", "", "showAddRulesDialog", "LH/u;", "customFirewallRule", "", "uid", "filteringForAppEnabled", "wifiAllowed", "cellularAllowed", "wifiAllowedWhenScreenIsOff", "cellularAllowedWhenScreenIsOff", "roamingAllowed", "LH/B;", "globalFirewallRule", "customFirewallRulesEnabled", "firewallProtectionEnabled", "usageStatsAccessForAndroidNOrNewerGiven", "trafficRoutingEnabled", "privacyUrl", "LX4/a;", "colorStrategy", "Li2/j;", "iconForWifiInternetAccessState", "iconForCellularInternetAccessState", "iconForWifiInternetAccessWhenScreenTurnedOffState", "iconForCellularInternetAccessWhenScreenTurnedOffState", "iconForRoamingInternetState", "<init>", "(Ljava/util/List;Ljava/util/List;ZLH/u;IZZZZZZLH/B;ZZZZLjava/lang/String;LX4/a;Li2/j;Li2/j;Li2/j;Li2/j;Li2/j;)V", "v", "Ljava/util/List;", "q", "()Ljava/util/List;", "w", "p", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a extends c {

            /* JADX INFO: renamed from: v, reason: from kotlin metadata */
            public final List<Tuples<String, String>> appNames;

            /* JADX INFO: renamed from: w, reason: from kotlin metadata */
            public final List<AppInfo> appInfos;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<Tuples<String, String>> appNames, List<AppInfo> list, boolean z9, CustomFirewallRuleBundle customFirewallRuleBundle, int i10, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, GlobalFirewallRule globalFirewallRule, boolean z16, boolean z17, boolean z18, boolean z19, String privacyUrl, ColorStrategy colorStrategy, FirewallIconsState iconForWifiInternetAccessState, FirewallIconsState iconForCellularInternetAccessState, FirewallIconsState iconForWifiInternetAccessWhenScreenTurnedOffState, FirewallIconsState iconForCellularInternetAccessWhenScreenTurnedOffState, FirewallIconsState iconForRoamingInternetState) {
                super(i10, z9, customFirewallRuleBundle, z10, z11, z12, z13, z14, z15, globalFirewallRule, z16, z17, z18, z19, privacyUrl, colorStrategy, iconForWifiInternetAccessState, iconForCellularInternetAccessState, iconForWifiInternetAccessWhenScreenTurnedOffState, iconForCellularInternetAccessWhenScreenTurnedOffState, iconForRoamingInternetState, null);
                Intrinsics3.m34267g(appNames, "appNames");
                Intrinsics3.m34267g(globalFirewallRule, "globalFirewallRule");
                Intrinsics3.m34267g(privacyUrl, "privacyUrl");
                Intrinsics3.m34267g(colorStrategy, "colorStrategy");
                Intrinsics3.m34267g(iconForWifiInternetAccessState, "iconForWifiInternetAccessState");
                Intrinsics3.m34267g(iconForCellularInternetAccessState, "iconForCellularInternetAccessState");
                Intrinsics3.m34267g(iconForWifiInternetAccessWhenScreenTurnedOffState, "iconForWifiInternetAccessWhenScreenTurnedOffState");
                Intrinsics3.m34267g(iconForCellularInternetAccessWhenScreenTurnedOffState, "iconForCellularInternetAccessWhenScreenTurnedOffState");
                Intrinsics3.m34267g(iconForRoamingInternetState, "iconForRoamingInternetState");
                this.appNames = appNames;
                this.appInfos = list;
            }

            /* JADX INFO: renamed from: p */
            public final List<AppInfo> m4814p() {
                return this.appInfos;
            }

            /* JADX INFO: renamed from: q */
            public final List<Tuples<String, String>> m4815q() {
                return this.appNames;
            }
        }

        /* JADX INFO: renamed from: I2.E$c$b */
        /* JADX INFO: compiled from: FirewallRuleDetailsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"LI2/E$c$b;", "LI2/E$c;", "", "uid", "", "privacyUrl", "<init>", "(ILjava/lang/String;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b extends c {
            public b(int i10, String privacyUrl) {
                Intrinsics3.m34267g(privacyUrl, "privacyUrl");
                GlobalFirewallRule globalFirewallRule = new GlobalFirewallRule(false, false, false, false, false);
                ColorStrategy colorStrategy = ColorStrategy.Normal;
                FirewallIconsState firewallIconsState = FirewallIconsState.Off;
                boolean z9 = false;
                CustomFirewallRuleBundle customFirewallRuleBundle = null;
                super(i10, z9, customFirewallRuleBundle, false, false, false, false, false, false, globalFirewallRule, false, false, false, false, privacyUrl, colorStrategy, firewallIconsState, firewallIconsState, firewallIconsState, firewallIconsState, firewallIconsState, null);
            }
        }

        /* JADX INFO: renamed from: I2.E$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FirewallRuleDetailsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001BË\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u0007\u0012\u0006\u0010\u0010\u001a\u00020\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0007\u0012\u0006\u0010\u0012\u001a\u00020\u0007\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0007\u0012\u0006\u0010\u0016\u001a\u00020\u0007\u0012\u0006\u0010\u0017\u001a\u00020\u0007\u0012\u0006\u0010\u0018\u001a\u00020\u0007\u0012\u0006\u0010\u0019\u001a\u00020\u0002\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001e\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001c\u0012\u0006\u0010 \u001a\u00020\u001c\u0012\u0006\u0010!\u001a\u00020\u001c¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b)\u0010'R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-¨\u0006."}, m34209d2 = {"LI2/E$c$c;", "LI2/E$c;", "", "packageName", "appName", "LI2/E$a;", "appInfo", "", "showAddRulesDialog", "LH/u;", "customFirewallRule", "", "uid", "filteringForAppEnabled", "wifiAllowed", "cellularAllowed", "wifiAllowedWhenScreenIsOff", "cellularAllowedWhenScreenIsOff", "roamingAllowed", "LH/B;", "globalFirewallRule", "customFirewallRulesEnabled", "firewallProtectionEnabled", "usageStatsAccessForAndroidNOrNewerGiven", "trafficRoutingEnabled", "privacyUrl", "LX4/a;", "colorStrategy", "Li2/j;", "iconForWifiInternetAccessState", "iconForCellularInternetAccessState", "iconForWifiInternetAccessWhenScreenTurnedOffState", "iconForCellularInternetAccessWhenScreenTurnedOffState", "iconForRoamingInternetState", "<init>", "(Ljava/lang/String;Ljava/lang/String;LI2/E$a;ZLH/u;IZZZZZZLH/B;ZZZZLjava/lang/String;LX4/a;Li2/j;Li2/j;Li2/j;Li2/j;Li2/j;)V", "v", "Ljava/lang/String;", "r", "()Ljava/lang/String;", "w", "q", "x", "LI2/E$a;", "p", "()LI2/E$a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class C10905c extends c {

            /* JADX INFO: renamed from: v, reason: from kotlin metadata */
            public final String packageName;

            /* JADX INFO: renamed from: w, reason: from kotlin metadata */
            public final String appName;

            /* JADX INFO: renamed from: x, reason: from kotlin metadata */
            public final AppInfo appInfo;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C10905c(String packageName, String appName, AppInfo appInfo, boolean z9, CustomFirewallRuleBundle customFirewallRuleBundle, int i10, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, GlobalFirewallRule globalFirewallRule, boolean z16, boolean z17, boolean z18, boolean z19, String privacyUrl, ColorStrategy colorStrategy, FirewallIconsState iconForWifiInternetAccessState, FirewallIconsState iconForCellularInternetAccessState, FirewallIconsState iconForWifiInternetAccessWhenScreenTurnedOffState, FirewallIconsState iconForCellularInternetAccessWhenScreenTurnedOffState, FirewallIconsState iconForRoamingInternetState) {
                super(i10, z9, customFirewallRuleBundle, z10, z11, z12, z13, z14, z15, globalFirewallRule, z16, z17, z18, z19, privacyUrl, colorStrategy, iconForWifiInternetAccessState, iconForCellularInternetAccessState, iconForWifiInternetAccessWhenScreenTurnedOffState, iconForCellularInternetAccessWhenScreenTurnedOffState, iconForRoamingInternetState, null);
                Intrinsics3.m34267g(packageName, "packageName");
                Intrinsics3.m34267g(appName, "appName");
                Intrinsics3.m34267g(globalFirewallRule, "globalFirewallRule");
                Intrinsics3.m34267g(privacyUrl, "privacyUrl");
                Intrinsics3.m34267g(colorStrategy, "colorStrategy");
                Intrinsics3.m34267g(iconForWifiInternetAccessState, "iconForWifiInternetAccessState");
                Intrinsics3.m34267g(iconForCellularInternetAccessState, "iconForCellularInternetAccessState");
                Intrinsics3.m34267g(iconForWifiInternetAccessWhenScreenTurnedOffState, "iconForWifiInternetAccessWhenScreenTurnedOffState");
                Intrinsics3.m34267g(iconForCellularInternetAccessWhenScreenTurnedOffState, "iconForCellularInternetAccessWhenScreenTurnedOffState");
                Intrinsics3.m34267g(iconForRoamingInternetState, "iconForRoamingInternetState");
                this.packageName = packageName;
                this.appName = appName;
                this.appInfo = appInfo;
            }

            /* JADX INFO: renamed from: p, reason: from getter */
            public final AppInfo getAppInfo() {
                return this.appInfo;
            }

            /* JADX INFO: renamed from: q, reason: from getter */
            public final String getAppName() {
                return this.appName;
            }

            /* JADX INFO: renamed from: r, reason: from getter */
            public final String getPackageName() {
                return this.packageName;
            }
        }

        public /* synthetic */ c(int i10, boolean z9, CustomFirewallRuleBundle customFirewallRuleBundle, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, GlobalFirewallRule globalFirewallRule, boolean z16, boolean z17, boolean z18, boolean z19, String str, ColorStrategy colorStrategy, FirewallIconsState firewallIconsState, FirewallIconsState firewallIconsState2, FirewallIconsState firewallIconsState3, FirewallIconsState firewallIconsState4, FirewallIconsState firewallIconsState5, DefaultConstructorMarker defaultConstructorMarker) {
            this(i10, z9, customFirewallRuleBundle, z10, z11, z12, z13, z14, z15, globalFirewallRule, z16, z17, z18, z19, str, colorStrategy, firewallIconsState, firewallIconsState2, firewallIconsState3, firewallIconsState4, firewallIconsState5);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final CustomFirewallRuleBundle getCustomFirewallRule() {
            return this.customFirewallRule;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getCustomFirewallRulesEnabled() {
            return this.customFirewallRulesEnabled;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getFilteringForAppEnabled() {
            return this.filteringForAppEnabled;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getFirewallProtectionEnabled() {
            return this.firewallProtectionEnabled;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final GlobalFirewallRule getGlobalFirewallRule() {
            return this.globalFirewallRule;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final FirewallIconsState getIconForCellularInternetAccessState() {
            return this.iconForCellularInternetAccessState;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final FirewallIconsState getIconForCellularInternetAccessWhenScreenTurnedOffState() {
            return this.iconForCellularInternetAccessWhenScreenTurnedOffState;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final FirewallIconsState getIconForRoamingInternetState() {
            return this.iconForRoamingInternetState;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final FirewallIconsState getIconForWifiInternetAccessState() {
            return this.iconForWifiInternetAccessState;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final FirewallIconsState getIconForWifiInternetAccessWhenScreenTurnedOffState() {
            return this.iconForWifiInternetAccessWhenScreenTurnedOffState;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final String getPrivacyUrl() {
            return this.privacyUrl;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final boolean getTrafficRoutingEnabled() {
            return this.trafficRoutingEnabled;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final int getUid() {
            return this.uid;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public final boolean getUsageAccessGiven() {
            return this.usageAccessGiven;
        }

        public c(int i10, boolean z9, CustomFirewallRuleBundle customFirewallRuleBundle, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, GlobalFirewallRule globalFirewallRule, boolean z16, boolean z17, boolean z18, boolean z19, String str, ColorStrategy colorStrategy, FirewallIconsState firewallIconsState, FirewallIconsState firewallIconsState2, FirewallIconsState firewallIconsState3, FirewallIconsState firewallIconsState4, FirewallIconsState firewallIconsState5) {
            this.uid = i10;
            this.showAddRulesDialog = z9;
            this.customFirewallRule = customFirewallRuleBundle;
            this.filteringForAppEnabled = z10;
            this.wifiAllowed = z11;
            this.cellularAllowed = z12;
            this.wifiAllowedWhenScreenIsOff = z13;
            this.cellularAllowedWhenScreenIsOff = z14;
            this.roamingAllowed = z15;
            this.globalFirewallRule = globalFirewallRule;
            this.customFirewallRulesEnabled = z16;
            this.firewallProtectionEnabled = z17;
            this.usageAccessGiven = z18;
            this.trafficRoutingEnabled = z19;
            this.privacyUrl = str;
            this.colorStrategy = colorStrategy;
            this.iconForWifiInternetAccessState = firewallIconsState;
            this.iconForCellularInternetAccessState = firewallIconsState2;
            this.iconForWifiInternetAccessWhenScreenTurnedOffState = firewallIconsState3;
            this.iconForCellularInternetAccessWhenScreenTurnedOffState = firewallIconsState4;
            this.iconForRoamingInternetState = firewallIconsState5;
        }
    }

    /* JADX INFO: renamed from: I2.E$d */
    /* JADX INFO: compiled from: FirewallRuleDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Context f3668i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f3669j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f3670k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context, int i10, boolean z9) {
            super(0);
            this.f3668i = context;
            this.f3669j = i10;
            this.f3670k = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallRuleDetailsViewModel.this.m4783k(this.f3668i, this.f3669j, this.f3670k);
        }
    }

    /* JADX INFO: renamed from: I2.E$e */
    /* JADX INFO: compiled from: FirewallRuleDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f3672i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i10) {
            super(0);
            this.f3672i = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallRuleDetailsViewModel.this.firewallManager.mo4116l5(this.f3672i);
        }
    }

    /* JADX INFO: renamed from: I2.E$f */
    /* JADX INFO: compiled from: FirewallRuleDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f3674i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Boolean f3675j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Context f3676k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i10, Boolean bool, Context context) {
            super(0);
            this.f3674i = i10;
            this.f3675j = bool;
            this.f3676k = context;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallRuleDetailsViewModel.this.firewallManager.mo4112e5(this.f3674i, this.f3675j).m35048c();
            FirewallRuleDetailsViewModel.m4779l(FirewallRuleDetailsViewModel.this, this.f3676k, this.f3674i, false, 4, null);
        }
    }

    /* JADX INFO: renamed from: I2.E$g */
    /* JADX INFO: compiled from: FirewallRuleDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f3678i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Boolean f3679j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Context f3680k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(int i10, Boolean bool, Context context) {
            super(0);
            this.f3678i = i10;
            this.f3679j = bool;
            this.f3680k = context;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallRuleDetailsViewModel.this.firewallManager.mo4115k7(this.f3678i, this.f3679j).m35048c();
            FirewallRuleDetailsViewModel.m4779l(FirewallRuleDetailsViewModel.this, this.f3680k, this.f3678i, false, 4, null);
        }
    }

    /* JADX INFO: renamed from: I2.E$h */
    /* JADX INFO: compiled from: FirewallRuleDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Context f3682i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f3683j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Context context, int i10) {
            super(0);
            this.f3682i = context;
            this.f3683j = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallRuleDetailsViewModel.this.firewallManager.mo4122ua(true);
            FirewallRuleDetailsViewModel.m4779l(FirewallRuleDetailsViewModel.this, this.f3682i, this.f3683j, false, 4, null);
        }
    }

    /* JADX INFO: renamed from: I2.E$i */
    /* JADX INFO: compiled from: FirewallRuleDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f3685i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Context f3686j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(int i10, Context context) {
            super(0);
            this.f3685i = i10;
            this.f3686j = context;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallRuleDetailsViewModel.this.filteringManager.mo16493O5(this.f3685i, true).m35048c();
            FirewallRuleDetailsViewModel.m4779l(FirewallRuleDetailsViewModel.this, this.f3686j, this.f3685i, false, 4, null);
        }
    }

    /* JADX INFO: renamed from: I2.E$j */
    /* JADX INFO: compiled from: FirewallRuleDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Context f3688i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f3689j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Context context, int i10) {
            super(0);
            this.f3688i = context;
            this.f3689j = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallRuleDetailsViewModel.this.firewallManager.setEnabled(true);
            FirewallRuleDetailsViewModel.m4779l(FirewallRuleDetailsViewModel.this, this.f3688i, this.f3689j, false, 4, null);
        }
    }

    /* JADX INFO: renamed from: I2.E$k */
    /* JADX INFO: compiled from: FirewallRuleDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f3691i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Boolean f3692j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Context f3693k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(int i10, Boolean bool, Context context) {
            super(0);
            this.f3691i = i10;
            this.f3692j = bool;
            this.f3693k = context;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallRuleDetailsViewModel.this.firewallManager.mo4108Z5(this.f3691i, this.f3692j).m35048c();
            FirewallRuleDetailsViewModel.m4779l(FirewallRuleDetailsViewModel.this, this.f3693k, this.f3691i, false, 4, null);
        }
    }

    /* JADX INFO: renamed from: I2.E$l */
    /* JADX INFO: compiled from: FirewallRuleDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f3695i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Boolean f3696j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Context f3697k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(int i10, Boolean bool, Context context) {
            super(0);
            this.f3695i = i10;
            this.f3696j = bool;
            this.f3697k = context;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallRuleDetailsViewModel.this.firewallManager.mo4103U6(this.f3695i, this.f3696j).m35048c();
            FirewallRuleDetailsViewModel.m4779l(FirewallRuleDetailsViewModel.this, this.f3697k, this.f3695i, false, 4, null);
        }
    }

    /* JADX INFO: renamed from: I2.E$m */
    /* JADX INFO: compiled from: FirewallRuleDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class m extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f3699i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Boolean f3700j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Context f3701k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(int i10, Boolean bool, Context context) {
            super(0);
            this.f3699i = i10;
            this.f3700j = bool;
            this.f3701k = context;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallRuleDetailsViewModel.this.firewallManager.mo4099T7(this.f3699i, this.f3700j).m35048c();
            FirewallRuleDetailsViewModel.m4779l(FirewallRuleDetailsViewModel.this, this.f3701k, this.f3699i, false, 4, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirewallRuleDetailsViewModel(FirewallManager firewallManager, FilteringManager filteringManager, AppsProvider appsProvider, ProcessManager processManager, Links links, EventsManager eventsManager, Threading threading) {
        super(eventsManager);
        Intrinsics3.m34267g(firewallManager, "firewallManager");
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(appsProvider, "appsProvider");
        Intrinsics3.m34267g(processManager, "processManager");
        Intrinsics3.m34267g(links, "links");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.firewallManager = firewallManager;
        this.filteringManager = filteringManager;
        this.appsProvider = appsProvider;
        this.processManager = processManager;
        this.links = links;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo34954b("firewall_rule_details_view_model");
    }

    /* JADX INFO: renamed from: h */
    private final boolean m4777h(int uid) {
        FilteringPermissionsBundle filteringPermissionsBundle = this.filteringManager.mo16469C1().get(Integer.valueOf(uid));
        if (filteringPermissionsBundle != null) {
            return filteringPermissionsBundle.m3062j();
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m4778j(FirewallRuleDetailsViewModel firewallRuleDetailsViewModel, Context context, int i10, boolean z9, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z9 = true;
        }
        firewallRuleDetailsViewModel.m4782i(context, i10, z9);
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m4779l(FirewallRuleDetailsViewModel firewallRuleDetailsViewModel, Context context, int i10, boolean z9, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z9 = false;
        }
        firewallRuleDetailsViewModel.m4783k(context, i10, z9);
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: f */
    public final AppInfo m4780f(Context context, String packageName) {
        PackageInfo packageInfo;
        ApplicationInfo applicationInfo;
        String str;
        Logger2 logger2 = f3626k;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        } catch (Throwable th) {
            logger2.error("Failed to get package info for package name: " + packageName, th);
            packageInfo = null;
        }
        if (packageInfo == null || (applicationInfo = packageInfo.applicationInfo) == null || (str = packageInfo.versionName) == null) {
            return null;
        }
        return new AppInfo(applicationInfo.uid, applicationInfo.targetSdkVersion, Integer.valueOf(applicationInfo.category), str, packageName, packageInfo.getLongVersionCode());
    }

    /* JADX INFO: renamed from: g */
    public final RealTimeLiveData<OptionalHolder<c>> m4781g() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: i */
    public final void m4782i(Context context, int uid, boolean showAddRuleDialogOnRuleAbsence) {
        Intrinsics3.m34267g(context, "context");
        this.singleThread.mo34931d(new d(context, uid, showAddRuleDialogOnRuleAbsence));
    }

    /* JADX INFO: renamed from: k */
    public final void m4783k(Context context, int uid, boolean showAddRuleDialogOnRuleAbsence) {
        c aVar;
        c cVarM1363a;
        String strMo1656m = this.links.mo1656m("firewall_rule_details_view_model");
        List listM29432a = ManagedAppsProvider.a.m29432a(this.appsProvider, false, 1, null);
        ArrayList<AppsProvider.d> arrayList = new ArrayList();
        for (Object obj : listM29432a) {
            if (((AppsProvider.d) obj).getUid() == uid) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(arrayList, 10));
        for (AppsProvider.d dVar : arrayList) {
            arrayList2.add(Tuples3.m27680a(dVar.getPackageName(), dVar.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String()));
        }
        List list = (List) CollectionExtensions.m39815b(arrayList2);
        if (list == null) {
            this.configurationHolder.m1367e(new c.b(uid, strMo1656m));
            this.configurationLiveData.postValue(this.configurationHolder);
            return;
        }
        boolean zM4777h = m4777h(uid);
        boolean zMo4090J8 = this.firewallManager.mo4090J8(uid);
        boolean zMo4093N4 = this.firewallManager.mo4093N4(uid);
        boolean zMo4114gb = this.firewallManager.mo4114gb(uid);
        boolean zMo4098R6 = this.firewallManager.mo4098R6(uid);
        boolean zMo4107Z4 = this.firewallManager.mo4107Z4(uid);
        boolean zMo10118b = this.processManager.mo10118b();
        FilteringPermissionsBundle filteringPermissionsBundle = this.filteringManager.mo16469C1().get(Integer.valueOf(uid));
        boolean zM3062j = filteringPermissionsBundle != null ? filteringPermissionsBundle.m3062j() : true;
        CustomFirewallRuleBundle customFirewallRuleBundle = this.firewallManager.mo4126z8().get(Integer.valueOf(uid));
        GlobalFirewallRule globalFirewallRule = new GlobalFirewallRule(this.firewallManager.mo4117lb(), this.firewallManager.mo4086D9(), this.firewallManager.mo4097R5(), this.firewallManager.mo4125z4(), this.firewallManager.mo4121u5());
        boolean z9 = this.processManager.mo10118b() && this.firewallManager.mo4088G2() && this.firewallManager.mo4106Y2() && zM4777h;
        OptionalHolder<c> value = this.configurationLiveData.getValue();
        if (value != null && (cVarM1363a = value.m1363a()) != null && !cVarM1363a.getUsageAccessGiven() && zMo10118b) {
            m7880a(EventName2.FirewallActivated, EventRefererPage.CustomFirewallRulesScreen);
        }
        OptionalHolder<c> optionalHolder = this.configurationHolder;
        if (list.size() == 1) {
            String str = (String) ((Tuples) _Collections.m28214l0(list)).m27666c();
            String str2 = (String) ((Tuples) _Collections.m28214l0(list)).m27667d();
            AppInfo appInfoM4780f = m4780f(context, (String) ((Tuples) _Collections.m28214l0(list)).m27666c());
            boolean z10 = showAddRuleDialogOnRuleAbsence && customFirewallRuleBundle == null;
            boolean zMo4106Y2 = this.firewallManager.mo4106Y2();
            boolean zMo4088G2 = this.firewallManager.mo4088G2();
            ColorStrategy colorStrategyM13529j = ViewColorStrategyExtensions.m13529j(z9);
            FirewallIconsState.Companion companion = FirewallIconsState.INSTANCE;
            aVar = new c.C10905c(str, str2, appInfoM4780f, z10, customFirewallRuleBundle, uid, zM4777h, zMo4090J8, zMo4093N4, zMo4114gb, zMo4098R6, zMo4107Z4, globalFirewallRule, zMo4106Y2, zMo4088G2, zMo10118b, zM3062j, strMo1656m, colorStrategyM13529j, companion.m29790a(z9, this.firewallManager.mo4090J8(uid)), companion.m29790a(z9, this.firewallManager.mo4093N4(uid)), companion.m29790a(z9, this.firewallManager.mo4114gb(uid)), companion.m29790a(z9, this.firewallManager.mo4098R6(uid)), companion.m29790a(z9, this.firewallManager.mo4107Z4(uid)));
        } else {
            ArrayList arrayList3 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AppInfo appInfoM4780f2 = m4780f(context, (String) ((Tuples) it.next()).m27666c());
                if (appInfoM4780f2 != null) {
                    arrayList3.add(appInfoM4780f2);
                }
            }
            List list2 = (List) CollectionExtensions.m39815b(arrayList3);
            boolean z11 = showAddRuleDialogOnRuleAbsence && customFirewallRuleBundle == null;
            boolean zMo4106Y3 = this.firewallManager.mo4106Y2();
            boolean zMo4088G3 = this.firewallManager.mo4088G2();
            ColorStrategy colorStrategyM13529j2 = ViewColorStrategyExtensions.m13529j(z9);
            FirewallIconsState.Companion companion2 = FirewallIconsState.INSTANCE;
            aVar = new c.a(list, list2, z11, customFirewallRuleBundle, uid, zM4777h, zMo4090J8, zMo4093N4, zMo4114gb, zMo4098R6, zMo4107Z4, globalFirewallRule, zMo4106Y3, zMo4088G3, zMo10118b, zM3062j, strMo1656m, colorStrategyM13529j2, companion2.m29790a(z9, this.firewallManager.mo4090J8(uid)), companion2.m29790a(z9, this.firewallManager.mo4093N4(uid)), companion2.m29790a(z9, this.firewallManager.mo4114gb(uid)), companion2.m29790a(z9, this.firewallManager.mo4098R6(uid)), companion2.m29790a(z9, this.firewallManager.mo4107Z4(uid)));
        }
        optionalHolder.m1367e(aVar);
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: m */
    public final void m4784m(int uid) {
        this.singleThread.mo34931d(new e(uid));
    }

    /* JADX INFO: renamed from: n */
    public final void m4785n(Context context, int uid, Boolean value) {
        Intrinsics3.m34267g(context, "context");
        this.singleThread.mo34931d(new f(uid, value, context));
    }

    /* JADX INFO: renamed from: o */
    public final void m4786o(Context context, int uid, Boolean value) {
        Intrinsics3.m34267g(context, "context");
        this.singleThread.mo34931d(new g(uid, value, context));
    }

    /* JADX INFO: renamed from: p */
    public final void m4787p(Context context, int uid) {
        Intrinsics3.m34267g(context, "context");
        this.singleThread.mo34931d(new h(context, uid));
    }

    /* JADX INFO: renamed from: q */
    public final void m4788q(Context context, int uid) {
        Intrinsics3.m34267g(context, "context");
        this.singleThread.mo34931d(new i(uid, context));
    }

    /* JADX INFO: renamed from: r */
    public final void m4789r(Context context, int uid) {
        Intrinsics3.m34267g(context, "context");
        this.singleThread.mo34931d(new j(context, uid));
    }

    /* JADX INFO: renamed from: s */
    public final void m4790s(Context context, int uid, Boolean value) {
        Intrinsics3.m34267g(context, "context");
        this.singleThread.mo34931d(new k(uid, value, context));
    }

    /* JADX INFO: renamed from: t */
    public final void m4791t(Context context, int uid, Boolean value) {
        Intrinsics3.m34267g(context, "context");
        this.singleThread.mo34931d(new l(uid, value, context));
    }

    /* JADX INFO: renamed from: u */
    public final void m4792u(Context context, int uid, Boolean value) {
        Intrinsics3.m34267g(context, "context");
        this.singleThread.mo34931d(new m(uid, value, context));
    }
}
