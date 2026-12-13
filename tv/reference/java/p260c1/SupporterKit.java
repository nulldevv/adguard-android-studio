package p260c1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import io.sentry.instrumentation.file.SentryFileOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import p016B6.InterfaceC0107a;
import p041E4.Scp343;
import p197V7.StringsJVM;
import p372m2.CacheBox;
import p372m2.CacheExpire;
import p376m6.Unit;
import p386n6._Collections;
import p496y6.Closeable;
import p509F2.Logger2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: c1.i, reason: use source file name */
/* JADX INFO: compiled from: SupporterKit.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0013B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u00178\u0006¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u00178\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u001c\u0010\u001a¨\u0006\u001e"}, m19802d2 = {"Lc1/i;", "", "LF2/n;", "log", "Lkotlin/Function0;", "", "ip6tablesExecutableFileCode", "<init>", "(LF2/n;LB6/a;)V", "", "c", "()Z", "", "initialFilePath", "getByteArrayToCopy", "g", "(Ljava/lang/String;LB6/a;)Ljava/lang/String;", "e", "()Ljava/lang/String;", "a", "LF2/n;", "b", "LB6/a;", "Lm2/a;", "Lm2/a;", DateTokenConverter.CONVERTER_KEY, "()Lm2/a;", "ip6tablesPathBox", "f", "iproutePathBox", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class SupporterKit {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Logger2 log;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final InterfaceC0107a<byte[]> ip6tablesExecutableFileCode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final CacheBox<String> ip6tablesPathBox;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final CacheBox<String> iproutePathBox;

    /* JADX INFO: renamed from: c1.i$b */
    /* JADX INFO: compiled from: SupporterKit.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class b extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: c1.i$b$a */
        /* JADX INFO: compiled from: SupporterKit.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0010\u0012\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"", "a", "()[B"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<byte[]> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ SupporterKit f8490e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SupporterKit supporterKit) {
                super(0);
                this.f8490e = supporterKit;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final byte[] invoke() {
                return (byte[]) this.f8490e.ip6tablesExecutableFileCode.invoke();
            }
        }

        public b() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            SupporterKit supporterKit = SupporterKit.this;
            return supporterKit.m10200g("/system/bin/ip6tables", new a(supporterKit));
        }
    }

    /* JADX INFO: renamed from: c1.i$c */
    /* JADX INFO: compiled from: SupporterKit.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class c extends Lambda implements InterfaceC0107a<String> {
        public c() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            return SupporterKit.this.m10198e();
        }
    }

    public SupporterKit(Logger2 log, InterfaceC0107a<byte[]> ip6tablesExecutableFileCode) {
        Intrinsics.m19859f(log, "log");
        Intrinsics.m19859f(ip6tablesExecutableFileCode, "ip6tablesExecutableFileCode");
        this.log = log;
        this.ip6tablesExecutableFileCode = ip6tablesExecutableFileCode;
        CacheExpire.b bVar = CacheExpire.b.f18368b;
        this.ip6tablesPathBox = new CacheBox<>(bVar, false, false, new b(), 6, null);
        this.iproutePathBox = new CacheBox<>(bVar, false, false, new c(), 6, null);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m10196c() {
        this.log.info("Request 'check whether ip6tables has a nat table' received");
        String strM21424b = this.ip6tablesPathBox.m21424b();
        if (strM21424b == null) {
            this.log.error("The 'ip6tables' file is not found, can't check");
            return false;
        }
        return StringsJVM.m7134K(_Collections.m21932v0(Scp343.f979a.m1163b(strM21424b + " -t nat -L >> /dev/null 2>&1; echo $?"), "\n", null, null, 0, null, null, 62, null), "0", false, 2, null);
    }

    /* JADX INFO: renamed from: d */
    public final CacheBox<String> m10197d() {
        return this.ip6tablesPathBox;
    }

    /* JADX INFO: renamed from: e */
    public final String m10198e() {
        File file = new File("/system/bin/ip");
        if (file.exists()) {
            return file.getAbsolutePath();
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final CacheBox<String> m10199f() {
        return this.iproutePathBox;
    }

    /* JADX INFO: renamed from: g */
    public final String m10200g(String initialFilePath, InterfaceC0107a<byte[]> getByteArrayToCopy) throws IOException {
        Intrinsics.m19859f(initialFilePath, "initialFilePath");
        Intrinsics.m19859f(getByteArrayToCopy, "getByteArrayToCopy");
        File file = new File(initialFilePath);
        if (file.exists()) {
            return initialFilePath;
        }
        byte[] bArrInvoke = getByteArrayToCopy.invoke();
        if (bArrInvoke.length == 0) {
            this.log.warn("Byte Array is empty, can't to copy it to the '" + initialFilePath + "' path");
            return null;
        }
        FileOutputStream fileOutputStreamM17609a = SentryFileOutputStream.b.m17609a(new FileOutputStream(file), file);
        try {
            fileOutputStreamM17609a.write(bArrInvoke);
            fileOutputStreamM17609a.flush();
            Unit unit = Unit.f18551a;
            Closeable.m26207a(fileOutputStreamM17609a, null);
            return initialFilePath;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Closeable.m26207a(fileOutputStreamM17609a, th);
                throw th2;
            }
        }
    }
}
