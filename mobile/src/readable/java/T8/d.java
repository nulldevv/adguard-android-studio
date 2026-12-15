package T8;

import P8.G;
import P8.H;
import P8.I;
import P8.K;
import R8.a;
import R8.r;
import R8.t;
import S8.e;
import S8.f;
import e7.E;
import f7.q;
import j7.g;
import j7.h;
import java.util.ArrayList;
import k7.b;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.p;

/** ChannelFlow.kt */
@kotlin.Metadata(
    d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u00a2\u0006\u0004\b\t\u0010\nJ-\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\b\f\u0010\rJ-\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H$\u00a2\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0013\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u00a4@\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\u0006\u0010\u0011\u001a\u00020\u0015H\u0016\u00a2\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001b\u001a\u00020\u00122\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0014\u00a2\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u001dH\u0016\u00a2\u0006\u0004\b \u0010\u001fR\u0014\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\u0006\n\u0004\b\u0013\u0010!R\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u0006\n\u0004\b\u0017\u0010\"R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004\u00a2\u0006\u0006\n\u0004\b#\u0010$R9\u0010*\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120&\u0012\u0006\u0012\u0004\u0018\u00010'0%8@X\u0080\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020\u00058@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\b+\u0010,\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006."},
    d2 = {"LT8/d;", "T", "LT8/m;", "Lj7/g;", "context", "", "capacity", "LR8/a;", "onBufferOverflow", "<init>", "(Lj7/g;ILR8/a;)V", "LS8/e;", "b", "(Lj7/g;ILR8/a;)LS8/e;", "f", "(Lj7/g;ILR8/a;)LT8/d;", "LR8/r;", "scope", "Le7/E;", "e", "(LR8/r;Lj7/d;)Ljava/lang/Object;", "LP8/G;", "LR8/t;", "i", "(LP8/G;)LR8/t;", "LS8/f;", "collector", "collect", "(LS8/f;Lj7/d;)Ljava/lang/Object;", "", "c", "()Ljava/lang/String;", "toString", "Lj7/g;", "I", "onBufferOverflow", "LR8/a;", "Lkotlin/Function2;", "Lj7/d;", "", "g", "()Lkotlin/jvm/functions/Function2;", "collectToFun", "h", "()I", "produceCapacity", "kotlinx-coroutines-core"},
    k = 1,
    mv = {1, 8, 0}
)
public abstract class d implements m {
    public final g e;
    public final int i;
    public final a onBufferOverflow;

    public d(g context, int capacity, a onBufferOverflow) {
        this.e = context;
        this.i = capacity;
        this.onBufferOverflow = onBufferOverflow;
    }

    public static Object d(d context, f capacity, j7.d onBufferOverflow) {
        Object value = H.b(new T8.d$a(capacity, context, null), onBufferOverflow);
        return value == b.d() ? value : E.a;
    }

    public e b(g context, int capacity, a onBufferOverflow) {
        context = context.plus(this.e);
        if (onBufferOverflow == a.SUSPEND) {
            int number = this.i;
            label34:
            if (number != -3) {
                if (capacity != -3) {
                    if (number == -2) {
                        break label34;
                    }

                    if (capacity != -2) {
                        capacity += number;
                        if (capacity < 0) {
                            capacity = Integer.MAX_VALUE;
                        }
                        break label34;
                    }
                }

                capacity = number;
            }

            onBufferOverflow = this.onBufferOverflow;
        }

        return p.b(context, this.e) && capacity == this.i && onBufferOverflow == this.onBufferOverflow ? this : this.f(context, capacity, onBufferOverflow);
    }

    public String c() {
        return null;
    }

    public Object collect(f value, j7.d value2) {
        return d(this, value, value2);
    }

    public abstract Object e(r value, j7.d value2);

    public abstract d f(g context, int capacity, a onBufferOverflow);

    public final Function2 g() {
        return new T8.d$b(this, null);
    }

    public final int h() {
        int number = this.i;
        int number2 = number;
        if (number == -3) {
            number2 = -2;
        }

        return number2;
    }

    public t i(G scope) {
        return R8.p.c(scope, this.e, this.h(), this.onBufferOverflow, I.ATOMIC, null, this.g(), 16, null);
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String text = this.c();
        if (text != null) {
            arrayList.add(text);
        }

        if (this.e != h.e) {
            StringBuilder builder = new StringBuilder();
            builder.append("context=");
            builder.append(this.e);
            arrayList.add(builder.toString());
        }

        if (this.i != -3) {
            StringBuilder builder2 = new StringBuilder();
            builder2.append("capacity=");
            builder2.append(this.i);
            arrayList.add(builder2.toString());
        }

        if (this.onBufferOverflow != a.SUSPEND) {
            StringBuilder builder3 = new StringBuilder();
            builder3.append("onBufferOverflow=");
            builder3.append(this.onBufferOverflow);
            arrayList.add(builder3.toString());
        }

        StringBuilder builder4 = new StringBuilder();
        builder4.append(K.a(this));
        builder4.append('[');
        builder4.append(q.u0(arrayList, ", ", null, null, 0, null, null, 62, null));
        builder4.append(']');
        return builder4.toString();
    }
}
