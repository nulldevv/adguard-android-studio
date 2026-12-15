package com.squareup.wire;

import com.squareup.wire.d;
import com.squareup.wire.q;
import com.squareup.wire.t;
import com.squareup.wire.u;
import com.squareup.wire.w;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.p;

/** ProtoAdapter.kt */
@kotlin.Metadata(
    d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\b\b\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\b\u0012\u0010\u0013\u00a8\u0006\u0014"},
    d2 = {"Lcom/squareup/wire/q$a$a;", "Lcom/squareup/wire/q;", "", "<init>", "()V", "value", "e", "(Ljava/lang/Void;)Ljava/lang/Void;", "d", "Lcom/squareup/wire/u;", "writer", "b", "(Lcom/squareup/wire/u;Ljava/lang/Void;)Ljava/lang/Void;", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;Ljava/lang/Void;)Ljava/lang/Void;", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/lang/Void;", "wire-runtime"},
    k = 1,
    mv = {1, 9, 0}
)
public final class q$a$a extends q {
    public q$a$a() {
        super(d.LENGTH_DELIMITED, G.b(Void.class));
    }

    public Void a(t t3) {
        p.f(t3, "reader");
        throw new IllegalStateException("Operation not supported.");
    }

    public Void b(u u2, Void void_) {
        p.f(u2, "writer");
        p.f(void_, "value");
        throw new IllegalStateException("Operation not supported.");
    }

    public Void c(w w3, Void void_) {
        p.f(w3, "writer");
        p.f(void_, "value");
        throw new IllegalStateException("Operation not supported.");
    }

    public Void d(Void void_) {
        p.f(void_, "value");
        throw new IllegalStateException("Operation not supported.");
    }

    public Object decode(t t3) {
        return this.a(t3);
    }

    public Void e(Void void_) {
        p.f(void_, "value");
        throw new IllegalStateException("Operation not supported.");
    }

    public void encode(u u2, Object object) {
        this.b(u2, (Void)object);
    }

    public void encode(w w3, Object object) {
        this.c(w3, (Void)object);
    }

    public int encodedSize(Object object) {
        return ((Number)((Object)this.d((Void)object))).intValue();
    }

    public Object redact(Object object) {
        return this.e((Void)object);
    }
}
