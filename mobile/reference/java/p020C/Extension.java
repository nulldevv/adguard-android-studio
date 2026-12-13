package p020C;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p234X3.JsonSerializer2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: C.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: Extension.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001a\b\u0086\b\u0018\u0000 02\u00020\u0001:\u00011B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0014R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001d\u001a\u0004\b&\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001d\u001a\u0004\b\u001c\u0010\u0014R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00062"}, m34209d2 = {"LC/a;", "LX3/b;", "", "url", "", "enabled", "source", "metaInJson", "LC/c;", "meta", "", "lastTimeDownloaded", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;LC/c;J)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "g", IntegerTokenConverter.CONVERTER_KEY, "Z", "b", "()Z", "h", "(Z)V", "j", "f", "k", "l", "LC/c;", DateTokenConverter.CONVERTER_KEY, "()LC/c;", "m", "J", "c", "()J", "n", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class Extension implements JsonSerializable2 {

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: o */
    public static final Logger2 f597o = LoggerFactory.f756a.m1215b(Reflection.m34216b(Extension.class));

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

    /* JADX INFO: renamed from: C.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Extension.kt */
    @Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJA\u0010\u0013\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m34209d2 = {"LC/a$a;", "LX3/a;", "LC/a;", "<init>", "()V", "Lc4/a;", "view", "c", "(Lc4/a;)LC/a;", "LX3/c;", "jsonSerializer", "", "url", "", "enabled", "source", "metaInJson", "", "lastTimeDownloaded", "b", "(LX3/c;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;J)LC/a;", "LC3/n;", "LOG", "LC3/n;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<Extension> {
        public Companion() {
        }

        /* JADX INFO: renamed from: b */
        public final Extension m996b(JsonSerializer2 jsonSerializer, String url, boolean enabled, String source, String metaInJson, long lastTimeDownloaded) {
            ExtensionMeta extensionMeta;
            Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
            Intrinsics3.m34267g(source, "source");
            Intrinsics3.m34267g(metaInJson, "metaInJson");
            Logger2 logger2 = Extension.f597o;
            try {
                ExtensionMeta extensionMeta2 = (ExtensionMeta) jsonSerializer.mo13517b(metaInJson, ExtensionMeta.INSTANCE);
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
            extensionMeta.m1021q(isStyle);
            return new Extension(url, enabled, source, metaInJson, extensionMeta, lastTimeDownloaded);
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Extension mo0a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            String strMo13978p = view.mo13978p("url");
            Boolean boolMo13969g = view.mo13969g("enabled");
            boolean zBooleanValue = boolMo13969g != null ? boolMo13969g.booleanValue() : false;
            String strMo13978p2 = view.mo13978p("source");
            String str = strMo13978p2 == null ? "" : strMo13978p2;
            String strMo13978p3 = view.mo13978p("metaInJson");
            String str2 = strMo13978p3 == null ? "" : strMo13978p3;
            Long lMo13963a = view.mo13963a("lastTimeDownloaded");
            long jLongValue = lMo13963a != null ? lMo13963a.longValue() : 0L;
            Object objMo13979q = view.mo13979q("meta", ExtensionMeta.INSTANCE);
            Intrinsics3.m34264d(objMo13979q);
            return new Extension(strMo13978p, zBooleanValue, str, str2, (ExtensionMeta) objMo13979q, jLongValue);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public Extension(String str, boolean z9, String source, String metaInJson, ExtensionMeta meta, long j10) {
        Intrinsics3.m34267g(source, "source");
        Intrinsics3.m34267g(metaInJson, "metaInJson");
        Intrinsics3.m34267g(meta, "meta");
        this.url = str;
        this.enabled = z9;
        this.source = source;
        this.metaInJson = metaInJson;
        this.meta = meta;
        this.lastTimeDownloaded = j10;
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
        return Intrinsics3.m34262b(this.url, extension.url) && this.enabled == extension.enabled && Intrinsics3.m34262b(this.source, extension.source) && Intrinsics3.m34262b(this.metaInJson, extension.metaInJson) && Intrinsics3.m34262b(this.meta, extension.meta) && this.lastTimeDownloaded == extension.lastTimeDownloaded;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: h */
    public final void m995h(boolean z9) {
        this.enabled = z9;
    }

    public int hashCode() {
        String str = this.url;
        return ((((((((((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31) + this.source.hashCode()) * 31) + this.metaInJson.hashCode()) * 31) + this.meta.hashCode()) * 31) + Long.hashCode(this.lastTimeDownloaded);
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo13997e("url", this.url);
        view.mo14007o("enabled", Boolean.valueOf(this.enabled));
        view.mo13997e("source", this.source);
        view.mo13997e("metaInJson", this.metaInJson);
        view.mo13995c("meta", this.meta);
        view.mo13998f("lastTimeDownloaded", Long.valueOf(this.lastTimeDownloaded));
    }

    public String toString() {
        return "Extension(url=" + this.url + ", enabled=" + this.enabled + ", source=" + this.source + ", metaInJson=" + this.metaInJson + ", meta=" + this.meta + ", lastTimeDownloaded=" + this.lastTimeDownloaded + ")";
    }
}
