package p438p1;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: p1.b, reason: use source file name and from toString */
/* JADX INFO: compiled from: FilterMeta.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0086\b\u0018\u0000 %2\u00020\u0001:\u0001\u001eB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!¨\u0006&"}, m34209d2 = {"Lp1/b;", "LX3/b;", "", "id", "", "enabled", "trusted", "<init>", "(IZZ)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "I", "b", "setId", "(I)V", IntegerTokenConverter.CONVERTER_KEY, "Z", "a", "()Z", "setEnabled", "(Z)V", "j", "c", "setTrusted", "k", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class FilterMeta implements JsonSerializable2 {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public int id;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public boolean enabled;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public boolean trusted;

    /* JADX INFO: renamed from: p1.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FilterMeta.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"Lp1/b$a;", "LX3/a;", "Lp1/b;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)Lp1/b;", "", "INVALID_ID", "I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<FilterMeta> {
        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public FilterMeta mo0a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            Integer numMo13964b = view.mo13964b("id");
            int iIntValue = numMo13964b != null ? numMo13964b.intValue() : -1;
            Boolean boolMo13969g = view.mo13969g("enabled");
            boolean zBooleanValue = boolMo13969g != null ? boolMo13969g.booleanValue() : false;
            Boolean boolMo13969g2 = view.mo13969g("trusted");
            return new FilterMeta(iIntValue, zBooleanValue, boolMo13969g2 != null ? boolMo13969g2.booleanValue() : false);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public FilterMeta(int i10, boolean z9, boolean z10) {
        this.id = i10;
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

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo14002j("id", Integer.valueOf(this.id));
        view.mo14007o("enabled", Boolean.valueOf(this.enabled));
        view.mo14007o("trusted", Boolean.valueOf(this.trusted));
    }

    public String toString() {
        return "FilterMeta(id=" + this.id + ", enabled=" + this.enabled + ", trusted=" + this.trusted + ")";
    }
}
