package kotlin.jvm.internal;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/** CollectionToArray.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0012\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0007\u001a#\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u0000H\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u001a5\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u00002\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002H\u0007\u00a2\u0006\u0004\b\u0006\u0010\u0007\"\u001c\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0004\u0010\b\u00a8\u0006\n"},
    d2 = {"", "collection", "", "", "a", "(Ljava/util/Collection;)[Ljava/lang/Object;", "b", "(Ljava/util/Collection;[Ljava/lang/Object;)[Ljava/lang/Object;", "[Ljava/lang/Object;", "EMPTY", "kotlin-stdlib"},
    k = 2,
    mv = {1, 9, 0}
)
public final class g {
    private g() {}

    public static final Object[] a = new Object[0];

    public static final Object[] a(Collection collection) {
        p.g(collection, "collection");
        int number = collection.size();
        if (number != 0) {
            Iterator iterator = collection.iterator();
            if (iterator.hasNext()) {
                Object[] items = new Object[number];
                number = 0;

                while (true) {
                    int number2 = number + 1;
                    items[number] = iterator.next();
                    Object[] items2;
                    if (number2 >= items.length) {
                        if (!iterator.hasNext()) {
                            return items;
                        }

                        int number3 = number2 * 3 + 1 >>> 1;
                        number = number3;
                        if (number3 <= number2) {
                            number = 2147483645;
                            if (number2 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }

                        items2 = Arrays.copyOf(items, number);
                        p.f(items2, "copyOf(...)");
                    } else {
                        items2 = items;
                        if (!iterator.hasNext()) {
                            Object[] items3 = Arrays.copyOf(items, number2);
                            p.f(items3, "copyOf(...)");
                            return items3;
                        }
                    }

                    number = number2;
                    items = items2;
                }
            }
        }

        return a;
    }

    public static final Object[] b(Collection collection, Object[] items) {
        p.g(collection, "collection");
        items.getClass();
        int number = collection.size();
        int number2 = 0;
        Object[] items2;
        if (number == 0) {
            items2 = items;
            if (items.length > 0) {
                items[0] = null;
                items2 = items;
            }
        } else {
            Iterator iterator = collection.iterator();
            if (!iterator.hasNext()) {
                items2 = items;
                if (items.length > 0) {
                    items[0] = null;
                    items2 = items;
                }
            } else {
                if (number <= items.length) {
                    items2 = items;
                } else {
                    Object value = Array.newInstance(items.getClass().getComponentType(), number);
                    p.e(value, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                    items2 = (Object[])value;
                }

                while (true) {
                    number = number2 + 1;
                    items2[number2] = iterator.next();
                    Object[] items3;
                    if (number >= items2.length) {
                        if (!iterator.hasNext()) {
                            break;
                        }

                        int number3 = number * 3 + 1 >>> 1;
                        number2 = number3;
                        if (number3 <= number) {
                            number2 = 2147483645;
                            if (number >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }

                        items3 = Arrays.copyOf(items2, number2);
                        p.f(items3, "copyOf(...)");
                    } else {
                        items3 = items2;
                        if (!iterator.hasNext()) {
                            if (items2 == items) {
                                items[number] = null;
                                items2 = items;
                            } else {
                                items2 = Arrays.copyOf(items2, number);
                                p.f(items2, "copyOf(...)");
                            }
                            break;
                        }
                    }

                    number2 = number;
                    items2 = items3;
                }
            }
        }

        return items2;
    }
}
