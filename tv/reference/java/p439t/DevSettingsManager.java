package p439t;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p431s1.Configurations;
import p441t1.DevSettingsStorage;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: t.a, reason: use source file name */
/* JADX INFO: compiled from: DevSettingsManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR$\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00108F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00168F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00108F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\u0012\"\u0004\b\u001b\u0010\u0014¨\u0006\u001d"}, m19802d2 = {"Lt/a;", "", "Lt1/e;", "storage", "Ls1/a;", "configurations", "<init>", "(Lt1/e;Ls1/a;)V", "a", "Lt1/e;", "b", "Ls1/a;", "Lt/a$a;", "c", "Lt/a$a;", "assistant", "", "value", "()Ljava/lang/String;", "e", "(Ljava/lang/String;)V", "developerName", "", "()Z", "f", "(Z)V", "showToastAfterProtectionRestart", DateTokenConverter.CONVERTER_KEY, "customTelemetryUrl", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DevSettingsManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DevSettingsStorage storage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Configurations configurations;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final a assistant;

    /* JADX INFO: renamed from: t.a$a */
    /* JADX INFO: compiled from: DevSettingsManager.kt */
    @Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, m19802d2 = {"Lt/a$a;", "", "<init>", "()V", "", "b", "()Z", "defaultShowToastAfterProtectionRestart", "", "a", "()Ljava/lang/String;", "defaultCustomTelemetryUrl", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a {
        /* JADX INFO: renamed from: a */
        public final String m24263a() {
            return "";
        }

        /* JADX INFO: renamed from: b */
        public final boolean m24264b() {
            return false;
        }
    }

    public DevSettingsManager(DevSettingsStorage storage, Configurations configurations) {
        Intrinsics.m19859f(storage, "storage");
        Intrinsics.m19859f(configurations, "configurations");
        this.storage = storage;
        this.configurations = configurations;
        this.assistant = new a();
    }

    /* JADX INFO: renamed from: a */
    public final String m24257a() {
        String strMo24466c = this.storage.mo24466c();
        return strMo24466c == null ? this.assistant.m24263a() : strMo24466c;
    }

    /* JADX INFO: renamed from: b */
    public final String m24258b() {
        String strMo24464a = this.storage.mo24464a();
        return strMo24464a == null ? this.configurations.mo15036a() : strMo24464a;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m24259c() {
        Boolean boolMo24468e = this.storage.mo24468e();
        return boolMo24468e != null ? boolMo24468e.booleanValue() : this.assistant.m24264b();
    }

    /* JADX INFO: renamed from: d */
    public final void m24260d(String value) {
        Intrinsics.m19859f(value, "value");
        this.storage.mo24471h(value);
    }

    /* JADX INFO: renamed from: e */
    public final void m24261e(String value) {
        Intrinsics.m19859f(value, "value");
        this.storage.mo24469f(value);
    }

    /* JADX INFO: renamed from: f */
    public final void m24262f(boolean z9) {
        this.storage.mo24470g(Boolean.valueOf(z9));
    }
}
