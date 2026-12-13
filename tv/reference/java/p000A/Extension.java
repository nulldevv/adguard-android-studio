package p000A;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p238a3.JsonSerializer2;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: A.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: Extension.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001a\b\u0086\b\u0018\u0000 02\u00020\u0001:\u00011B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0014R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001d\u001a\u0004\b&\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001d\u001a\u0004\b\u001c\u0010\u0014R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00062"}, m19802d2 = {"LA/a;", "La3/b;", "", "url", "", "enabled", "source", "metaInJson", "LA/c;", "meta", "", "lastTimeDownloaded", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;LA/c;J)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "g", IntegerTokenConverter.CONVERTER_KEY, "Z", "b", "()Z", "setEnabled", "(Z)V", "j", "f", "k", "l", "LA/c;", DateTokenConverter.CONVERTER_KEY, "()LA/c;", "m", "J", "c", "()J", "n", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final /* data */ class Extension implements JsonSerializable2 {

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: o */
    public static final Logger2 f1o = LoggerFactory.f1319a.m1582b(Reflection.m19809b(Extension.class));

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String url;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public boolean enabled;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final String source;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final String metaInJson;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public final ExtensionMeta meta;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public final long lastTimeDownloaded;

    /* JADX INFO: renamed from: A.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Extension.kt */
    @Metadata(m19801d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJA\u0010\u0013\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m19802d2 = {"LA/a$a;", "La3/a;", "LA/a;", "<init>", "()V", "Lf3/a;", "view", "c", "(Lf3/a;)LA/a;", "La3/c;", "jsonSerializer", "", "url", "", "enabled", "source", "metaInJson", "", "lastTimeDownloaded", "b", "(La3/c;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;J)LA/a;", "LF2/n;", "LOG", "LF2/n;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<Extension> {
        public Companion() {
        }

        /* JADX INFO: renamed from: b */
        public final Extension m8b(JsonSerializer2 jsonSerializer, String url, boolean enabled, String source, String metaInJson, long lastTimeDownloaded) {
            ExtensionMeta extensionMeta;
            Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
            Intrinsics.m19859f(source, "source");
            Intrinsics.m19859f(metaInJson, "metaInJson");
            Logger2 logger2 = Extension.f1o;
            try {
                ExtensionMeta extensionMeta2 = (ExtensionMeta) jsonSerializer.mo8706a(metaInJson, ExtensionMeta.INSTANCE);
                if (extensionMeta2 == null) {
                    throw new IllegalArgumentException("Invalid ExtensionMeta JSON");
                }
                extensionMeta = extensionMeta2;
            } catch (Throwable th) {
                logger2.error("The error occurred while analyzing userscript meta", th);
                extensionMeta = null;
            }
            if (extensionMeta == null) {
                return null;
            }
            Boolean isStyle = extensionMeta.getIsStyle();
            if (isStyle == null) {
                isStyle = Boolean.FALSE;
            }
            extensionMeta.m25i(isStyle);
            return new Extension(url, enabled, source, metaInJson, extensionMeta, lastTimeDownloaded);
        }

        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Extension mo7a(DeserializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            String strMo10221o = view.mo10221o("url");
            Boolean boolMo10213g = view.mo10213g("enabled");
            boolean zBooleanValue = boolMo10213g != null ? boolMo10213g.booleanValue() : false;
            String strMo10221o2 = view.mo10221o("source");
            String str = strMo10221o2 == null ? "" : strMo10221o2;
            String strMo10221o3 = view.mo10221o("metaInJson");
            String str2 = strMo10221o3 == null ? "" : strMo10221o3;
            Long lMo10207a = view.mo10207a("lastTimeDownloaded");
            long jLongValue = lMo10207a != null ? lMo10207a.longValue() : 0L;
            Object objMo10222p = view.mo10222p("meta", ExtensionMeta.INSTANCE);
            Intrinsics.m19856c(objMo10222p);
            return new Extension(strMo10221o, zBooleanValue, str, str2, (ExtensionMeta) objMo10222p, jLongValue);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public Extension(String str, boolean z9, String source, String metaInJson, ExtensionMeta meta, long j9) {
        Intrinsics.m19859f(source, "source");
        Intrinsics.m19859f(metaInJson, "metaInJson");
        Intrinsics.m19859f(meta, "meta");
        this.url = str;
        this.enabled = z9;
        this.source = source;
        this.metaInJson = metaInJson;
        this.meta = meta;
        this.lastTimeDownloaded = j9;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getLastTimeDownloaded() {
        return this.lastTimeDownloaded;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final ExtensionMeta getMeta() {
        return this.meta;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getMetaInJson() {
        return this.metaInJson;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Extension)) {
            return false;
        }
        Extension extension = (Extension) other;
        return Intrinsics.m19854a(this.url, extension.url) && this.enabled == extension.enabled && Intrinsics.m19854a(this.source, extension.source) && Intrinsics.m19854a(this.metaInJson, extension.metaInJson) && Intrinsics.m19854a(this.meta, extension.meta) && this.lastTimeDownloaded == extension.lastTimeDownloaded;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.url;
        return ((((((((((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31) + this.source.hashCode()) * 31) + this.metaInJson.hashCode()) * 31) + this.meta.hashCode()) * 31) + Long.hashCode(this.lastTimeDownloaded);
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        view.mo10236b("url", this.url);
        view.mo10246l("enabled", Boolean.valueOf(this.enabled));
        view.mo10236b("source", this.source);
        view.mo10236b("metaInJson", this.metaInJson);
        view.mo10248n("meta", this.meta);
        view.mo10237c("lastTimeDownloaded", Long.valueOf(this.lastTimeDownloaded));
    }

    public String toString() {
        return "Extension(url=" + this.url + ", enabled=" + this.enabled + ", source=" + this.source + ", metaInJson=" + this.metaInJson + ", meta=" + this.meta + ", lastTimeDownloaded=" + this.lastTimeDownloaded + ")";
    }
}
