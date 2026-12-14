package a7;

/** JavaTypeQualifiersByElementType.kt */
public final class y {
    public final java.util.EnumMap a;

    public y(java.util.EnumMap defaultQualifiers) {
        kotlin.jvm.internal.p.f((Object) defaultQualifiers, "defaultQualifiers");
        this.a = defaultQualifiers;
    }

    public final a7.r a(a7.b item) {
        java.util.EnumMap enumMap = this.a;
        Object object = enumMap.get((Object) item);
        return (a7.r) object;
    }

    public final java.util.EnumMap b() {
        return this.a;
    }
}
