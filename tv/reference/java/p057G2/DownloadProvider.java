package p057G2;

import androidx.annotation.IntRange;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import io.sentry.instrumentation.file.SentryFileOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import p016B6.InterfaceC0107a;
import p165S2.Http3;
import p165S2.Methods3;
import p165S2.Methods4;
import p165S2.RequestResult2;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p386n6.Collections5;
import p402p2.Threading;
import p402p2.WorkExecutor;
import p444t4.C7191u;
import p444t4.Threader;
import p492y2.DI;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: G2.a, reason: use source file name */
/* JADX INFO: compiled from: DownloadProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001#B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\u0012\u001a\u00020\u000f*\u00020\r2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR \u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010!¨\u0006$"}, m19802d2 = {"LG2/a;", "", "<init>", "()V", "Ljava/io/File;", Action.FILE_ATTRIBUTE, "", "url", "LG2/b;", "listener", "", "e", "(Ljava/io/File;Ljava/lang/String;LG2/b;)I", "LG2/a$a;", "Lkotlin/Function1;", "Lm6/E;", "lambda", "message", "f", "(LG2/a$a;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V", "LF2/n;", "b", "LF2/n;", "LOG", "Lt4/t;", "c", "Lt4/t;", "threader", "Ljava/util/concurrent/atomic/AtomicInteger;", DateTokenConverter.CONVERTER_KEY, "Ljava/util/concurrent/atomic/AtomicInteger;", "ids", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/ConcurrentHashMap;", "tasks", "a", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DownloadProvider {

    /* JADX INFO: renamed from: a */
    public static final DownloadProvider f1435a = new DownloadProvider();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Logger2 LOG = LoggerFactory.f1319a.m1582b(Reflection.m19809b(DownloadProvider.class));

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Threader threader = new C7191u().m24762a();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final AtomicInteger ids = new AtomicInteger(0);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final ConcurrentHashMap<Integer, a> tasks = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: G2.a$a */
    /* JADX INFO: compiled from: DownloadProvider.kt */
    @Metadata(m19801d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000 =2\u00020\u0001:\u0002\u001e\"B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u000e2\b\b\u0003\u0010\u0013\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0012JA\u0010\u001c\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u0017*\b\u0012\u0004\u0012\u00020\b0\u00182\u0018\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e0\u00192\u0006\u0010\u001b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R$\u00100\u001a\u0012\u0012\u0004\u0012\u00020\b0,j\b\u0012\u0004\u0012\u00020\b`-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00106\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010\u001fR\u0016\u00108\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010\u001fR\u0018\u0010<\u001a\u000609R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006>"}, m19802d2 = {"LG2/a$a;", "", "", "id", "Ljava/io/File;", Action.FILE_ATTRIBUTE, "", "url", "LG2/b;", "listener", "Lp2/O;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(ILjava/io/File;Ljava/lang/String;LG2/b;Lp2/O;)V", "Lm6/E;", "k", "(LG2/b;)V", "m", "()V", TypedValues.Cycle.S_WAVE_OFFSET, "r", "(I)V", "l", "T", "", "Lkotlin/Function2;", "action", "arg", "q", "(Ljava/util/List;Lkotlin/jvm/functions/Function2;Ljava/lang/Object;)V", "a", "I", "o", "()I", "b", "Ljava/io/File;", "n", "()Ljava/io/File;", "c", "Ljava/lang/String;", "p", "()Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "Lp2/O;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "e", "Ljava/util/ArrayList;", "listeners", "Ljava/io/OutputStream;", "f", "Ljava/io/OutputStream;", "stream", "g", "fullSize", "h", "downloaded", "LG2/a$a$b;", IntegerTokenConverter.CONVERTER_KEY, "LG2/a$a$b;", "holder", "j", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final File file;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final String url;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final WorkExecutor context;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final ArrayList<DownloadProvider2> listeners;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public OutputStream stream;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public int fullSize;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public int downloaded;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final b holder;

        /* JADX INFO: renamed from: G2.a$a$b */
        /* JADX INFO: compiled from: DownloadProvider.kt */
        @Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u000b\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\bJ\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\bR\u0016\u0010\u0015\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0014¨\u0006\u0016"}, m19802d2 = {"LG2/a$a$b;", "LS2/e;", "<init>", "(LG2/a$a;)V", "LS2/f;", "state", "Lm6/E;", DateTokenConverter.CONVERTER_KEY, "(LS2/f;)V", "", "received", "", "array", "b", "(I[B)V", "size", "c", "(I)V", "f", "e", "I", "attemptsCounter", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public final class b extends Methods3 {

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public int attemptsCounter = 1;

            /* JADX INFO: renamed from: G2.a$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DownloadProvider.kt */
            @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
            public /* synthetic */ class C7671a {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f1452a;

                /* JADX INFO: renamed from: b */
                public static final /* synthetic */ int[] f1453b;

                static {
                    int[] iArr = new int[Methods4.values().length];
                    try {
                        iArr[Methods4.Done.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[Methods4.InProgress.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[Methods4.Canceled.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f1452a = iArr;
                    int[] iArr2 = new int[Methods4.a.values().length];
                    try {
                        iArr2[Methods4.a.NoOpenConnection.ordinal()] = 1;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr2[Methods4.a.ByException.ordinal()] = 2;
                    } catch (NoSuchFieldError unused5) {
                    }
                    try {
                        iArr2[Methods4.a.NoCause.ordinal()] = 3;
                    } catch (NoSuchFieldError unused6) {
                    }
                    try {
                        iArr2[Methods4.a.ByUser.ordinal()] = 4;
                    } catch (NoSuchFieldError unused7) {
                    }
                    f1453b = iArr2;
                }
            }

            /* JADX INFO: renamed from: G2.a$a$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DownloadProvider.kt */
            @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
            public /* synthetic */ class C7672b extends FunctionReferenceImpl implements Function1<String, Unit> {
                public C7672b(Object obj) {
                    super(1, obj, Logger2.class, "info", "info(Ljava/lang/String;)V", 0);
                }

                @Override // p522kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    m1710t(str);
                    return Unit.f18551a;
                }

                /* JADX INFO: renamed from: t */
                public final void m1710t(String p9) {
                    Intrinsics.m19859f(p9, "p0");
                    ((Logger2) this.receiver).info(p9);
                }
            }

            /* JADX INFO: renamed from: G2.a$a$b$c */
            /* JADX INFO: compiled from: DownloadProvider.kt */
            @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
            public /* synthetic */ class c extends FunctionReferenceImpl implements Function2<DownloadProvider2, Methods4, Unit> {

                /* JADX INFO: renamed from: e */
                public static final c f1454e = new c();

                public c() {
                    super(2, DownloadProvider2.class, "onStateChanged", "onStateChanged(Lcom/adguard/mobile/multikit/common/net/http/Download$State;)V", 0);
                }

                @Override // p522kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo26418invoke(DownloadProvider2 downloadProvider2, Methods4 methods4) {
                    m1711t(downloadProvider2, methods4);
                    return Unit.f18551a;
                }

                /* JADX INFO: renamed from: t */
                public final void m1711t(DownloadProvider2 p9, Methods4 p10) {
                    Intrinsics.m19859f(p9, "p0");
                    Intrinsics.m19859f(p10, "p1");
                    p9.mo1721b(p10);
                }
            }

            /* JADX INFO: renamed from: G2.a$a$b$d */
            /* JADX INFO: compiled from: DownloadProvider.kt */
            @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
            public /* synthetic */ class d extends FunctionReferenceImpl implements Function1<String, Unit> {
                public d(Object obj) {
                    super(1, obj, Logger2.class, "debug", "debug(Ljava/lang/String;)V", 0);
                }

                @Override // p522kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    m1712t(str);
                    return Unit.f18551a;
                }

                /* JADX INFO: renamed from: t */
                public final void m1712t(String p9) {
                    Intrinsics.m19859f(p9, "p0");
                    ((Logger2) this.receiver).debug(p9);
                }
            }

            /* JADX INFO: renamed from: G2.a$a$b$e */
            /* JADX INFO: compiled from: DownloadProvider.kt */
            @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
            public /* synthetic */ class e extends FunctionReferenceImpl implements Function1<String, Unit> {
                public e(Object obj) {
                    super(1, obj, Logger2.class, "debug", "debug(Ljava/lang/String;)V", 0);
                }

                @Override // p522kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    m1713t(str);
                    return Unit.f18551a;
                }

                /* JADX INFO: renamed from: t */
                public final void m1713t(String p9) {
                    Intrinsics.m19859f(p9, "p0");
                    ((Logger2) this.receiver).debug(p9);
                }
            }

            /* JADX INFO: renamed from: G2.a$a$b$f */
            /* JADX INFO: compiled from: DownloadProvider.kt */
            @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
            public /* synthetic */ class f extends FunctionReferenceImpl implements Function1<String, Unit> {
                public f(Object obj) {
                    super(1, obj, Logger2.class, "debug", "debug(Ljava/lang/String;)V", 0);
                }

                @Override // p522kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    m1714t(str);
                    return Unit.f18551a;
                }

                /* JADX INFO: renamed from: t */
                public final void m1714t(String p9) {
                    Intrinsics.m19859f(p9, "p0");
                    ((Logger2) this.receiver).debug(p9);
                }
            }

            /* JADX INFO: renamed from: G2.a$a$b$g */
            /* JADX INFO: compiled from: DownloadProvider.kt */
            @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
            public /* synthetic */ class g extends FunctionReferenceImpl implements Function2<DownloadProvider2, Integer, Unit> {

                /* JADX INFO: renamed from: e */
                public static final g f1455e = new g();

                public g() {
                    super(2, DownloadProvider2.class, "onProgress", "onProgress(I)V", 0);
                }

                @Override // p522kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo26418invoke(DownloadProvider2 downloadProvider2, Integer num) {
                    m1715t(downloadProvider2, num.intValue());
                    return Unit.f18551a;
                }

                /* JADX INFO: renamed from: t */
                public final void m1715t(DownloadProvider2 p9, int i9) {
                    Intrinsics.m19859f(p9, "p0");
                    p9.mo1720a(i9);
                }
            }

            /* JADX INFO: renamed from: G2.a$a$b$h */
            /* JADX INFO: compiled from: DownloadProvider.kt */
            @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
            public /* synthetic */ class h extends FunctionReferenceImpl implements Function2<DownloadProvider2, Methods4, Unit> {

                /* JADX INFO: renamed from: e */
                public static final h f1456e = new h();

                public h() {
                    super(2, DownloadProvider2.class, "onStateChanged", "onStateChanged(Lcom/adguard/mobile/multikit/common/net/http/Download$State;)V", 0);
                }

                @Override // p522kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo26418invoke(DownloadProvider2 downloadProvider2, Methods4 methods4) {
                    m1716t(downloadProvider2, methods4);
                    return Unit.f18551a;
                }

                /* JADX INFO: renamed from: t */
                public final void m1716t(DownloadProvider2 p9, Methods4 p10) {
                    Intrinsics.m19859f(p9, "p0");
                    Intrinsics.m19859f(p10, "p1");
                    p9.mo1721b(p10);
                }
            }

            public b() {
            }

            @Override // p165S2.Methods3
            /* JADX INFO: renamed from: b */
            public void mo1705b(int received, byte[] array) throws IOException {
                Intrinsics.m19859f(array, "array");
                a.this.downloaded += received;
                OutputStream outputStream = a.this.stream;
                if (outputStream == null) {
                    Intrinsics.m19876w("stream");
                    outputStream = null;
                }
                outputStream.write(array, 0, received);
                if (a.this.fullSize != 0) {
                    a aVar = a.this;
                    aVar.m1703q(aVar.listeners, g.f1455e, Integer.valueOf((int) (((((double) a.this.downloaded) * 1.0d) / ((double) a.this.fullSize)) * ((double) 100))));
                }
            }

            @Override // p165S2.Methods3
            /* JADX INFO: renamed from: c */
            public void mo1706c(int size) {
                if (a.this.fullSize == 0) {
                    a.this.fullSize = size;
                }
            }

            @Override // p165S2.Methods3
            /* JADX INFO: renamed from: d */
            public void mo1707d(Methods4 state) {
                Intrinsics.m19859f(state, "state");
                int i9 = C7671a.f1452a[state.ordinal()];
                if (i9 == 1) {
                    m1708e(state);
                    return;
                }
                if (i9 == 2) {
                    a aVar = a.this;
                    aVar.m1703q(aVar.listeners, h.f1456e, state);
                } else {
                    if (i9 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    m1709f(state);
                }
            }

            /* JADX INFO: renamed from: e */
            public final void m1708e(Methods4 state) {
                DownloadProvider.f1435a.m1685f(a.this, new C7672b(DownloadProvider.LOG), "Remove task from the tasks list due to the state: " + state);
                DownloadProvider.tasks.remove(Integer.valueOf(a.this.getId()));
                a.this.m1698l();
                a aVar = a.this;
                aVar.m1703q(aVar.listeners, c.f1454e, state);
            }

            /* JADX INFO: renamed from: f */
            public final void m1709f(Methods4 state) {
                int i9 = C7671a.f1453b[state.getCause().ordinal()];
                if (i9 != 1 && i9 != 2) {
                    if (i9 != 3 && i9 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    m1708e(state);
                    return;
                }
                DownloadProvider downloadProvider = DownloadProvider.f1435a;
                downloadProvider.m1685f(a.this, new d(DownloadProvider.LOG), "Attempt #" + this.attemptsCounter + " failed due to " + state.getCause());
                int i10 = this.attemptsCounter + 1;
                this.attemptsCounter = i10;
                if (i10 >= 10) {
                    downloadProvider.m1685f(a.this, new e(DownloadProvider.LOG), "No needs to retry downloading file");
                    m1708e(state);
                    return;
                }
                downloadProvider.m1685f(a.this, new f(DownloadProvider.LOG), "Wait 2000 ms before " + this.attemptsCounter + " download attempt");
                DownloadProvider.threader.mo24719b(2000L);
                a aVar = a.this;
                aVar.m1704r(aVar.downloaded);
            }
        }

        /* JADX INFO: renamed from: G2.a$a$c */
        /* JADX INFO: compiled from: DownloadProvider.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<String, Unit> {
            public c(Object obj) {
                super(1, obj, Logger2.class, "warn", "warn(Ljava/lang/String;)V", 0);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                m1717t(str);
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: t */
            public final void m1717t(String p9) {
                Intrinsics.m19859f(p9, "p0");
                ((Logger2) this.receiver).warn(p9);
            }
        }

        /* JADX INFO: renamed from: G2.a$a$d */
        /* JADX INFO: compiled from: DownloadProvider.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class d extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f1458i;

            /* JADX INFO: renamed from: G2.a$a$d$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DownloadProvider.kt */
            @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
            public /* synthetic */ class C7673a extends FunctionReferenceImpl implements Function1<String, Unit> {
                public C7673a(Object obj) {
                    super(1, obj, Logger2.class, "debug", "debug(Ljava/lang/String;)V", 0);
                }

                @Override // p522kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    m1718t(str);
                    return Unit.f18551a;
                }

                /* JADX INFO: renamed from: t */
                public final void m1718t(String p9) {
                    Intrinsics.m19859f(p9, "p0");
                    ((Logger2) this.receiver).debug(p9);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(int i9) {
                super(0);
                this.f1458i = i9;
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                RequestResult2<Void> requestResult2M6004x = ((Http3) new Http3(a.this.holder).mo5984c(a.this.getUrl())).m6009J(this.f1458i).m6004x();
                a aVar = a.this;
                Exception exception = requestResult2M6004x.getException();
                if (exception != null) {
                    DownloadProvider.f1435a.m1685f(aVar, new C7673a(DownloadProvider.LOG), "Exception occurred while file downloading: " + exception);
                }
            }
        }

        public a(int i9, File file, String url, DownloadProvider2 listener, WorkExecutor context) {
            Intrinsics.m19859f(file, "file");
            Intrinsics.m19859f(url, "url");
            Intrinsics.m19859f(listener, "listener");
            Intrinsics.m19859f(context, "context");
            this.id = i9;
            this.file = file;
            this.url = url;
            this.context = context;
            this.listeners = Collections5.m22320h(listener);
            this.holder = new b();
        }

        /* JADX INFO: renamed from: s */
        public static /* synthetic */ void m1696s(a aVar, int i9, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                i9 = 0;
            }
            aVar.m1704r(i9);
        }

        /* JADX INFO: renamed from: k */
        public final void m1697k(DownloadProvider2 listener) {
            Intrinsics.m19859f(listener, "listener");
            this.listeners.add(listener);
        }

        /* JADX INFO: renamed from: l */
        public final void m1698l() {
            try {
                OutputStream outputStream = this.stream;
                if (outputStream == null) {
                    Intrinsics.m19876w("stream");
                    outputStream = null;
                }
                outputStream.close();
            } catch (Exception unused) {
                DownloadProvider.f1435a.m1685f(this, new c(DownloadProvider.LOG), "Failed to close output stream for file " + this.file.getAbsolutePath());
            }
        }

        /* JADX INFO: renamed from: m */
        public final void m1699m() {
            File file = this.file;
            this.stream = SentryFileOutputStream.b.m17609a(new FileOutputStream(file), file);
            try {
                m1696s(this, 0, 1, null);
            } catch (Throwable th) {
                m1698l();
                throw th;
            }
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final File getFile() {
            return this.file;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public final int getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: q */
        public final <T> void m1703q(List<? extends DownloadProvider2> list, Function2<? super DownloadProvider2, ? super T, Unit> function2, T t9) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                function2.mo26418invoke((DownloadProvider2) it.next(), t9);
            }
        }

        /* JADX INFO: renamed from: r */
        public final void m1704r(@IntRange(from = 0) int offset) {
            this.context.mo22949a(new d(offset));
        }
    }

    /* JADX INFO: renamed from: G2.a$b */
    /* JADX INFO: compiled from: DownloadProvider.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<String, Unit> {
        public b(Object obj) {
            super(1, obj, Logger2.class, "info", "info(Ljava/lang/String;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m1719t(str);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m1719t(String p9) {
            Intrinsics.m19859f(p9, "p0");
            ((Logger2) this.receiver).info(p9);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m1683g(DownloadProvider downloadProvider, a aVar, Function1 function1, String str, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            function1 = new b(LOG);
        }
        downloadProvider.m1685f(aVar, function1, str);
    }

    /* JADX INFO: renamed from: e */
    public final synchronized int m1684e(File file, String url, DownloadProvider2 listener) {
        Intrinsics.m19859f(file, "file");
        Intrinsics.m19859f(url, "url");
        Intrinsics.m19859f(listener, "listener");
        for (Map.Entry<Integer, a> entry : tasks.entrySet()) {
            if (Intrinsics.m19854a(entry.getValue().getFile().getAbsolutePath(), file.getAbsolutePath()) && Intrinsics.m19854a(entry.getValue().getUrl(), url)) {
                a value = entry.getValue();
                m1683g(f1435a, value, null, "Downloading for " + file.getAbsolutePath() + " has been requested before with id " + entry.getKey(), 1, null);
                value.m1697k(listener);
                return entry.getKey().intValue();
            }
        }
        a aVar = new a(ids.getAndIncrement(), file, url, listener, ((Threading) DI.f21784a.m26163f(Reflection.m19809b(Threading.class), null)).getBackground());
        tasks.put(Integer.valueOf(aVar.getId()), aVar);
        m1683g(this, aVar, null, "Created to download file from " + url + " to " + file.getAbsolutePath(), 1, null);
        try {
            aVar.m1699m();
            return aVar.getId();
        } catch (Throwable th) {
            tasks.remove(Integer.valueOf(aVar.getId()));
            throw th;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m1685f(a aVar, Function1<? super String, Unit> function1, String str) {
        function1.invoke("DownloadTask #" + aVar.getId() + ": " + str);
    }
}
