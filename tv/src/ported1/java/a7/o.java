package a7;

public class o {
    private o() {}

    public static h7.u a(a7.p item, q7.c item2, boolean flag, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findPackage");
            throw unsupportedOperationException;
        }
        int value2 = (value & 2);
        if (value2 == 0) {
            return item.c(item2, flag);
        }
        return item.c(item2, true);
    }
}
