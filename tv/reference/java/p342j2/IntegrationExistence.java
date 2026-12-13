package p342j2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: j2.c, reason: use source file name */
/* JADX INFO: compiled from: IntegrationExistence.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0006\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, m19802d2 = {"Lj2/c;", "", "", "explanation", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "Lj2/c$a;", "Lj2/c$b;", "Lj2/c$c;", "Lj2/c$d;", "Lj2/c$e;", "Lj2/c$f;", "android_apps_integration_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class IntegrationExistence {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String explanation;

    /* JADX INFO: renamed from: j2.c$a */
    /* JADX INFO: compiled from: IntegrationExistence.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lj2/c$a;", "Lj2/c;", "<init>", "()V", "android_apps_integration_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a extends IntegrationExistence {

        /* JADX INFO: renamed from: b */
        public static final a f16153b = new a();

        public a() {
            super("Another app is not installed", null);
        }
    }

    /* JADX INFO: renamed from: j2.c$b */
    /* JADX INFO: compiled from: IntegrationExistence.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lj2/c$b;", "Lj2/c;", "<init>", "()V", "android_apps_integration_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class b extends IntegrationExistence {

        /* JADX INFO: renamed from: b */
        public static final b f16154b = new b();

        public b() {
            super("Integration not found in another app", null);
        }
    }

    /* JADX INFO: renamed from: j2.c$c */
    /* JADX INFO: compiled from: IntegrationExistence.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lj2/c$c;", "Lj2/c;", "<init>", "()V", "android_apps_integration_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class c extends IntegrationExistence {

        /* JADX INFO: renamed from: b */
        public static final c f16155b = new c();

        public c() {
            super("Integration not found in my app", null);
        }
    }

    /* JADX INFO: renamed from: j2.c$d */
    /* JADX INFO: compiled from: IntegrationExistence.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lj2/c$d;", "Lj2/c;", "<init>", "()V", "android_apps_integration_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class d extends IntegrationExistence {

        /* JADX INFO: renamed from: b */
        public static final d f16156b = new d();

        public d() {
            super("Integration suitable", null);
        }
    }

    /* JADX INFO: renamed from: j2.c$e */
    /* JADX INFO: compiled from: IntegrationExistence.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lj2/c$e;", "Lj2/c;", "<init>", "()V", "android_apps_integration_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class e extends IntegrationExistence {

        /* JADX INFO: renamed from: b */
        public static final e f16157b = new e();

        public e() {
            super("My integration is newer than its", null);
        }
    }

    /* JADX INFO: renamed from: j2.c$f */
    /* JADX INFO: compiled from: IntegrationExistence.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lj2/c$f;", "Lj2/c;", "<init>", "()V", "android_apps_integration_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class f extends IntegrationExistence {

        /* JADX INFO: renamed from: b */
        public static final f f16158b = new f();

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
