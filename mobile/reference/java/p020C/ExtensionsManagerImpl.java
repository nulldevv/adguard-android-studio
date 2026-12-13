package p020C;

import android.content.Context;
import android.net.Uri;
import android.webkit.URLUtil;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.corelibs.proxy.DownloadHelper;
import com.adguard.corelibs.proxy.userscripts.GmStorage;
import com.adguard.corelibs.proxy.userscripts.UserscriptParser;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p042E1.ExtensionsSettingsStorage;
import p054F3.ConnectivityManager;
import p054F3.InternetState;
import p124M3.BaseUpdatableModule;
import p124M3.UpdateState;
import p139N8.Charsets;
import p139N8.StringsJVM;
import p160Q.ImpExDataConverter;
import p164Q3.HttpClient;
import p164Q3.HttpResponse;
import p164Q3.OutputStreamHttpResponseSink;
import p200U.ExtensionImpExEntry;
import p200U.ExtensionsSettingsImpExData;
import p234X3.JsonSerializer2;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7._Collections;
import p337g.UserscriptParserExtensions;
import p397l4.InterfaceC9496e;
import p407m3.Bus;
import p407m3.Future;
import p407m3.Threading;
import p407m3.WorkExecutor2;
import p452q4.InterfaceC9980a;
import p455q7.Closeable;
import p455q7.IOStreams;
import p488t7.InterfaceC10177a;
import p530x5.AssetsProvider;
import p530x5.Urlizer;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: C.h, reason: use source file name */
/* JADX INFO: compiled from: ExtensionsManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 \u008a\u00012\u00020\u00012\u00020\u0002:\u0005Q\u008b\u0001\u008c\u0001BO\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u0017H\u0002¢\u0006\u0004\b!\u0010\"J)\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001c0$2\u0006\u0010\u001f\u001a\u00020\u00172\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020 2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020 H\u0002¢\u0006\u0004\b+\u0010,J)\u00100\u001a\u0004\u0018\u00010'2\u0006\u0010\u001f\u001a\u00020\u00172\u0006\u0010-\u001a\u00020\u00172\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J)\u00102\u001a\u0004\u0018\u00010'2\u0006\u0010\u001f\u001a\u00020\u00172\u0006\u0010-\u001a\u00020\u00172\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b2\u00101J\u0015\u00104\u001a\b\u0012\u0004\u0012\u00020'03H\u0002¢\u0006\u0004\b4\u00105J'\u00109\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020.070603H\u0016¢\u0006\u0004\b9\u00105J\u0017\u0010;\u001a\u00020:2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020 2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b=\u0010*J\u001f\u0010?\u001a\u00020 2\u0006\u0010(\u001a\u00020'2\u0006\u0010>\u001a\u00020:H\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010A\u001a\u00020 2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\bA\u0010*J\u000f\u0010B\u001a\u00020 H\u0016¢\u0006\u0004\bB\u0010,J\u0017\u0010C\u001a\u00020 2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\bC\u0010*J\u001f\u0010D\u001a\u00020 2\u0006\u0010(\u001a\u00020'2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\bD\u0010EJ+\u0010I\u001a\u00020H2\u0006\u0010F\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00172\b\u0010G\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\bI\u0010JJ\u0017\u0010K\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u0017H\u0016¢\u0006\u0004\bK\u0010\"J\u0017\u0010L\u001a\u00020.2\u0006\u0010\u001b\u001a\u00020\u0017H\u0016¢\u0006\u0004\bL\u0010MJ\u0015\u0010N\u001a\b\u0012\u0004\u0012\u00020'03H\u0016¢\u0006\u0004\bN\u00105J\u0019\u0010Q\u001a\u0004\u0018\u00010P2\u0006\u0010O\u001a\u00020.H\u0016¢\u0006\u0004\bQ\u0010RJ\u000f\u0010T\u001a\u00020SH\u0016¢\u0006\u0004\bT\u0010UJ\u0017\u0010W\u001a\u00020 2\u0006\u0010V\u001a\u00020SH\u0016¢\u0006\u0004\bW\u0010XJ\u0017\u0010[\u001a\u00020 2\u0006\u0010Z\u001a\u00020YH\u0016¢\u0006\u0004\b[\u0010\\J\u0017\u0010^\u001a\u00020]2\u0006\u0010\u001f\u001a\u00020\u0017H\u0016¢\u0006\u0004\b^\u0010_J\u0015\u0010`\u001a\b\u0012\u0004\u0012\u00020'03H\u0016¢\u0006\u0004\b`\u00105R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\u001b\u0010x\u001a\u00020s8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bt\u0010u\u001a\u0004\bv\u0010wR\u0014\u0010|\u001a\u00020y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{R>\u0010\u0081\u0001\u001a*\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0$0}j\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0$`~8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R*\u0010\u0087\u0001\u001a\u00020.2\u0007\u0010\u0082\u0001\u001a\u00020.8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001c\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00020'038VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0088\u0001\u00105¨\u0006\u008d\u0001"}, m34209d2 = {"LC/h;", "LM3/a;", "LC/d;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LE1/n;", "storage", "LF3/e;", "connectivityManager", "Lq4/a;", "fsAdapter", "Lm3/e;", "bus", "LQ/b;", "converter", "LQ3/a;", "httpClient", "LX3/c;", "jsonSerializer", "Lm3/N;", "threading", "<init>", "(Landroid/content/Context;LE1/n;LF3/e;Lq4/a;Lm3/e;LQ/b;LQ3/a;LX3/c;Lm3/N;)V", "", "version", "urlForUpdate", "downloadUrl", Action.NAME_ATTRIBUTE, "LC/b$c;", "N6", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LC/b$c;", "url", "Le7/E;", "yb", "(Ljava/lang/String;)V", "fallbackDomain", "Lm3/s;", "o7", "(Ljava/lang/String;Ljava/lang/String;)Lm3/s;", "LC/a;", "extension", "Ab", "(LC/a;)V", "Bb", "()V", "fileName", "", "enabled", "xb", "(Ljava/lang/String;Ljava/lang/String;Z)LC/a;", "T9", "", "fa", "()Ljava/util/List;", "Lkotlin/Function0;", "Le7/n;", "LM3/d;", "z", "", "g0", "(LC/a;)I", "o1", "idx", "O3", "(LC/a;I)V", "i4", "Ka", "X9", "M0", "(LC/a;Z)V", "source", "oldMetaJson", "LC/d$c;", "E4", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LC/d$c;", "m9", "R8", "(Ljava/lang/String;)Z", "z5", "fullFunctionalityAvailable", "LC/d$d;", "b", "(Z)LC/d$d;", "LU/c;", "s6", "()LU/c;", "params", "A5", "(LU/c;)V", "LC/i;", "extensionsSettingsFromLink", "Aa", "(LC/i;)V", "LC/d$a;", "y9", "(Ljava/lang/String;)LC/d$a;", "I7", "g", "Landroid/content/Context;", "h", "LE1/n;", IntegerTokenConverter.CONVERTER_KEY, "LF3/e;", "j", "Lq4/a;", "k", "Lm3/e;", "l", "LQ/b;", "m", "LQ3/a;", "n", "LX3/c;", "o", "Lm3/N;", "LC/h$b;", "p", "Le7/g;", "wb", "()LC/h$b;", "assistant", "Lcom/adguard/corelibs/proxy/userscripts/UserscriptParser;", "q", "Lcom/adguard/corelibs/proxy/userscripts/UserscriptParser;", "parser", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "r", "Ljava/util/HashMap;", "downloadRulesTaskNames", "value", "V0", "()Z", "M8", "(Z)V", "extensionsEnabled", "U8", "extensions", "s", "c", DateTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ExtensionsManagerImpl extends BaseUpdatableModule implements ExtensionsManager {

    /* JADX INFO: renamed from: t */
    public static final Logger2 f651t = LoggerFactory.f756a.m1215b(Reflection.m34216b(ExtensionsManager.class));

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final ExtensionsSettingsStorage storage;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final ConnectivityManager connectivityManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final InterfaceC9980a fsAdapter;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final ImpExDataConverter converter;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final HttpClient httpClient;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Lazy5 assistant;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final UserscriptParser parser;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final HashMap<String, Future<ExtensionDownloader.c>> downloadRulesTaskNames;

    /* JADX INFO: renamed from: C.h$a */
    /* JADX INFO: compiled from: ExtensionsManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final a f664e = new a();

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
            ExtensionsManagerImpl.f651t.info("Extensions manager is initialized");
        }
    }

    /* JADX INFO: renamed from: C.h$b */
    /* JADX INFO: compiled from: ExtensionsManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m34209d2 = {"LC/h$b;", "", "<init>", "()V", "", "a", "()Z", "defaultExtensionsEnabled", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b {
        /* JADX INFO: renamed from: a */
        public final boolean m1071a() {
            return true;
        }
    }

    /* JADX INFO: renamed from: C.h$d, reason: from toString */
    /* JADX INFO: compiled from: ExtensionsManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\n¨\u0006\u0017"}, m34209d2 = {"LC/h$d;", "", "", Action.NAME_ATTRIBUTE, "version", "downloadUrl", "urlForUpdate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", DateTokenConverter.CONVERTER_KEY, "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class MetaToUpdate {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String name;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String version;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String downloadUrl;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final String urlForUpdate;

        public MetaToUpdate(String name, String version, String downloadUrl, String urlForUpdate) {
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(version, "version");
            Intrinsics3.m34267g(downloadUrl, "downloadUrl");
            Intrinsics3.m34267g(urlForUpdate, "urlForUpdate");
            this.name = name;
            this.version = version;
            this.downloadUrl = downloadUrl;
            this.urlForUpdate = urlForUpdate;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getDownloadUrl() {
            return this.downloadUrl;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getUrlForUpdate() {
            return this.urlForUpdate;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getVersion() {
            return this.version;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MetaToUpdate)) {
                return false;
            }
            MetaToUpdate metaToUpdate = (MetaToUpdate) other;
            return Intrinsics3.m34262b(this.name, metaToUpdate.name) && Intrinsics3.m34262b(this.version, metaToUpdate.version) && Intrinsics3.m34262b(this.downloadUrl, metaToUpdate.downloadUrl) && Intrinsics3.m34262b(this.urlForUpdate, metaToUpdate.urlForUpdate);
        }

        public int hashCode() {
            return (((((this.name.hashCode() * 31) + this.version.hashCode()) * 31) + this.downloadUrl.hashCode()) * 31) + this.urlForUpdate.hashCode();
        }

        public String toString() {
            return "MetaToUpdate(name=" + this.name + ", version=" + this.version + ", downloadUrl=" + this.downloadUrl + ", urlForUpdate=" + this.urlForUpdate + ")";
        }
    }

    /* JADX INFO: renamed from: C.h$e */
    /* JADX INFO: compiled from: ExtensionsManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LC/h$b;", "a", "()LC/h$b;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<b> {

        /* JADX INFO: renamed from: e */
        public static final e f669e = new e();

        public e() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b invoke() {
            return new b();
        }
    }

    /* JADX INFO: renamed from: C.h$f */
    /* JADX INFO: compiled from: ExtensionsManagerImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class f extends FunctionReferenceImpl implements InterfaceC10177a<ExtensionDownloader.c> {
        public f(Object obj) {
            super(0, obj, ExtensionDownloader.class, "execute", "execute()Lcom/adguard/android/management/extensions/ExtensionDownloader$Result;", 0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ExtensionDownloader.c invoke() {
            return ((ExtensionDownloader) this.receiver).m999b();
        }
    }

    /* JADX INFO: renamed from: C.h$g */
    /* JADX INFO: compiled from: ExtensionsManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Le7/n;", "LC/f;", "", "invoke", "()Le7/n;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Tuples<? extends InProgress, ? extends Boolean>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ MetaToUpdate f671i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ HashMap<String, Boolean> f672j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(MetaToUpdate metaToUpdate, HashMap<String, Boolean> map) {
            super(0);
            this.f671i = metaToUpdate;
            this.f672j = map;
        }

        @Override // p488t7.InterfaceC10177a
        public final Tuples<? extends InProgress, ? extends Boolean> invoke() {
            String source;
            ExtensionDownloader.c cVarM1060N6 = ExtensionsManagerImpl.this.m1060N6(this.f671i.getVersion(), this.f671i.getUrlForUpdate(), this.f671i.getDownloadUrl(), this.f671i.getName());
            if (cVarM1060N6 != null) {
                this.f672j.put(this.f671i.getName(), Boolean.valueOf((cVarM1060N6.getExplanation() != ExtensionDownloader.b.AllOkay || (source = cVarM1060N6.getSource()) == null || StringsJVM.m8997y(source)) ? false : true));
            }
            return Tuples3.m27680a(new InProgress(this.f672j), Boolean.TRUE);
        }
    }

    /* JADX INFO: renamed from: C.h$h */
    /* JADX INFO: compiled from: ExtensionsManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Le7/n;", "LC/e;", "", "invoke", "()Le7/n;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Tuples<? extends Finished, ? extends Boolean>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ HashMap<String, Boolean> f673e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(HashMap<String, Boolean> map) {
            super(0);
            this.f673e = map;
        }

        @Override // p488t7.InterfaceC10177a
        public final Tuples<? extends Finished, ? extends Boolean> invoke() {
            return Tuples3.m27680a(new Finished(this.f673e), Boolean.TRUE);
        }
    }

    /* JADX INFO: renamed from: C.h$i */
    /* JADX INFO: compiled from: ExtensionsManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f675i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str) {
            super(0);
            this.f675i = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ExtensionsManagerImpl.f651t.info("Request 'provide extension' received");
            ExtensionsManagerImpl.this.bus.mo35001a(Reflection.m34216b(ExtensionsManager.a.class), ExtensionsManagerImpl.this.mo1045y9(this.f675i));
        }
    }

    /* JADX INFO: renamed from: C.h$j */
    /* JADX INFO: compiled from: ExtensionsManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class j extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ExtensionDownloader.c f676e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(ExtensionDownloader.c cVar) {
            super(0);
            this.f676e = cVar;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return this.f676e.getStateForLog();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtensionsManagerImpl(Context context, ExtensionsSettingsStorage storage, ConnectivityManager connectivityManager, InterfaceC9980a fsAdapter, Bus bus, ImpExDataConverter converter, HttpClient httpClient, JsonSerializer2 jsonSerializer, Threading threading) {
        super("userscripts", threading);
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(storage, "storage");
        Intrinsics3.m34267g(connectivityManager, "connectivityManager");
        Intrinsics3.m34267g(fsAdapter, "fsAdapter");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(converter, "converter");
        Intrinsics3.m34267g(httpClient, "httpClient");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        Intrinsics3.m34267g(threading, "threading");
        this.context = context;
        this.storage = storage;
        this.connectivityManager = connectivityManager;
        this.fsAdapter = fsAdapter;
        this.bus = bus;
        this.converter = converter;
        this.httpClient = httpClient;
        this.jsonSerializer = jsonSerializer;
        this.threading = threading;
        this.assistant = LazyJVM.m27662b(e.f669e);
        this.parser = new UserscriptParser(new DownloadHelper() { // from class: C.g
            @Override // com.adguard.corelibs.proxy.DownloadHelper
            public final void download(String str, OutputStream outputStream) throws IOException {
                ExtensionsManagerImpl.m1056zb(this.f649a, str, outputStream);
            }
        });
        threading.getBackground().mo34931d(a.f664e);
        this.downloadRulesTaskNames = new HashMap<>();
    }

    /* JADX INFO: renamed from: C7 */
    public static /* synthetic */ Future m1051C7(ExtensionsManagerImpl extensionsManagerImpl, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        return extensionsManagerImpl.m1064o7(str, str2);
    }

    /* JADX INFO: renamed from: zb */
    public static final void m1056zb(ExtensionsManagerImpl this$0, String str, OutputStream outputStream) throws IOException {
        Intrinsics3.m34267g(this$0, "this$0");
        Urlizer urlizer = Urlizer.f41809a;
        Intrinsics3.m34264d(str);
        if (!urlizer.m39970h(str)) {
            HttpClient httpClient = this$0.httpClient;
            Intrinsics3.m34264d(outputStream);
            HttpResponse httpResponseM10164d = HttpClient.a.m10164d(httpClient, str, new OutputStreamHttpResponseSink(outputStream), null, 4, null);
            HttpResponse httpResponse = httpResponseM10164d.getStatusCode() == 200 ? httpResponseM10164d : null;
            if (httpResponse != null) {
                if (httpResponse.getException() != null) {
                    throw new IOException(httpResponse.getException());
                }
                return;
            } else {
                throw new IOException("Failed to download extension content from " + str);
            }
        }
        Uri uri = Uri.parse(str);
        if (uri == null) {
            throw new IOException("Failed to parse local url " + str);
        }
        InputStream inputStreamMo9406c = this$0.fsAdapter.mo9406c(uri);
        if (inputStreamMo9406c == null) {
            throw new IOException("Failed to open local url " + str);
        }
        try {
            Intrinsics3.m34264d(outputStream);
            IOStreams.m37579b(inputStreamMo9406c, outputStream, 0, 2, null);
            Closeable.m37581a(inputStreamMo9406c, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Closeable.m37581a(inputStreamMo9406c, th);
                throw th2;
            }
        }
    }

    @Override // p160Q.ImpexParamsApplier
    /* JADX INFO: renamed from: A5, reason: merged with bridge method [inline-methods] */
    public void mo1063nb(ExtensionsSettingsImpExData params) {
        boolean zBooleanValue;
        Intrinsics3.m34267g(params, "params");
        Boolean extensionsEnabled = params.getExtensionsEnabled();
        if (extensionsEnabled != null && mo1038V0() != (zBooleanValue = extensionsEnabled.booleanValue())) {
            mo1034M8(zBooleanValue);
        }
        List<Tuples<ExtensionImpExEntry, Extension>> listM11713b = params.m11713b();
        if (listM11713b != null) {
            Iterator it = _Collections.m28194Z0(mo1037U8()).iterator();
            while (it.hasNext()) {
                m1058Ab((Extension) it.next());
            }
            Iterator<T> it2 = listM11713b.iterator();
            while (it2.hasNext()) {
                ExtensionsSettingsStorage.a.m2665a(this.storage, (Extension) ((Tuples) it2.next()).m27665b(), 0, 2, null);
            }
        }
    }

    @Override // p020C.ExtensionsManager
    /* JADX INFO: renamed from: Aa */
    public void mo1029Aa(ExtensionsSettingsFromLink extensionsSettingsFromLink) {
        boolean zBooleanValue;
        Intrinsics3.m34267g(extensionsSettingsFromLink, "extensionsSettingsFromLink");
        Boolean extensionsEnabled = extensionsSettingsFromLink.getExtensionsEnabled();
        if (extensionsEnabled != null && mo1038V0() != (zBooleanValue = extensionsEnabled.booleanValue())) {
            mo1034M8(zBooleanValue);
        }
        List<Extension> listM1078a = extensionsSettingsFromLink.m1078a();
        if (listM1078a != null) {
            Iterator it = _Collections.m28194Z0(mo1037U8()).iterator();
            while (it.hasNext()) {
                m1058Ab((Extension) it.next());
            }
            Iterator<T> it2 = listM1078a.iterator();
            while (it2.hasNext()) {
                ExtensionsSettingsStorage.a.m2665a(this.storage, (Extension) it2.next(), 0, 2, null);
            }
        }
    }

    /* JADX INFO: renamed from: Ab */
    public final void m1058Ab(Extension extension) {
        this.storage.mo2663g0(extension);
        GmStorage.deleteValues(extension.getMeta().getName());
    }

    /* JADX INFO: renamed from: Bb */
    public final void m1059Bb() {
        mo1034M8(m1067wb().m1071a());
    }

    @Override // p020C.ExtensionsManager
    /* JADX INFO: renamed from: E4 */
    public ExtensionsManager.c mo1030E4(String source, String downloadUrl, String oldMetaJson) {
        Extension extensionM996b;
        Intrinsics3.m34267g(source, "source");
        f651t.info("Request 'process extension source' received");
        try {
            String strMakeMetaJson = this.parser.makeMetaJson(downloadUrl, source, oldMetaJson, downloadUrl != null);
            Extension.Companion companion = Extension.INSTANCE;
            JsonSerializer2 jsonSerializer2 = this.jsonSerializer;
            Intrinsics3.m34264d(strMakeMetaJson);
            extensionM996b = companion.m996b(jsonSerializer2, null, true, source, strMakeMetaJson, System.currentTimeMillis());
        } catch (UserscriptParser.UnsupportedUserstyleException unused) {
            f651t.info("Unsupported user style found");
            return ExtensionsManager.c.d.f645a;
        } catch (Exception e10) {
            f651t.warn("Exception while trying to parse an extension from source", e10);
            extensionM996b = null;
        }
        if (extensionM996b == null) {
            return ExtensionsManager.c.b.f643a;
        }
        String name = extensionM996b.getMeta().getName();
        if (name == null) {
            name = "";
        }
        byte[] bytes = name.getBytes(Charsets.UTF_8);
        Intrinsics3.m34266f(bytes, "getBytes(...)");
        return bytes.length > 240 ? ExtensionsManager.c.a.f642a : new ExtensionsManager.c.C10843c(extensionM996b);
    }

    @Override // p020C.ExtensionsManager
    /* JADX INFO: renamed from: I7 */
    public List<Extension> mo1031I7() {
        return Collections4.m28629r(m1068xb("https://userscripts.adtidy.org/release/adguard-extra/1.0/adguard-extra.user.js", "adguard-extra", true), m1068xb("https://userscripts.adtidy.org/release/disable-amp/1.0/disable-amp.user.js", "disable-amp", false));
    }

    @Override // p020C.ExtensionsManager
    /* JADX INFO: renamed from: Ka */
    public void mo1032Ka() {
        Iterator<T> it = mo1037U8().iterator();
        while (it.hasNext()) {
            GmStorage.deleteValues(((Extension) it.next()).getMeta().getName());
        }
        this.storage.mo2658a();
        m1059Bb();
    }

    @Override // p020C.ExtensionsManager
    /* JADX INFO: renamed from: M0 */
    public void mo1033M0(Extension extension, boolean enabled) {
        Intrinsics3.m34267g(extension, "extension");
        this.storage.mo2656M0(extension, enabled);
    }

    @Override // p020C.ExtensionsManager
    /* JADX INFO: renamed from: M8 */
    public void mo1034M8(boolean z9) {
        this.storage.mo2662e(Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: N6 */
    public final ExtensionDownloader.c m1060N6(String version, String urlForUpdate, String downloadUrl, String name) {
        String strM28764b;
        Logger2 logger2 = f651t;
        logger2.debug("Starting " + name + " downloading");
        Boolean boolM28763a = UserscriptParserExtensions.m28763a(this.parser, version, urlForUpdate);
        if (boolM28763a == null) {
            return new ExtensionDownloader.c(null, ExtensionDownloader.b.FileNotDownloaded, urlForUpdate);
        }
        if (Intrinsics3.m34262b(boolM28763a, Boolean.FALSE)) {
            logger2.debug("No updates available for extension " + name);
            return null;
        }
        Intrinsics3.m34262b(boolM28763a, Boolean.TRUE);
        ExtensionDownloader.c cVar = (ExtensionDownloader.c) m1051C7(this, downloadUrl, null, 2, null).m35048c();
        logger2.debug(cVar.getStateForLog());
        String source = cVar.getSource();
        if (source == null || StringsJVM.m8997y(source) || (strM28764b = UserscriptParserExtensions.m28764b(this.parser, downloadUrl, cVar.getSource(), true, null)) == null) {
            return cVar;
        }
        Extension extensionM996b = Extension.INSTANCE.m996b(this.jsonSerializer, downloadUrl, true, cVar.getSource(), strM28764b, System.currentTimeMillis());
        if (extensionM996b == null) {
            logger2.debug("Can't create an extension from parameters");
            return null;
        }
        this.storage.mo2664o1(extensionM996b);
        return cVar;
    }

    @Override // p020C.ExtensionsManager
    /* JADX INFO: renamed from: O3 */
    public void mo1035O3(Extension extension, int idx) {
        Intrinsics3.m34267g(extension, "extension");
        int size = mo1037U8().size();
        if (idx == -1 || size <= idx) {
            idx = size;
        }
        this.storage.mo2660c(extension, idx);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002c A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:11:0x002e A[ORIG_RETURN, RETURN] */
    @Override // p020C.ExtensionsManager
    /* JADX INFO: renamed from: R8 */
    public boolean mo1036R8(String name) {
        Intrinsics3.m34267g(name, "name");
        for (Object obj : mo1037U8()) {
            if (Intrinsics3.m34262b(((Extension) obj).getMeta().getName(), name)) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        obj = null;
        if (obj != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: T9 */
    public final Extension m1061T9(String url, String fileName, boolean enabled) {
        Extension extensionM1068xb = m1068xb(url, fileName, enabled);
        if (extensionM1068xb == null) {
            return null;
        }
        InterfaceC9496e interfaceC9496eMo34367b = this.fsAdapter.getVirtualRootDir().mo34367b("files").mo34367b("userscripts").mo34367b(extensionM1068xb.getMeta().getName() + ".meta");
        InterfaceC9496e interfaceC9496eMo34367b2 = this.fsAdapter.getVirtualRootDir().mo34367b("files").mo34367b("userscripts").mo34367b(extensionM1068xb.getMeta().getName() + ".source");
        if (!this.fsAdapter.mo9418o(interfaceC9496eMo34367b)) {
            this.fsAdapter.mo9410g(interfaceC9496eMo34367b);
        }
        if (!this.fsAdapter.mo9418o(interfaceC9496eMo34367b2)) {
            this.fsAdapter.mo9410g(interfaceC9496eMo34367b2);
        }
        this.fsAdapter.mo9413j(interfaceC9496eMo34367b, extensionM1068xb.getMetaInJson());
        this.fsAdapter.mo9413j(interfaceC9496eMo34367b2, extensionM1068xb.getSource());
        return extensionM1068xb;
    }

    @Override // p020C.ExtensionsManager
    /* JADX INFO: renamed from: U8 */
    public List<Extension> mo1037U8() {
        List<Extension> listMo2659b = this.storage.mo2659b();
        if (listMo2659b == null) {
            listMo2659b = m1062fa();
            Iterator<T> it = listMo2659b.iterator();
            while (it.hasNext()) {
                ExtensionsSettingsStorage.a.m2665a(this.storage, (Extension) it.next(), 0, 2, null);
            }
        }
        return listMo2659b;
    }

    @Override // p020C.ExtensionsManager
    /* JADX INFO: renamed from: V0 */
    public boolean mo1038V0() {
        Boolean boolMo2657V0 = this.storage.mo2657V0();
        return boolMo2657V0 != null ? boolMo2657V0.booleanValue() : m1067wb().m1071a();
    }

    @Override // p020C.ExtensionsManager
    /* JADX INFO: renamed from: X9 */
    public void mo1039X9(Extension extension) {
        Intrinsics3.m34267g(extension, "extension");
        ExtensionsSettingsStorage.a.m2665a(this.storage, extension, 0, 2, null);
    }

    @Override // p020C.ExtensionsManager
    /* JADX INFO: renamed from: b */
    public ExtensionsManager.ParamsForProtection mo1040b(boolean fullFunctionalityAvailable) {
        ExtensionsManager.ParamsForProtection paramsForProtection = new ExtensionsManager.ParamsForProtection(mo1046z5());
        if (mo1038V0() && fullFunctionalityAvailable) {
            return paramsForProtection;
        }
        return null;
    }

    /* JADX INFO: renamed from: fa */
    public final List<Extension> m1062fa() {
        return Collections4.m28629r(m1061T9("https://userscripts.adtidy.org/release/adguard-extra/1.0/adguard-extra.user.js", "adguard-extra", true), m1061T9("https://userscripts.adtidy.org/release/disable-amp/1.0/disable-amp.user.js", "disable-amp", false));
    }

    @Override // p020C.ExtensionsManager
    /* JADX INFO: renamed from: g0 */
    public int mo1041g0(Extension extension) {
        Intrinsics3.m34267g(extension, "extension");
        Iterator<Extension> it = mo1037U8().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (Intrinsics3.m34262b(it.next().getMeta().getName(), extension.getMeta().getName())) {
                m1058Ab(extension);
                return i10;
            }
            i10++;
        }
        i10 = -1;
        m1058Ab(extension);
        return i10;
    }

    @Override // p020C.ExtensionsManager
    /* JADX INFO: renamed from: i4 */
    public void mo1042i4(Extension extension) {
        Intrinsics3.m34267g(extension, "extension");
        Logger2 logger2 = f651t;
        logger2.info("Request 'reinstall extension' received");
        if (this.connectivityManager.getConnectivityState().getInternetState() != InternetState.Available) {
            this.bus.mo35001a(Reflection.m34216b(ExtensionsManager.b.class), ExtensionsManager.b.f641a);
            logger2.info("No internet, skipping reinstall extension");
            return;
        }
        GmStorage.deleteValues(extension.getMeta().getName());
        String downloadUrl = extension.getMeta().getDownloadUrl();
        if (downloadUrl != null) {
            if (!URLUtil.isNetworkUrl(downloadUrl)) {
                downloadUrl = null;
            }
            if (downloadUrl != null) {
                ExtensionsManager.a aVarMo1045y9 = mo1045y9(downloadUrl);
                if ((aVarMo1045y9 instanceof ExtensionsManager.a.b) || Intrinsics3.m34262b(aVarMo1045y9, ExtensionsManager.a.C10842a.f637a) || Intrinsics3.m34262b(aVarMo1045y9, ExtensionsManager.a.d.f640a)) {
                    logger2.warn("Failed to reinstall the extension");
                    return;
                } else {
                    if (aVarMo1045y9 instanceof ExtensionsManager.a.c) {
                        logger2.info("Extension successfully reinstalled");
                        this.storage.mo2664o1(((ExtensionsManager.a.c) aVarMo1045y9).getExtension());
                        return;
                    }
                    return;
                }
            }
        }
        logger2.info("No download url, skipping download");
    }

    @Override // p020C.ExtensionsManager
    /* JADX INFO: renamed from: m9 */
    public void mo1043m9(String url) {
        Intrinsics3.m34267g(url, "url");
        this.threading.getBackground().mo34931d(new i(url));
    }

    @Override // p020C.ExtensionsManager
    /* JADX INFO: renamed from: o1 */
    public void mo1044o1(Extension extension) {
        Intrinsics3.m34267g(extension, "extension");
        this.storage.mo2664o1(extension);
    }

    /* JADX INFO: renamed from: o7 */
    public final synchronized Future<ExtensionDownloader.c> m1064o7(String url, String fallbackDomain) {
        Future<ExtensionDownloader.c> futureRemove = this.downloadRulesTaskNames.remove(url);
        if (futureRemove != null) {
            return futureRemove;
        }
        Future<ExtensionDownloader.c> futureM34992a = WorkExecutor2.m34992a(this.threading.getBackground(), new f(new ExtensionDownloader(this.context, url, fallbackDomain, this.fsAdapter, this.httpClient)));
        this.downloadRulesTaskNames.put(url, futureM34992a);
        return futureM34992a;
    }

    @Override // p160Q.ImpexParamsProvider
    /* JADX INFO: renamed from: s6, reason: merged with bridge method [inline-methods] */
    public ExtensionsSettingsImpExData mo1066sb() {
        String name;
        Boolean boolValueOf = Boolean.valueOf(mo1038V0());
        List<Extension> listMo1037U8 = mo1037U8();
        ArrayList arrayList = new ArrayList();
        for (Extension extension : listMo1037U8) {
            try {
                name = extension.getMeta().getName();
            } catch (Throwable unused) {
                name = null;
            }
            Tuples tuplesM27680a = name != null ? Tuples3.m27680a(extension, name) : null;
            if (tuplesM27680a != null) {
                arrayList.add(tuplesM27680a);
            }
        }
        return new ExtensionsSettingsImpExData(boolValueOf, this.converter.mo10112d(arrayList));
    }

    /* JADX INFO: renamed from: wb */
    public final b m1067wb() {
        return (b) this.assistant.getValue();
    }

    /* JADX INFO: renamed from: xb */
    public final Extension m1068xb(String url, String fileName, boolean enabled) {
        AssetsProvider assetsProvider = AssetsProvider.f41761a;
        String strM39880d = assetsProvider.m39880d("/preset/userscripts/" + fileName + ".meta");
        if (strM39880d == null) {
            f651t.warn("Failed to read meta for preset extension " + fileName);
            return null;
        }
        String strM39880d2 = assetsProvider.m39880d("/preset/userscripts/" + fileName + ".source");
        if (strM39880d2 == null) {
            f651t.warn("Failed to read source for preset extension " + fileName);
            return null;
        }
        Extension extensionM996b = Extension.INSTANCE.m996b(this.jsonSerializer, url, enabled, strM39880d2, strM39880d, System.currentTimeMillis());
        if (extensionM996b == null) {
            f651t.warn("Failed to initialize preset extension '" + fileName + "'");
        }
        return extensionM996b;
    }

    @Override // p020C.ExtensionsManager
    /* JADX INFO: renamed from: y9 */
    public ExtensionsManager.a mo1045y9(String url) {
        String source;
        Intrinsics3.m34267g(url, "url");
        Extension extensionM996b = null;
        ExtensionDownloader.c cVar = (ExtensionDownloader.c) m1051C7(this, url, null, 2, null).m35048c();
        f651t.mo1131o(new j(cVar));
        String source2 = cVar.getSource();
        if (source2 == null || StringsJVM.m8997y(source2)) {
            m1069yb(url);
            source = null;
        } else {
            source = cVar.getSource();
        }
        if (source != null) {
            try {
                String strMakeMetaJson = this.parser.makeMetaJson(url, source, null, true);
                if (strMakeMetaJson != null) {
                    Intrinsics3.m34264d(strMakeMetaJson);
                    extensionM996b = Extension.INSTANCE.m996b(this.jsonSerializer, url, true, source, strMakeMetaJson, System.currentTimeMillis());
                }
            } catch (UserscriptParser.UnsupportedUserstyleException unused) {
                f651t.info("Unsupported user style for extension at " + url);
                m1069yb(url);
                return ExtensionsManager.a.d.f640a;
            } catch (Throwable th) {
                f651t.warn("Exception while trying to parse an extension", th);
                m1069yb(url);
                return ExtensionsManager.a.C10842a.f637a;
            }
        }
        if (extensionM996b == null) {
            m1069yb(url);
            return ExtensionsManager.a.C10842a.f637a;
        }
        String name = extensionM996b.getMeta().getName();
        if (name == null) {
            name = "";
        }
        byte[] bytes = name.getBytes(Charsets.UTF_8);
        Intrinsics3.m34266f(bytes, "getBytes(...)");
        return bytes.length > 240 ? ExtensionsManager.a.b.f638a : new ExtensionsManager.a.c(extensionM996b);
    }

    /* JADX INFO: renamed from: yb */
    public final synchronized void m1069yb(String url) {
        this.downloadRulesTaskNames.remove(url);
    }

    @Override // p124M3.UpdatableModule
    /* JADX INFO: renamed from: z */
    public List<InterfaceC10177a<Tuples<UpdateState, Boolean>>> mo1070z() {
        String version;
        String downloadUrl;
        String strM1017m;
        String strM1017m2;
        HashMap map = new HashMap();
        List<Extension> listMo1037U8 = mo1037U8();
        ArrayList<Extension> arrayList = new ArrayList();
        for (Object obj : listMo1037U8) {
            Extension extension = (Extension) obj;
            if (extension.getEnabled() && (strM1017m2 = extension.getMeta().m1017m()) != null && !StringsJVM.m8997y(strM1017m2)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Extension extension2 : arrayList) {
            String name = extension2.getMeta().getName();
            MetaToUpdate metaToUpdate = null;
            if (name != null && (version = extension2.getMeta().getVersion()) != null && (downloadUrl = extension2.getMeta().getDownloadUrl()) != null && (strM1017m = extension2.getMeta().m1017m()) != null) {
                metaToUpdate = new MetaToUpdate(name, version, downloadUrl, strM1017m);
            }
            if (metaToUpdate != null) {
                arrayList2.add(metaToUpdate);
            }
        }
        ArrayList arrayList3 = new ArrayList(Iterables2.m28635x(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(new g((MetaToUpdate) it.next(), map));
        }
        return _Collections.m28175I0(arrayList3, new h(map));
    }

    @Override // p020C.ExtensionsManager
    /* JADX INFO: renamed from: z5 */
    public List<Extension> mo1046z5() {
        List<Extension> listMo1037U8 = mo1037U8();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMo1037U8) {
            if (((Extension) obj).getEnabled()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
