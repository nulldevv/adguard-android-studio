package R6;

/** MultiFieldValueClassRepresentation.kt */
public final class I extends R6.i0 {
    public final java.util.List a;
    public final java.util.Map b;

    public I(java.util.List underlyingPropertyNamesToTypes) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.f((Object) underlyingPropertyNamesToTypes, "underlyingPropertyNamesToTypes");
        this.a = underlyingPropertyNamesToTypes;
        java.util.List list = this.b();
        java.util.Map map = n6.L.s((Iterable) list);
        int value = map.size();
        java.util.List list2 = this.b();
        int value2 = list2.size();
        if (value != value2) {
            String text = "Some properties have the same names".toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        this.b = map;
    }

    public boolean a(q7.f name) {
        kotlin.jvm.internal.p.f((Object) name, "name");
        java.util.Map map = this.b;
        return map.containsKey((Object) name);
    }

    public java.util.List b() {
        return this.a;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MultiFieldValueClassRepresentation(underlyingPropertyNamesToTypes=");
        java.util.List list = this.b();
        stringBuilder.append((Object) list);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
