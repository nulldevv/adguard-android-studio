package D7;

import A7.k;
import A7.k$b;
import D7.A$a;
import E7.e;
import J7.U;
import J7.W;
import e7.g;
import e7.h;
import kotlin.jvm.internal.B;
import kotlin.jvm.internal.H;
import kotlin.jvm.internal.p;

/** KPropertyImpl.kt */
@kotlin.Metadata(
    d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00010\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0096\u0002\u00a2\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00118VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001f\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u00178VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00068VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001d\u0010\b\u00a8\u0006\u001f"},
    d2 = {"LD7/A$c;", "V", "LD7/A$a;", "LA7/k$b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "LJ7/W;", "n", "LD7/H$a;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/PropertyGetterDescriptor;", "descriptor", "LE7/e;", "o", "Le7/g;", "C", "()LE7/e;", "caller", "getName", "name", "kotlin-reflection"},
    k = 1,
    mv = {1, 9, 0}
)
public abstract class A$c extends A$a implements k$b {
    public static final k[] p = new k[]{H.h(new B(H.b(A$c.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertyGetterDescriptor;"))};
    public final D7.H$a n = D7.H.c(new D7.A$c$b(this));
    public final g o = h.a(e7.k.PUBLICATION, new D7.A$c$a(this));

    public e C() {
        return (e)this.o.getValue();
    }

    public J7.b F() {
        return this.L();
    }

    public U J() {
        return this.L();
    }

    public W L() {
        Object value = this.n.b(this, p[0]);
        kotlin.jvm.internal.p.f(value, "getValue(...)");
        return (W)value;
    }

    public boolean equals(Object other) {
        boolean flag = other instanceof A$c && kotlin.jvm.internal.p.b(this.K(), ((A$c)other).K());

        return flag;
    }

    public String getName() {
        StringBuilder builder = new StringBuilder();
        builder.append("<get-");
        builder.append(this.K().getName());
        builder.append('>');
        return builder.toString();
    }

    public int hashCode() {
        return this.K().hashCode();
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("getter of ");
        builder.append(this.K());
        return builder.toString();
    }
}
