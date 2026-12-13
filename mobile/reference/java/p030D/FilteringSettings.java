package p030D;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.StealthModeLevel;
import java.util.List;
import java.util.Map;
import p026C5.OptionalHolder;
import p438p1.FilterWithMeta;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: D.g, reason: use source file name */
/* JADX INFO: compiled from: FilteringSettings.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0013\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R0\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u0014\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R*\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010 \u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u000f\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010\u0013R*\u0010(\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R*\u0010+\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0018\u001a\u0004\b\u000e\u0010\u001a\"\u0004\b*\u0010\u001cR$\u00101\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b\u0007\u0010.\"\u0004\b/\u00100R$\u00103\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u000f\u001a\u0004\b\u0017\u0010\u0011\"\u0004\b2\u0010\u0013R*\u00107\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010\u0018\u001a\u0004\b5\u0010\u001a\"\u0004\b6\u0010\u001cR$\u00109\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u000f\u001a\u0004\b,\u0010\u0011\"\u0004\b8\u0010\u0013R$\u0010;\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010\u000f\u001a\u0004\b4\u0010\u0011\"\u0004\b:\u0010\u0013¨\u0006<"}, m34209d2 = {"LD/g;", "", "<init>", "()V", "", "Lp1/d;", "", "a", "Ljava/util/Map;", "h", "()Ljava/util/Map;", "s", "(Ljava/util/Map;)V", "preSetFilters", "b", "Ljava/lang/Boolean;", "f", "()Ljava/lang/Boolean;", "q", "(Ljava/lang/Boolean;)V", "overridePresetFilters", "", "LD/a;", "c", "Ljava/util/List;", DateTokenConverter.CONVERTER_KEY, "()Ljava/util/List;", "o", "(Ljava/util/List;)V", "customFilters", "e", "p", "overrideCustomFilters", "LC5/b;", "Lcom/adguard/android/management/filtering/StealthModeLevel;", "LC5/b;", "j", "()LC5/b;", "u", "(LC5/b;)V", "stealthModeLevel", "", "m", "appsToDisableFiltering", "g", "Ljava/lang/String;", "()Ljava/lang/String;", "l", "(Ljava/lang/String;)V", "allowListRules", "n", "browsingSecurityEnabled", IntegerTokenConverter.CONVERTER_KEY, "k", "v", "userRules", "r", "overrideUserRules", "t", "stealthModeEnabled", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FilteringSettings {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public Map<FilterWithMeta, Boolean> preSetFilters;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Boolean overridePresetFilters;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public List<FilterInfo> customFilters;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Boolean overrideCustomFilters;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public OptionalHolder<StealthModeLevel> stealthModeLevel;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public List<String> appsToDisableFiltering;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public String allowListRules;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Boolean browsingSecurityEnabled;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public List<String> userRules;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Boolean overrideUserRules;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Boolean stealthModeEnabled;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAllowListRules() {
        return this.allowListRules;
    }

    /* JADX INFO: renamed from: b */
    public final List<String> m1506b() {
        return this.appsToDisableFiltering;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Boolean getBrowsingSecurityEnabled() {
        return this.browsingSecurityEnabled;
    }

    /* JADX INFO: renamed from: d */
    public final List<FilterInfo> m1508d() {
        return this.customFilters;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Boolean getOverrideCustomFilters() {
        return this.overrideCustomFilters;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Boolean getOverridePresetFilters() {
        return this.overridePresetFilters;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Boolean getOverrideUserRules() {
        return this.overrideUserRules;
    }

    /* JADX INFO: renamed from: h */
    public final Map<FilterWithMeta, Boolean> m1512h() {
        return this.preSetFilters;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Boolean getStealthModeEnabled() {
        return this.stealthModeEnabled;
    }

    /* JADX INFO: renamed from: j */
    public final OptionalHolder<StealthModeLevel> m1514j() {
        return this.stealthModeLevel;
    }

    /* JADX INFO: renamed from: k */
    public final List<String> m1515k() {
        return this.userRules;
    }

    /* JADX INFO: renamed from: l */
    public final void m1516l(String str) {
        this.allowListRules = str;
    }

    /* JADX INFO: renamed from: m */
    public final void m1517m(List<String> list) {
        this.appsToDisableFiltering = list;
    }

    /* JADX INFO: renamed from: n */
    public final void m1518n(Boolean bool) {
        this.browsingSecurityEnabled = bool;
    }

    /* JADX INFO: renamed from: o */
    public final void m1519o(List<FilterInfo> list) {
        this.customFilters = list;
    }

    /* JADX INFO: renamed from: p */
    public final void m1520p(Boolean bool) {
        this.overrideCustomFilters = bool;
    }

    /* JADX INFO: renamed from: q */
    public final void m1521q(Boolean bool) {
        this.overridePresetFilters = bool;
    }

    /* JADX INFO: renamed from: r */
    public final void m1522r(Boolean bool) {
        this.overrideUserRules = bool;
    }

    /* JADX INFO: renamed from: s */
    public final void m1523s(Map<FilterWithMeta, Boolean> map) {
        this.preSetFilters = map;
    }

    /* JADX INFO: renamed from: t */
    public final void m1524t(Boolean bool) {
        this.stealthModeEnabled = bool;
    }

    /* JADX INFO: renamed from: u */
    public final void m1525u(OptionalHolder<StealthModeLevel> optionalHolder) {
        this.stealthModeLevel = optionalHolder;
    }

    /* JADX INFO: renamed from: v */
    public final void m1526v(List<String> list) {
        this.userRules = list;
    }
}
