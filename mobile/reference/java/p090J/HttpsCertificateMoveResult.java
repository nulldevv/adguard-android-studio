package p090J;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: J.f, reason: use source file name */
/* JADX INFO: compiled from: HttpsCertificateMoveResult.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0006\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, m34209d2 = {"LJ/f;", "", "", "messageForLog", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "LJ/f$a;", "LJ/f$b;", "LJ/f$c;", "LJ/f$d;", "LJ/f$e;", "LJ/f$f;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class HttpsCertificateMoveResult {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String messageForLog;

    /* JADX INFO: renamed from: J.f$a */
    /* JADX INFO: compiled from: HttpsCertificateMoveResult.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LJ/f$a;", "LJ/f;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a extends HttpsCertificateMoveResult {

        /* JADX INFO: renamed from: b */
        public static final a f5552b = new a();

        public a() {
            super("No CA key-pair in cache", null);
        }
    }

    /* JADX INFO: renamed from: J.f$b */
    /* JADX INFO: compiled from: HttpsCertificateMoveResult.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LJ/f$b;", "LJ/f;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b extends HttpsCertificateMoveResult {

        /* JADX INFO: renamed from: b */
        public static final b f5553b = new b();

        public b() {
            super("CA is missing in user storage", null);
        }
    }

    /* JADX INFO: renamed from: J.f$c */
    /* JADX INFO: compiled from: HttpsCertificateMoveResult.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LJ/f$c;", "LJ/f;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c extends HttpsCertificateMoveResult {

        /* JADX INFO: renamed from: b */
        public static final c f5554b = new c();

        public c() {
            super("Device is not rooted", null);
        }
    }

    /* JADX INFO: renamed from: J.f$d */
    /* JADX INFO: compiled from: HttpsCertificateMoveResult.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LJ/f$d;", "LJ/f;", "", "th", "<init>", "(Ljava/lang/Throwable;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class d extends HttpsCertificateMoveResult {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Throwable th) {
            super("An error occurred during CA moving: " + th, null);
            Intrinsics3.m34267g(th, "th");
        }
    }

    /* JADX INFO: renamed from: J.f$e */
    /* JADX INFO: compiled from: HttpsCertificateMoveResult.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LJ/f$e;", "LJ/f;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class e extends HttpsCertificateMoveResult {

        /* JADX INFO: renamed from: b */
        public static final e f5555b = new e();

        public e() {
            super("HTTPS CA has been moved to the system store", null);
        }
    }

    /* JADX INFO: renamed from: J.f$f */
    /* JADX INFO: compiled from: HttpsCertificateMoveResult.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LJ/f$f;", "LJ/f;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class f extends HttpsCertificateMoveResult {

        /* JADX INFO: renamed from: b */
        public static final f f5556b = new f();

        public f() {
            super("Failed to remount system directory", null);
        }
    }

    public /* synthetic */ HttpsCertificateMoveResult(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getMessageForLog() {
        return this.messageForLog;
    }

    public HttpsCertificateMoveResult(String str) {
        this.messageForLog = str;
    }
}
