package p570o2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o2.v0, reason: use source file name and from toString */
/* JADX INFO: compiled from: SettingCategory.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0017B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0017\u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001b\u0010#\u001a\u0004\b \u0010$¨\u0006%"}, m34209d2 = {"Lo2/v0;", "", "", "id", "Lo2/F0;", "title", "Lo2/B0;", "route", "Lo2/A0;", "entryKey", "Lo2/v0$a;", "screen", "<init>", "(Ljava/lang/String;Lo2/F0;Lo2/B0;Lo2/A0;Lo2/v0$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Lo2/F0;", "e", "()Lo2/F0;", "c", "Lo2/B0;", "()Lo2/B0;", DateTokenConverter.CONVERTER_KEY, "Lo2/A0;", "()Lo2/A0;", "Lo2/v0$a;", "()Lo2/v0$a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class SettingCategory {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final SettingText title;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final SettingRoute route;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final SettingKey entryKey;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final Screen screen;

    /* JADX INFO: renamed from: o2.v0$a, reason: from toString */
    /* JADX INFO: compiled from: SettingCategory.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"Lo2/v0$a;", "", "Lo2/F0;", "title", "summary", "<init>", "(Lo2/F0;Lo2/F0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lo2/F0;", "b", "()Lo2/F0;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Screen {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final SettingText title;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final SettingText summary;

        public Screen(SettingText title, SettingText settingText) {
            Intrinsics3.m34267g(title, "title");
            this.title = title;
            this.summary = settingText;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final SettingText getSummary() {
            return this.summary;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final SettingText getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Screen)) {
                return false;
            }
            Screen screen = (Screen) other;
            return Intrinsics3.m34262b(this.title, screen.title) && Intrinsics3.m34262b(this.summary, screen.summary);
        }

        public int hashCode() {
            int iHashCode = this.title.hashCode() * 31;
            SettingText settingText = this.summary;
            return iHashCode + (settingText == null ? 0 : settingText.hashCode());
        }

        public String toString() {
            return "Screen(title=" + this.title + ", summary=" + this.summary + ")";
        }
    }

    public SettingCategory(String id, SettingText title, SettingRoute settingRoute, SettingKey settingKey, Screen screen) {
        Intrinsics3.m34267g(id, "id");
        Intrinsics3.m34267g(title, "title");
        this.id = id;
        this.title = title;
        this.route = settingRoute;
        this.entryKey = settingKey;
        this.screen = screen;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final SettingKey getEntryKey() {
        return this.entryKey;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final SettingRoute getRoute() {
        return this.route;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Screen getScreen() {
        return this.screen;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final SettingText getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SettingCategory)) {
            return false;
        }
        SettingCategory settingCategory = (SettingCategory) other;
        return Intrinsics3.m34262b(this.id, settingCategory.id) && Intrinsics3.m34262b(this.title, settingCategory.title) && Intrinsics3.m34262b(this.route, settingCategory.route) && Intrinsics3.m34262b(this.entryKey, settingCategory.entryKey) && Intrinsics3.m34262b(this.screen, settingCategory.screen);
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.title.hashCode()) * 31;
        SettingRoute settingRoute = this.route;
        int iHashCode2 = (iHashCode + (settingRoute == null ? 0 : settingRoute.hashCode())) * 31;
        SettingKey settingKey = this.entryKey;
        int iHashCode3 = (iHashCode2 + (settingKey == null ? 0 : settingKey.hashCode())) * 31;
        Screen screen = this.screen;
        return iHashCode3 + (screen != null ? screen.hashCode() : 0);
    }

    public String toString() {
        return "SettingCategory(id=" + this.id + ", title=" + this.title + ", route=" + this.route + ", entryKey=" + this.entryKey + ", screen=" + this.screen + ")";
    }

    public /* synthetic */ SettingCategory(String str, SettingText settingText, SettingRoute settingRoute, SettingKey settingKey, Screen screen, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, settingText, (i10 & 4) != 0 ? null : settingRoute, (i10 & 8) != 0 ? null : settingKey, (i10 & 16) != 0 ? null : screen);
    }
}
