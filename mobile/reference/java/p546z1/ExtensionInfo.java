package p546z1;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: z1.g, reason: use source file name and from toString */
/* JADX INFO: compiled from: ExtensionInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001a\b\u0086\b\u0018\u0000 12\u00020\u0001:\u0001'B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fB\t\b\u0012¢\u0006\u0004\b\u000b\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0014R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u0014\"\u0004\b!\u0010\"R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001d\u001a\u0004\b\u001c\u0010\u0014\"\u0004\b#\u0010\"R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001d\u001a\u0004\b$\u0010\u0014\"\u0004\b\u001f\u0010\"R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u00062"}, m34209d2 = {"Lz1/g;", "LX3/b;", "", Action.NAME_ATTRIBUTE, "url", "sourcePath", "metaPath", "", "enabled", "", "lastUpdateTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJ)V", "()V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, IntegerTokenConverter.CONVERTER_KEY, "f", "k", "(Ljava/lang/String;)V", "j", "c", "l", "Z", "a", "()Z", "g", "(Z)V", "m", "J", "b", "()J", "h", "(J)V", "n", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class ExtensionInfo implements JsonSerializable2 {

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String name;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public String url;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public String sourcePath;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public String metaPath;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public boolean enabled;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public long lastUpdateTime;

    /* JADX INFO: renamed from: z1.g$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ExtensionInfo.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lz1/g$a;", "LX3/a;", "Lz1/g;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)Lz1/g;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<ExtensionInfo> {
        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ExtensionInfo mo0a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            String strMo13978p = view.mo13978p(Action.NAME_ATTRIBUTE);
            String str = strMo13978p == null ? "" : strMo13978p;
            String strMo13978p2 = view.mo13978p("url");
            String strMo13978p3 = view.mo13978p("sourcePath");
            String str2 = strMo13978p3 == null ? "" : strMo13978p3;
            String strMo13978p4 = view.mo13978p("metaPath");
            String str3 = strMo13978p4 == null ? "" : strMo13978p4;
            Boolean boolMo13969g = view.mo13969g("enabled");
            boolean zBooleanValue = boolMo13969g != null ? boolMo13969g.booleanValue() : false;
            Long lMo13963a = view.mo13963a("lastUpdateTime");
            return new ExtensionInfo(str, strMo13978p2, str2, str3, zBooleanValue, lMo13963a != null ? lMo13963a.longValue() : 0L);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public ExtensionInfo(String name, String str, String sourcePath, String metaPath, boolean z9, long j10) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(sourcePath, "sourcePath");
        Intrinsics3.m34267g(metaPath, "metaPath");
        this.name = name;
        this.url = str;
        this.sourcePath = sourcePath;
        this.metaPath = metaPath;
        this.enabled = z9;
        this.lastUpdateTime = j10;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getMetaPath() {
        return this.metaPath;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getSourcePath() {
        return this.sourcePath;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtensionInfo)) {
            return false;
        }
        ExtensionInfo extensionInfo = (ExtensionInfo) other;
        return Intrinsics3.m34262b(this.name, extensionInfo.name) && Intrinsics3.m34262b(this.url, extensionInfo.url) && Intrinsics3.m34262b(this.sourcePath, extensionInfo.sourcePath) && Intrinsics3.m34262b(this.metaPath, extensionInfo.metaPath) && this.enabled == extensionInfo.enabled && this.lastUpdateTime == extensionInfo.lastUpdateTime;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: g */
    public final void m40636g(boolean z9) {
        this.enabled = z9;
    }

    /* JADX INFO: renamed from: h */
    public final void m40637h(long j10) {
        this.lastUpdateTime = j10;
    }

    public int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        String str = this.url;
        return ((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.sourcePath.hashCode()) * 31) + this.metaPath.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31) + Long.hashCode(this.lastUpdateTime);
    }

    /* JADX INFO: renamed from: i */
    public final void m40638i(String str) {
        Intrinsics3.m34267g(str, "<set-?>");
        this.metaPath = str;
    }

    /* JADX INFO: renamed from: j */
    public final void m40639j(String str) {
        Intrinsics3.m34267g(str, "<set-?>");
        this.sourcePath = str;
    }

    /* JADX INFO: renamed from: k */
    public final void m40640k(String str) {
        this.url = str;
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo13997e(Action.NAME_ATTRIBUTE, this.name);
        view.mo13997e("url", this.url);
        view.mo13997e("sourcePath", this.sourcePath);
        view.mo13997e("metaPath", this.metaPath);
        view.mo14007o("enabled", Boolean.valueOf(this.enabled));
        view.mo13998f("lastUpdateTime", Long.valueOf(this.lastUpdateTime));
    }

    public String toString() {
        return "ExtensionInfo(name=" + this.name + ", url=" + this.url + ", sourcePath=" + this.sourcePath + ", metaPath=" + this.metaPath + ", enabled=" + this.enabled + ", lastUpdateTime=" + this.lastUpdateTime + ")";
    }

    public ExtensionInfo() {
        this("", "", "", "", false, 0L);
    }
}
