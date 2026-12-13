package p557N4;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: N4.I, reason: use source file name and from toString */
/* JADX INFO: compiled from: EntityPositionInfo.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\f¨\u0006\u0016"}, m34209d2 = {"LN4/I;", "", "LN4/S;", "entity", "", "entityPosition", "<init>", "(LN4/S;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LN4/S;", "()LN4/S;", "b", "I", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class EntityPositionInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final AbstractC1350S<?> entity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int entityPosition;

    public EntityPositionInfo(AbstractC1350S<?> entity, int i10) {
        Intrinsics3.m34267g(entity, "entity");
        this.entity = entity;
        this.entityPosition = i10;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC1350S<?> m8579a() {
        return this.entity;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getEntityPosition() {
        return this.entityPosition;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntityPositionInfo)) {
            return false;
        }
        EntityPositionInfo entityPositionInfo = (EntityPositionInfo) other;
        return Intrinsics3.m34262b(this.entity, entityPositionInfo.entity) && this.entityPosition == entityPositionInfo.entityPosition;
    }

    public int hashCode() {
        return (this.entity.hashCode() * 31) + Integer.hashCode(this.entityPosition);
    }

    public String toString() {
        return "EntityPositionInfo(entity=" + this.entity + ", entityPosition=" + this.entityPosition + ")";
    }
}
