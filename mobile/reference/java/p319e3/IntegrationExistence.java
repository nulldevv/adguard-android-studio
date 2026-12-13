package p319e3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: e3.c, reason: use source file name */
/* JADX INFO: compiled from: IntegrationExistence.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0006\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, m34209d2 = {"Le3/c;", "", "", "explanation", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "Le3/c$a;", "Le3/c$b;", "Le3/c$c;", "Le3/c$d;", "Le3/c$e;", "Le3/c$f;", "android_apps_integration_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class IntegrationExistence {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String explanation;

    /* JADX INFO: renamed from: e3.c$a */
    /* JADX INFO: compiled from: IntegrationExistence.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Le3/c$a;", "Le3/c;", "<init>", "()V", "android_apps_integration_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a extends IntegrationExistence {

        /* JADX INFO: renamed from: b */
        public static final a f31177b = new a();

        public a() {
            super("Another app is not installed", null);
        }
    }

    /* JADX INFO: renamed from: e3.c$b */
    /* JADX INFO: compiled from: IntegrationExistence.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Le3/c$b;", "Le3/c;", "<init>", "()V", "android_apps_integration_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b extends IntegrationExistence {

        /* JADX INFO: renamed from: b */
        public static final b f31178b = new b();

        public b() {
            super("Integration not found in another app", null);
        }
    }

    /* JADX INFO: renamed from: e3.c$c */
    /* JADX INFO: compiled from: IntegrationExistence.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Le3/c$c;", "Le3/c;", "<init>", "()V", "android_apps_integration_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c extends IntegrationExistence {

        /* JADX INFO: renamed from: b */
        public static final c f31179b = new c();

        public c() {
            super("Integration not found in my app", null);
        }
    }

    /* JADX INFO: renamed from: e3.c$d */
    /* JADX INFO: compiled from: IntegrationExistence.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Le3/c$d;", "Le3/c;", "<init>", "()V", "android_apps_integration_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class d extends IntegrationExistence {

        /* JADX INFO: renamed from: b */
        public static final d f31180b = new d();

        public d() {
            super("Integration suitable", null);
        }
    }

    /* JADX INFO: renamed from: e3.c$e */
    /* JADX INFO: compiled from: IntegrationExistence.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Le3/c$e;", "Le3/c;", "<init>", "()V", "android_apps_integration_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class e extends IntegrationExistence {

        /* JADX INFO: renamed from: b */
        public static final e f31181b = new e();

        public e() {
            super("My integration is newer than its", null);
        }
    }

    /* JADX INFO: renamed from: e3.c$f */
    /* JADX INFO: compiled from: IntegrationExistence.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Le3/c$f;", "Le3/c;", "<init>", "()V", "android_apps_integration_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class f extends IntegrationExistence {

        /* JADX INFO: renamed from: b */
        public static final f f31182b = new f();

        public f() {
            super("My integration is older than its", null);
        }
    }

    public /* synthetic */ IntegrationExistence(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getExplanation() {
        return this.explanation;
    }

    public IntegrationExistence(String str) {
        this.explanation = str;
    }
}
