package f7;

import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;

/** AbstractList.kt */
@kotlin.Metadata(
    d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0000\u00a2\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0000\u00a2\u0006\u0004\b\n\u0010\tJ'\u0010\r\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0000\u00a2\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0000\u00a2\u0006\u0004\b\u0011\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0000\u00a2\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0017\u001a\u00020\u00042\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u0016H\u0000\u00a2\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001b\u001a\u00020\u001a2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u00162\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u0016H\u0000\u00a2\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00048\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b\u001d\u0010\u001e\u00a8\u0006\u001f"},
    d2 = {"Lf7/c$a;", "", "<init>", "()V", "", "index", "size", "Le7/E;", "b", "(II)V", "c", "fromIndex", "toIndex", "d", "(III)V", "startIndex", "endIndex", "a", "oldCapacity", "minCapacity", "e", "(II)I", "", "g", "(Ljava/util/Collection;)I", "other", "", "f", "(Ljava/util/Collection;Ljava/util/Collection;)Z", "maxArraySize", "I", "kotlin-stdlib"},
    k = 1,
    mv = {1, 9, 0}
)
public final class c$a {
    public c$a() {
    }

    public c$a(h value) {
        this();
    }

    public final void a(int startIndex, int endIndex, int size) {
        if (startIndex < 0 || endIndex > size) {
            StringBuilder builder = new StringBuilder();
            builder.append("startIndex: ");
            builder.append(startIndex);
            builder.append(", endIndex: ");
            builder.append(endIndex);
            builder.append(", size: ");
            builder.append(size);
            throw new IndexOutOfBoundsException(builder.toString());
        } else if (startIndex > endIndex) {
            StringBuilder builder2 = new StringBuilder();
            builder2.append("startIndex: ");
            builder2.append(startIndex);
            builder2.append(" > endIndex: ");
            builder2.append(endIndex);
            throw new IllegalArgumentException(builder2.toString());
        }
    }

    public final void b(int index, int size) {
        if (index < 0 || index >= size) {
            StringBuilder builder = new StringBuilder();
            builder.append("index: ");
            builder.append(index);
            builder.append(", size: ");
            builder.append(size);
            throw new IndexOutOfBoundsException(builder.toString());
        }
    }

    public final void c(int index, int size) {
        if (index < 0 || index > size) {
            StringBuilder builder = new StringBuilder();
            builder.append("index: ");
            builder.append(index);
            builder.append(", size: ");
            builder.append(size);
            throw new IndexOutOfBoundsException(builder.toString());
        }
    }

    public final void d(int fromIndex, int toIndex, int size) {
        if (fromIndex < 0 || toIndex > size) {
            StringBuilder builder = new StringBuilder();
            builder.append("fromIndex: ");
            builder.append(fromIndex);
            builder.append(", toIndex: ");
            builder.append(toIndex);
            builder.append(", size: ");
            builder.append(size);
            throw new IndexOutOfBoundsException(builder.toString());
        } else if (fromIndex > toIndex) {
            StringBuilder builder2 = new StringBuilder();
            builder2.append("fromIndex: ");
            builder2.append(fromIndex);
            builder2.append(" > toIndex: ");
            builder2.append(toIndex);
            throw new IllegalArgumentException(builder2.toString());
        }
    }

    public final int e(int oldCapacity, int minCapacity) {
        int number = oldCapacity + (oldCapacity >> 1);
        oldCapacity = number;
        if (number - minCapacity < 0) {
            oldCapacity = minCapacity;
        }

        number = oldCapacity;
        if (oldCapacity - 2147483639 > 0) {
            if (minCapacity > 2147483639) {
                number = Integer.MAX_VALUE;
            } else {
                number = 2147483639;
            }
        }

        return number;
    }

    public final boolean f(Collection collection, Collection other) {
        p.g(collection, "c");
        p.g(other, "other");
        if (collection.size() != other.size()) {
            return false;
        } else {
            Iterator iterator = other.iterator();
            Iterator iterator2 = collection.iterator();

            while (iterator2.hasNext()) {
                if (!p.b(iterator2.next(), iterator.next())) {
                    return false;
                }
            }

            return true;
        }
    }

    public final int g(Collection collection) {
        p.g(collection, "c");
        Iterator iterator = collection.iterator();
        int number = 1;

        while (iterator.hasNext()) {
            Object value = iterator.next();
            int number2;
            if (value != null) {
                number2 = value.hashCode();
            } else {
                number2 = 0;
            }

            number = number * 31 + number2;
        }

        return number;
    }
}
