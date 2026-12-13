package p144Q;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Q.b, reason: use source file name and from toString */
/* JADX INFO: compiled from: ExtensionMetaImpExEntry.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0086\b\u0018\u0000 &2\u00020\u0001:\u0001\u001eB/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\u0011R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006'"}, m19802d2 = {"LQ/b;", "La3/b;", "", Action.NAME_ATTRIBUTE, "", "enabled", "url", "", "lastTimeDownloaded", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "c", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/Boolean;", "a", "()Ljava/lang/Boolean;", "j", DateTokenConverter.CONVERTER_KEY, "k", "Ljava/lang/Long;", "b", "()Ljava/lang/Long;", "l", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final /* data */ class ExtensionMetaImpExEntry implements JsonSerializable2 {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String name;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final Boolean enabled;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final String url;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final Long lastTimeDownloaded;

    /* JADX INFO: renamed from: Q.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ExtensionMetaImpExEntry.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"LQ/b$a;", "La3/a;", "LQ/b;", "<init>", "()V", "Lf3/a;", "view", "b", "(Lf3/a;)LQ/b;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<ExtensionMetaImpExEntry> {
        public Companion() {
        }

        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ExtensionMetaImpExEntry mo7a(DeserializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            return new ExtensionMetaImpExEntry(view.mo10221o(Action.NAME_ATTRIBUTE), view.mo10213g("enabled"), view.mo10221o("url"), view.mo10207a("lastTimeDownloaded"));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public ExtensionMetaImpExEntry(String str, Boolean bool, String str2, Long l9) {
        this.name = str;
        this.enabled = bool;
        this.url = str2;
        this.lastTimeDownloaded = l9;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Long getLastTimeDownloaded() {
        return this.lastTimeDownloaded;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtensionMetaImpExEntry)) {
            return false;
        }
        ExtensionMetaImpExEntry extensionMetaImpExEntry = (ExtensionMetaImpExEntry) other;
        return Intrinsics.m19854a(this.name, extensionMetaImpExEntry.name) && Intrinsics.m19854a(this.enabled, extensionMetaImpExEntry.enabled) && Intrinsics.m19854a(this.url, extensionMetaImpExEntry.url) && Intrinsics.m19854a(this.lastTimeDownloaded, extensionMetaImpExEntry.lastTimeDownloaded);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.enabled;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.url;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l9 = this.lastTimeDownloaded;
        return iHashCode3 + (l9 != null ? l9.hashCode() : 0);
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        view.mo10236b(Action.NAME_ATTRIBUTE, this.name);
        view.mo10246l("enabled", this.enabled);
        view.mo10236b("url", this.url);
        view.mo10237c("lastTimeDownloaded", this.lastTimeDownloaded);
    }

    public String toString() {
        return "ExtensionMetaImpExEntry(name=" + this.name + ", enabled=" + this.enabled + ", url=" + this.url + ", lastTimeDownloaded=" + this.lastTimeDownloaded + ")";
    }
}
