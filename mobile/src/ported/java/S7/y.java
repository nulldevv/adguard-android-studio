package S7;

/** JavaTypeQualifiersByElementType.kt */
public final class y {
    public final java.util.EnumMap a;

    public y(java.util.EnumMap defaultQualifiers) {
        kotlin.jvm.internal.p.g((Object) defaultQualifiers, "defaultQualifiers");
        this.a = defaultQualifiers;
    }

    public final S7.r a(S7.b item) {
        java.util.EnumMap enumMap = this.a;
        Object object = enumMap.get((Object) item);
        return (S7.r) object;
    }

    public final java.util.EnumMap b() {
        return this.a;
    }
}
