package com.squareup.wire;

/** KotlinConstructorBuilder.kt */
public final class h$a {
    public final Class a;
    public final com.squareup.wire.A b;

    public h$a(Class type, com.squareup.wire.A wireField) {
        kotlin.jvm.internal.p.g((Object) type, "type");
        kotlin.jvm.internal.p.g((Object) wireField, "wireField");
        this.a = type;
        this.b = wireField;
    }

    public final Class a() {
        return this.a;
    }

    public final com.squareup.wire.A b() {
        return this.b;
    }
}
