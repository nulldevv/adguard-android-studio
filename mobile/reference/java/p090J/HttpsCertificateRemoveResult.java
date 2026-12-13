package p090J;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: J.g, reason: use source file name */
/* JADX INFO: compiled from: HttpsCertificateRemoveResult.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0006\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, m34209d2 = {"LJ/g;", "", "", "messageForLog", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "LJ/g$a;", "LJ/g$b;", "LJ/g$c;", "LJ/g$d;", "LJ/g$e;", "LJ/g$f;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class HttpsCertificateRemoveResult {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String messageForLog;

    /* JADX INFO: renamed from: J.g$a */
    /* JADX INFO: compiled from: HttpsCertificateRemoveResult.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LJ/g$a;", "LJ/g;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a extends HttpsCertificateRemoveResult {

        /* JADX INFO: renamed from: b */
        public static final a f5558b = new a();

        public a() {
            super("No CA key-pair in cache", null);
        }
    }

    /* JADX INFO: renamed from: J.g$b */
    /* JADX INFO: compiled from: HttpsCertificateRemoveResult.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"LJ/g$b;", "LJ/g;", "", "systemStoragePath", "<init>", "(Ljava/lang/String;)V", "b", "Ljava/lang/String;", "getSystemStoragePath", "()Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b extends HttpsCertificateRemoveResult {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String systemStoragePath;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String systemStoragePath) {
            super("Failed to find CA in system store by path: " + systemStoragePath, null);
            Intrinsics3.m34267g(systemStoragePath, "systemStoragePath");
            this.systemStoragePath = systemStoragePath;
        }
    }

    /* JADX INFO: renamed from: J.g$c */
    /* JADX INFO: compiled from: HttpsCertificateRemoveResult.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LJ/g$c;", "LJ/g;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c extends HttpsCertificateRemoveResult {

        /* JADX INFO: renamed from: b */
        public static final c f5560b = new c();

        public c() {
            super("Device is not rooted", null);
        }
    }

    /* JADX INFO: renamed from: J.g$d */
    /* JADX INFO: compiled from: HttpsCertificateRemoveResult.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"LJ/g$d;", "LJ/g;", "Ljava/lang/Exception;", "exception", "<init>", "(Ljava/lang/Exception;)V", "b", "Ljava/lang/Exception;", "getException", "()Ljava/lang/Exception;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class d extends HttpsCertificateRemoveResult {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Exception exception;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Exception exception) {
            super("An error occurred during CA removing: " + exception, null);
            Intrinsics3.m34267g(exception, "exception");
            this.exception = exception;
        }
    }

    /* JADX INFO: renamed from: J.g$e */
    /* JADX INFO: compiled from: HttpsCertificateRemoveResult.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LJ/g$e;", "LJ/g;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class e extends HttpsCertificateRemoveResult {

        /* JADX INFO: renamed from: b */
        public static final e f5562b = new e();

        public e() {
            super("Failed to remount system directory", null);
        }
    }

    /* JADX INFO: renamed from: J.g$f */
    /* JADX INFO: compiled from: HttpsCertificateRemoveResult.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LJ/g$f;", "LJ/g;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class f extends HttpsCertificateRemoveResult {

        /* JADX INFO: renamed from: b */
        public static final f f5563b = new f();

        public f() {
            super("CA has been removed", null);
        }
    }

    public /* synthetic */ HttpsCertificateRemoveResult(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getMessageForLog() {
        return this.messageForLog;
    }

    public HttpsCertificateRemoveResult(String str) {
        this.messageForLog = str;
    }
}
