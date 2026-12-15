package D7;

import A7.k;
import D7.A$a;
import D7.A$d$b;
import E7.e;
import J7.U;
import J7.X;
import e7.g;
import e7.h;
import kotlin.jvm.internal.B;
import kotlin.jvm.internal.H;
import kotlin.jvm.internal.p;

/** KPropertyImpl.kt */
@kotlin.Metadata(
    d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000*\u0004\b\u0001\u0010\u00012\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00028\u00010\u0004B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0002\u00a2\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00128VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001f\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u00188VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u00078VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001e\u0010\t\u00a8\u0006 "},
    d2 = {"LD7/A$d;", "V", "LD7/A$a;", "Le7/E;", "LA7/g$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "LJ7/X;", "n", "LD7/H$a;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/PropertySetterDescriptor;", "descriptor", "LE7/e;", "o", "Le7/g;", "C", "()LE7/e;", "caller", "getName", "name", "kotlin-reflection"},
    k = 1,
    mv = {1, 9, 0}
)
public abstract class A$d extends A$a implements A7.g$a {
    public static final k[] p = new k[]{H.h(new B(H.b(A$d.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertySetterDescriptor;"))};
    public final D7.H$a n = D7.H.c(new A$d$b(this));
    public final g o = h.a(e7.k.PUBLICATION, new D7.A$d$a(this));

    public e C() {
        return (e)this.o.getValue();
    }

    public J7.b F() {
        return this.L();
    }

    public U J() {
        return this.L();
    }

    public X L() {
        Object value = this.n.b(this, p[0]);
        kotlin.jvm.internal.p.f(value, "getValue(...)");
        return (X)value;
    }

    public boolean equals(Object other) {
        boolean flag = other instanceof A$d && kotlin.jvm.internal.p.b(this.K(), ((A$d)other).K());

        return flag;
    }

    public String getName() {
        StringBuilder builder = new StringBuilder();
        builder.append("<set-");
        builder.append(this.K().getName());
        builder.append('>');
        return builder.toString();
    }

    public int hashCode() {
        return this.K().hashCode();
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("setter of ");
        builder.append(this.K());
        return builder.toString();
    }
}
