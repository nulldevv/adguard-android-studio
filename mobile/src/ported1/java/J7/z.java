package J7;

/** InlineClassRepresentation.kt */
public final class z extends J7.i0 {
    public final i8.f a;
    public final E8.j b;

    public z(i8.f underlyingPropertyName, E8.j underlyingType) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) underlyingPropertyName, "underlyingPropertyName");
        kotlin.jvm.internal.p.g((Object) underlyingType, "underlyingType");
        this.a = underlyingPropertyName;
        this.b = underlyingType;
    }

    public boolean a(i8.f name) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        i8.f item = this.a;
        return kotlin.jvm.internal.p.b((Object) item, (Object) name);
    }

    public java.util.List b() {
        i8.f item = this.a;
        E8.j item2 = this.b;
        e7.n item3 = e7.t.a((Object) item, (Object) item2);
        return f7.q.e((Object) item3);
    }

    public final i8.f d() {
        return this.a;
    }

    public final E8.j e() {
        return this.b;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("InlineClassRepresentation(underlyingPropertyName=");
        i8.f item = this.a;
        stringBuilder.append((Object) item);
        stringBuilder.append(", underlyingType=");
        E8.j item2 = this.b;
        stringBuilder.append((Object) item2);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
