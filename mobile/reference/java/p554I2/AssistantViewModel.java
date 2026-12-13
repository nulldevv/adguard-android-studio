package p554I2;

import android.graphics.drawable.Drawable;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import com.fasterxml.jackson.core.JsonLocation;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import p026C5.OptionalHolder;
import p032D1.Links;
import p060G.FilteringLogEvents;
import p060G.FilteringLogManager;
import p066G5.C0661e;
import p066G5.NetworkerCommonPart;
import p070H.AbstractC0712w;
import p094J3.EventsManager;
import p100K.IconsProvider;
import p126M5.TelemetryViewModel;
import p139N8.Strings2;
import p139N8._Strings;
import p223W2.AppsAndCompaniesStatisticsAssistant;
import p288c1.StatisticsManager;
import p308d3.ResourceType;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p334f7._Collections;
import p343g5.RealTimeLiveData;
import p348h.AppsProvider;
import p348h.ManagedAppsProvider;
import p374j3.CacheBox;
import p374j3.CacheExpire;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p458r.BrowsersManager;
import p482t1.Company;
import p488t7.InterfaceC10177a;
import p528x3.CharSequenceExtensions3;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: I2.m, reason: use source file name */
/* JADX INFO: compiled from: AssistantViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0004\u0086\u0001SUBO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJE\u0010'\u001a\u00020&2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00162\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00160\u001d2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b'\u0010(JG\u0010/\u001a\u00020&2\u0006\u0010)\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\"2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u001f2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00160\u001d2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0004\b/\u00100J%\u00102\u001a\u0010\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00182\u0006\u0010)\u001a\u00020\u0016H\u0002¢\u0006\u0004\b2\u0010\u001bJ/\u00104\u001a\u00020&*\u0002032\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u001f2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00160\u001dH\u0002¢\u0006\u0004\b4\u00105J/\u00107\u001a\u00020&*\u0002062\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u001f2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00160\u001dH\u0002¢\u0006\u0004\b7\u00108J/\u0010:\u001a\u00020&*\u0002092\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u001f2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00160\u001dH\u0002¢\u0006\u0004\b:\u0010;J/\u0010=\u001a\u00020&*\u00020<2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u001f2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00160\u001dH\u0002¢\u0006\u0004\b=\u0010>JK\u0010@\u001a\u00020&*\u00020?2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u001f2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00160\u001d2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00160\u001dH\u0002¢\u0006\u0004\b@\u0010AJ/\u0010C\u001a\u00020&*\u00020B2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u001f2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00160\u001dH\u0002¢\u0006\u0004\bC\u0010DJ\r\u0010E\u001a\u00020&¢\u0006\u0004\bE\u0010FJ5\u0010L\u001a\u00020&2\u0006\u0010G\u001a\u00020\u00162\b\u0010H\u001a\u0004\u0018\u00010\u00192\u0014\u0010K\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010J\u0012\u0004\u0012\u00020&0I¢\u0006\u0004\bL\u0010MJ\u0015\u0010N\u001a\u00020&2\u0006\u0010\u001c\u001a\u00020\u0016¢\u0006\u0004\bN\u0010OJ\u0015\u0010P\u001a\u00020&2\u0006\u0010\u001c\u001a\u00020\u0016¢\u0006\u0004\bP\u0010OJ\u0015\u0010Q\u001a\u00020$2\u0006\u0010\u001c\u001a\u00020\u0016¢\u0006\u0004\bQ\u0010RR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u001d\u0010g\u001a\b\u0012\u0004\u0012\u00020b0a8\u0006¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR$\u0010n\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR$\u0010u\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\u001a\u0010y\u001a\b\u0012\u0004\u0012\u00020b0v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010xR\u0014\u0010}\u001a\u00020z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010|R4\u0010\u0081\u0001\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u00160\u00180\u007f0~8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b/\u0010\u0080\u0001R\u0018\u0010\u0085\u0001\u001a\u00030\u0082\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001¨\u0006\u0087\u0001"}, m34209d2 = {"LI2/m;", "LM5/a;", "LG/n;", "filteringLogManager", "Lh/d;", "appsProvider", "LK/a;", "iconsProvider", "LD1/h;", "links", "Lr/a;", "browsersManager", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "Lc1/n;", "statisticsManager", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(LG/n;Lh/d;LK/a;LD1/h;Lr/a;Lcom/adguard/android/management/filtering/a;Lc1/n;LJ3/t;Lm3/N;)V", "", "serverAddress", "Le7/n;", "Lt1/c;", "r", "(Ljava/lang/String;)Le7/n;", "domain", "", "addedWebsites", "", "LI2/m$c;", "websites", "", "creationTime", "", "blocked", "Le7/E;", "q", "(Ljava/lang/String;Ljava/util/Set;Ljava/util/List;JZ)V", "packageName", "LI2/m$a;", "apps", "addedApps", "LH/w;", "firewallBlockingStrategy", "n", "(Ljava/lang/String;JLjava/util/List;Ljava/util/Set;LH/w;)V", "", "s", "LG/h$c;", "w", "(LG/h$c;Ljava/util/List;Ljava/util/Set;)V", "LG/h$d;", "x", "(LG/h$d;Ljava/util/List;Ljava/util/Set;)V", "LG/h$f;", "y", "(LG/h$f;Ljava/util/List;Ljava/util/Set;)V", "LG/h$h;", "z", "(LG/h$h;Ljava/util/List;Ljava/util/Set;)V", "LG/h$o;", "A", "(LG/h$o;Ljava/util/List;Ljava/util/Set;Ljava/util/List;Ljava/util/Set;)V", "LG/h$s;", "B", "(LG/h$s;Ljava/util/List;Ljava/util/Set;)V", "D", "()V", "normalizedDomain", "company", "Lkotlin/Function1;", "Landroid/graphics/drawable/Drawable;", "block", "E", "(Ljava/lang/String;Lt1/c;Lkotlin/jvm/functions/Function1;)V", "p", "(Ljava/lang/String;)V", "F", "C", "(Ljava/lang/String;)Z", "b", "LG/n;", "c", "Lh/d;", DateTokenConverter.CONVERTER_KEY, "LK/a;", "e", "LD1/h;", "f", "Lr/a;", "g", "Lcom/adguard/android/management/filtering/a;", "h", "Lc1/n;", "Lg5/l;", "LI2/m$b;", IntegerTokenConverter.CONVERTER_KEY, "Lg5/l;", "t", "()Lg5/l;", "liveData", "j", "LI2/m$a;", "u", "()LI2/m$a;", "G", "(LI2/m$a;)V", "selectedApp", "k", "LI2/m$c;", "v", "()LI2/m$c;", "H", "(LI2/m$c;)V", "selectedWebsite", "LC5/b;", "l", "LC5/b;", "configurationHolder", "Lm3/L;", "m", "Lm3/L;", "singleThread", "Lj3/a;", "", "Lj3/a;", "appNames", "LW2/c;", "o", "LW2/c;", "assistant", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AssistantViewModel extends TelemetryViewModel {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final FilteringLogManager filteringLogManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final AppsProvider appsProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final IconsProvider iconsProvider;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final BrowsersManager browsersManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final StatisticsManager statisticsManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final RealTimeLiveData<b> liveData;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public App selectedApp;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Website selectedWebsite;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final OptionalHolder<b> configurationHolder;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final CacheBox<Map<String, Tuples<Integer, String>>> appNames;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final AppsAndCompaniesStatisticsAssistant assistant;

    /* JADX INFO: renamed from: I2.m$a, reason: from toString */
    /* JADX INFO: compiled from: AssistantViewModel.kt */
    @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0015\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001e\u001a\u0004\b\u0018\u0010\u001f¨\u0006 "}, m34209d2 = {"LI2/m$a;", "", "", "packageName", "", "uid", "appName", "", "time", "LH/w;", "firewallBlockingStrategy", "<init>", "(Ljava/lang/String;ILjava/lang/String;JLH/w;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", "I", "e", DateTokenConverter.CONVERTER_KEY, "J", "()J", "LH/w;", "()LH/w;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class App {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String packageName;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final int uid;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String appName;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final long time;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final AbstractC0712w firewallBlockingStrategy;

        public App(String packageName, int i10, String appName, long j10, AbstractC0712w abstractC0712w) {
            Intrinsics3.m34267g(packageName, "packageName");
            Intrinsics3.m34267g(appName, "appName");
            this.packageName = packageName;
            this.uid = i10;
            this.appName = appName;
            this.time = j10;
            this.firewallBlockingStrategy = abstractC0712w;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAppName() {
            return this.appName;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final AbstractC0712w getFirewallBlockingStrategy() {
            return this.firewallBlockingStrategy;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final long getTime() {
            return this.time;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getUid() {
            return this.uid;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof App)) {
                return false;
            }
            App app = (App) other;
            return Intrinsics3.m34262b(this.packageName, app.packageName) && this.uid == app.uid && Intrinsics3.m34262b(this.appName, app.appName) && this.time == app.time && Intrinsics3.m34262b(this.firewallBlockingStrategy, app.firewallBlockingStrategy);
        }

        public int hashCode() {
            int iHashCode = ((((((this.packageName.hashCode() * 31) + Integer.hashCode(this.uid)) * 31) + this.appName.hashCode()) * 31) + Long.hashCode(this.time)) * 31;
            AbstractC0712w abstractC0712w = this.firewallBlockingStrategy;
            return iHashCode + (abstractC0712w == null ? 0 : abstractC0712w.hashCode());
        }

        public String toString() {
            return "App(packageName=" + this.packageName + ", uid=" + this.uid + ", appName=" + this.appName + ", time=" + this.time + ", firewallBlockingStrategy=" + this.firewallBlockingStrategy + ")";
        }
    }

    /* JADX INFO: renamed from: I2.m$b */
    /* JADX INFO: compiled from: AssistantViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\n\u001a\u0004\b\f\u0010\u000b¨\u0006\r"}, m34209d2 = {"LI2/m$b;", "", "", "LI2/m$a;", "apps", "LI2/m$c;", "websites", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final List<App> apps;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final List<Website> websites;

        public b(List<App> apps, List<Website> websites) {
            Intrinsics3.m34267g(apps, "apps");
            Intrinsics3.m34267g(websites, "websites");
            this.apps = apps;
            this.websites = websites;
        }

        /* JADX INFO: renamed from: a */
        public final List<App> m6000a() {
            return this.apps;
        }

        /* JADX INFO: renamed from: b */
        public final List<Website> m6001b() {
            return this.websites;
        }
    }

    /* JADX INFO: renamed from: I2.m$c, reason: from toString */
    /* JADX INFO: compiled from: AssistantViewModel.kt */
    @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b\u0018\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b\u0015\u0010 ¨\u0006!"}, m34209d2 = {"LI2/m$c;", "", "", "domain", "normalizedDomain", "Lt1/c;", "company", "", "time", "", "blocked", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lt1/c;JZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", DateTokenConverter.CONVERTER_KEY, "Lt1/c;", "()Lt1/c;", "J", "e", "()J", "Z", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Website {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String domain;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String normalizedDomain;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final Company company;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final long time;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean blocked;

        public Website(String domain, String normalizedDomain, Company company, long j10, boolean z9) {
            Intrinsics3.m34267g(domain, "domain");
            Intrinsics3.m34267g(normalizedDomain, "normalizedDomain");
            this.domain = domain;
            this.normalizedDomain = normalizedDomain;
            this.company = company;
            this.time = j10;
            this.blocked = z9;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getBlocked() {
            return this.blocked;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Company getCompany() {
            return this.company;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getDomain() {
            return this.domain;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getNormalizedDomain() {
            return this.normalizedDomain;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final long getTime() {
            return this.time;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Website)) {
                return false;
            }
            Website website = (Website) other;
            return Intrinsics3.m34262b(this.domain, website.domain) && Intrinsics3.m34262b(this.normalizedDomain, website.normalizedDomain) && Intrinsics3.m34262b(this.company, website.company) && this.time == website.time && this.blocked == website.blocked;
        }

        public int hashCode() {
            int iHashCode = ((this.domain.hashCode() * 31) + this.normalizedDomain.hashCode()) * 31;
            Company company = this.company;
            return ((((iHashCode + (company == null ? 0 : company.hashCode())) * 31) + Long.hashCode(this.time)) * 31) + Boolean.hashCode(this.blocked);
        }

        public String toString() {
            return "Website(domain=" + this.domain + ", normalizedDomain=" + this.normalizedDomain + ", company=" + this.company + ", time=" + this.time + ", blocked=" + this.blocked + ")";
        }
    }

    /* JADX INFO: renamed from: I2.m$d */
    /* JADX INFO: compiled from: AssistantViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0006\u001a\u001c\u0012\u0004\u0012\u00020\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0002\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "Le7/n;", "", "invoke", "()Ljava/util/Map;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Map<String, ? extends Tuples<? extends Integer, ? extends String>>> {
        public d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final Map<String, ? extends Tuples<? extends Integer, ? extends String>> invoke() {
            List<AppsProvider.d> listM29432a = ManagedAppsProvider.a.m29432a(AssistantViewModel.this.appsProvider, false, 1, null);
            LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(Iterables2.m28635x(listM29432a, 10)), 16));
            for (AppsProvider.d dVar : listM29432a) {
                Tuples tuplesM27680a = Tuples3.m27680a(dVar.getPackageName(), Tuples3.m27680a(Integer.valueOf(dVar.getUid()), dVar.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String()));
                linkedHashMap.put(tuplesM27680a.m27666c(), tuplesM27680a.m27667d());
            }
            return linkedHashMap;
        }
    }

    /* JADX INFO: renamed from: I2.m$e */
    /* JADX INFO: compiled from: AssistantViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {
        public e() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            b bVar = (b) AssistantViewModel.this.configurationHolder.m1363a();
            if (bVar != null) {
                AssistantViewModel.this.m5988t().postValue(bVar);
                return;
            }
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            List<Tuples<Long, FilteringLogEvents>> listM3598ic = AssistantViewModel.this.filteringLogManager.m3598ic();
            ArrayList arrayList3 = new ArrayList(Iterables2.m28635x(listM3598ic, 10));
            Iterator<T> it = listM3598ic.iterator();
            while (it.hasNext()) {
                arrayList3.add((FilteringLogEvents) ((Tuples) it.next()).m27667d());
            }
            List<FilteringLogEvents> listM28187U0 = _Collections.m28187U0(arrayList3, JsonLocation.MAX_CONTENT_SNIPPET);
            AssistantViewModel assistantViewModel = AssistantViewModel.this;
            for (FilteringLogEvents filteringLogEvents : listM28187U0) {
                if (filteringLogEvents instanceof FilteringLogEvents.BlockedByFirewallRequest) {
                    assistantViewModel.m5991w((FilteringLogEvents.BlockedByFirewallRequest) filteringLogEvents, arrayList, hashSet);
                } else if (filteringLogEvents instanceof FilteringLogEvents.BlockedByNetworkRuleRequest) {
                    assistantViewModel.m5992x((FilteringLogEvents.BlockedByNetworkRuleRequest) filteringLogEvents, arrayList, hashSet);
                } else if (filteringLogEvents instanceof FilteringLogEvents.BlockedGQuicRequest) {
                    assistantViewModel.m5993y((FilteringLogEvents.BlockedGQuicRequest) filteringLogEvents, arrayList, hashSet);
                } else if (filteringLogEvents instanceof FilteringLogEvents.BypassedRequest) {
                    assistantViewModel.m5994z((FilteringLogEvents.BypassedRequest) filteringLogEvents, arrayList, hashSet);
                } else if (filteringLogEvents instanceof FilteringLogEvents.WhitelistedByNetworkRuleRequest) {
                    assistantViewModel.m5977B((FilteringLogEvents.WhitelistedByNetworkRuleRequest) filteringLogEvents, arrayList, hashSet);
                } else if (filteringLogEvents instanceof FilteringLogEvents.o) {
                    assistantViewModel.m5976A((FilteringLogEvents.o) filteringLogEvents, arrayList, hashSet, arrayList2, hashSet2);
                } else if (!(filteringLogEvents instanceof FilteringLogEvents.k) && !(filteringLogEvents instanceof FilteringLogEvents.ModifiedCookie)) {
                    boolean z9 = filteringLogEvents instanceof FilteringLogEvents.RemovedHtmlElement;
                }
            }
            RealTimeLiveData<b> realTimeLiveDataM5988t = AssistantViewModel.this.m5988t();
            b bVar2 = new b(arrayList, arrayList2);
            AssistantViewModel.this.configurationHolder.m1367e(bVar2);
            realTimeLiveDataM5988t.postValue(bVar2);
        }
    }

    /* JADX INFO: renamed from: I2.m$f */
    /* JADX INFO: compiled from: AssistantViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Company f4983e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AssistantViewModel f4984i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f4985j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Function1<Drawable, Unit> f4986k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(Company company, AssistantViewModel assistantViewModel, String str, Function1<? super Drawable, Unit> function1) {
            super(0);
            this.f4983e = company;
            this.f4984i = assistantViewModel;
            this.f4985j = str;
            this.f4986k = function1;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            String name;
            Company company = this.f4983e;
            if (company == null || (name = company.getName()) == null) {
                this.f4984i.iconsProvider.m7005f(this.f4985j, null, this.f4986k);
                return;
            }
            AssistantViewModel assistantViewModel = this.f4984i;
            assistantViewModel.iconsProvider.m7005f(name, assistantViewModel.assistant.m12866g(this.f4985j), this.f4986k);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AssistantViewModel(FilteringLogManager filteringLogManager, AppsProvider appsProvider, IconsProvider iconsProvider, Links links, BrowsersManager browsersManager, FilteringManager filteringManager, StatisticsManager statisticsManager, EventsManager eventsManager, Threading threading) {
        super(eventsManager);
        Intrinsics3.m34267g(filteringLogManager, "filteringLogManager");
        Intrinsics3.m34267g(appsProvider, "appsProvider");
        Intrinsics3.m34267g(iconsProvider, "iconsProvider");
        Intrinsics3.m34267g(links, "links");
        Intrinsics3.m34267g(browsersManager, "browsersManager");
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(statisticsManager, "statisticsManager");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.filteringLogManager = filteringLogManager;
        this.appsProvider = appsProvider;
        this.iconsProvider = iconsProvider;
        this.links = links;
        this.browsersManager = browsersManager;
        this.filteringManager = filteringManager;
        this.statisticsManager = statisticsManager;
        this.liveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo34954b("assistant-vm");
        this.appNames = new CacheBox<>(CacheExpire.b.f36033b, false, false, new d(), 6, null);
        this.assistant = new AppsAndCompaniesStatisticsAssistant(links.mo1619I(), statisticsManager.m16126G());
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m5974o(AssistantViewModel assistantViewModel, String str, long j10, List list, Set set, AbstractC0712w abstractC0712w, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            abstractC0712w = null;
        }
        assistantViewModel.m5984n(str, j10, list, set, abstractC0712w);
    }

    /* JADX INFO: renamed from: r */
    private final Tuples<String, Company> m5975r(String serverAddress) {
        Character chM8829l1 = _Strings.m8829l1(serverAddress);
        if (chM8829l1 != null && chM8829l1.charValue() == '.') {
            serverAddress = _Strings.m8826i1(serverAddress, 1);
        }
        List listM9001C0 = Strings2.m9001C0(serverAddress, new char[]{CoreConstants.DOT}, false, 0, 6, null);
        ArrayList<String> arrayList = new ArrayList();
        if (!listM9001C0.isEmpty()) {
            ListIterator listIterator = listM9001C0.listIterator(listM9001C0.size());
            while (listIterator.hasPrevious()) {
                String str = (String) listIterator.previous();
                String str2 = (String) _Collections.m28216n0(arrayList);
                if (str2 != null) {
                    arrayList.add(0, str + "." + str2);
                } else {
                    arrayList.add(str);
                }
            }
        }
        for (String str3 : arrayList) {
            Company company = this.statisticsManager.m16126G().get(str3);
            if (company != null) {
                return Tuples3.m27680a(str3, company);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: A */
    public final void m5976A(FilteringLogEvents.o oVar, List<App> list, Set<String> set, List<Website> list2, Set<String> set2) {
        m5974o(this, oVar.getRequest().getPackageName(), oVar.getRequest().getCreationTime(), list, set, null, 16, null);
        EnumSet<ResourceType> enumSetM3641t = oVar.getRequest().m3641t();
        if (!this.browsersManager.m37695a(oVar.getRequest().getPackageName()) || enumSetM3641t == null) {
            return;
        }
        if (enumSetM3641t.contains(ResourceType.DOCUMENT) || enumSetM3641t.contains(ResourceType.SUBDOCUMENT)) {
            m5986q(oVar.getRequest().getDomain(), set2, list2, oVar.getRequest().getCreationTime(), oVar instanceof FilteringLogEvents.BlockedProxyRequest);
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m5977B(FilteringLogEvents.WhitelistedByNetworkRuleRequest whitelistedByNetworkRuleRequest, List<App> list, Set<String> set) {
        m5974o(this, whitelistedByNetworkRuleRequest.getPackageName(), whitelistedByNetworkRuleRequest.getCreationTime(), list, set, null, 16, null);
    }

    /* JADX INFO: renamed from: C */
    public final boolean m5978C(String domain) {
        Intrinsics3.m34267g(domain, "domain");
        return _Collections.m28190X0(_Collections.m28170D0(Strings2.m9002D0(this.filteringManager.mo16471D8(), new String[]{"\n"}, false, 0, 6, null), _Collections.m28202d1(Strings2.m9002D0(this.filteringManager.mo16591x3(), new String[]{"\n"}, false, 0, 6, null)))).contains(domain);
    }

    /* JADX INFO: renamed from: D */
    public final void m5979D() {
        this.singleThread.mo34931d(new e());
    }

    /* JADX INFO: renamed from: E */
    public final void m5980E(String normalizedDomain, Company company, Function1<? super Drawable, Unit> block) {
        Intrinsics3.m34267g(normalizedDomain, "normalizedDomain");
        Intrinsics3.m34267g(block, "block");
        this.singleThread.mo34931d(new f(company, this, normalizedDomain, block));
    }

    /* JADX INFO: renamed from: F */
    public final void m5981F(String domain) {
        Intrinsics3.m34267g(domain, "domain");
        FilteringManager filteringManager = this.filteringManager;
        filteringManager.mo16586v9(_Collections.m28223u0(_Collections.m28171E0(Strings2.m9002D0(filteringManager.mo16471D8(), new String[]{"\n"}, false, 0, 6, null), domain), "\n", null, null, 0, null, null, 62, null));
        List listM39811e = CharSequenceExtensions3.m39811e(this.filteringManager.mo16591x3(), "\n", false, 2, null);
        if (_Collections.m28190X0(listM39811e).contains(domain)) {
            this.filteringManager.mo16502R1(_Collections.m28223u0(_Collections.m28171E0(listM39811e, domain), "\n", null, null, 0, null, null, 62, null));
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m5982G(App app) {
        this.selectedApp = app;
    }

    /* JADX INFO: renamed from: H */
    public final void m5983H(Website website) {
        this.selectedWebsite = website;
    }

    /* JADX INFO: renamed from: n */
    public final void m5984n(String packageName, long creationTime, List<App> apps, Set<String> addedApps, AbstractC0712w firewallBlockingStrategy) {
        Tuples<Integer, String> tuplesM5987s = m5987s(packageName);
        if (tuplesM5987s != null && addedApps.add(packageName)) {
            apps.add(new App(packageName, tuplesM5987s.m27666c().intValue(), tuplesM5987s.m27667d(), creationTime, firewallBlockingStrategy));
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m5985p(String domain) {
        Intrinsics3.m34267g(domain, "domain");
        List listM39811e = CharSequenceExtensions3.m39811e(this.filteringManager.mo16591x3(), "\n", false, 2, null);
        if (_Collections.m28190X0(listM39811e).contains(domain)) {
            this.filteringManager.mo16502R1(_Collections.m28223u0(_Collections.m28171E0(listM39811e, domain), "\n", null, null, 0, null, null, 62, null));
        } else {
            FilteringManager filteringManager = this.filteringManager;
            filteringManager.mo16586v9(_Collections.m28223u0(_Collections.m28175I0(CharSequenceExtensions3.m39811e(filteringManager.mo16471D8(), "\n", false, 2, null), domain), "\n", null, null, 0, null, null, 62, null));
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m5986q(String domain, Set<String> addedWebsites, List<Website> websites, long creationTime, boolean blocked) {
        if (domain == null || NetworkerCommonPart.m3784d(C0661e.f2609n, domain, false, 2, null) || !addedWebsites.add(domain)) {
            return;
        }
        Tuples<String, Company> tuplesM5975r = m5975r(domain);
        websites.add(tuplesM5975r != null ? new Website(domain, tuplesM5975r.m27664a(), tuplesM5975r.m27665b(), creationTime, blocked) : new Website(domain, domain, null, creationTime, blocked));
    }

    /* JADX INFO: renamed from: s */
    public final Tuples<Integer, String> m5987s(String packageName) {
        Map<String, Tuples<Integer, String>> mapM33053b = this.appNames.m33053b();
        if (mapM33053b != null) {
            return mapM33053b.get(packageName);
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    public final RealTimeLiveData<b> m5988t() {
        return this.liveData;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final App getSelectedApp() {
        return this.selectedApp;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final Website getSelectedWebsite() {
        return this.selectedWebsite;
    }

    /* JADX INFO: renamed from: w */
    public final void m5991w(FilteringLogEvents.BlockedByFirewallRequest blockedByFirewallRequest, List<App> list, Set<String> set) {
        m5984n(blockedByFirewallRequest.getPackageName(), blockedByFirewallRequest.getCreationTime(), list, set, blockedByFirewallRequest.getFirewallBlockingStrategy());
    }

    /* JADX INFO: renamed from: x */
    public final void m5992x(FilteringLogEvents.BlockedByNetworkRuleRequest blockedByNetworkRuleRequest, List<App> list, Set<String> set) {
        m5974o(this, blockedByNetworkRuleRequest.getPackageName(), blockedByNetworkRuleRequest.getCreationTime(), list, set, null, 16, null);
    }

    /* JADX INFO: renamed from: y */
    public final void m5993y(FilteringLogEvents.BlockedGQuicRequest blockedGQuicRequest, List<App> list, Set<String> set) {
        m5974o(this, blockedGQuicRequest.getPackageName(), blockedGQuicRequest.getCreationTime(), list, set, null, 16, null);
    }

    /* JADX INFO: renamed from: z */
    public final void m5994z(FilteringLogEvents.BypassedRequest bypassedRequest, List<App> list, Set<String> set) {
        m5974o(this, bypassedRequest.getPackageName(), bypassedRequest.getCreationTime(), list, set, null, 16, null);
    }
}
