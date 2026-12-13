package p361i1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import io.sentry.instrumentation.file.SentryFileOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.Logger2;
import p086I5.Scp343;
import p139N8.StringsJVM;
import p323e7.Unit;
import p334f7._Collections;
import p374j3.CacheBox;
import p374j3.CacheExpire;
import p455q7.Closeable;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: i1.i, reason: use source file name */
/* JADX INFO: compiled from: SupporterKit.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0013B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u00178\u0006¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u00178\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u001c\u0010\u001a¨\u0006\u001e"}, m34209d2 = {"Li1/i;", "", "LC3/n;", "log", "Lkotlin/Function0;", "", "ip6tablesExecutableFileCode", "<init>", "(LC3/n;Lt7/a;)V", "", "c", "()Z", "", "initialFilePath", "getByteArrayToCopy", "g", "(Ljava/lang/String;Lt7/a;)Ljava/lang/String;", "e", "()Ljava/lang/String;", "a", "LC3/n;", "b", "Lt7/a;", "Lj3/a;", "Lj3/a;", DateTokenConverter.CONVERTER_KEY, "()Lj3/a;", "ip6tablesPathBox", "f", "iproutePathBox", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SupporterKit {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Logger2 log;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final InterfaceC10177a<byte[]> ip6tablesExecutableFileCode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final CacheBox<String> ip6tablesPathBox;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final CacheBox<String> iproutePathBox;

    /* JADX INFO: renamed from: i1.i$b */
    /* JADX INFO: compiled from: SupporterKit.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class b extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: i1.i$b$a */
        /* JADX INFO: compiled from: SupporterKit.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\u0012\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"", "a", "()[B"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<byte[]> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ SupporterKit f32981e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SupporterKit supporterKit) {
                super(0);
                this.f32981e = supporterKit;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final byte[] invoke() {
                return (byte[]) this.f32981e.ip6tablesExecutableFileCode.invoke();
            }
        }

        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            SupporterKit supporterKit = SupporterKit.this;
            return supporterKit.m29788g("/system/bin/ip6tables", new a(supporterKit));
        }
    }

    /* JADX INFO: renamed from: i1.i$c */
    /* JADX INFO: compiled from: SupporterKit.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class c extends Lambda implements InterfaceC10177a<String> {
        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return SupporterKit.this.m29786e();
        }
    }

    public SupporterKit(Logger2 log, InterfaceC10177a<byte[]> ip6tablesExecutableFileCode) {
        Intrinsics3.m34267g(log, "log");
        Intrinsics3.m34267g(ip6tablesExecutableFileCode, "ip6tablesExecutableFileCode");
        this.log = log;
        this.ip6tablesExecutableFileCode = ip6tablesExecutableFileCode;
        CacheExpire.b bVar = CacheExpire.b.f36033b;
        this.ip6tablesPathBox = new CacheBox<>(bVar, false, false, new b(), 6, null);
        this.iproutePathBox = new CacheBox<>(bVar, false, false, new c(), 6, null);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m29784c() {
        this.log.info("Request 'check whether ip6tables has a nat table' received");
        String strM33053b = this.ip6tablesPathBox.m33053b();
        if (strM33053b == null) {
            this.log.error("The 'ip6tables' file is not found, can't check");
            return false;
        }
        return StringsJVM.m8988K(_Collections.m28223u0(Scp343.f5406a.m6353b(strM33053b + " -t nat -L >> /dev/null 2>&1; echo $?"), "\n", null, null, 0, null, null, 62, null), "0", false, 2, null);
    }

    /* JADX INFO: renamed from: d */
    public final CacheBox<String> m29785d() {
        return this.ip6tablesPathBox;
    }

    /* JADX INFO: renamed from: e */
    public final String m29786e() {
        File file = new File("/system/bin/ip");
        if (file.exists()) {
            return file.getAbsolutePath();
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final CacheBox<String> m29787f() {
        return this.iproutePathBox;
    }

    /* JADX INFO: renamed from: g */
    public final String m29788g(String initialFilePath, InterfaceC10177a<byte[]> getByteArrayToCopy) throws IOException {
        Intrinsics3.m34267g(initialFilePath, "initialFilePath");
        Intrinsics3.m34267g(getByteArrayToCopy, "getByteArrayToCopy");
        File file = new File(initialFilePath);
        if (file.exists()) {
            return initialFilePath;
        }
        byte[] bArrInvoke = getByteArrayToCopy.invoke();
        if (bArrInvoke.length == 0) {
            this.log.warn("Byte Array is empty, can't to copy it to the '" + initialFilePath + "' path");
            return null;
        }
        FileOutputStream fileOutputStreamM31789a = SentryFileOutputStream.b.m31789a(new FileOutputStream(file), file);
        try {
            fileOutputStreamM31789a.write(bArrInvoke);
            fileOutputStreamM31789a.flush();
            Unit unit = Unit.f31232a;
            Closeable.m37581a(fileOutputStreamM31789a, null);
            return initialFilePath;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Closeable.m37581a(fileOutputStreamM31789a, th);
                throw th2;
            }
        }
    }
}
