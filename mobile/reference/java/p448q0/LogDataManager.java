package p448q0;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.corelibs.CoreLibs;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import io.sentry.instrumentation.file.SentryFileWriter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p016B5.FileType;
import p032D1.Configurations;
import p054F3.ConnectivityManager;
import p090J.CertificateInfo;
import p090J.CertificateState;
import p090J.HttpsFilteringManager;
import p090J.HttpsFilteringState;
import p106K5.MarkdownBuilder;
import p110L.Category;
import p110L.StorageImpExManager;
import p234X3.JsonSerializer2;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.Sets2;
import p334f7._Arrays;
import p334f7._Collections;
import p343g5.FileValidator;
import p348h.AppsProvider;
import p348h.LoggerConfigurator2;
import p348h.PcapManager;
import p367i7.Comparisons;
import p371j0.CollectRequisiteExportResult;
import p371j0.ExportState;
import p371j0.RequisiteForExport;
import p397l4.InterfaceC9494c;
import p397l4.InterfaceC9496e;
import p407m3.Bus;
import p407m3.Bus2;
import p407m3.Threading;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p452q4.InterfaceC9980a;
import p455q7.Closeable;
import p455q7.Utils4;
import p463r4.AndroidZipper;
import p463r4.AndroidZipperFactory;
import p463r4.ZipCompression;
import p463r4.Zippable;
import p488t7.InterfaceC10177a;
import p517w3.PrivateDnsConflictManager;
import p528x3.CharSequenceExtensions3;
import p530x5.Threader;
import p534y.DnsFilteringManager;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: q0.a, reason: use source file name */
/* JADX INFO: compiled from: LogDataManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 H2\u00020\u0001:\u000e[_ac?>5<.,k91FB\u0087\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J1\u0010,\u001a\u00020+2\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010'\u001a\u0004\u0018\u00010&2\u000e\b\u0002\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(¢\u0006\u0004\b,\u0010-J!\u0010.\u001a\u00020+2\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\b.\u0010/J\r\u00101\u001a\u000200¢\u0006\u0004\b1\u00102J3\u00105\u001a\u0004\u0018\u0001042\b\u0010%\u001a\u0004\u0018\u00010$2\b\b\u0002\u00103\u001a\u0002002\u000e\b\u0002\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(¢\u0006\u0004\b5\u00106J;\u00109\u001a\u00020+2\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010'\u001a\u00020&2\n\b\u0002\u00108\u001a\u0004\u0018\u0001072\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(H\u0002¢\u0006\u0004\b9\u0010:J-\u0010<\u001a\u00020+2\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010'\u001a\u00020&2\n\b\u0002\u00108\u001a\u0004\u0018\u00010;H\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u000200H\u0002¢\u0006\u0004\b>\u00102J\u000f\u0010?\u001a\u000200H\u0002¢\u0006\u0004\b?\u00102J!\u0010C\u001a\u0004\u0018\u0001042\u0006\u0010A\u001a\u00020@2\u0006\u0010B\u001a\u000204H\u0002¢\u0006\u0004\bC\u0010DJ\u0013\u0010F\u001a\u00020E*\u00020EH\u0002¢\u0006\u0004\bF\u0010GJ\u0013\u0010H\u001a\u00020E*\u00020EH\u0002¢\u0006\u0004\bH\u0010GJ/\u0010L\u001a\u00020E*\u00020E2\u0006\u0010I\u001a\u0002002\u0012\u0010K\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002000JH\u0002¢\u0006\u0004\bL\u0010MJ\u0013\u0010N\u001a\u00020E*\u00020EH\u0002¢\u0006\u0004\bN\u0010GJ\u0013\u0010P\u001a\u000200*\u00020OH\u0002¢\u0006\u0004\bP\u0010QJ\u001f\u0010T\u001a\b\u0012\u0004\u0012\u00020S0R*\b\u0012\u0004\u0012\u00020)0(H\u0002¢\u0006\u0004\bT\u0010UJ\u0013\u0010W\u001a\u000200*\u00020VH\u0002¢\u0006\u0004\bW\u0010XR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010eR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010fR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010gR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010hR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010iR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010jR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010mR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010nR\u0014\u0010q\u001a\u00020o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010p¨\u0006r"}, m34209d2 = {"Lq0/a;", "", "Lq0/b;", "sections", "LL/q;", "impExManager", "Lh/m;", "pcapManager", "LD1/a;", "configurations", "LF3/e;", "connectivityManager", "Lw3/f;", "privateDnsConflictManager", "Ly/c;", "dnsFilteringManager", "LJ/i;", "httpsFilteringManager", "Lh/d;", "appsProvider", "Lh/k;", "loggerConfigurator", "Lq4/a;", "fsAdapter", "Lm3/e;", "bus", "Lr4/b;", "zipperFactory", "Lx5/u;", "threader", "LX3/c;", "jsonSerializer", "Lm3/N;", "threading", "<init>", "(Lq0/b;LL/q;Lh/m;LD1/a;LF3/e;Lw3/f;Ly/c;LJ/i;Lh/d;Lh/k;Lq4/a;Lm3/e;Lr4/b;Lx5/u;LX3/c;Lm3/N;)V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/net/Uri;", "uri", "", "Lq0/a$h;", "exportConfig", "Le7/E;", "l", "(Landroid/content/Context;Landroid/net/Uri;Ljava/util/Set;)V", "k", "(Landroid/content/Context;Landroid/net/Uri;)V", "", "o", "()Ljava/lang/String;", "fileName", "Ljava/io/File;", IntegerTokenConverter.CONVERTER_KEY, "(Landroid/content/Context;Ljava/lang/String;Ljava/util/Set;)Ljava/io/File;", "Lq0/a$k;", "progressHolder", "n", "(Landroid/content/Context;Landroid/net/Uri;Lq0/a$k;Ljava/util/Set;)V", "Lq0/a$g;", "j", "(Landroid/content/Context;Landroid/net/Uri;Lq0/a$g;)V", "h", "g", "Ll4/e;", "originalUrl", "tempDir", "t", "(Ll4/e;Ljava/io/File;)Ljava/io/File;", "LK5/a;", "p", "(LK5/a;)LK5/a;", "q", "title", "", "bundleSection", "s", "(LK5/a;Ljava/lang/String;Ljava/util/Map;)LK5/a;", "r", "LJ/l;", "w", "(LJ/l;)Ljava/lang/String;", "", "Lq0/a$p;", "u", "(Ljava/util/Set;)Ljava/util/List;", "Lcom/adguard/corelibs/CoreLibs$Versions;", "v", "(Lcom/adguard/corelibs/CoreLibs$Versions;)Ljava/lang/String;", "a", "Lq0/b;", "b", "LL/q;", "c", "Lh/m;", DateTokenConverter.CONVERTER_KEY, "LD1/a;", "e", "LF3/e;", "f", "Lw3/f;", "Ly/c;", "LJ/i;", "Lh/d;", "Lh/k;", "Lq4/a;", "Lm3/e;", "m", "Lx5/u;", "LX3/c;", "Lm3/N;", "Lr4/a;", "Lr4/a;", "zipper", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LogDataManager {

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: r */
    public static final Logger2 f39179r = LoggerFactory.f756a.m1215b(Reflection.m34216b(LogDataManager.class));

    /* JADX INFO: renamed from: s */
    public static final Lazy5<Pattern> f39180s = LazyJVM.m27662b(c.f39199e);

    /* JADX INFO: renamed from: t */
    public static final Set<h> f39181t = Sets2.m28326i(h.e.f39209a, h.f.f39210a, h.i.f39213a, h.c.f39207a, h.b.f39206a, h.C11676h.f39212a, h.d.f39208a, h.a.f39205a, new h.g(_Arrays.m28475L0(Category.values())));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final LogDataSections sections;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final StorageImpExManager impExManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final PcapManager pcapManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Configurations configurations;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final ConnectivityManager connectivityManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final PrivateDnsConflictManager privateDnsConflictManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final HttpsFilteringManager httpsFilteringManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final AppsProvider appsProvider;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final LoggerConfigurator2 loggerConfigurator;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final InterfaceC9980a fsAdapter;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Threader threader;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final AndroidZipper zipper;

    /* JADX INFO: renamed from: q0.a$a */
    /* JADX INFO: compiled from: LogDataManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final a f39198e = new a();

        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            LogDataManager.f39179r.info("Log Data manager is initialized");
        }
    }

    /* JADX INFO: renamed from: q0.a$b */
    /* JADX INFO: compiled from: LogDataManager.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bb\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lq0/a$b;", "Lq0/a$p;", "Le7/E;", "clear", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface b extends p {
        void clear();
    }

    /* JADX INFO: renamed from: q0.a$c */
    /* JADX INFO: compiled from: LogDataManager.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class c extends Lambda implements InterfaceC10177a<Pattern> {

        /* JADX INFO: renamed from: e */
        public static final c f39199e = new c();

        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final Pattern invoke() {
            return Pattern.compile("^(set-cookie|cookie|authorization):.*", 2);
        }
    }

    /* JADX INFO: renamed from: q0.a$d, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LogDataManager.kt */
    @Metadata(m34208d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R#\u0010\u0018\u001a\n \u0013*\u0004\u0018\u00010\u00120\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u001aR\u0014\u0010\"\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010\u001aR\u0014\u0010#\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010\u001aR\u0014\u0010$\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010\u001aR\u0014\u0010%\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010\u001aR\u0014\u0010&\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010\u001aR\u0014\u0010'\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010\u001aR\u0014\u0010(\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010\u001aR\u001a\u0010*\u001a\u00020)8\u0002X\u0082T¢\u0006\f\n\u0004\b*\u0010+\u0012\u0004\b,\u0010\u0003R\u0014\u0010-\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010\u001aR\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020/0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00062"}, m34209d2 = {"Lq0/a$d;", "", "<init>", "()V", "Ll4/c;", "fsAdapter", "Ll4/e;", "e", "(Ll4/c;)Ll4/e;", "b", "c", "Lq4/a;", "g", "(Lq4/a;)Ll4/e;", "", "dirName", DateTokenConverter.CONVERTER_KEY, "(Ll4/c;Ljava/lang/String;)Ll4/e;", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "SANITIZING_PATTERN$delegate", "Le7/g;", "f", "()Ljava/util/regex/Pattern;", "SANITIZING_PATTERN", "APPS_NAME", "Ljava/lang/String;", "DUMP_DIR", "EXPORTED_SHARED_PREFS_DIR", "HAR_DIR", "LC3/n;", "LOG", "LC3/n;", "LOGS_DIR", "LOG_FILE_NAME", "PCAP_DIR", "SETTINGS_FILE_NAME", "SHARED_PREFS_DIR", "STATE_NAME", "TEMP_SANITIZED_DIR", "THREAD_DUMP_NAME", "", "ZIP_LEVEL", "I", "getZIP_LEVEL$annotations", "ZIP_SUFFIX", "", "Lq0/a$h;", "defaultExportConfig", "Ljava/util/Set;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: b */
        public final InterfaceC9496e m37355b(InterfaceC9494c fsAdapter) {
            Intrinsics3.m34267g(fsAdapter, "fsAdapter");
            return m37357d(fsAdapter, "dump");
        }

        /* JADX INFO: renamed from: c */
        public final InterfaceC9496e m37356c(InterfaceC9494c fsAdapter) {
            Intrinsics3.m34267g(fsAdapter, "fsAdapter");
            return m37357d(fsAdapter, "har");
        }

        /* JADX INFO: renamed from: d */
        public final InterfaceC9496e m37357d(InterfaceC9494c fsAdapter, String dirName) {
            InterfaceC9496e interfaceC9496eMo34367b;
            InterfaceC9496e interfaceC9496eMo9407d = fsAdapter.mo9407d();
            if (interfaceC9496eMo9407d == null || (interfaceC9496eMo34367b = interfaceC9496eMo9407d.mo34367b(dirName)) == null) {
                return null;
            }
            if (!fsAdapter.mo9418o(interfaceC9496eMo34367b)) {
                fsAdapter.mo9409f(interfaceC9496eMo34367b);
            }
            if (fsAdapter.mo9418o(interfaceC9496eMo34367b)) {
                return interfaceC9496eMo34367b;
            }
            return null;
        }

        /* JADX INFO: renamed from: e */
        public final InterfaceC9496e m37358e(InterfaceC9494c fsAdapter) {
            Intrinsics3.m34267g(fsAdapter, "fsAdapter");
            return m37357d(fsAdapter, "pcap");
        }

        /* JADX INFO: renamed from: f */
        public final Pattern m37359f() {
            return (Pattern) LogDataManager.f39180s.getValue();
        }

        /* JADX INFO: renamed from: g */
        public final InterfaceC9496e m37360g(InterfaceC9980a fsAdapter) {
            Intrinsics3.m34267g(fsAdapter, "fsAdapter");
            InterfaceC9496e interfaceC9496eMo34367b = fsAdapter.getVirtualRootDir().mo34367b("shared_prefs");
            if (fsAdapter.mo9418o(interfaceC9496eMo34367b)) {
                return interfaceC9496eMo34367b;
            }
            return null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'Final' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: renamed from: q0.a$e */
    /* JADX INFO: compiled from: LogDataManager.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\b\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, m34209d2 = {"Lq0/a$e;", "", "", "databasePath", "Landroid/net/Uri;", "uri", "<init>", "(Ljava/lang/String;ILjava/lang/String;Landroid/net/Uri;)V", JsonPOJOBuilder.DEFAULT_WITH_PREFIX, "(Ljava/lang/String;Landroid/net/Uri;)Lq0/a$e;", "Ljava/lang/String;", "getDatabasePath", "()Ljava/lang/String;", "setDatabasePath", "(Ljava/lang/String;)V", "Landroid/net/Uri;", "getUri", "()Landroid/net/Uri;", "setUri", "(Landroid/net/Uri;)V", "Success", "Fail", "Final", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class e {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ e[] $VALUES;
        public static final e Final;
        private String databasePath;
        private Uri uri;
        public static final e Success = new e("Success", 0, null, null, 3, null);
        public static final e Fail = new e("Fail", 1, null, null, 3, null);

        private static final /* synthetic */ e[] $values() {
            return new e[]{Success, Fail, Final};
        }

        /* JADX WARN: Multi-variable type inference failed */
        static {
            Object[] objArr = 0 == true ? 1 : 0;
            Final = new e("Final", 2, objArr, null, 3, null);
            e[] eVarArr$values = $values();
            $VALUES = eVarArr$values;
            $ENTRIES = EnumEntries2.m35125a(eVarArr$values);
        }

        private e(String str, int i10, String str2, Uri uri) {
            super(str, i10);
            this.databasePath = str2;
            this.uri = uri;
        }

        public static EnumEntries<e> getEntries() {
            return $ENTRIES;
        }

        public static e valueOf(String str) {
            return (e) Enum.valueOf(e.class, str);
        }

        public static e[] values() {
            return (e[]) $VALUES.clone();
        }

        public final String getDatabasePath() {
            return this.databasePath;
        }

        public final Uri getUri() {
            return this.uri;
        }

        public final void setDatabasePath(String str) {
            this.databasePath = str;
        }

        public final void setUri(Uri uri) {
            this.uri = uri;
        }

        public final e with(String databasePath, Uri uri) {
            this.databasePath = databasePath;
            this.uri = uri;
            return this;
        }

        public /* synthetic */ e(String str, int i10, String str2, Uri uri, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i10, (i11 & 1) != 0 ? null : str2, (i11 & 2) != 0 ? null : uri);
        }
    }

    /* JADX INFO: renamed from: q0.a$f */
    /* JADX INFO: compiled from: LogDataManager.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"Lq0/a$f;", "", "", "percentage", "<init>", "(I)V", "a", "I", "()I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class f {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int percentage;

        public f(int i10) {
            this.percentage = i10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getPercentage() {
            return this.percentage;
        }
    }

    /* JADX INFO: renamed from: q0.a$g */
    /* JADX INFO: compiled from: LogDataManager.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\rJ\r\u0010\u000f\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\rR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u000bR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014R\u0016\u0010\t\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010R\u0016\u0010\u0017\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0016¨\u0006\u0018"}, m34209d2 = {"Lq0/a$g;", "", "", "exportSize", "Lkotlin/Function1;", "Le7/E;", "sendEvent", "<init>", "(JLkotlin/jvm/functions/Function1;)V", "transmitted", "e", "(J)V", DateTokenConverter.CONVERTER_KEY, "()V", "a", "b", "J", "getExportSize", "()J", "c", "Lkotlin/jvm/functions/Function1;", "", "I", "percentage", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class g {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public long exportSize;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Function1<Object, Unit> sendEvent;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public long transmitted;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public int percentage;

        public g(long j10, Function1<Object, Unit> sendEvent) {
            Intrinsics3.m34267g(sendEvent, "sendEvent");
            this.exportSize = j10;
            this.sendEvent = sendEvent;
        }

        /* JADX INFO: renamed from: a */
        public final void m37362a() {
            this.sendEvent.invoke(new f(100));
        }

        /* JADX INFO: renamed from: b */
        public final void m37363b() {
            this.sendEvent.invoke(new f(-1));
        }

        /* JADX INFO: renamed from: c */
        public final void m37364c(long j10) {
            this.exportSize = j10;
        }

        /* JADX INFO: renamed from: d */
        public final void m37365d() {
            this.sendEvent.invoke(new f(0));
        }

        /* JADX INFO: renamed from: e */
        public final void m37366e(long transmitted) {
            long j10 = this.transmitted + transmitted;
            this.transmitted = j10;
            int i10 = (int) ((j10 * ((long) 100)) / this.exportSize);
            if (i10 != this.percentage) {
                this.percentage = i10;
                this.sendEvent.invoke(new f(i10));
            }
        }

        public /* synthetic */ g(long j10, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? 0L : j10, function1);
        }
    }

    /* JADX INFO: renamed from: q0.a$h */
    /* JADX INFO: compiled from: LogDataManager.kt */
    @Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\t\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\t\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, m34209d2 = {"Lq0/a$h;", "", "<init>", "()V", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "g", "h", IntegerTokenConverter.CONVERTER_KEY, "Lq0/a$h$a;", "Lq0/a$h$b;", "Lq0/a$h$c;", "Lq0/a$h$d;", "Lq0/a$h$e;", "Lq0/a$h$f;", "Lq0/a$h$g;", "Lq0/a$h$h;", "Lq0/a$h$i;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class h {

        /* JADX INFO: renamed from: q0.a$h$a */
        /* JADX INFO: compiled from: LogDataManager.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lq0/a$h$a;", "Lq0/a$h;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a extends h {

            /* JADX INFO: renamed from: a */
            public static final a f39205a = new a();

            public a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: q0.a$h$b */
        /* JADX INFO: compiled from: LogDataManager.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lq0/a$h$b;", "Lq0/a$h;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b extends h {

            /* JADX INFO: renamed from: a */
            public static final b f39206a = new b();

            public b() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: q0.a$h$c */
        /* JADX INFO: compiled from: LogDataManager.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lq0/a$h$c;", "Lq0/a$h;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class c extends h {

            /* JADX INFO: renamed from: a */
            public static final c f39207a = new c();

            public c() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: q0.a$h$d */
        /* JADX INFO: compiled from: LogDataManager.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lq0/a$h$d;", "Lq0/a$h;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class d extends h {

            /* JADX INFO: renamed from: a */
            public static final d f39208a = new d();

            public d() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: q0.a$h$e */
        /* JADX INFO: compiled from: LogDataManager.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lq0/a$h$e;", "Lq0/a$h;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class e extends h {

            /* JADX INFO: renamed from: a */
            public static final e f39209a = new e();

            public e() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: q0.a$h$f */
        /* JADX INFO: compiled from: LogDataManager.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lq0/a$h$f;", "Lq0/a$h;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class f extends h {

            /* JADX INFO: renamed from: a */
            public static final f f39210a = new f();

            public f() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: q0.a$h$g */
        /* JADX INFO: compiled from: LogDataManager.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, m34209d2 = {"Lq0/a$h$g;", "Lq0/a$h;", "", "LL/a;", "categories", "<init>", "(Ljava/util/Set;)V", "a", "Ljava/util/Set;", "()Ljava/util/Set;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class g extends h {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final Set<Category> categories;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public g(Set<? extends Category> categories) {
                super(null);
                Intrinsics3.m34267g(categories, "categories");
                this.categories = categories;
            }

            /* JADX INFO: renamed from: a */
            public final Set<Category> m37367a() {
                return this.categories;
            }
        }

        /* JADX INFO: renamed from: q0.a$h$h, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LogDataManager.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lq0/a$h$h;", "Lq0/a$h;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class C11676h extends h {

            /* JADX INFO: renamed from: a */
            public static final C11676h f39212a = new C11676h();

            public C11676h() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: q0.a$h$i */
        /* JADX INFO: compiled from: LogDataManager.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lq0/a$h$i;", "Lq0/a$h;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class i extends h {

            /* JADX INFO: renamed from: a */
            public static final i f39213a = new i();

            public i() {
                super(null);
            }
        }

        public h() {
        }

        public /* synthetic */ h(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'Final' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: renamed from: q0.a$i */
    /* JADX INFO: compiled from: LogDataManager.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\b\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, m34209d2 = {"Lq0/a$i;", "", "", "logsPath", "Landroid/net/Uri;", "uri", "<init>", "(Ljava/lang/String;ILjava/lang/String;Landroid/net/Uri;)V", JsonPOJOBuilder.DEFAULT_WITH_PREFIX, "(Ljava/lang/String;Landroid/net/Uri;)Lq0/a$i;", "Ljava/lang/String;", "getLogsPath", "()Ljava/lang/String;", "setLogsPath", "(Ljava/lang/String;)V", "Landroid/net/Uri;", "getUri", "()Landroid/net/Uri;", "setUri", "(Landroid/net/Uri;)V", "Success", "Fail", "Final", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class i {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ i[] $VALUES;
        public static final i Final;
        private String logsPath;
        private Uri uri;
        public static final i Success = new i("Success", 0, null, null, 3, null);
        public static final i Fail = new i("Fail", 1, null, null, 3, null);

        private static final /* synthetic */ i[] $values() {
            return new i[]{Success, Fail, Final};
        }

        /* JADX WARN: Multi-variable type inference failed */
        static {
            Object[] objArr = 0 == true ? 1 : 0;
            Final = new i("Final", 2, objArr, null, 3, null);
            i[] iVarArr$values = $values();
            $VALUES = iVarArr$values;
            $ENTRIES = EnumEntries2.m35125a(iVarArr$values);
        }

        private i(String str, int i10, String str2, Uri uri) {
            super(str, i10);
            this.logsPath = str2;
            this.uri = uri;
        }

        public static EnumEntries<i> getEntries() {
            return $ENTRIES;
        }

        public static i valueOf(String str) {
            return (i) Enum.valueOf(i.class, str);
        }

        public static i[] values() {
            return (i[]) $VALUES.clone();
        }

        public final String getLogsPath() {
            return this.logsPath;
        }

        public final Uri getUri() {
            return this.uri;
        }

        public final void setLogsPath(String str) {
            this.logsPath = str;
        }

        public final void setUri(Uri uri) {
            this.uri = uri;
        }

        public final i with(String logsPath, Uri uri) {
            this.logsPath = logsPath;
            this.uri = uri;
            return this;
        }

        public /* synthetic */ i(String str, int i10, String str2, Uri uri, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i10, (i11 & 1) != 0 ? null : str2, (i11 & 2) != 0 ? null : uri);
        }
    }

    /* JADX INFO: renamed from: q0.a$j */
    /* JADX INFO: compiled from: LogDataManager.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"Lq0/a$j;", "", "", "percentage", "<init>", "(I)V", "a", "I", "()I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class j {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int percentage;

        public j(int i10) {
            this.percentage = i10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getPercentage() {
            return this.percentage;
        }
    }

    /* JADX INFO: renamed from: q0.a$k */
    /* JADX INFO: compiled from: LogDataManager.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\rJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\rR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014R\u0016\u0010\b\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010R\u0016\u0010\u0017\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0016¨\u0006\u0018"}, m34209d2 = {"Lq0/a$k;", "", "", "exportSize", "Lm3/e;", "bus", "<init>", "(JLm3/e;)V", "transmitted", "Le7/E;", "e", "(J)V", DateTokenConverter.CONVERTER_KEY, "()V", "a", "b", "J", "getExportSize", "()J", "c", "Lm3/e;", "", "I", "percentage", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class k {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public long exportSize;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Bus bus;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public long transmitted;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public int percentage;

        public k(long j10, Bus bus) {
            Intrinsics3.m34267g(bus, "bus");
            this.exportSize = j10;
            this.bus = bus;
        }

        /* JADX INFO: renamed from: a */
        public final void m37369a() {
            this.bus.mo35001a(Reflection.m34216b(j.class), new j(100));
        }

        /* JADX INFO: renamed from: b */
        public final void m37370b() {
            this.bus.mo35001a(Reflection.m34216b(j.class), new j(-1));
        }

        /* JADX INFO: renamed from: c */
        public final void m37371c(long j10) {
            this.exportSize = j10;
        }

        /* JADX INFO: renamed from: d */
        public final void m37372d() {
            this.bus.mo35001a(Reflection.m34216b(j.class), new j(0));
        }

        /* JADX INFO: renamed from: e */
        public final void m37373e(long transmitted) {
            long j10 = this.transmitted + transmitted;
            this.transmitted = j10;
            int i10 = (int) ((j10 * ((long) 100)) / this.exportSize);
            if (i10 != this.percentage) {
                this.percentage = i10;
                this.bus.mo35001a(Reflection.m34216b(j.class), new j(i10));
            }
        }

        public /* synthetic */ k(long j10, Bus bus, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? 0L : j10, bus);
        }
    }

    /* JADX INFO: renamed from: q0.a$l */
    /* JADX INFO: compiled from: LogDataManager.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\n\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"Lq0/a$l;", "Lq0/a$p;", "", "Ll4/e;", "files", "", Action.KEY_ATTRIBUTE, "Lq4/a;", "fsAdapter", "<init>", "(Ljava/util/List;Ljava/lang/String;Lq4/a;)V", "", "a", "()J", "Ljava/util/List;", "b", "()Ljava/util/List;", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "Lq4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class l implements p {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final List<InterfaceC9496e> files;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String key;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final InterfaceC9980a fsAdapter;

        /* JADX WARN: Multi-variable type inference failed */
        public l(List<? extends InterfaceC9496e> files, String key, InterfaceC9980a fsAdapter) {
            Intrinsics3.m34267g(files, "files");
            Intrinsics3.m34267g(key, "key");
            Intrinsics3.m34267g(fsAdapter, "fsAdapter");
            this.files = files;
            this.key = key;
            this.fsAdapter = fsAdapter;
        }

        @Override // p448q0.LogDataManager.p
        /* JADX INFO: renamed from: a */
        public long mo37374a() {
            long jMo9420q;
            long j10 = 0;
            for (InterfaceC9496e interfaceC9496e : this.files) {
                try {
                    jMo9420q = this.fsAdapter.mo9420q(interfaceC9496e);
                } catch (Throwable unused) {
                    LogDataManager.f39179r.error("The error occurred while getting length of file " + interfaceC9496e);
                    jMo9420q = 0L;
                }
                j10 += jMo9420q;
            }
            return j10;
        }

        /* JADX INFO: renamed from: b */
        public final List<InterfaceC9496e> m37375b() {
            return this.files;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getKey() {
            return this.key;
        }
    }

    /* JADX INFO: renamed from: q0.a$m */
    /* JADX INFO: compiled from: LogDataManager.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\n\u0018\u00002\u00020\u0001B'\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"Lq0/a$m;", "Lq0/a$p;", "", "Ll4/e;", "files", "", Action.KEY_ATTRIBUTE, "Lq4/a;", "fsAdapter", "<init>", "(Ljava/util/List;Ljava/lang/String;Lq4/a;)V", "", "a", "()J", "Ljava/util/List;", "b", "()Ljava/util/List;", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "Lq4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class m implements p {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final List<InterfaceC9496e> files;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String key;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final InterfaceC9980a fsAdapter;

        /* JADX WARN: Multi-variable type inference failed */
        public m(List<? extends InterfaceC9496e> files, String str, InterfaceC9980a fsAdapter) {
            Intrinsics3.m34267g(files, "files");
            Intrinsics3.m34267g(fsAdapter, "fsAdapter");
            this.files = files;
            this.key = str;
            this.fsAdapter = fsAdapter;
        }

        @Override // p448q0.LogDataManager.p
        /* JADX INFO: renamed from: a */
        public long mo37374a() {
            long jMo9420q;
            long j10 = 0;
            for (InterfaceC9496e interfaceC9496e : this.files) {
                try {
                    jMo9420q = this.fsAdapter.mo9420q(interfaceC9496e);
                } catch (Throwable unused) {
                    LogDataManager.f39179r.error("The error occurred while getting length of file " + interfaceC9496e);
                    jMo9420q = 0L;
                }
                j10 += jMo9420q;
            }
            return j10;
        }

        /* JADX INFO: renamed from: b */
        public final List<InterfaceC9496e> m37377b() {
            return this.files;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getKey() {
            return this.key;
        }
    }

    /* JADX INFO: renamed from: q0.a$n */
    /* JADX INFO: compiled from: LogDataManager.kt */
    @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, m34209d2 = {"Lq0/a$n;", "Lq0/a$b;", "Ll4/e;", "url", "", Action.KEY_ATTRIBUTE, "Lq4/a;", "fsAdapter", "<init>", "(Ll4/e;Ljava/lang/String;Lq4/a;)V", "", "a", "()J", "Le7/E;", "clear", "()V", "Ll4/e;", "c", "()Ll4/e;", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "Lq4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class n implements b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final InterfaceC9496e url;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String key;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final InterfaceC9980a fsAdapter;

        public n(InterfaceC9496e url, String str, InterfaceC9980a fsAdapter) {
            Intrinsics3.m34267g(url, "url");
            Intrinsics3.m34267g(fsAdapter, "fsAdapter");
            this.url = url;
            this.key = str;
            this.fsAdapter = fsAdapter;
        }

        @Override // p448q0.LogDataManager.p
        /* JADX INFO: renamed from: a */
        public long mo37374a() {
            try {
                return this.fsAdapter.mo9420q(this.url);
            } catch (Throwable unused) {
                LogDataManager.f39179r.error("The error occurred while getting length of file " + this.url);
                return 0L;
            }
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final InterfaceC9496e getUrl() {
            return this.url;
        }

        @Override // p448q0.LogDataManager.b
        public void clear() {
            this.fsAdapter.mo9416m(this.url);
        }
    }

    /* JADX INFO: renamed from: q0.a$o */
    /* JADX INFO: compiled from: LogDataManager.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, m34209d2 = {"Lq0/a$o;", "Lq0/a$p;", "", Action.KEY_ATTRIBUTE, TypedValues.Custom.S_STRING, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "a", "()J", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class o implements p {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final String key;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String string;

        public o(String key, String string) {
            Intrinsics3.m34267g(key, "key");
            Intrinsics3.m34267g(string, "string");
            this.key = key;
            this.string = string;
        }

        @Override // p448q0.LogDataManager.p
        /* JADX INFO: renamed from: a */
        public long mo37374a() {
            return CharSequenceExtensions3.m39808b(this.string, 0, 0, 3, null);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getString() {
            return this.string;
        }
    }

    /* JADX INFO: renamed from: q0.a$p */
    /* JADX INFO: compiled from: LogDataManager.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\bb\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lq0/a$p;", "", "", "a", "()J", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface p {
        /* JADX INFO: renamed from: a */
        long mo37374a();
    }

    /* JADX INFO: renamed from: q0.a$q */
    /* JADX INFO: compiled from: LogDataManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class q extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Context f39231i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Uri f39232j;

        /* JADX INFO: renamed from: q0.a$q$a */
        /* JADX INFO: compiled from: LogDataManager.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<Object, Unit> {
            public a(Object obj) {
                super(1, obj, Bus2.class, "post", "post(Lcom/adguard/mobile/multikit/common/concurrent/Bus;Ljava/lang/Object;)V", 1);
            }

            /* JADX INFO: renamed from: b */
            public final void m37383b(Object p10) {
                Intrinsics3.m34267g(p10, "p0");
                ((Bus) this.receiver).mo35001a(Reflection.m34216b(Object.class), p10);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                m37383b(obj);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(Context context, Uri uri) {
            super(0);
            this.f39231i = context;
            this.f39232j = uri;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            g gVar = new g(0L, new a(LogDataManager.this.bus), 1, null);
            try {
                if (this.f39231i == null || this.f39232j == null) {
                    throw new IOException("Unable to export db");
                }
                String strMo9408e = LogDataManager.this.fsAdapter.mo9408e(this.f39232j);
                FileValidator.f32340a.m29013a(strMo9408e, FileType.Zip.getExtension());
                LogDataManager.this.m37341j(this.f39231i, this.f39232j, gVar);
                LogDataManager.this.bus.mo35001a(Reflection.m34216b(e.class), e.Success.with(strMo9408e, this.f39232j));
            } catch (Throwable th) {
                LogDataManager.f39179r.error("Failed to export DB", th);
                Uri uri = this.f39232j;
                if (uri != null) {
                    LogDataManager.this.fsAdapter.mo9415l(uri);
                }
                gVar.m37363b();
                LogDataManager.this.bus.mo35001a(Reflection.m34216b(e.class), e.Fail);
            }
        }
    }

    /* JADX INFO: renamed from: q0.a$r */
    /* JADX INFO: compiled from: LogDataManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class r extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Context f39234i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Uri f39235j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Set<h> f39236k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public r(Context context, Uri uri, Set<? extends h> set) {
            super(0);
            this.f39234i = context;
            this.f39235j = uri;
            this.f39236k = set;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            k kVar = new k(0L, LogDataManager.this.bus, 1, null);
            try {
                if (this.f39234i == null || this.f39235j == null) {
                    throw new IOException("Unable to export log file");
                }
                String strMo9408e = LogDataManager.this.fsAdapter.mo9408e(this.f39235j);
                FileValidator.f32340a.m29013a(strMo9408e, FileType.Zip.getExtension());
                LogDataManager.this.m37344n(this.f39234i, this.f39235j, kVar, this.f39236k);
                LogDataManager.this.bus.mo35001a(Reflection.m34216b(i.class), i.Success.with(strMo9408e, this.f39235j));
            } catch (Throwable th) {
                LogDataManager.f39179r.error("Failed to export logs and system info", th);
                kVar.m37370b();
                Uri uri = this.f39235j;
                if (uri != null) {
                    LogDataManager.this.fsAdapter.mo9415l(uri);
                }
                LogDataManager.this.bus.mo35001a(Reflection.m34216b(i.class), i.Fail);
            }
        }
    }

    /* JADX INFO: renamed from: q0.a$s */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class s<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Comparisons.m29845d(Long.valueOf(new File(((InterfaceC9496e) t10).mo34366a()).lastModified()), Long.valueOf(new File(((InterfaceC9496e) t11).mo34366a()).lastModified()));
        }
    }

    public LogDataManager(LogDataSections sections, StorageImpExManager impExManager, PcapManager pcapManager, Configurations configurations, ConnectivityManager connectivityManager, PrivateDnsConflictManager privateDnsConflictManager, DnsFilteringManager dnsFilteringManager, HttpsFilteringManager httpsFilteringManager, AppsProvider appsProvider, LoggerConfigurator2 loggerConfigurator, InterfaceC9980a fsAdapter, Bus bus, AndroidZipperFactory zipperFactory, Threader threader, JsonSerializer2 jsonSerializer, Threading threading) {
        Intrinsics3.m34267g(sections, "sections");
        Intrinsics3.m34267g(impExManager, "impExManager");
        Intrinsics3.m34267g(pcapManager, "pcapManager");
        Intrinsics3.m34267g(configurations, "configurations");
        Intrinsics3.m34267g(connectivityManager, "connectivityManager");
        Intrinsics3.m34267g(privateDnsConflictManager, "privateDnsConflictManager");
        Intrinsics3.m34267g(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics3.m34267g(httpsFilteringManager, "httpsFilteringManager");
        Intrinsics3.m34267g(appsProvider, "appsProvider");
        Intrinsics3.m34267g(loggerConfigurator, "loggerConfigurator");
        Intrinsics3.m34267g(fsAdapter, "fsAdapter");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(zipperFactory, "zipperFactory");
        Intrinsics3.m34267g(threader, "threader");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        Intrinsics3.m34267g(threading, "threading");
        this.sections = sections;
        this.impExManager = impExManager;
        this.pcapManager = pcapManager;
        this.configurations = configurations;
        this.connectivityManager = connectivityManager;
        this.privateDnsConflictManager = privateDnsConflictManager;
        this.dnsFilteringManager = dnsFilteringManager;
        this.httpsFilteringManager = httpsFilteringManager;
        this.appsProvider = appsProvider;
        this.loggerConfigurator = loggerConfigurator;
        this.fsAdapter = fsAdapter;
        this.bus = bus;
        this.threader = threader;
        this.jsonSerializer = jsonSerializer;
        this.threading = threading;
        this.zipper = zipperFactory.mo37738a(fsAdapter);
        threading.getBackground().mo34931d(a.f39198e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m37337m(LogDataManager logDataManager, Context context, Uri uri, Set set, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            set = f39181t;
        }
        logDataManager.m37343l(context, uri, set);
    }

    /* JADX INFO: renamed from: g */
    public final String m37338g() {
        List<AppsProvider.d> listMo29372a = this.appsProvider.mo29372a(false);
        MarkdownBuilder markdownBuilderM7196e = new MarkdownBuilder().m7196e("Installed Apps");
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listMo29372a, 10));
        for (AppsProvider.d dVar : listMo29372a) {
            arrayList.add("app_name: " + dVar.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() + ", package_name: " + dVar.getPackageName() + ", uid: " + dVar.getUid());
        }
        return markdownBuilderM7196e.m7197f(arrayList).toString();
    }

    /* JADX INFO: renamed from: h */
    public final String m37339h() {
        SettingsBundleToExportWithLogs settingsBundleToExportWithLogs = new SettingsBundleToExportWithLogs(this.sections, this.jsonSerializer);
        return m37349s(m37349s(m37349s(m37349s(m37349s(m37349s(m37349s(m37349s(m37349s(m37349s(m37349s(m37349s(m37349s(m37349s(m37349s(m37349s(m37349s(m37349s(m37349s(m37349s(m37349s(m37348r(m37347q(m37346p(new MarkdownBuilder()))), "General application Settings", settingsBundleToExportWithLogs.m37427i()), "Dev only", settingsBundleToExportWithLogs.m37420b()), "UI Settings", settingsBundleToExportWithLogs.m37437s()), "Filters", settingsBundleToExportWithLogs.m37425g()), "Filtering settings", settingsBundleToExportWithLogs.m37424f()), "Stealth mode settings", settingsBundleToExportWithLogs.m37436r()), "HTTPS Filtering info", settingsBundleToExportWithLogs.m37428j()), "Outbound Proxy", settingsBundleToExportWithLogs.m37430l()), "Protection settings", settingsBundleToExportWithLogs.m37432n()), "Samsung Pay detection", settingsBundleToExportWithLogs.m37434p()), "App conflicts", settingsBundleToExportWithLogs.m37419a()), "Widgets settings", settingsBundleToExportWithLogs.m37439u()), "VPN service", settingsBundleToExportWithLogs.m37438t()), "Providers", settingsBundleToExportWithLogs.m37433o()), "DNS filtering", settingsBundleToExportWithLogs.m37421c()), "DNS filters", settingsBundleToExportWithLogs.m37422d()), "Userscripts", settingsBundleToExportWithLogs.m37423e()), "Statistics", settingsBundleToExportWithLogs.m37435q()), "Firewall", settingsBundleToExportWithLogs.m37426h()), "Plus settings", settingsBundleToExportWithLogs.m37431m()), "Integration settings", settingsBundleToExportWithLogs.m37429k()).toString();
    }

    /* JADX INFO: renamed from: i */
    public final File m37340i(Context context, String fileName, Set<? extends h> exportConfig) {
        InterfaceC9496e interfaceC9496eMo9407d;
        Intrinsics3.m34267g(fileName, "fileName");
        Intrinsics3.m34267g(exportConfig, "exportConfig");
        if (context == null || (interfaceC9496eMo9407d = this.fsAdapter.mo9407d()) == null) {
            return null;
        }
        InterfaceC9496e interfaceC9496eMo34367b = interfaceC9496eMo9407d.mo34367b(fileName + "." + FileType.Zip.getExtension());
        if (!this.fsAdapter.mo9418o(interfaceC9496eMo34367b)) {
            this.fsAdapter.mo9410g(interfaceC9496eMo34367b);
        }
        File file = new File(interfaceC9496eMo34367b.mo34366a());
        try {
            m37344n(context, Uri.fromFile(file), null, exportConfig);
            return file;
        } catch (Throwable th) {
            f39179r.error("The error occurred while exporting logs", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m37341j(Context context, Uri uri, g progressHolder) throws IOException {
        String parent;
        f39179r.info("Database export is starting...");
        if (context == null) {
            throw new IOException("Context is null");
        }
        if (progressHolder != null) {
            progressHolder.m37365d();
        }
        try {
            File databasePath = context.getDatabasePath("base.db");
            File[] fileArrListFiles = null;
            if (databasePath != null && (parent = databasePath.getParent()) != null) {
                File file = new File(parent);
                if (!file.exists() || !file.isDirectory()) {
                    file = null;
                }
                if (file != null) {
                    fileArrListFiles = file.listFiles();
                }
            }
            if (fileArrListFiles == null) {
                throw new IOException("There is no DB directory");
            }
            long length = 0;
            for (File file2 : fileArrListFiles) {
                length += file2.length();
            }
            f39179r.info("The database files size in bytes: " + length);
            if (progressHolder != null) {
                progressHolder.m37364c(length);
            }
            ArrayList arrayList = new ArrayList(fileArrListFiles.length);
            for (File file3 : fileArrListFiles) {
                if (progressHolder != null) {
                    progressHolder.m37366e(file3.length());
                }
                String absolutePath = file3.getAbsolutePath();
                Intrinsics3.m34266f(absolutePath, "getAbsolutePath(...)");
                arrayList.add(new Zippable.b(absolutePath, "log/" + file3.getName()));
            }
            if (!AndroidZipper.a.m37736a(this.zipper, arrayList, uri, ZipCompression.BestCompression, null, 8, null)) {
                throw new IOException("Failed to create ZIP archive");
            }
            if (progressHolder != null) {
                progressHolder.m37362a();
            }
        } catch (Throwable th) {
            f39179r.error("Failed to export database", th);
            throw th;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m37342k(Context context, Uri uri) {
        this.threading.getBackground().mo34931d(new q(context, uri));
    }

    /* JADX INFO: renamed from: l */
    public final void m37343l(Context context, Uri uri, Set<? extends h> exportConfig) {
        Intrinsics3.m34267g(exportConfig, "exportConfig");
        this.threading.getBackground().mo34931d(new r(context, uri, exportConfig));
    }

    /* JADX INFO: renamed from: n */
    public final void m37344n(Context context, Uri uri, k progressHolder, Set<? extends h> exportConfig) throws IOException {
        f39179r.info("Logs export is starting...");
        if (context == null) {
            throw new IOException("Context is null");
        }
        if (progressHolder != null) {
            progressHolder.m37372d();
        }
        File file = new File(context.getCacheDir(), "temp_sanitized_logs");
        if (file.exists()) {
            Utils4.m37616l(file);
        }
        file.mkdirs();
        try {
            List<p> listM37351u = m37351u(exportConfig);
            Iterator<T> it = listM37351u.iterator();
            long jMo37374a = 0;
            while (it.hasNext()) {
                jMo37374a += ((p) it.next()).mo37374a();
            }
            f39179r.info("The log files size in bytes: " + jMo37374a);
            if (progressHolder != null) {
                progressHolder.m37371c(jMo37374a);
            }
            List listM28614c = CollectionsJVM.m28614c();
            for (p pVar : listM37351u) {
                if (pVar instanceof l) {
                    for (InterfaceC9496e interfaceC9496e : ((l) pVar).m37375b()) {
                        File fileM37350t = m37350t(interfaceC9496e, file);
                        if (fileM37350t != null) {
                            String absolutePath = fileM37350t.getAbsolutePath();
                            Intrinsics3.m34266f(absolutePath, "getAbsolutePath(...)");
                            listM28614c.add(new Zippable.b(absolutePath, ((l) pVar).getKey() + "/" + fileM37350t.getName()));
                        }
                        if (progressHolder != null) {
                            progressHolder.m37373e(this.fsAdapter.mo9420q(interfaceC9496e));
                        }
                    }
                } else if (pVar instanceof m) {
                    for (InterfaceC9496e interfaceC9496e2 : ((m) pVar).m37377b()) {
                        String strMo34368c = interfaceC9496e2.mo34368c();
                        if (((m) pVar).getKey() != null) {
                            strMo34368c = ((m) pVar).getKey() + "/" + strMo34368c;
                        }
                        listM28614c.add(new Zippable.b(interfaceC9496e2.mo34366a(), strMo34368c));
                        if (progressHolder != null) {
                            progressHolder.m37373e(this.fsAdapter.mo9420q(interfaceC9496e2));
                        }
                    }
                } else if (pVar instanceof n) {
                    String strMo34368c2 = ((n) pVar).getUrl().mo34368c();
                    if (((n) pVar).getKey() != null) {
                        strMo34368c2 = ((n) pVar).getKey() + "/" + strMo34368c2;
                    }
                    listM28614c.add(new Zippable.b(((n) pVar).getUrl().mo34366a(), strMo34368c2));
                    if (progressHolder != null) {
                        progressHolder.m37373e(this.fsAdapter.mo9420q(((n) pVar).getUrl()));
                    }
                } else if (pVar instanceof o) {
                    listM28614c.add(new Zippable.c(((o) pVar).getString(), ((o) pVar).getKey()));
                    if (progressHolder != null) {
                        progressHolder.m37373e(CharSequenceExtensions3.m39808b(((o) pVar).getString(), 0, 0, 3, null));
                    }
                }
            }
            if (!AndroidZipper.a.m37736a(this.zipper, CollectionsJVM.m28612a(listM28614c), uri, ZipCompression.BestCompression, null, 8, null)) {
                throw new IOException("Failed to create ZIP archive");
            }
            if (progressHolder != null) {
                progressHolder.m37369a();
            }
            for (p pVar2 : listM37351u) {
                if (pVar2 instanceof b) {
                    ((b) pVar2).clear();
                }
            }
            if (file.exists()) {
                Utils4.m37616l(file);
            }
        } catch (Throwable th) {
            if (file.exists()) {
                Utils4.m37616l(file);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: o */
    public final String m37345o() {
        String str = "adguard_logs_" + this.configurations.getAppVersion() + "_" + new SimpleDateFormat("ddMM_HHmmss", Locale.US).format(new Date()) + FileType.Zip.getExtensionWithDot();
        Intrinsics3.m34266f(str, "toString(...)");
        return str;
    }

    /* JADX INFO: renamed from: p */
    public final MarkdownBuilder m37346p(MarkdownBuilder markdownBuilder) {
        markdownBuilder.m7196e("Application information");
        String str = "app_version = " + this.configurations.getAppVersion();
        String str2 = "version_title = " + this.configurations.getVersionTitle();
        CoreLibs.Versions coreLibsVersions = CoreLibs.getCoreLibsVersions();
        Intrinsics3.m34266f(coreLibsVersions, "getCoreLibsVersions(...)");
        markdownBuilder.m7197f(Collections4.m28627p(str, str2, "core_libs_versions = " + m37352v(coreLibsVersions), "dns_libs_versions = 2.10.2", "multikit_version = 4.0.24"));
        return markdownBuilder;
    }

    /* JADX INFO: renamed from: q */
    public final MarkdownBuilder m37347q(MarkdownBuilder markdownBuilder) {
        markdownBuilder.m7196e("Current device information");
        markdownBuilder.m7197f(Collections4.m28627p("brand = " + Build.BRAND, "manufacturer = " + Build.MANUFACTURER, "model = " + Build.MODEL, "version = " + Build.VERSION.RELEASE));
        markdownBuilder.m7198g("security_patch = " + Build.VERSION.SECURITY_PATCH);
        return markdownBuilder;
    }

    /* JADX INFO: renamed from: r */
    public final MarkdownBuilder m37348r(MarkdownBuilder markdownBuilder) {
        markdownBuilder.m7196e("Environment information");
        markdownBuilder.m7197f(Collections4.m28627p("connectivity_state = " + this.connectivityManager.m3130j().getConnectivityState(), "private_dns = " + PrivateDnsConflictManager.a.m39504a(this.privateDnsConflictManager, false, 1, null).getMessage(), "system_dns = " + _Collections.m28223u0(this.dnsFilteringManager.mo40040G1().m40146a(), ", ", null, null, 0, null, null, 62, null), "https_filtering = " + m37353w(this.httpsFilteringManager.mo6554G1().getHttpsFilteringState())));
        return markdownBuilder;
    }

    /* JADX INFO: renamed from: s */
    public final MarkdownBuilder m37349s(MarkdownBuilder markdownBuilder, String str, Map<String, String> map) {
        markdownBuilder.m7196e(str);
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(((Object) entry.getKey()) + ": " + ((Object) entry.getValue()));
        }
        markdownBuilder.m7197f(arrayList);
        return markdownBuilder;
    }

    /* JADX INFO: renamed from: t */
    public final File m37350t(InterfaceC9496e originalUrl, File tempDir) {
        File file = new File(tempDir, originalUrl.mo34368c());
        Matcher matcher = INSTANCE.m37359f().matcher("");
        Intrinsics3.m34266f(matcher, "matcher(...)");
        InputStream inputStreamMo9417n = this.fsAdapter.mo9417n(originalUrl);
        if (inputStreamMo9417n == null) {
            f39179r.warn("Failed to open input stream for " + originalUrl + ", skipping file");
            return null;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamMo9417n));
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new SentryFileWriter(file));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            Unit unit = Unit.f31232a;
                            Closeable.m37581a(bufferedWriter, null);
                            Closeable.m37581a(bufferedReader, null);
                            return file;
                        }
                        Intrinsics3.m34264d(line);
                        matcher.reset(line);
                        bufferedWriter.write(matcher.replaceAll("$1: [stripped]"));
                        bufferedWriter.newLine();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            Closeable.m37581a(bufferedWriter, th);
                            throw th2;
                        }
                    }
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        Closeable.m37581a(bufferedReader, th);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        } catch (Exception e10) {
            f39179r.error("Failed to sanitize log file " + originalUrl, e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: u */
    public final List<p> m37351u(Set<? extends h> set) throws IOException {
        p nVar;
        ExportState exportStateMo7337g;
        p oVar;
        List<InterfaceC9496e> listM28624m;
        List<InterfaceC9496e> listM28624m2;
        List listM28624m3;
        List<InterfaceC9496e> listM28624m4;
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(set, 10));
        for (h hVar : set) {
            if (Intrinsics3.m34262b(hVar, h.e.f39209a)) {
                InterfaceC9496e interfaceC9496eM29430e = this.loggerConfigurator.m29430e();
                if (interfaceC9496eM29430e == null || (listM28624m4 = this.fsAdapter.mo9421r(interfaceC9496eM29430e)) == null) {
                    listM28624m4 = Collections4.m28624m();
                }
                oVar = new l(listM28624m4, "log", this.fsAdapter);
            } else {
                if (Intrinsics3.m34262b(hVar, h.f.f39210a)) {
                    List<String> listM29434b = this.pcapManager.m29434b();
                    ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(listM29434b, 10));
                    Iterator<T> it = listM29434b.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(this.fsAdapter.mo9414k((String) it.next()));
                    }
                    nVar = new m(arrayList2, null, this.fsAdapter);
                } else if (Intrinsics3.m34262b(hVar, h.c.f39207a)) {
                    InterfaceC9496e interfaceC9496eM37355b = INSTANCE.m37355b(this.fsAdapter);
                    if (interfaceC9496eM37355b == null || (listM28624m3 = _Collections.m28188V0(_Collections.m28185S0(this.fsAdapter.mo9421r(interfaceC9496eM37355b), new s()), 3)) == null) {
                        listM28624m3 = Collections4.m28624m();
                    }
                    oVar = new m(listM28624m3, "dump", this.fsAdapter);
                } else if (Intrinsics3.m34262b(hVar, h.C11676h.f39212a)) {
                    InterfaceC9496e interfaceC9496eM37360g = INSTANCE.m37360g(this.fsAdapter);
                    if (interfaceC9496eM37360g == null || (listM28624m2 = this.fsAdapter.mo9421r(interfaceC9496eM37360g)) == null) {
                        listM28624m2 = Collections4.m28624m();
                    }
                    oVar = new m(listM28624m2, "android preferences", this.fsAdapter);
                } else if (Intrinsics3.m34262b(hVar, h.b.f39206a)) {
                    InterfaceC9496e interfaceC9496eM37356c = INSTANCE.m37356c(this.fsAdapter);
                    if (interfaceC9496eM37356c == null || (listM28624m = this.fsAdapter.mo9421r(interfaceC9496eM37356c)) == null) {
                        listM28624m = Collections4.m28624m();
                    }
                    oVar = new m(listM28624m, "har", this.fsAdapter);
                } else if (Intrinsics3.m34262b(hVar, h.i.f39213a)) {
                    oVar = new o("state.md", m37339h());
                } else if (Intrinsics3.m34262b(hVar, h.d.f39208a)) {
                    oVar = new o("installed_apps.txt", m37338g());
                } else if (Intrinsics3.m34262b(hVar, h.a.f39205a)) {
                    oVar = new o("thread_dump.txt", this.threader.mo39894a());
                } else {
                    if (!(hVar instanceof h.g)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    File fileCreateTempFile = File.createTempFile("settings", ".zip");
                    Set<Category> setM37367a = ((h.g) hVar).m37367a();
                    StorageImpExManager storageImpExManager = this.impExManager;
                    Intrinsics3.m34264d(fileCreateTempFile);
                    CollectRequisiteExportResult collectRequisiteExportResultMo7333c = storageImpExManager.mo7333c(Uri.fromFile(fileCreateTempFile));
                    Logger2 logger2 = f39179r;
                    logger2.debug("Export requisite collecting result is: " + collectRequisiteExportResultMo7333c.getExplanation());
                    CollectRequisiteExportResult.RequisiteIsCollected requisiteIsCollected = collectRequisiteExportResultMo7333c instanceof CollectRequisiteExportResult.RequisiteIsCollected ? (CollectRequisiteExportResult.RequisiteIsCollected) collectRequisiteExportResultMo7333c : null;
                    if (requisiteIsCollected == null || (exportStateMo7337g = this.impExManager.mo7337g(Uri.fromFile(fileCreateTempFile), new RequisiteForExport(requisiteIsCollected.getRequisite().getStorage(), requisiteIsCollected.getRequisite().getDataToExport(), _Collections.m28198b1(setM37367a)))) == null) {
                        logger2.error("Failed to export settings to the logs");
                    } else {
                        logger2.debug("Storage export result is: " + exportStateMo7337g.getExplanation());
                    }
                    InterfaceC9980a interfaceC9980a = this.fsAdapter;
                    String absolutePath = fileCreateTempFile.getAbsolutePath();
                    Intrinsics3.m34266f(absolutePath, "getAbsolutePath(...)");
                    nVar = new n(interfaceC9980a.mo9414k(absolutePath), null, this.fsAdapter);
                }
                oVar = nVar;
            }
            arrayList.add(oVar);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: v */
    public final String m37352v(CoreLibs.Versions versions) {
        return "[core=" + versions.core + " contentScript=" + versions.contentScript + " scriptletsLibrary=" + versions.scriptletsLibrary + " stealthScript=" + versions.stealthScript + " userScriptWrapper=" + versions.userScriptWrapper + "]";
    }

    /* JADX INFO: renamed from: w */
    public final String m37353w(HttpsFilteringState httpsFilteringState) {
        Date intermediateValidationDate;
        Date personalValidationDate;
        boolean httpsFilteringEnabled = httpsFilteringState.getHttpsFilteringEnabled();
        CertificateInfo certificateInfo = httpsFilteringState.getCertificateInfo();
        Long lValueOf = null;
        CertificateState state = certificateInfo != null ? certificateInfo.getState() : null;
        CertificateInfo certificateInfo2 = httpsFilteringState.getCertificateInfo();
        String personalName = certificateInfo2 != null ? certificateInfo2.getPersonalName() : null;
        CertificateInfo certificateInfo3 = httpsFilteringState.getCertificateInfo();
        Long lValueOf2 = (certificateInfo3 == null || (personalValidationDate = certificateInfo3.getPersonalValidationDate()) == null) ? null : Long.valueOf(personalValidationDate.getTime());
        CertificateInfo certificateInfo4 = httpsFilteringState.getCertificateInfo();
        String intermediateName = certificateInfo4 != null ? certificateInfo4.getIntermediateName() : null;
        CertificateInfo certificateInfo5 = httpsFilteringState.getCertificateInfo();
        if (certificateInfo5 != null && (intermediateValidationDate = certificateInfo5.getIntermediateValidationDate()) != null) {
            lValueOf = Long.valueOf(intermediateValidationDate.getTime());
        }
        return "enabled: " + httpsFilteringEnabled + ", cert_state: " + state + ", personal_name: " + personalName + ", personal_validation_date: " + lValueOf2 + ", intermediate_name: " + intermediateName + ", intermediate_validation_date: " + lValueOf;
    }
}
