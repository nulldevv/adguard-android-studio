package p035D4;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.Serializable;
import p539y4.ActType;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: D4.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: Acts.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m34209d2 = {"LD4/a;", "Ljava/io/Serializable;", "", "id", "Ly4/a;", "type", "<init>", "(ILy4/a;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "I", "a", IntegerTokenConverter.CONVERTER_KEY, "Ly4/a;", "b", "()Ly4/a;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class ActMeta implements Serializable {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final int id;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final ActType type;

    public ActMeta(int i10, ActType type) {
        Intrinsics3.m34267g(type, "type");
        this.id = i10;
        this.type = type;
    }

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
