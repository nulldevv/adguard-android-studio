package U8;

import P8.K;
import U8.q$b;
import androidx.concurrent.futures.a;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.p;

/** LockFreeLinkedList.kt */
@kotlin.Metadata(
    d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001:\u0001/B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u0004\u00a2\u0006\u0004\b\u0007\u0010\bJ/\u0010\r\u001a\u00020\f2\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u00042\n\u0010\t\u001a\u00060\u0000j\u0002`\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0001\u00a2\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0004H\u0001\u00a2\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\b\u0017\u0010\u0018J \u0010\u001a\u001a\u00060\u0000j\u0002`\u00042\n\u0010\u0019\u001a\u00060\u0000j\u0002`\u0004H\u0082\u0010\u00a2\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001d\u001a\u00020\u001c2\n\u0010\t\u001a\u00060\u0000j\u0002`\u0004H\u0002\u00a2\u0006\u0004\b\u001d\u0010\u001eJ\"\u0010!\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u00042\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0082\u0010\u00a2\u0006\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020\u00068VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b#\u0010\u0010R\u0011\u0010\t\u001a\u00020\u00018F\u00a2\u0006\u0006\u001a\u0004\b%\u0010&R\u0015\u0010(\u001a\u00060\u0000j\u0002`\u00048F\u00a2\u0006\u0006\u001a\u0004\b'\u0010\u0012R\u0015\u0010*\u001a\u00060\u0000j\u0002`\u00048F\u00a2\u0006\u0006\u001a\u0004\b)\u0010\u0012R\u0011\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00010+8\u0002X\u0082\u0004R\u0011\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00000+8\u0002X\u0082\u0004R\u0013\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160+8\u0002X\u0082\u0004\u00a8\u00060"},
    d2 = {"LU8/q;", "", "<init>", "()V", "Lkotlinx/coroutines/internal/Node;", "node", "", "e", "(LU8/q;)Z", "next", "LU8/q$a;", "condAdd", "", "s", "(LU8/q;LU8/q;LU8/q$a;)I", "p", "()Z", "q", "()LU8/q;", "", "toString", "()Ljava/lang/String;", "LU8/z;", "r", "()LU8/z;", "current", "h", "(LU8/q;)LU8/q;", "Le7/E;", "i", "(LU8/q;)V", "LU8/y;", "op", "g", "(LU8/y;)LU8/q;", "o", "isRemoved", "j", "()Ljava/lang/Object;", "l", "nextNode", "m", "prevNode", "Lkotlinx/atomicfu/AtomicRef;", "_next", "_prev", "_removedRef", "a", "kotlinx-coroutines-core"},
    k = 1,
    mv = {1, 8, 0}
)
public class q {
    public static final AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(q.class, Object.class, "_next");
    public static final AtomicReferenceFieldUpdater i = AtomicReferenceFieldUpdater.newUpdater(q.class, Object.class, "_prev");
    public static final AtomicReferenceFieldUpdater j = AtomicReferenceFieldUpdater.newUpdater(q.class, Object.class, "_removedRef");
    private volatile Object _next = this;
    private volatile Object _prev = this;
    private volatile Object _removedRef;

    public static final void a(q value, q value2) {
        value.i(value2);
    }

    public static final AtomicReferenceFieldUpdater c() {
        return e;
    }

    public final boolean e(q node) {
        i.lazySet(node, this);
        e.lazySet(node, this);

        while (this.j() == this) {
            if (a.a(e, this, this, node)) {
                node.i(this);
                return true;
            }
        }

        return false;
    }

    public final q g(y op) {
        label49:
        while (true) {
            q value = (q)i.get(this);
            q value2 = value;

            while (true) {
                q value3 = null;

                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
                    Object value4 = atomicReferenceFieldUpdater.get(value2);
                    if (value4 == this) {
                        if (value == value2) {
                            return value2;
                        }

                        if (!a.a(i, this, value, value2)) {
                            continue label49;
                        }

                        return value2;
                    }

                    if (this.o()) {
                        return null;
                    }

                    if (value4 == op) {
                        return value2;
                    }

                    if (value4 instanceof y) {
                        ((y)value4).a(value2);
                        continue label49;
                    }

                    if (value4 instanceof z) {
                        if (value3 != null) {
                            if (!a.a(atomicReferenceFieldUpdater, value3, value2, ((z)value4).a)) {
                                continue label49;
                            }

                            value2 = value3;
                            break;
                        }

                        value2 = (q)i.get(value2);
                    } else {
                        p.e(
                            value4,
                            "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }"
                        );
                        value4 = (q)value4;
                        value3 = value2;
                        value2 = (q)value4;
                    }
                }
            }
        }
    }

    public final q h(q current) {
        while (current.o()) {
            current = (q)i.get(current);
        }

        return current;
    }

    public final void i(q next) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i;

        q value;
        do {
            value = (q)atomicReferenceFieldUpdater.get(next);
            if (this.j() != next) {
                return;
            }
        } while (!a.a(i, next, value, this));

        if (this.o()) {
            next.g(null);
        }
    }

    public final Object j() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;

        while (true) {
            Object value = atomicReferenceFieldUpdater.get(this);
            if (!(value instanceof y)) {
                return value;
            }

            ((y)value).a(this);
        }
    }

    public final q l() {
        return U8.p.b(this.j());
    }

    public final q m() {
        q value = this.g(null);
        q value2 = value;
        if (value == null) {
            value2 = this.h((q)i.get(this));
        }

        return value2;
    }

    public boolean o() {
        return this.j() instanceof z;
    }

    public boolean p() {
        boolean flag = this.q() == null;

        return flag;
    }

    public final q q() {
        z value;
        Object value2;
        q value3;
        do {
            value2 = this.j();
            if (value2 instanceof z) {
                return ((z)value2).a;
            }

            if (value2 == this) {
                return (q)value2;
            }

            p.e(
                value2,
                "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }"
            );
            value3 = (q)value2;
            value = value3.r();
        } while (!a.a(e, this, value2, value));

        value3.g(null);
        return null;
    }

    public final z r() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = j;
        z value = (z)atomicReferenceFieldUpdater.get(this);
        z value2 = value;
        if (value == null) {
            value2 = new z(this);
            atomicReferenceFieldUpdater.lazySet(this, value2);
        }

        return value2;
    }

    public final int s(q node, q next, U8.q$a condAdd) {
        i.lazySet(node, this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
        atomicReferenceFieldUpdater.lazySet(node, next);
        condAdd.c = next;
        if (!a.a(atomicReferenceFieldUpdater, this, next, condAdd)) {
            return 0;
        } else {
            byte octet;
            if (condAdd.a(this) == null) {
                octet = 1;
            } else {
                octet = 2;
            }

            return octet;
        }
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append(new q$b(this));
        builder.append('@');
        builder.append(K.b(this));
        return builder.toString();
    }
}
