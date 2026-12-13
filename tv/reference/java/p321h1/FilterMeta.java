package p321h1;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h1.b, reason: use source file name and from toString */
/* JADX INFO: compiled from: FilterMeta.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0086\b\u0018\u0000 %2\u00020\u0001:\u0001\u001eB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!¨\u0006&"}, m19802d2 = {"Lh1/b;", "La3/b;", "", "id", "", "enabled", "trusted", "<init>", "(IZZ)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "I", "b", "setId", "(I)V", IntegerTokenConverter.CONVERTER_KEY, "Z", "a", "()Z", "setEnabled", "(Z)V", "j", "c", "setTrusted", "k", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final /* data */ class FilterMeta implements JsonSerializable2 {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public int id;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public boolean enabled;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public boolean trusted;

    /* JADX INFO: renamed from: h1.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FilterMeta.kt */
    @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m19802d2 = {"Lh1/b$a;", "La3/a;", "Lh1/b;", "<init>", "()V", "Lf3/a;", "view", "b", "(Lf3/a;)Lh1/b;", "", "INVALID_ID", "I", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<FilterMeta> {
        public Companion() {
        }

        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public FilterMeta mo7a(DeserializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            Integer numMo10208b = view.mo10208b("id");
            int iIntValue = numMo10208b != null ? numMo10208b.intValue() : -1;
            Boolean boolMo10213g = view.mo10213g("enabled");
            boolean zBooleanValue = boolMo10213g != null ? boolMo10213g.booleanValue() : false;
            Boolean boolMo10213g2 = view.mo10213g("trusted");
            return new FilterMeta(iIntValue, zBooleanValue, boolMo10213g2 != null ? boolMo10213g2.booleanValue() : false);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public FilterMeta(int i9, boolean z9, boolean z10) {
        this.id = i9;
        this.enabled = z9;
        this.trusted = z10;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getTrusted() {
        return this.trusted;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FilterMeta)) {
            return false;
        }
        FilterMeta filterMeta = (FilterMeta) other;
        return this.id == filterMeta.id && this.enabled == filterMeta.enabled && this.trusted == filterMeta.trusted;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.id) * 31) + Boolean.hashCode(this.enabled)) * 31) + Boolean.hashCode(this.trusted);
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        view.mo10241g("id", Integer.valueOf(this.id));
        view.mo10246l("enabled", Boolean.valueOf(this.enabled));
        view.mo10246l("trusted", Boolean.valueOf(this.trusted));
    }

    public String toString() {
        return "FilterMeta(id=" + this.id + ", enabled=" + this.enabled + ", trusted=" + this.trusted + ")";
    }
}
