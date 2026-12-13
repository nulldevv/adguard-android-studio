package p554I2;

import androidx.p562lifecycle.ViewModel;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.StealthModeLevel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p026C5.OptionalHolder;
import p030D.FilterInfo;
import p084I3.DnsProvider;
import p084I3.DnsServer;
import p101K0.PlusManager;
import p131N0.PlusState;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p343g5.RealTimeLiveData;
import p348h.AppsProvider;
import p370j.ApplySettingsManager;
import p370j.DataToApply;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p407m3.WorkExecutor2;
import p437p0.LocalizationManager;
import p438p1.FilterWithMeta;
import p449q1.LocalizationInfo;
import p488t7.InterfaceC10177a;
import p528x3.MapExtensions;
import p534y.DnsFilterInfo;
import p534y.DnsFilteringManager;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: I2.j, reason: use source file name */
/* JADX INFO: compiled from: ApplySettingsViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0006579;=AB7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u001a\u001a\u00020\u0012\"\u0004\b\u0000\u0010\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001c\u001a\u00020\u0018\"\u0004\b\u0000\u0010\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010#\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u001e2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 ¢\u0006\u0004\b#\u0010$J'\u0010%\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u001e2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 H\u0002¢\u0006\u0004\b%\u0010$J\u0017\u0010&\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b&\u0010'J'\u0010(\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u001e2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 H\u0002¢\u0006\u0004\b(\u0010$J#\u0010*\u001a\u00020\u0012*\u00020)2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b*\u0010+J#\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00100,2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00100,H\u0002¢\u0006\u0004\b.\u0010/J#\u00103\u001a\b\u0012\u0004\u0012\u00020\u00100,2\f\u00102\u001a\b\u0012\u0004\u0012\u00020100H\u0002¢\u0006\u0004\b3\u00104R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u001d\u0010E\u001a\b\u0012\u0004\u0012\u00020@0?8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0014\u0010H\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010GR8\u0010L\u001a&\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0016\u0012\u0004\u0012\u00020\u00180Ij\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0016\u0012\u0004\u0012\u00020\u0018`J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010KR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020)0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010M¨\u0006O"}, m34209d2 = {"LI2/j;", "Landroidx/lifecycle/ViewModel;", "Lj/a;", "applySettingsManager", "LK0/a;", "plusManager", "Lh/d;", "appsProvider", "Lp0/a;", "localizationManager", "Ly/c;", "dnsFilteringManager", "Lm3/N;", "threading", "<init>", "(Lj/a;LK0/a;Lh/d;Lp0/a;Ly/c;Lm3/N;)V", "", "json", "Le7/E;", "n", "(Ljava/lang/String;)V", "T", "LI2/j$c;", "setting", "", "checked", "q", "(LI2/j$c;Z)V", "p", "(LI2/j$c;)Z", "Lj/b;", "dataToApply", "LC5/b;", "Lcom/adguard/android/management/filtering/StealthModeLevel;", "stealthModeLevelHolder", "g", "(Lj/b;LC5/b;)V", "h", IntegerTokenConverter.CONVERTER_KEY, "(Lj/b;)V", "r", "LI2/j$f;", "m", "(LI2/j$f;Lj/b;Ly/c;)V", "", "packageNames", "j", "(Ljava/util/List;)Ljava/util/List;", "", "Lp1/d;", "filters", "k", "(Ljava/util/Collection;)Ljava/util/List;", "a", "Lj/a;", "b", "LK0/a;", "c", "Lh/d;", DateTokenConverter.CONVERTER_KEY, "Lp0/a;", "e", "Ly/c;", "Lg5/l;", "LI2/j$a;", "f", "Lg5/l;", "l", "()Lg5/l;", "liveData", "Lm3/L;", "Lm3/L;", "singleThread", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "categories", "LC5/b;", "configurationHolder", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ApplySettingsViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ApplySettingsManager applySettingsManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final AppsProvider appsProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final LocalizationManager localizationManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final RealTimeLiveData<a> liveData;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final HashMap<c<?>, Boolean> categories;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final OptionalHolder<f> configurationHolder;

    /* JADX INFO: renamed from: I2.j$a */
    /* JADX INFO: compiled from: ApplySettingsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001\u0082\u0001\u0004\u0002\u0003\u0004\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/j$a;", "", "LI2/j$b;", "LI2/j$d;", "LI2/j$e;", "LI2/j$f;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface a {
    }

    /* JADX INFO: renamed from: I2.j$b */
    /* JADX INFO: compiled from: ApplySettingsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/j$b;", "LI2/j$a;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b implements a {

        /* JADX INFO: renamed from: a */
        public static final b f4821a = new b();
    }

    /* JADX INFO: renamed from: I2.j$c */
    /* JADX INFO: compiled from: ApplySettingsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0012\u0006\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0012\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+¨\u0006,"}, m34209d2 = {"LI2/j$c;", "T", "", "value", "<init>", "(Ljava/lang/Object;)V", "a", "Ljava/lang/Object;", "()Ljava/lang/Object;", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "g", "h", IntegerTokenConverter.CONVERTER_KEY, "j", "k", "l", "m", "n", "o", "p", "q", "r", "LI2/j$c$a;", "LI2/j$c$b;", "LI2/j$c$c;", "LI2/j$c$d;", "LI2/j$c$e;", "LI2/j$c$f;", "LI2/j$c$g;", "LI2/j$c$h;", "LI2/j$c$i;", "LI2/j$c$j;", "LI2/j$c$k;", "LI2/j$c$l;", "LI2/j$c$m;", "LI2/j$c$n;", "LI2/j$c$o;", "LI2/j$c$p;", "LI2/j$c$q;", "LI2/j$c$r;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class c<T> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final T value;

        /* JADX INFO: renamed from: I2.j$c$a */
        /* JADX INFO: compiled from: ApplySettingsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/j$c$a;", "LI2/j$c;", "", "rules", "<init>", "(Ljava/lang/String;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a extends c<String> {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String rules) {
                super(rules, null);
                Intrinsics3.m34267g(rules, "rules");
            }
        }

        /* JADX INFO: renamed from: I2.j$c$b */
        /* JADX INFO: compiled from: ApplySettingsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\u000b"}, m34209d2 = {"LI2/j$c$b;", "LI2/j$c;", "", "", "apps", "appNames", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "b", "Ljava/util/List;", "()Ljava/util/List;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b extends c<List<? extends String>> {

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public final List<String> appNames;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(List<String> apps, List<String> appNames) {
                super(apps, null);
                Intrinsics3.m34267g(apps, "apps");
                Intrinsics3.m34267g(appNames, "appNames");
                this.appNames = appNames;
            }

            /* JADX INFO: renamed from: b */
            public final List<String> m5816b() {
                return this.appNames;
            }
        }

        /* JADX INFO: renamed from: I2.j$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ApplySettingsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/j$c$c;", "LI2/j$c;", "", "enabled", "<init>", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class C10926c extends c<Boolean> {
            public C10926c(boolean z9) {
                super(Boolean.valueOf(z9), null);
            }
        }

        /* JADX INFO: renamed from: I2.j$c$d */
        /* JADX INFO: compiled from: ApplySettingsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"LI2/j$c$d;", "LI2/j$c;", "", "LD/a;", "filters", "<init>", "(Ljava/util/List;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class d extends c<List<? extends FilterInfo>> {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(List<FilterInfo> filters) {
                super(filters, null);
                Intrinsics3.m34267g(filters, "filters");
            }
        }

        /* JADX INFO: renamed from: I2.j$c$e */
        /* JADX INFO: compiled from: ApplySettingsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001B)\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m34209d2 = {"LI2/j$c$e;", "LI2/j$c;", "", "Lp1/d;", "", "filters", "", "", "localizedFilterNames", "<init>", "(Ljava/util/Map;Ljava/util/List;)V", "b", "Ljava/util/List;", "()Ljava/util/List;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class e extends c<Map<FilterWithMeta, ? extends Boolean>> {

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public final List<String> localizedFilterNames;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(Map<FilterWithMeta, Boolean> filters, List<String> localizedFilterNames) {
                super(filters, null);
                Intrinsics3.m34267g(filters, "filters");
                Intrinsics3.m34267g(localizedFilterNames, "localizedFilterNames");
                this.localizedFilterNames = localizedFilterNames;
            }

            /* JADX INFO: renamed from: b */
            public final List<String> m5817b() {
                return this.localizedFilterNames;
            }
        }

        /* JADX INFO: renamed from: I2.j$c$f */
        /* JADX INFO: compiled from: ApplySettingsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/j$c$f;", "LI2/j$c;", "", "enabled", "<init>", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class f extends c<Boolean> {
            public f(boolean z9) {
                super(Boolean.valueOf(z9), null);
            }
        }

        /* JADX INFO: renamed from: I2.j$c$g */
        /* JADX INFO: compiled from: ApplySettingsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"LI2/j$c$g;", "LI2/j$c;", "", "Ly/b;", "filters", "<init>", "(Ljava/util/List;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class g extends c<List<? extends DnsFilterInfo>> {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(List<DnsFilterInfo> filters) {
                super(filters, null);
                Intrinsics3.m34267g(filters, "filters");
            }
        }

        /* JADX INFO: renamed from: I2.j$c$h */
        /* JADX INFO: compiled from: ApplySettingsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"LI2/j$c$h;", "LI2/j$c;", "", "", "rules", "<init>", "(Ljava/util/List;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class h extends c<List<? extends String>> {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(List<String> rules) {
                super(rules, null);
                Intrinsics3.m34267g(rules, "rules");
            }
        }

        /* JADX INFO: renamed from: I2.j$c$i */
        /* JADX INFO: compiled from: ApplySettingsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/j$c$i;", "LI2/j$c;", "", "license", "<init>", "(Ljava/lang/String;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class i extends c<String> {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public i(String license) {
                super(license, null);
                Intrinsics3.m34267g(license, "license");
            }
        }

        /* JADX INFO: renamed from: I2.j$c$j */
        /* JADX INFO: compiled from: ApplySettingsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/j$c$j;", "LI2/j$c;", "", "reset", "<init>", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class j extends c<Boolean> {
            public j(boolean z9) {
                super(Boolean.valueOf(z9), null);
            }
        }

        /* JADX INFO: renamed from: I2.j$c$k */
        /* JADX INFO: compiled from: ApplySettingsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/j$c$k;", "LI2/j$c;", "", "reset", "<init>", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class k extends c<Boolean> {
            public k(boolean z9) {
                super(Boolean.valueOf(z9), null);
            }
        }

        /* JADX INFO: renamed from: I2.j$c$l */
        /* JADX INFO: compiled from: ApplySettingsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/j$c$l;", "LI2/j$c;", "", "reset", "<init>", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class l extends c<Boolean> {
            public l(boolean z9) {
                super(Boolean.valueOf(z9), null);
            }
        }

        /* JADX INFO: renamed from: I2.j$c$m */
        /* JADX INFO: compiled from: ApplySettingsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/j$c$m;", "LI2/j$c;", "", "reset", "<init>", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class m extends c<Boolean> {
            public m(boolean z9) {
                super(Boolean.valueOf(z9), null);
            }
        }

        /* JADX INFO: renamed from: I2.j$c$n */
        /* JADX INFO: compiled from: ApplySettingsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/j$c$n;", "LI2/j$c;", "", "reset", "<init>", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class n extends c<Boolean> {
            public n(boolean z9) {
                super(Boolean.valueOf(z9), null);
            }
        }

        /* JADX INFO: renamed from: I2.j$c$o */
        /* JADX INFO: compiled from: ApplySettingsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\u000b"}, m34209d2 = {"LI2/j$c$o;", "LI2/j$c;", "LI3/b;", "server", "LI3/a;", "serverProvider", "<init>", "(LI3/b;LI3/a;)V", "b", "LI3/a;", "()LI3/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class o extends c<DnsServer> {

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public final DnsProvider serverProvider;

            public o(DnsServer dnsServer, DnsProvider dnsProvider) {
                super(dnsServer, null);
                this.serverProvider = dnsProvider;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final DnsProvider getServerProvider() {
                return this.serverProvider;
            }
        }

        /* JADX INFO: renamed from: I2.j$c$p */
        /* JADX INFO: compiled from: ApplySettingsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/j$c$p;", "LI2/j$c;", "", "enabled", "<init>", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class p extends c<Boolean> {
            public p(boolean z9) {
                super(Boolean.valueOf(z9), null);
            }
        }

        /* JADX INFO: renamed from: I2.j$c$r */
        /* JADX INFO: compiled from: ApplySettingsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"LI2/j$c$r;", "LI2/j$c;", "", "", "rules", "<init>", "(Ljava/util/List;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class r extends c<List<? extends String>> {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public r(List<String> rules) {
                super(rules, null);
                Intrinsics3.m34267g(rules, "rules");
            }
        }

        public /* synthetic */ c(Object obj, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj);
        }

        /* JADX INFO: renamed from: a */
        public final T m5815a() {
            return this.value;
        }

        /* JADX INFO: renamed from: I2.j$c$q */
        /* JADX INFO: compiled from: ApplySettingsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u001d\b\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0013\b\u0016\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\bR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\b¨\u0006\r"}, m34209d2 = {"LI2/j$c$q;", "LI2/j$c;", "Lcom/adguard/android/management/filtering/StealthModeLevel;", "initialLevel", "selectedLevel", "<init>", "(Lcom/adguard/android/management/filtering/StealthModeLevel;Lcom/adguard/android/management/filtering/StealthModeLevel;)V", "stealthModeLevel", "(Lcom/adguard/android/management/filtering/StealthModeLevel;)V", "b", "Lcom/adguard/android/management/filtering/StealthModeLevel;", "()Lcom/adguard/android/management/filtering/StealthModeLevel;", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class q extends c<StealthModeLevel> {

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public StealthModeLevel selectedLevel;

            public q(StealthModeLevel stealthModeLevel, StealthModeLevel stealthModeLevel2) {
                super(stealthModeLevel, null);
                this.selectedLevel = stealthModeLevel2;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final StealthModeLevel getSelectedLevel() {
                return this.selectedLevel;
            }

            /* JADX INFO: renamed from: c */
            public final void m5820c(StealthModeLevel stealthModeLevel) {
                this.selectedLevel = stealthModeLevel;
            }

            public q(StealthModeLevel stealthModeLevel) {
                this(stealthModeLevel, stealthModeLevel);
            }
        }

        public c(T t10) {
            this.value = t10;
        }
    }

    /* JADX INFO: renamed from: I2.j$d */
    /* JADX INFO: compiled from: ApplySettingsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/j$d;", "LI2/j$a;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class d implements a {

        /* JADX INFO: renamed from: a */
        public static final d f4827a = new d();
    }

    /* JADX INFO: renamed from: I2.j$e */
    /* JADX INFO: compiled from: ApplySettingsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/j$e;", "LI2/j$a;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class e implements a {

        /* JADX INFO: renamed from: a */
        public static final e f4828a = new e();
    }

    /* JADX INFO: renamed from: I2.j$f */
    /* JADX INFO: compiled from: ApplySettingsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR$\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0019\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010!\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010'\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010#\u001a\u0004\b\u001b\u0010$\"\u0004\b%\u0010&R$\u0010.\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u00106\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u0010>\u001a\u0004\u0018\u0001078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R$\u0010F\u001a\u0004\u0018\u00010?8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER$\u0010M\u001a\u0004\u0018\u00010G8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\b@\u0010J\"\u0004\bK\u0010LR$\u0010S\u001a\u0004\u0018\u00010N8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010O\u001a\u0004\b8\u0010P\"\u0004\bQ\u0010RR$\u0010Z\u001a\u0004\u0018\u00010T8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR$\u0010`\u001a\u0004\u0018\u00010[8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\\\u001a\u0004\bH\u0010]\"\u0004\b^\u0010_R$\u0010g\u001a\u0004\u0018\u00010a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR$\u0010m\u001a\u0004\u0018\u00010h8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010i\u001a\u0004\b\u000b\u0010j\"\u0004\bk\u0010lR$\u0010s\u001a\u0004\u0018\u00010n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010o\u001a\u0004\b\u0006\u0010p\"\u0004\bq\u0010rR$\u0010z\u001a\u0004\u0018\u00010t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\b\u0013\u0010w\"\u0004\bx\u0010yR%\u0010\u0080\u0001\u001a\u0004\u0018\u00010{8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010|\u001a\u0004\b0\u0010}\"\u0004\b~\u0010\u007fR*\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0081\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b2\u0010\u0082\u0001\u001a\u0005\bu\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001¨\u0006\u0087\u0001"}, m34209d2 = {"LI2/j$f;", "LI2/j$a;", "Lj/b;", "dataToApply", "<init>", "(Lj/b;)V", "a", "Lj/b;", "e", "()Lj/b;", "LI2/j$c$i;", "b", "LI2/j$c$i;", "k", "()LI2/j$c$i;", "C", "(LI2/j$c$i;)V", "license", "LI2/j$c$e;", "c", "LI2/j$c$e;", "f", "()LI2/j$c$e;", "x", "(LI2/j$c$e;)V", "defaultFilters", "LI2/j$c$k;", DateTokenConverter.CONVERTER_KEY, "LI2/j$c$k;", "m", "()LI2/j$c$k;", "E", "(LI2/j$c$k;)V", "resetDefaultFilters", "LI2/j$c$d;", "LI2/j$c$d;", "()LI2/j$c$d;", "w", "(LI2/j$c$d;)V", "customFilters", "LI2/j$c$j;", "LI2/j$c$j;", "l", "()LI2/j$c$j;", "D", "(LI2/j$c$j;)V", "resetCustomFilters", "LI2/j$c$r;", "g", "LI2/j$c$r;", "s", "()LI2/j$c$r;", "K", "(LI2/j$c$r;)V", "userRules", "LI2/j$c$n;", "h", "LI2/j$c$n;", "p", "()LI2/j$c$n;", "H", "(LI2/j$c$n;)V", "resetUserRules", "LI2/j$c$q;", IntegerTokenConverter.CONVERTER_KEY, "LI2/j$c$q;", "r", "()LI2/j$c$q;", "J", "(LI2/j$c$q;)V", "trackingProtectionLevel", "LI2/j$c$o;", "j", "LI2/j$c$o;", "()LI2/j$c$o;", "A", "(LI2/j$c$o;)V", "dnsServer", "LI2/j$c$g;", "LI2/j$c$g;", "()LI2/j$c$g;", "z", "(LI2/j$c$g;)V", "dnsFilters", "LI2/j$c$l;", "LI2/j$c$l;", "n", "()LI2/j$c$l;", "F", "(LI2/j$c$l;)V", "resetDnsFilters", "LI2/j$c$h;", "LI2/j$c$h;", "()LI2/j$c$h;", "B", "(LI2/j$c$h;)V", "dnsUserRules", "LI2/j$c$m;", "LI2/j$c$m;", "o", "()LI2/j$c$m;", "G", "(LI2/j$c$m;)V", "resetDnsUserRules", "LI2/j$c$b;", "LI2/j$c$b;", "()LI2/j$c$b;", "u", "(LI2/j$c$b;)V", "appsToDisableFiltering", "LI2/j$c$a;", "LI2/j$c$a;", "()LI2/j$c$a;", "t", "(LI2/j$c$a;)V", "allowlist", "LI2/j$c$c;", "q", "LI2/j$c$c;", "()LI2/j$c$c;", "v", "(LI2/j$c$c;)V", "browsingSecurity", "LI2/j$c$f;", "LI2/j$c$f;", "()LI2/j$c$f;", "y", "(LI2/j$c$f;)V", "disableYoutubePlayer", "LI2/j$c$p;", "LI2/j$c$p;", "()LI2/j$c$p;", "I", "(LI2/j$c$p;)V", "simplifiedUiMode", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class f implements a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final DataToApply dataToApply;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public c.i license;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public c.e defaultFilters;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public c.k resetDefaultFilters;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public c.d customFilters;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public c.j resetCustomFilters;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public c.r userRules;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public c.n resetUserRules;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public c.q trackingProtectionLevel;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public c.o dnsServer;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public c.g dnsFilters;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public c.l resetDnsFilters;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        public c.h dnsUserRules;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        public c.m resetDnsUserRules;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        public c.b appsToDisableFiltering;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        public c.a allowlist;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        public c.C10926c browsingSecurity;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata */
        public c.f disableYoutubePlayer;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata */
        public c.p simplifiedUiMode;

        public f(DataToApply dataToApply) {
            Intrinsics3.m34267g(dataToApply, "dataToApply");
            this.dataToApply = dataToApply;
        }

        /* JADX INFO: renamed from: A */
        public final void m5821A(c.o oVar) {
            this.dnsServer = oVar;
        }

        /* JADX INFO: renamed from: B */
        public final void m5822B(c.h hVar) {
            this.dnsUserRules = hVar;
        }

        /* JADX INFO: renamed from: C */
        public final void m5823C(c.i iVar) {
            this.license = iVar;
        }

        /* JADX INFO: renamed from: D */
        public final void m5824D(c.j jVar) {
            this.resetCustomFilters = jVar;
        }

        /* JADX INFO: renamed from: E */
        public final void m5825E(c.k kVar) {
            this.resetDefaultFilters = kVar;
        }

        /* JADX INFO: renamed from: F */
        public final void m5826F(c.l lVar) {
            this.resetDnsFilters = lVar;
        }

        /* JADX INFO: renamed from: G */
        public final void m5827G(c.m mVar) {
            this.resetDnsUserRules = mVar;
        }

        /* JADX INFO: renamed from: H */
        public final void m5828H(c.n nVar) {
            this.resetUserRules = nVar;
        }

        /* JADX INFO: renamed from: I */
        public final void m5829I(c.p pVar) {
            this.simplifiedUiMode = pVar;
        }

        /* JADX INFO: renamed from: J */
        public final void m5830J(c.q qVar) {
            this.trackingProtectionLevel = qVar;
        }

        /* JADX INFO: renamed from: K */
        public final void m5831K(c.r rVar) {
            this.userRules = rVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final c.a getAllowlist() {
            return this.allowlist;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final c.b getAppsToDisableFiltering() {
            return this.appsToDisableFiltering;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c.C10926c getBrowsingSecurity() {
            return this.browsingSecurity;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final c.d getCustomFilters() {
            return this.customFilters;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final DataToApply getDataToApply() {
            return this.dataToApply;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final c.e getDefaultFilters() {
            return this.defaultFilters;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final c.f getDisableYoutubePlayer() {
            return this.disableYoutubePlayer;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final c.g getDnsFilters() {
            return this.dnsFilters;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final c.o getDnsServer() {
            return this.dnsServer;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final c.h getDnsUserRules() {
            return this.dnsUserRules;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final c.i getLicense() {
            return this.license;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final c.j getResetCustomFilters() {
            return this.resetCustomFilters;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final c.k getResetDefaultFilters() {
            return this.resetDefaultFilters;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final c.l getResetDnsFilters() {
            return this.resetDnsFilters;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public final c.m getResetDnsUserRules() {
            return this.resetDnsUserRules;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public final c.n getResetUserRules() {
            return this.resetUserRules;
        }

        /* JADX INFO: renamed from: q, reason: from getter */
        public final c.p getSimplifiedUiMode() {
            return this.simplifiedUiMode;
        }

        /* JADX INFO: renamed from: r, reason: from getter */
        public final c.q getTrackingProtectionLevel() {
            return this.trackingProtectionLevel;
        }

        /* JADX INFO: renamed from: s, reason: from getter */
        public final c.r getUserRules() {
            return this.userRules;
        }

        /* JADX INFO: renamed from: t */
        public final void m5851t(c.a aVar) {
            this.allowlist = aVar;
        }

        /* JADX INFO: renamed from: u */
        public final void m5852u(c.b bVar) {
            this.appsToDisableFiltering = bVar;
        }

        /* JADX INFO: renamed from: v */
        public final void m5853v(c.C10926c c10926c) {
            this.browsingSecurity = c10926c;
        }

        /* JADX INFO: renamed from: w */
        public final void m5854w(c.d dVar) {
            this.customFilters = dVar;
        }

        /* JADX INFO: renamed from: x */
        public final void m5855x(c.e eVar) {
            this.defaultFilters = eVar;
        }

        /* JADX INFO: renamed from: y */
        public final void m5856y(c.f fVar) {
            this.disableYoutubePlayer = fVar;
        }

        /* JADX INFO: renamed from: z */
        public final void m5857z(c.g gVar) {
            this.dnsFilters = gVar;
        }
    }

    /* JADX INFO: renamed from: I2.j$g */
    /* JADX INFO: compiled from: ApplySettingsViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class g {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f4848a = new int[StealthModeLevel.values().length];
    }

    /* JADX INFO: renamed from: I2.j$h */
    /* JADX INFO: compiled from: ApplySettingsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DataToApply f4850i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ OptionalHolder<StealthModeLevel> f4851j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(DataToApply dataToApply, OptionalHolder<StealthModeLevel> optionalHolder) {
            super(0);
            this.f4850i = dataToApply;
            this.f4851j = optionalHolder;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ApplySettingsViewModel.this.m5805h(this.f4850i, this.f4851j);
        }
    }

    /* JADX INFO: renamed from: I2.j$i */
    /* JADX INFO: compiled from: ApplySettingsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f4852e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ApplySettingsViewModel f4853i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, ApplySettingsViewModel applySettingsViewModel) {
            super(0);
            this.f4852e = str;
            this.f4853i = applySettingsViewModel;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            String str = this.f4852e;
            if (str == null) {
                this.f4853i.m5809l().postValue(this.f4853i.configurationHolder.m1363a());
                return;
            }
            DataToApply dataToApplyM32921b = this.f4853i.applySettingsManager.m32921b(str);
            if (dataToApplyM32921b == null) {
                this.f4853i.m5809l().postValue(b.f4821a);
                return;
            }
            f fVar = new f(dataToApplyM32921b);
            ApplySettingsViewModel applySettingsViewModel = this.f4853i;
            applySettingsViewModel.m5810m(fVar, dataToApplyM32921b, applySettingsViewModel.dnsFilteringManager);
            if (this.f4853i.categories.isEmpty()) {
                this.f4853i.m5805h(dataToApplyM32921b, null);
            } else {
                this.f4853i.configurationHolder.m1367e(fVar);
                this.f4853i.m5809l().postValue(fVar);
            }
        }
    }

    /* JADX INFO: renamed from: I2.j$j */
    /* JADX INFO: compiled from: ApplySettingsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"<anonymous>", "", "T", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class j extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ c<T> f4855i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(c<T> cVar) {
            super(0);
            this.f4855i = cVar;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            Boolean bool = (Boolean) ApplySettingsViewModel.this.categories.get(this.f4855i);
            return bool == null ? Boolean.TRUE : bool;
        }
    }

    /* JADX INFO: renamed from: I2.j$k */
    /* JADX INFO: compiled from: ApplySettingsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LI2/j$c;", Action.KEY_ATTRIBUTE, "", "<anonymous parameter 1>", "a", "(LI2/j$c;Z)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements Function2<c<?>, Boolean, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final k f4856e = new k();

        public k() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final Boolean m5858a(c<?> key, boolean z9) {
            Intrinsics3.m34267g(key, "key");
            return Boolean.valueOf(key instanceof c.q);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Boolean mo40893invoke(c<?> cVar, Boolean bool) {
            return m5858a(cVar, bool.booleanValue());
        }
    }

    public ApplySettingsViewModel(ApplySettingsManager applySettingsManager, PlusManager plusManager, AppsProvider appsProvider, LocalizationManager localizationManager, DnsFilteringManager dnsFilteringManager, Threading threading) {
        Intrinsics3.m34267g(applySettingsManager, "applySettingsManager");
        Intrinsics3.m34267g(plusManager, "plusManager");
        Intrinsics3.m34267g(appsProvider, "appsProvider");
        Intrinsics3.m34267g(localizationManager, "localizationManager");
        Intrinsics3.m34267g(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics3.m34267g(threading, "threading");
        this.applySettingsManager = applySettingsManager;
        this.plusManager = plusManager;
        this.appsProvider = appsProvider;
        this.localizationManager = localizationManager;
        this.dnsFilteringManager = dnsFilteringManager;
        this.liveData = new RealTimeLiveData<>();
        this.singleThread = threading.mo34954b("apply-settings-vm");
        this.categories = new HashMap<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m5803o(ApplySettingsViewModel applySettingsViewModel, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        applySettingsViewModel.m5811n(str);
    }

    /* JADX INFO: renamed from: g */
    public final void m5804g(DataToApply dataToApply, OptionalHolder<StealthModeLevel> stealthModeLevelHolder) {
        Intrinsics3.m34267g(dataToApply, "dataToApply");
        this.singleThread.mo34931d(new h(dataToApply, stealthModeLevelHolder));
    }

    /* JADX INFO: renamed from: h */
    public final void m5805h(DataToApply dataToApply, OptionalHolder<StealthModeLevel> stealthModeLevelHolder) {
        m5814r(dataToApply, stealthModeLevelHolder);
        m5806i(dataToApply);
        this.applySettingsManager.m32920a(dataToApply);
        if (dataToApply.getPlusSettings().getLicenseKey() == null) {
            this.liveData.postValue(e.f4828a);
            return;
        }
        PlusState plusStateM7019a = PlusManager.b.m7019a(this.plusManager, null, null, 3, null);
        if ((plusStateM7019a instanceof PlusState.d) || (plusStateM7019a instanceof PlusState.CachedTrial) || (plusStateM7019a instanceof PlusState.ExpiredLicense) || (plusStateM7019a instanceof PlusState.Free) || (plusStateM7019a instanceof PlusState.t) || (plusStateM7019a instanceof PlusState.ExpiredTrial) || (plusStateM7019a instanceof PlusState.BlockedLicense) || (plusStateM7019a instanceof PlusState.BlockedTrial) || (plusStateM7019a instanceof PlusState.a) || (plusStateM7019a instanceof PlusState.Trial)) {
            this.liveData.postValue(d.f4827a);
        } else if ((plusStateM7019a instanceof PlusState.CachedPaid) || (plusStateM7019a instanceof PlusState.PaidLicense) || (plusStateM7019a instanceof PlusState.PastDueSubscription) || (plusStateM7019a instanceof PlusState.PaidSubscription)) {
            this.liveData.postValue(e.f4828a);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m5806i(DataToApply dataToApply) {
        for (Map.Entry<c<?>, Boolean> entry : this.categories.entrySet()) {
            c<?> key = entry.getKey();
            Boolean value = entry.getValue();
            boolean zBooleanValue = value.booleanValue();
            if (key instanceof c.i) {
                if (!zBooleanValue) {
                    dataToApply.getPlusSettings().m7046b(null);
                }
            } else if (key instanceof c.e) {
                if (!zBooleanValue) {
                    dataToApply.getFilteringSettings().m1523s(null);
                }
            } else if (key instanceof c.d) {
                if (!zBooleanValue) {
                    dataToApply.getFilteringSettings().m1519o(null);
                }
            } else if (key instanceof c.r) {
                if (!zBooleanValue) {
                    dataToApply.getFilteringSettings().m1526v(null);
                }
            } else if (key instanceof c.g) {
                if (!zBooleanValue) {
                    dataToApply.getDnsSettings().m40256f(null);
                }
            } else if (key instanceof c.h) {
                if (!zBooleanValue) {
                    dataToApply.getDnsSettings().m40260j(null);
                }
            } else if (key instanceof c.b) {
                if (!zBooleanValue) {
                    dataToApply.getFilteringSettings().m1517m(null);
                }
            } else if (key instanceof c.a) {
                if (!zBooleanValue) {
                    dataToApply.getFilteringSettings().m1516l(null);
                }
            } else if (key instanceof c.o) {
                if (!zBooleanValue) {
                    dataToApply.getDnsSettings().m40257g(null);
                }
            } else if (key instanceof c.k) {
                dataToApply.getFilteringSettings().m1521q(value);
            } else if (key instanceof c.j) {
                dataToApply.getFilteringSettings().m1520p(value);
            } else if (key instanceof c.n) {
                dataToApply.getFilteringSettings().m1522r(value);
            } else if (key instanceof c.l) {
                dataToApply.getDnsSettings().m40258h(value);
            } else if (key instanceof c.m) {
                dataToApply.getDnsSettings().m40259i(value);
            } else if (key instanceof c.q) {
                dataToApply.getFilteringSettings().m1525u(!zBooleanValue ? new OptionalHolder<>(null) : new OptionalHolder<>(((c.q) key).getSelectedLevel()));
            } else if (key instanceof c.C10926c) {
                dataToApply.getFilteringSettings().m1518n(value);
            } else if (key instanceof c.f) {
                dataToApply.getDistributionSettings().m39750i(value);
            } else if (key instanceof c.p) {
                dataToApply.getDistributionSettings().m39751j(value);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final List<String> m5807j(List<String> packageNames) {
        List<AppsProvider.d> listMo29372a = this.appsProvider.mo29372a(false);
        LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(Iterables2.m28635x(listMo29372a, 10)), 16));
        for (AppsProvider.d dVar : listMo29372a) {
            Tuples tuplesM27680a = Tuples3.m27680a(dVar.getPackageName(), dVar.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String());
            linkedHashMap.put(tuplesM27680a.m27666c(), tuplesM27680a.m27667d());
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = packageNames.iterator();
        while (it.hasNext()) {
            String str = (String) linkedHashMap.get((String) it.next());
            if (str != null) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: k */
    public final List<String> m5808k(Collection<? extends FilterWithMeta> filters) {
        String name;
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(filters, 10));
        for (FilterWithMeta filterWithMeta : filters) {
            LocalizationInfo localizationInfoMo37175P0 = this.localizationManager.mo37175P0(filterWithMeta.m37226b());
            if (localizationInfoMo37175P0 == null || (name = localizationInfoMo37175P0.getName()) == null) {
                name = filterWithMeta.getFilter().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String();
            }
            arrayList.add(name);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: l */
    public final RealTimeLiveData<a> m5809l() {
        return this.liveData;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0130  */
    /* JADX INFO: renamed from: m */
    public final void m5810m(f fVar, DataToApply dataToApply, DnsFilteringManager dnsFilteringManager) {
        c.i iVar;
        c.e eVar;
        c.k kVar;
        c.d dVar;
        c.j jVar;
        c.r rVar;
        c.n nVar;
        c.q qVar;
        c.o oVar;
        c.g gVar;
        c.l lVar;
        c.h hVar;
        c.m mVar;
        c.b bVar;
        c.a aVar;
        c.C10926c c10926c;
        c.f fVar2;
        String licenseKey = dataToApply.getPlusSettings().getLicenseKey();
        c.p pVar = null;
        if (licenseKey != null) {
            iVar = new c.i(licenseKey);
            this.categories.put(iVar, Boolean.TRUE);
        } else {
            iVar = null;
        }
        fVar.m5823C(iVar);
        Map<FilterWithMeta, Boolean> mapM1512h = dataToApply.getFilteringSettings().m1512h();
        if (mapM1512h != null) {
            eVar = new c.e(mapM1512h, m5808k(mapM1512h.keySet()));
            this.categories.put(eVar, Boolean.TRUE);
        } else {
            eVar = null;
        }
        fVar.m5855x(eVar);
        Boolean overridePresetFilters = dataToApply.getFilteringSettings().getOverridePresetFilters();
        if (overridePresetFilters != null) {
            kVar = new c.k(overridePresetFilters.booleanValue());
            this.categories.put(kVar, kVar.m5815a());
        } else {
            kVar = null;
        }
        fVar.m5825E(kVar);
        List<FilterInfo> listM1508d = dataToApply.getFilteringSettings().m1508d();
        if (listM1508d != null) {
            dVar = new c.d(listM1508d);
            this.categories.put(dVar, Boolean.TRUE);
        } else {
            dVar = null;
        }
        fVar.m5854w(dVar);
        Boolean overrideCustomFilters = dataToApply.getFilteringSettings().getOverrideCustomFilters();
        if (overrideCustomFilters != null) {
            jVar = new c.j(overrideCustomFilters.booleanValue());
            this.categories.put(jVar, jVar.m5815a());
        } else {
            jVar = null;
        }
        fVar.m5824D(jVar);
        List<String> listM1515k = dataToApply.getFilteringSettings().m1515k();
        if (listM1515k != null) {
            rVar = new c.r(listM1515k);
            this.categories.put(rVar, Boolean.TRUE);
        } else {
            rVar = null;
        }
        fVar.m5831K(rVar);
        Boolean overrideUserRules = dataToApply.getFilteringSettings().getOverrideUserRules();
        if (overrideUserRules != null) {
            nVar = new c.n(overrideUserRules.booleanValue());
            this.categories.put(nVar, nVar.m5815a());
        } else {
            nVar = null;
        }
        fVar.m5828H(nVar);
        OptionalHolder<StealthModeLevel> optionalHolderM1514j = dataToApply.getFilteringSettings().m1514j();
        if (optionalHolderM1514j != null) {
            StealthModeLevel stealthModeLevelM1363a = optionalHolderM1514j.m1363a();
            qVar = stealthModeLevelM1363a != null ? new c.q(stealthModeLevelM1363a) : new c.q(null);
            this.categories.put(qVar, Boolean.TRUE);
        } else {
            qVar = null;
        }
        fVar.m5830J(qVar);
        OptionalHolder<DnsServer> optionalHolderM40252b = dataToApply.getDnsSettings().m40252b();
        if (optionalHolderM40252b == null) {
            oVar = null;
        } else {
            DnsServer dnsServerM1363a = optionalHolderM40252b.m1363a();
            if (dnsServerM1363a != null) {
                DnsProvider dnsProviderMo40062P9 = dnsFilteringManager.mo40062P9(dnsServerM1363a);
                oVar = dnsProviderMo40062P9 != null ? new c.o(dnsServerM1363a, dnsProviderMo40062P9) : null;
            } else {
                oVar = new c.o(null, null);
            }
            if (oVar != null) {
                this.categories.put(oVar, Boolean.TRUE);
            } else {
                oVar = null;
            }
        }
        fVar.m5821A(oVar);
        List<DnsFilterInfo> listM40251a = dataToApply.getDnsSettings().m40251a();
        if (listM40251a != null) {
            gVar = new c.g(listM40251a);
            this.categories.put(gVar, Boolean.TRUE);
        } else {
            gVar = null;
        }
        fVar.m5857z(gVar);
        Boolean overrideDnsFilters = dataToApply.getDnsSettings().getOverrideDnsFilters();
        if (overrideDnsFilters != null) {
            lVar = new c.l(overrideDnsFilters.booleanValue());
            this.categories.put(lVar, lVar.m5815a());
        } else {
            lVar = null;
        }
        fVar.m5826F(lVar);
        List<String> listM40255e = dataToApply.getDnsSettings().m40255e();
        if (listM40255e != null) {
            hVar = new c.h(listM40255e);
            this.categories.put(hVar, Boolean.TRUE);
        } else {
            hVar = null;
        }
        fVar.m5822B(hVar);
        Boolean overrideUserRules2 = dataToApply.getDnsSettings().getOverrideUserRules();
        if (overrideUserRules2 != null) {
            mVar = new c.m(overrideUserRules2.booleanValue());
            this.categories.put(mVar, mVar.m5815a());
        } else {
            mVar = null;
        }
        fVar.m5827G(mVar);
        List<String> listM1506b = dataToApply.getFilteringSettings().m1506b();
        if (listM1506b != null) {
            bVar = new c.b(listM1506b, m5807j(listM1506b));
            this.categories.put(bVar, Boolean.TRUE);
        } else {
            bVar = null;
        }
        fVar.m5852u(bVar);
        String allowListRules = dataToApply.getFilteringSettings().getAllowListRules();
        if (allowListRules != null) {
            aVar = new c.a(allowListRules);
            this.categories.put(aVar, Boolean.TRUE);
        } else {
            aVar = null;
        }
        fVar.m5851t(aVar);
        Boolean browsingSecurityEnabled = dataToApply.getFilteringSettings().getBrowsingSecurityEnabled();
        if (browsingSecurityEnabled != null) {
            c10926c = new c.C10926c(browsingSecurityEnabled.booleanValue());
            this.categories.put(c10926c, c10926c.m5815a());
        } else {
            c10926c = null;
        }
        fVar.m5853v(c10926c);
        Boolean disableYoutubePlayer = dataToApply.getDistributionSettings().getDisableYoutubePlayer();
        if (disableYoutubePlayer != null) {
            fVar2 = new c.f(disableYoutubePlayer.booleanValue());
            this.categories.put(fVar2, fVar2.m5815a());
        } else {
            fVar2 = null;
        }
        fVar.m5856y(fVar2);
        Boolean simplifiedUiMode = dataToApply.getDistributionSettings().getSimplifiedUiMode();
        if (simplifiedUiMode != null) {
            pVar = new c.p(simplifiedUiMode.booleanValue());
            this.categories.put(pVar, pVar.m5815a());
        }
        fVar.m5829I(pVar);
    }

    /* JADX INFO: renamed from: n */
    public final void m5811n(String json) {
        this.singleThread.mo34931d(new i(json, this));
    }

    /* JADX INFO: renamed from: p */
    public final <T> boolean m5812p(c<T> setting) {
        Intrinsics3.m34267g(setting, "setting");
        return ((Boolean) WorkExecutor2.m34992a(this.singleThread, new j(setting)).m35048c()).booleanValue();
    }

    /* JADX INFO: renamed from: q */
    public final <T> void m5813q(c<T> setting, boolean checked) {
        Intrinsics3.m34267g(setting, "setting");
        this.categories.put(setting, Boolean.valueOf(checked));
    }

    /* JADX INFO: renamed from: r */
    public final void m5814r(DataToApply dataToApply, OptionalHolder<StealthModeLevel> stealthModeLevelHolder) {
        if (stealthModeLevelHolder == null) {
            return;
        }
        StealthModeLevel stealthModeLevelM1363a = stealthModeLevelHolder.m1363a();
        if (stealthModeLevelM1363a == null || g.f4848a[stealthModeLevelM1363a.ordinal()] == -1) {
            dataToApply.getFilteringSettings().m1524t(Boolean.FALSE);
        } else {
            dataToApply.getFilteringSettings().m1524t(Boolean.TRUE);
        }
        Map.Entry entryM39827a = MapExtensions.m39827a(this.categories, k.f4856e);
        if (entryM39827a != null) {
            Object key = entryM39827a.getKey();
            Intrinsics3.m34265e(key, "null cannot be cast to non-null type com.adguard.android.ui.viewmodel.ApplySettingsViewModel.Setting.TrackingProtectionLevel");
            ((c.q) key).m5820c(stealthModeLevelM1363a);
            this.categories.put((c<?>) entryM39827a.getKey(), Boolean.TRUE);
        }
    }
}
