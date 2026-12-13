package p544z;

import android.os.Build;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.storage.Theme;
import p032D1.Configurations;
import p056F5.Localization;
import p094J3.EventTheme;
import p094J3.EventUserAgent2;
import p094J3.EventUserAgentDevice2;
import p094J3.EventUserAgentOs2;
import p094J3.EventsDataSource;
import p262a1.SettingsManager;
import p323e7.NoWhenBranchMatchedException;
import p343g5.ThemeAssistant;
import p530x5.C10609j;
import p530x5.C10614o;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: z.a, reason: use source file name */
/* JADX INFO: compiled from: AdGuardEventsDataSource.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u0013\u001a\u00020\u000e8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0016\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0012R\u0014\u0010\u0018\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0012R\u0014\u0010\u0019\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0012R\u0014\u0010\u001d\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010#¨\u0006%"}, m34209d2 = {"Lz/a;", "LJ3/s;", "La1/a;", "settingsManager", "LF5/f;", "localization", "LD1/a;", "configurations", "<init>", "(La1/a;LF5/f;LD1/a;)V", "a", "La1/a;", "b", "LF5/f;", "", "c", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "appType", DateTokenConverter.CONVERTER_KEY, "getVersion", "version", "syntheticId", "appLocale", "systemLocale", "LJ3/n;", "e", "()LJ3/n;", "theme", "", "f", "()Z", "sendInteractionsAvailable", "LJ3/o;", "()LJ3/o;", "userAgent", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AdGuardEventsDataSource implements EventsDataSource {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Localization localization;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String appType;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String version;

    /* JADX INFO: renamed from: z.a$a */
    /* JADX INFO: compiled from: AdGuardEventsDataSource.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f42243a;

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
            f42243a = iArr;
        }
    }

    public AdGuardEventsDataSource(SettingsManager settingsManager, Localization localization, Configurations configurations) {
        Intrinsics3.m34267g(settingsManager, "settingsManager");
        Intrinsics3.m34267g(localization, "localization");
        Intrinsics3.m34267g(configurations, "configurations");
        this.settingsManager = settingsManager;
        this.localization = localization;
        this.appType = "ANDROID";
        this.version = configurations.getVersionTitle();
    }

    @Override // p094J3.EventsDataSource
    /* JADX INFO: renamed from: a */
    public String mo6785a() {
        return this.localization.m3187a().m3185c();
    }

    @Override // p094J3.EventsDataSource
    /* JADX INFO: renamed from: b */
    public String mo6786b() {
        return this.localization.m3188b().m3185c();
    }

    @Override // p094J3.EventsDataSource
    /* JADX INFO: renamed from: c */
    public String mo6787c() {
        return this.settingsManager.mo14267a2();
    }

    @Override // p094J3.EventsDataSource
    /* JADX INFO: renamed from: d */
    public EventUserAgent2 mo6788d() {
        String strM39890a = C10609j.f41765a.m39890a();
        String MODEL = Build.MODEL;
        Intrinsics3.m34266f(MODEL, "MODEL");
        EventUserAgentDevice2 eventUserAgentDevice2 = new EventUserAgentDevice2(strM39890a, MODEL);
        C10614o c10614o = C10614o.f41793a;
        return new EventUserAgent2(eventUserAgentDevice2, new EventUserAgentOs2(c10614o.m39920b(), c10614o.m39919a(), c10614o.m39921c()));
    }

    @Override // p094J3.EventsDataSource
    /* JADX INFO: renamed from: e */
    public EventTheme mo6789e() {
        int i10 = a.f42243a[this.settingsManager.mo14271e().ordinal()];
        if (i10 == 1) {
            return EventTheme.Light;
        }
        if (i10 == 2) {
            return EventTheme.Dark;
        }
        if (i10 == 3 || i10 == 4) {
            return ThemeAssistant.f32390a.m29094a() ? EventTheme.System_Dark : EventTheme.System_Light;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // p094J3.EventsDataSource
    /* JADX INFO: renamed from: f */
    public boolean mo6790f() {
        return this.settingsManager.mo14255N();
    }

    @Override // p094J3.EventsDataSource
    /* JADX INFO: renamed from: g, reason: from getter */
    public String getAppType() {
        return this.appType;
    }

    @Override // p094J3.EventsDataSource
    public String getVersion() {
        return this.version;
    }
}
