package p034D3;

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
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p154P3.Http3;
import p154P3.Methods3;
import p154P3.Methods4;
import p154P3.RequestResult2;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.Collections4;
import p407m3.Threading;
import p407m3.WorkExecutor;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p530x5.C10621v;
import p530x5.Threader;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: D3.a, reason: use source file name */
/* JADX INFO: compiled from: DownloadProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001&B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J1\u0010\u0015\u001a\u00020\u000e*\u00020\u00112\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e0\u00122\u0006\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R \u0010%\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00110#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010$¨\u0006'"}, m34209d2 = {"LD3/a;", "", "<init>", "()V", "Ljava/io/File;", Action.FILE_ATTRIBUTE, "", "url", "LD3/b;", "listener", "", "f", "(Ljava/io/File;Ljava/lang/String;LD3/b;)I", "id", "Le7/E;", "e", "(I)V", "LD3/a$a;", "Lkotlin/Function1;", "lambda", "message", "g", "(LD3/a$a;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V", "LC3/n;", "b", "LC3/n;", "LOG", "Lx5/u;", "c", "Lx5/u;", "threader", "Ljava/util/concurrent/atomic/AtomicInteger;", DateTokenConverter.CONVERTER_KEY, "Ljava/util/concurrent/atomic/AtomicInteger;", "ids", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/ConcurrentHashMap;", "tasks", "a", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DownloadProvider {

    /* JADX INFO: renamed from: a */
    public static final DownloadProvider f1022a = new DownloadProvider();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Logger2 LOG = LoggerFactory.f756a.m1215b(Reflection.m34216b(DownloadProvider.class));

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Threader threader = new C10621v().m39957a();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final AtomicInteger ids = new AtomicInteger(0);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final ConcurrentHashMap<Integer, a> tasks = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: D3.a$a */
    /* JADX INFO: compiled from: DownloadProvider.kt */
    @Metadata(m34208d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000 >2\u00020\u0001:\u0002\u001f#B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u000e2\b\b\u0003\u0010\u0014\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0012JA\u0010\u001d\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u0018*\b\u0012\u0004\u0012\u00020\b0\u00192\u0018\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e0\u001a2\u0006\u0010\u001c\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R$\u00101\u001a\u0012\u0012\u0004\u0012\u00020\b0-j\b\u0012\u0004\u0012\u00020\b`.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00107\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010 R\u0016\u00109\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010 R\u0018\u0010=\u001a\u00060:R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006?"}, m34209d2 = {"LD3/a$a;", "", "", "id", "Ljava/io/File;", Action.FILE_ATTRIBUTE, "", "url", "LD3/b;", "listener", "Lm3/P;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(ILjava/io/File;Ljava/lang/String;LD3/b;Lm3/P;)V", "Le7/E;", "k", "(LD3/b;)V", "n", "()V", "l", TypedValues.Cycle.S_WAVE_OFFSET, "s", "(I)V", "m", "T", "", "Lkotlin/Function2;", "action", "arg", "r", "(Ljava/util/List;Lkotlin/jvm/functions/Function2;Ljava/lang/Object;)V", "a", "I", "p", "()I", "b", "Ljava/io/File;", "o", "()Ljava/io/File;", "c", "Ljava/lang/String;", "q", "()Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "Lm3/P;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "e", "Ljava/util/ArrayList;", "listeners", "Ljava/io/OutputStream;", "f", "Ljava/io/OutputStream;", "stream", "g", "fullSize", "h", "downloaded", "LD3/a$a$b;", IntegerTokenConverter.CONVERTER_KEY, "LD3/a$a$b;", "holder", "j", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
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

        /* JADX INFO: renamed from: D3.a$a$b */
        /* JADX INFO: compiled from: DownloadProvider.kt */
        @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\f\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\bJ\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\bR\u0016\u0010\u0016\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m34209d2 = {"LD3/a$a$b;", "LP3/e;", "<init>", "(LD3/a$a;)V", "LP3/f;", "state", "Le7/E;", "e", "(LP3/f;)V", "", "received", "", "array", "c", "(I[B)V", "size", DateTokenConverter.CONVERTER_KEY, "(I)V", "g", "f", "b", "I", "attemptsCounter", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public final class b extends Methods3 {

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public int attemptsCounter = 1;

            /* JADX INFO: renamed from: D3.a$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DownloadProvider.kt */
            @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
            public /* synthetic */ class C10845a {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f1039a;

                /* JADX INFO: renamed from: b */
                public static final /* synthetic */ int[] f1040b;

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
                    f1039a = iArr;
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
                    f1040b = iArr2;
                }
            }

            /* JADX INFO: renamed from: D3.a$a$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DownloadProvider.kt */
            @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
            public /* synthetic */ class C10846b extends FunctionReferenceImpl implements Function1<String, Unit> {
                public C10846b(Object obj) {
                    super(1, obj, Logger2.class, "info", "info(Ljava/lang/String;)V", 0);
                }

                /* JADX INFO: renamed from: b */
                public final void m1725b(String p10) {
                    Intrinsics3.m34267g(p10, "p0");
                    ((Logger2) this.receiver).info(p10);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    m1725b(str);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: D3.a$a$b$c */
            /* JADX INFO: compiled from: DownloadProvider.kt */
            @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
            public /* synthetic */ class c extends FunctionReferenceImpl implements Function2<DownloadProvider2, Methods4, Unit> {

                /* JADX INFO: renamed from: e */
                public static final c f1041e = new c();

                public c() {
                    super(2, DownloadProvider2.class, "onStateChanged", "onStateChanged(Lcom/adguard/mobile/multikit/common/net/http/Download$State;)V", 0);
                }

                /* JADX INFO: renamed from: b */
                public final void m1726b(DownloadProvider2 p10, Methods4 p11) {
                    Intrinsics3.m34267g(p10, "p0");
                    Intrinsics3.m34267g(p11, "p1");
                    p10.mo1736b(p11);
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(DownloadProvider2 downloadProvider2, Methods4 methods4) {
                    m1726b(downloadProvider2, methods4);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: D3.a$a$b$d */
            /* JADX INFO: compiled from: DownloadProvider.kt */
            @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
            public /* synthetic */ class d extends FunctionReferenceImpl implements Function1<String, Unit> {
                public d(Object obj) {
                    super(1, obj, Logger2.class, "debug", "debug(Ljava/lang/String;)V", 0);
                }

                /* JADX INFO: renamed from: b */
                public final void m1727b(String p10) {
                    Intrinsics3.m34267g(p10, "p0");
                    ((Logger2) this.receiver).debug(p10);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    m1727b(str);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: D3.a$a$b$e */
            /* JADX INFO: compiled from: DownloadProvider.kt */
            @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
            public /* synthetic */ class e extends FunctionReferenceImpl implements Function1<String, Unit> {
                public e(Object obj) {
                    super(1, obj, Logger2.class, "debug", "debug(Ljava/lang/String;)V", 0);
                }

                /* JADX INFO: renamed from: b */
                public final void m1728b(String p10) {
                    Intrinsics3.m34267g(p10, "p0");
                    ((Logger2) this.receiver).debug(p10);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    m1728b(str);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: D3.a$a$b$f */
            /* JADX INFO: compiled from: DownloadProvider.kt */
            @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
            public /* synthetic */ class f extends FunctionReferenceImpl implements Function1<String, Unit> {
                public f(Object obj) {
                    super(1, obj, Logger2.class, "debug", "debug(Ljava/lang/String;)V", 0);
                }

                /* JADX INFO: renamed from: b */
                public final void m1729b(String p10) {
                    Intrinsics3.m34267g(p10, "p0");
                    ((Logger2) this.receiver).debug(p10);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    m1729b(str);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: D3.a$a$b$g */
            /* JADX INFO: compiled from: DownloadProvider.kt */
            @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
            public /* synthetic */ class g extends FunctionReferenceImpl implements Function2<DownloadProvider2, Integer, Unit> {

                /* JADX INFO: renamed from: e */
                public static final g f1042e = new g();

                public g() {
                    super(2, DownloadProvider2.class, "onProgress", "onProgress(I)V", 0);
                }

                /* JADX INFO: renamed from: b */
                public final void m1730b(DownloadProvider2 p10, int i10) {
                    Intrinsics3.m34267g(p10, "p0");
                    p10.mo1735a(i10);
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(DownloadProvider2 downloadProvider2, Integer num) {
                    m1730b(downloadProvider2, num.intValue());
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: D3.a$a$b$h */
            /* JADX INFO: compiled from: DownloadProvider.kt */
            @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
            public /* synthetic */ class h extends FunctionReferenceImpl implements Function2<DownloadProvider2, Methods4, Unit> {

                /* JADX INFO: renamed from: e */
                public static final h f1043e = new h();

                public h() {
                    super(2, DownloadProvider2.class, "onStateChanged", "onStateChanged(Lcom/adguard/mobile/multikit/common/net/http/Download$State;)V", 0);
                }

                /* JADX INFO: renamed from: b */
                public final void m1731b(DownloadProvider2 p10, Methods4 p11) {
                    Intrinsics3.m34267g(p10, "p0");
                    Intrinsics3.m34267g(p11, "p1");
                    p10.mo1736b(p11);
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(DownloadProvider2 downloadProvider2, Methods4 methods4) {
                    m1731b(downloadProvider2, methods4);
                    return Unit.f31232a;
                }
            }

            public b() {
            }

            @Override // p154P3.Methods3
            /* JADX INFO: renamed from: c */
            public void mo1720c(int received, byte[] array) throws IOException {
                Intrinsics3.m34267g(array, "array");
                a.this.downloaded += received;
                OutputStream outputStream = a.this.stream;
                if (outputStream == null) {
                    Intrinsics3.m34284x("stream");
                    outputStream = null;
                }
                outputStream.write(array, 0, received);
                if (a.this.fullSize != 0) {
                    a aVar = a.this;
                    aVar.m1718r(aVar.listeners, g.f1042e, Integer.valueOf((int) (((((double) a.this.downloaded) * 1.0d) / ((double) a.this.fullSize)) * ((double) 100))));
                }
            }

            @Override // p154P3.Methods3
            /* JADX INFO: renamed from: d */
            public void mo1721d(int size) {
                if (a.this.fullSize == 0) {
                    a.this.fullSize = size;
                }
            }

            @Override // p154P3.Methods3
            /* JADX INFO: renamed from: e */
            public void mo1722e(Methods4 state) {
                Intrinsics3.m34267g(state, "state");
                int i10 = C10845a.f1039a[state.ordinal()];
                if (i10 == 1) {
                    m1723f(state);
                    return;
                }
                if (i10 == 2) {
                    a aVar = a.this;
                    aVar.m1718r(aVar.listeners, h.f1043e, state);
                } else {
                    if (i10 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    m1724g(state);
                }
            }

            /* JADX INFO: renamed from: f */
            public final void m1723f(Methods4 state) {
                DownloadProvider.f1022a.m1699g(a.this, new C10846b(DownloadProvider.LOG), "Remove task from the tasks list due to the state: " + state);
                DownloadProvider.tasks.remove(Integer.valueOf(a.this.getId()));
                a.this.m1713m();
                a aVar = a.this;
                aVar.m1718r(aVar.listeners, c.f1041e, state);
            }

            /* JADX INFO: renamed from: g */
            public final void m1724g(Methods4 state) {
                int i10 = C10845a.f1040b[state.getCause().ordinal()];
                if (i10 != 1 && i10 != 2) {
                    if (i10 != 3 && i10 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    m1723f(state);
                    return;
                }
                DownloadProvider downloadProvider = DownloadProvider.f1022a;
                downloadProvider.m1699g(a.this, new d(DownloadProvider.LOG), "Attempt #" + this.attemptsCounter + " failed due to " + state.getCause());
                int i11 = this.attemptsCounter + 1;
                this.attemptsCounter = i11;
                if (i11 >= 10) {
                    downloadProvider.m1699g(a.this, new e(DownloadProvider.LOG), "No needs to retry downloading file");
                    m1723f(state);
                    return;
                }
                downloadProvider.m1699g(a.this, new f(DownloadProvider.LOG), "Wait 2000 ms before " + this.attemptsCounter + " download attempt");
                DownloadProvider.threader.mo39895b(2000L);
                a aVar = a.this;
                aVar.m1719s(aVar.downloaded);
            }
        }

        /* JADX INFO: renamed from: D3.a$a$c */
        /* JADX INFO: compiled from: DownloadProvider.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<String, Unit> {
            public c(Object obj) {
                super(1, obj, Logger2.class, "warn", "warn(Ljava/lang/String;)V", 0);
            }

            /* JADX INFO: renamed from: b */
            public final void m1732b(String p10) {
                Intrinsics3.m34267g(p10, "p0");
                ((Logger2) this.receiver).warn(p10);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                m1732b(str);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: D3.a$a$d */
        /* JADX INFO: compiled from: DownloadProvider.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f1045i;

            /* JADX INFO: renamed from: D3.a$a$d$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DownloadProvider.kt */
            @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
            public /* synthetic */ class C10847a extends FunctionReferenceImpl implements Function1<String, Unit> {
                public C10847a(Object obj) {
                    super(1, obj, Logger2.class, "debug", "debug(Ljava/lang/String;)V", 0);
                }

                /* JADX INFO: renamed from: b */
                public final void m1733b(String p10) {
                    Intrinsics3.m34267g(p10, "p0");
                    ((Logger2) this.receiver).debug(p10);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    m1733b(str);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(int i10) {
                super(0);
                this.f1045i = i10;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                RequestResult2<Void> requestResult2M9569x = ((Http3) new Http3(a.this.holder).mo9549c(a.this.getUrl())).m9575J(this.f1045i).m9569x();
                a aVar = a.this;
                Exception exception = requestResult2M9569x.getException();
                if (exception != null) {
                    DownloadProvider.f1022a.m1699g(aVar, new C10847a(DownloadProvider.LOG), "Exception occurred while file downloading: " + exception);
                }
            }
        }

        public a(int i10, File file, String url, DownloadProvider2 listener, WorkExecutor context) {
            Intrinsics3.m34267g(file, "file");
            Intrinsics3.m34267g(url, "url");
            Intrinsics3.m34267g(listener, "listener");
            Intrinsics3.m34267g(context, "context");
            this.id = i10;
            this.file = file;
            this.url = url;
            this.context = context;
            this.listeners = Collections4.m28619h(listener);
            this.holder = new b();
        }

        /* JADX INFO: renamed from: t */
        public static /* synthetic */ void m1710t(a aVar, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = 0;
            }
            aVar.m1719s(i10);
        }

        /* JADX INFO: renamed from: k */
        public final void m1711k(DownloadProvider2 listener) {
            Intrinsics3.m34267g(listener, "listener");
            this.listeners.add(listener);
        }

        /* JADX INFO: renamed from: l */
        public final void m1712l() {
            this.holder.m9572a();
        }

        /* JADX INFO: renamed from: m */
        public final void m1713m() {
            try {
                OutputStream outputStream = this.stream;
                if (outputStream == null) {
                    Intrinsics3.m34284x("stream");
                    outputStream = null;
                }
                outputStream.close();
            } catch (Exception unused) {
                DownloadProvider.f1022a.m1699g(this, new c(DownloadProvider.LOG), "Failed to close output stream for file " + this.file.getAbsolutePath());
            }
        }

        /* JADX INFO: renamed from: n */
        public final void m1714n() {
            File file = this.file;
            this.stream = SentryFileOutputStream.b.m31789a(new FileOutputStream(file), file);
            try {
                m1710t(this, 0, 1, null);
            } catch (Throwable th) {
                m1713m();
                throw th;
            }
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public final File getFile() {
            return this.file;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public final int getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: q, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: r */
        public final <T> void m1718r(List<? extends DownloadProvider2> list, Function2<? super DownloadProvider2, ? super T, Unit> function2, T t10) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                function2.mo40893invoke((DownloadProvider2) it.next(), t10);
            }
        }

        /* JADX INFO: renamed from: s */
        public final void m1719s(@IntRange(from = 0) int offset) {
            this.context.mo34931d(new d(offset));
        }
    }

    /* JADX INFO: renamed from: D3.a$b */
    /* JADX INFO: compiled from: DownloadProvider.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<String, Unit> {
        public b(Object obj) {
            super(1, obj, Logger2.class, "info", "info(Ljava/lang/String;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m1734b(String p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((Logger2) this.receiver).info(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m1734b(str);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m1696h(DownloadProvider downloadProvider, a aVar, Function1 function1, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function1 = new b(LOG);
        }
        downloadProvider.m1699g(aVar, function1, str);
    }

    /* JADX INFO: renamed from: e */
    public final void m1697e(int id) {
        a aVarRemove = tasks.remove(Integer.valueOf(id));
        if (aVarRemove != null) {
            m1696h(f1022a, aVarRemove, null, "Cancel task", 1, null);
            aVarRemove.m1712l();
        }
    }

    /* JADX INFO: renamed from: f */
    public final synchronized int m1698f(File file, String url, DownloadProvider2 listener) {
        try {
            Intrinsics3.m34267g(file, "file");
            Intrinsics3.m34267g(url, "url");
            Intrinsics3.m34267g(listener, "listener");
            for (Map.Entry<Integer, a> entry : tasks.entrySet()) {
                if (Intrinsics3.m34262b(entry.getValue().getFile().getAbsolutePath(), file.getAbsolutePath()) && Intrinsics3.m34262b(entry.getValue().getUrl(), url)) {
                    a value = entry.getValue();
                    m1696h(f1022a, value, null, "Downloading for " + file.getAbsolutePath() + " has been requested before with id " + entry.getKey(), 1, null);
                    value.m1711k(listener);
                    return entry.getKey().intValue();
                }
            }
            a aVar = new a(ids.getAndIncrement(), file, url, listener, ((Threading) DI.f41138a.m39276f(Reflection.m34216b(Threading.class), null)).getBackground());
            tasks.put(Integer.valueOf(aVar.getId()), aVar);
            m1696h(this, aVar, null, "Created to download file from " + url + " to " + file.getAbsolutePath(), 1, null);
            try {
                aVar.m1714n();
                return aVar.getId();
            } catch (Throwable th) {
                tasks.remove(Integer.valueOf(aVar.getId()));
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m1699g(a aVar, Function1<? super String, Unit> function1, String str) {
        function1.invoke("DownloadTask #" + aVar.getId() + ": " + str);
    }
}
