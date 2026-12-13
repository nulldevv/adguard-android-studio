package p144Q;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Q.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: ExtensionImpExEntry.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u0000 !2\u00020\u0001:\u0001\u001aB%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u000fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u000f¨\u0006\""}, m19802d2 = {"LQ/a;", "La3/b;", "LQ/b;", "meta", "", "pathToJsonMeta", "pathToSource", "<init>", "(LQ/b;Ljava/lang/String;Ljava/lang/String;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "LQ/b;", "a", "()LQ/b;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "b", "j", "c", "k", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final /* data */ class ExtensionImpExEntry implements JsonSerializable2 {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final ExtensionMetaImpExEntry meta;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final String pathToJsonMeta;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final String pathToSource;

    /* JADX INFO: renamed from: Q.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ExtensionImpExEntry.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"LQ/a$a;", "La3/a;", "LQ/a;", "<init>", "()V", "Lf3/a;", "view", "b", "(Lf3/a;)LQ/a;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<ExtensionImpExEntry> {
        public Companion() {
        }

        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ExtensionImpExEntry mo7a(DeserializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            return new ExtensionImpExEntry((ExtensionMetaImpExEntry) view.mo10222p("meta", ExtensionMetaImpExEntry.INSTANCE), view.mo10221o("pathToJsonMeta"), view.mo10221o("pathToSource"));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public ExtensionImpExEntry(ExtensionMetaImpExEntry extensionMetaImpExEntry, String str, String str2) {
        this.meta = extensionMetaImpExEntry;
        this.pathToJsonMeta = str;
        this.pathToSource = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ExtensionMetaImpExEntry getMeta() {
        return this.meta;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getPathToJsonMeta() {
        return this.pathToJsonMeta;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getPathToSource() {
        return this.pathToSource;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtensionImpExEntry)) {
            return false;
        }
        ExtensionImpExEntry extensionImpExEntry = (ExtensionImpExEntry) other;
        return Intrinsics.m19854a(this.meta, extensionImpExEntry.meta) && Intrinsics.m19854a(this.pathToJsonMeta, extensionImpExEntry.pathToJsonMeta) && Intrinsics.m19854a(this.pathToSource, extensionImpExEntry.pathToSource);
    }

    public int hashCode() {
        ExtensionMetaImpExEntry extensionMetaImpExEntry = this.meta;
        int iHashCode = (extensionMetaImpExEntry == null ? 0 : extensionMetaImpExEntry.hashCode()) * 31;
        String str = this.pathToJsonMeta;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.pathToSource;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        ExtensionMetaImpExEntry extensionMetaImpExEntry = this.meta;
        if (extensionMetaImpExEntry != null) {
            view.mo10248n("meta", extensionMetaImpExEntry);
        }
        view.mo10236b("pathToJsonMeta", this.pathToJsonMeta);
        view.mo10236b("pathToSource", this.pathToSource);
    }

    public String toString() {
        return "ExtensionImpExEntry(meta=" + this.meta + ", pathToJsonMeta=" + this.pathToJsonMeta + ", pathToSource=" + this.pathToSource + ")";
    }
}
