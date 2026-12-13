package p040E3;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.Serializable;
import p503z3.ActType;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: E3.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: Acts.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0010\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0007R\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m19802d2 = {"LE3/a;", "Ljava/io/Serializable;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "I", "a", "id", "Lz3/a;", IntegerTokenConverter.CONVERTER_KEY, "Lz3/a;", "b", "()Lz3/a;", "type", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final /* data */ class ActMeta implements Serializable {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final int id;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final ActType type;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ActType getType() {
        return this.type;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActMeta)) {
            return false;
        }
        ActMeta actMeta = (ActMeta) other;
        return this.id == actMeta.id && this.type == actMeta.type;
    }

    public int hashCode() {
        return (Integer.hashCode(this.id) * 31) + this.type.hashCode();
    }

    public String toString() {
        return "ActMeta(id=" + this.id + ", type=" + this.type + ")";
    }
}
