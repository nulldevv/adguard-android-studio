package b7;

import R6.V;
import R6.a0;
import h7.l;
import h7.n;
import h7.q;
import q7.c;

/** JavaResolverCache.java */
public final class g$a implements g {
    public static void f(int number) {
        Object[] items = new Object[3];
        switch (number) {
            case 1:
                items[0] = "member";
                break;
            case 2:
            case 4:
            case 6:
            case 8:
                items[0] = "descriptor";
                break;
            case 3:
                items[0] = "element";
                break;
            case 5:
                items[0] = "field";
                break;
            case 7:
                items[0] = "javaClass";
                break;
            default:
                items[0] = "fqName";
        }

        items[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/JavaResolverCache$1";
        switch (number) {
            case 1:
            case 2:
                items[2] = "recordMethod";
                break;
            case 3:
            case 4:
                items[2] = "recordConstructor";
                break;
            case 5:
            case 6:
                items[2] = "recordField";
                break;
            case 7:
            case 8:
                items[2] = "recordClass";
                break;
            default:
                items[2] = "getClassResolvedFromSource";
        }

        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", items));
    }

    public void a(l value, R6.l value2) {
        if (value == null) {
            f(3);
        }

        if (value2 == null) {
            f(4);
        }
    }

    public void b(n value, V value2) {
        if (value == null) {
            f(5);
        }

        if (value2 == null) {
            f(6);
        }
    }

    public void c(q value, a0 value2) {
        if (value == null) {
            f(1);
        }

        if (value2 == null) {
            f(2);
        }
    }

    public R6.e d(c value) {
        if (value == null) {
            f(0);
        }

        return null;
    }

    public void e(h7.g value, R6.e value2) {
        if (value == null) {
            f(7);
        }

        if (value2 == null) {
            f(8);
        }
    }
}
