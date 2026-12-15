package T7;

import J7.V;
import J7.a0;
import J7.e;
import J7.l;
import T7.g;
import Z7.n;
import Z7.q;
import i8.c;

/** JavaResolverCache.java */
public final class g$a implements g {
    public static void f(int n2) {
        Object[] objectArray = new Object[3];
        switch (n2) {
            default: {
                objectArray[0] = "fqName";
                break;
            }
            case 7: {
                objectArray[0] = "javaClass";
                break;
            }
            case 5: {
                objectArray[0] = "field";
                break;
            }
            case 3: {
                objectArray[0] = "element";
                break;
            }
            case 2:
            case 4:
            case 6:
            case 8: {
                objectArray[0] = "descriptor";
                break;
            }
            case 1: {
                objectArray[0] = "member";
            }
        }
        objectArray[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/JavaResolverCache$1";
        switch (n2) {
            default: {
                objectArray[2] = "getClassResolvedFromSource";
                break;
            }
            case 7:
            case 8: {
                objectArray[2] = "recordClass";
                break;
            }
            case 5:
            case 6: {
                objectArray[2] = "recordField";
                break;
            }
            case 3:
            case 4: {
                objectArray[2] = "recordConstructor";
                break;
            }
            case 1:
            case 2: {
                objectArray[2] = "recordMethod";
            }
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objectArray));
    }

    public void a(Z7.l l2, l l3) {
        if (l2 == null) {
            g$a.f(3);
        }
        if (l3 == null) {
            g$a.f(4);
        }
    }

    public e b(c c3) {
        if (c3 == null) {
            g$a.f(0);
        }
        return null;
    }

    public void c(Z7.g g3, e e3) {
        if (g3 == null) {
            g$a.f(7);
        }
        if (e3 == null) {
            g$a.f(8);
        }
    }

    public void d(q q3, a0 a02) {
        if (q3 == null) {
            g$a.f(1);
        }
        if (a02 == null) {
            g$a.f(2);
        }
    }

    public void e(n n2, V v2) {
        if (n2 == null) {
            g$a.f(5);
        }
        if (v2 == null) {
            g$a.f(6);
        }
    }
}
