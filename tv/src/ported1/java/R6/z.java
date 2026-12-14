package R6;

/** InlineClassRepresentation.kt */
public final class z extends R6.i0 {
    public final q7.f a;
    public final M7.j b;

    public z(q7.f underlyingPropertyName, M7.j underlyingType) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.f((Object) underlyingPropertyName, "underlyingPropertyName");
        kotlin.jvm.internal.p.f((Object) underlyingType, "underlyingType");
        this.a = underlyingPropertyName;
        this.b = underlyingType;
    }

    public boolean a(q7.f name) {
        kotlin.jvm.internal.p.f((Object) name, "name");
        q7.f item = this.a;
        return kotlin.jvm.internal.p.a((Object) item, (Object) name);
    }

    public java.util.List b() {
        q7.f item = this.a;
        M7.j item2 = this.b;
        m6.n item3 = m6.t.a((Object) item, (Object) item2);
        return n6.q.e((Object) item3);
    }

    public final q7.f d() {
        return this.a;
    }

    public final M7.j e() {
        return this.b;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("InlineClassRepresentation(underlyingPropertyName=");
        q7.f item = this.a;
        stringBuilder.append((Object) item);
        stringBuilder.append(", underlyingType=");
        M7.j item2 = this.b;
        stringBuilder.append((Object) item2);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
