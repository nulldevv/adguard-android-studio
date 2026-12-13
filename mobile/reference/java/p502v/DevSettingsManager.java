package p502v;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p032D1.Configurations;
import p042E1.DevSettingsStorage;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: v.a, reason: use source file name */
/* JADX INFO: compiled from: DevSettingsManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR$\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00108F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00168F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00108F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\u0012\"\u0004\b\u001b\u0010\u0014¨\u0006\u001d"}, m34209d2 = {"Lv/a;", "", "LE1/e;", "storage", "LD1/a;", "configurations", "<init>", "(LE1/e;LD1/a;)V", "a", "LE1/e;", "b", "LD1/a;", "Lv/a$a;", "c", "Lv/a$a;", "assistant", "", "value", "()Ljava/lang/String;", "e", "(Ljava/lang/String;)V", "developerName", "", "()Z", "f", "(Z)V", "showToastAfterProtectionRestart", DateTokenConverter.CONVERTER_KEY, "customTelemetryUrl", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DevSettingsManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DevSettingsStorage storage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Configurations configurations;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final a assistant;

    /* JADX INFO: renamed from: v.a$a */
    /* JADX INFO: compiled from: DevSettingsManager.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, m34209d2 = {"Lv/a$a;", "", "<init>", "()V", "", "b", "()Z", "defaultShowToastAfterProtectionRestart", "", "a", "()Ljava/lang/String;", "defaultCustomTelemetryUrl", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a {
        /* JADX INFO: renamed from: a */
        public final String m38820a() {
            return "";
        }

        /* JADX INFO: renamed from: b */
        public final boolean m38821b() {
            return false;
        }
    }

    public DevSettingsManager(DevSettingsStorage storage, Configurations configurations) {
        Intrinsics3.m34267g(storage, "storage");
        Intrinsics3.m34267g(configurations, "configurations");
        this.storage = storage;
        this.configurations = configurations;
        this.assistant = new a();
    }

    /* JADX INFO: renamed from: a */
    public final String m38814a() {
        String strMo2533c = this.storage.mo2533c();
        return strMo2533c == null ? this.assistant.m38820a() : strMo2533c;
    }

    /* JADX INFO: renamed from: b */
    public final String m38815b() {
        String strMo2531a = this.storage.mo2531a();
        return strMo2531a == null ? this.configurations.mo1590a() : strMo2531a;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m38816c() {
        Boolean boolMo2535e = this.storage.mo2535e();
        return boolMo2535e != null ? boolMo2535e.booleanValue() : this.assistant.m38821b();
    }

    /* JADX INFO: renamed from: d */
    public final void m38817d(String value) {
        Intrinsics3.m34267g(value, "value");
        this.storage.mo2538h(value);
    }

    /* JADX INFO: renamed from: e */
    public final void m38818e(String value) {
        Intrinsics3.m34267g(value, "value");
        this.storage.mo2536f(value);
    }

    /* JADX INFO: renamed from: f */
    public final void m38819f(boolean z9) {
        this.storage.mo2537g(Boolean.valueOf(z9));
    }
}
