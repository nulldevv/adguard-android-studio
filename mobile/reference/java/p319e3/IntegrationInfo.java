package p319e3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: e3.d, reason: use source file name */
/* JADX INFO: compiled from: IntegrationInfo.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\t\u0006\t\n\u000b\f\r\u000e\u000f\u0010B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\t\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019¨\u0006\u001a"}, m34209d2 = {"Le3/d;", "", "", "explanation", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "g", "h", IntegerTokenConverter.CONVERTER_KEY, "Le3/d$a;", "Le3/d$b;", "Le3/d$c;", "Le3/d$d;", "Le3/d$e;", "Le3/d$f;", "Le3/d$g;", "Le3/d$h;", "Le3/d$i;", "android_apps_integration_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class IntegrationInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String explanation;

    /* JADX INFO: renamed from: e3.d$a */
    /* JADX INFO: compiled from: IntegrationInfo.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Le3/d$a;", "Le3/d;", "<init>", "()V", "android_apps_integration_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a extends IntegrationInfo {

        /* JADX INFO: renamed from: b */
        public static final a f31184b = new a();

        public a() {
            super("Another app is not installed", null);
        }
    }

    /* JADX INFO: renamed from: e3.d$b */
    /* JADX INFO: compiled from: IntegrationInfo.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"Le3/d$b;", "Le3/d;", "", "explanation", "<init>", "(Ljava/lang/String;)V", "android_apps_integration_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b extends IntegrationInfo {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String explanation) {
            super(explanation, null);
            Intrinsics3.m34267g(explanation, "explanation");
        }
    }

    /* JADX INFO: renamed from: e3.d$c */
    /* JADX INFO: compiled from: IntegrationInfo.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Le3/d$c;", "Le3/d;", "<init>", "()V", "android_apps_integration_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c extends IntegrationInfo {

        /* JADX INFO: renamed from: b */
        public static final c f31185b = new c();

        public c() {
            super("Integration disabled", null);
        }
    }

    /* JADX INFO: renamed from: e3.d$d */
    /* JADX INFO: compiled from: IntegrationInfo.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Le3/d$d;", "Le3/d;", "<init>", "()V", "android_apps_integration_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class d extends IntegrationInfo {

        /* JADX INFO: renamed from: b */
        public static final d f31186b = new d();

        public d() {
            super("Integration enabled", null);
        }
    }

    /* JADX INFO: renamed from: e3.d$e */
    /* JADX INFO: compiled from: IntegrationInfo.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Le3/d$e;", "Le3/d;", "<init>", "()V", "android_apps_integration_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class e extends IntegrationInfo {

        /* JADX INFO: renamed from: b */
        public static final e f31187b = new e();

        public e() {
            super("Integration not found in another app", null);
        }
    }

    /* JADX INFO: renamed from: e3.d$f */
    /* JADX INFO: compiled from: IntegrationInfo.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Le3/d$f;", "Le3/d;", "<init>", "()V", "android_apps_integration_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class f extends IntegrationInfo {

        /* JADX INFO: renamed from: b */
        public static final f f31188b = new f();

        public f() {
            super("Integration not found in my app", null);
        }
    }

    /* JADX INFO: renamed from: e3.d$g */
    /* JADX INFO: compiled from: IntegrationInfo.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Le3/d$g;", "Le3/d;", "<init>", "()V", "android_apps_integration_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class g extends IntegrationInfo {

        /* JADX INFO: renamed from: b */
        public static final g f31189b = new g();

        public g() {
            super("Integration not set but should be", null);
        }
    }

    /* JADX INFO: renamed from: e3.d$h */
    /* JADX INFO: compiled from: IntegrationInfo.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Le3/d$h;", "Le3/d;", "<init>", "()V", "android_apps_integration_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class h extends IntegrationInfo {

        /* JADX INFO: renamed from: b */
        public static final h f31190b = new h();

        public h() {
            super("My integration is newer than its", null);
        }
    }

    /* JADX INFO: renamed from: e3.d$i */
    /* JADX INFO: compiled from: IntegrationInfo.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Le3/d$i;", "Le3/d;", "<init>", "()V", "android_apps_integration_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class i extends IntegrationInfo {

        /* JADX INFO: renamed from: b */
        public static final i f31191b = new i();

        public i() {
            super("My integration is older than its", null);
        }
    }

    public /* synthetic */ IntegrationInfo(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getExplanation() {
        return this.explanation;
    }

    public IntegrationInfo(String str) {
        this.explanation = str;
    }
}
