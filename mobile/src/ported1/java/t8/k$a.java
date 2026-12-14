package t8;

/** ResolutionScope.kt */
public final class k$a {
    private k$a() {}

    public static java.util.Collection a(t8.k item, t8.d item2, kotlin.jvm.functions.Function1 function1, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getContributedDescriptors");
            throw unsupportedOperationException;
        }
        int value2 = (value & 1);
        if (value2 == 0) {
            int value3 = (value & 2);
            if (value3 == 0) {
                return item.g(item2, function1);
            }
            t8.h$a item3 = t8.h.a;
            kotlin.jvm.functions.Function1 function12 = item3.a();
            return item.g(item2, function12);
        }
        t8.d item4 = t8.d.o;
        int value4 = (value & 2);
        if (value4 == 0) {
            return item.g(item4, function1);
        }
        t8.h$a item5 = t8.h.a;
        kotlin.jvm.functions.Function1 function13 = item5.a();
        return item.g(item4, function13);
    }
}
