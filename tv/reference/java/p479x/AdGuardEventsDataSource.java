package p479x;

import android.os.Build;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.Theme;
import p014B4.Localization;
import p111M2.EventTheme;
import p111M2.EventUserAgent;
import p111M2.EventUserAgentDevice;
import p111M2.EventUserAgentOs;
import p111M2.EventsDataSource;
import p181U0.SettingsManager;
import p263c4.ThemeAssistant;
import p376m6.NoWhenBranchMatchedException;
import p431s1.Configurations;
import p444t4.C7180j;
import p444t4.C7185o;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: x.a, reason: use source file name */
/* JADX INFO: compiled from: AdGuardEventsDataSource.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u0013\u001a\u00020\u000e8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0016\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012R\u0014\u0010\u0018\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0012R\u0014\u0010\u0019\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0012R\u0014\u0010\u001a\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0012R\u0014\u0010\u001e\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, m19802d2 = {"Lx/a;", "LM2/r;", "LU0/a;", "settingsManager", "LB4/f;", "localization", "Ls1/a;", "configurations", "<init>", "(LU0/a;LB4/f;Ls1/a;)V", "a", "LU0/a;", "b", "LB4/f;", "", "c", "Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", "appType", DateTokenConverter.CONVERTER_KEY, "getVersion", "version", "f", "syntheticId", "appLocale", "systemLocale", "LM2/m;", "e", "()LM2/m;", "theme", "", "h", "()Z", "sendInteractionsAvailable", "LM2/n;", "g", "()LM2/n;", "userAgent", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class AdGuardEventsDataSource implements EventsDataSource {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Localization localization;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String appType;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String version;

    /* JADX INFO: renamed from: x.a$a */
    /* JADX INFO: compiled from: AdGuardEventsDataSource.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f21324a;

        static {
            int[] iArr = new int[Theme.values().length];
            try {
                iArr[Theme.Light.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Theme.Dark.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Theme.System.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Theme.SystemDynamic.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f21324a = iArr;
        }
    }

    public AdGuardEventsDataSource(SettingsManager settingsManager, Localization localization, Configurations configurations) {
        Intrinsics.m19859f(settingsManager, "settingsManager");
        Intrinsics.m19859f(localization, "localization");
        Intrinsics.m19859f(configurations, "configurations");
        this.settingsManager = settingsManager;
        this.localization = localization;
        this.appType = "ANDROID";
        this.version = configurations.getVersionTitle();
    }

    @Override // p111M2.EventsDataSource
    /* JADX INFO: renamed from: a */
    public String mo4034a() {
        return this.localization.m369a().m368c();
    }

    @Override // p111M2.EventsDataSource
    /* JADX INFO: renamed from: b */
    public String mo4035b() {
        return this.localization.m370b().m368c();
    }

    @Override // p111M2.EventsDataSource
    /* JADX INFO: renamed from: e */
    public EventTheme mo4036e() {
        int i9 = a.f21324a[this.settingsManager.mo6448e().ordinal()];
        if (i9 == 1) {
            return EventTheme.Light;
        }
        if (i9 == 2) {
            return EventTheme.Dark;
        }
        if (i9 == 3 || i9 == 4) {
            return ThemeAssistant.f8530a.m10282a() ? EventTheme.System_Dark : EventTheme.System_Light;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // p111M2.EventsDataSource
    /* JADX INFO: renamed from: f */
    public String mo4037f() {
        return this.settingsManager.mo6437Q();
    }

    @Override // p111M2.EventsDataSource
    /* JADX INFO: renamed from: g */
    public EventUserAgent mo4038g() {
        String strM24714a = C7180j.f20771a.m24714a();
        String MODEL = Build.MODEL;
        Intrinsics.m19858e(MODEL, "MODEL");
        EventUserAgentDevice eventUserAgentDevice = new EventUserAgentDevice(strM24714a, MODEL);
        C7185o c7185o = C7185o.f20788a;
        return new EventUserAgent(eventUserAgentDevice, new EventUserAgentOs(c7185o.m24729b(), c7185o.m24728a(), c7185o.m24730c()));
    }

    @Override // p111M2.EventsDataSource
    public String getVersion() {
        return this.version;
    }

    @Override // p111M2.EventsDataSource
    /* JADX INFO: renamed from: h */
    public boolean mo4039h() {
        return this.settingsManager.mo6455m();
    }

    @Override // p111M2.EventsDataSource
    /* JADX INFO: renamed from: i, reason: from getter */
    public String getAppType() {
        return this.appType;
    }
}
