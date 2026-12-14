package androidx.lifecycle;

/** MethodCallsLogger.kt */
public class MethodCallsLogger {
    private final java.util.Map calledMethods;

    public MethodCallsLogger() {
        java.util.HashMap hashMap = new java.util.HashMap();
        this.calledMethods = hashMap;
    }

    public boolean approveCall(String name, int value) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        java.util.Map map = this.calledMethods;
        Object object = map.get((Object) name);
        Integer integer = (Integer) object;
        if (integer == null) {
            int value2 = (0 & value);
            if (value2 == 0) {
                java.util.Map map2 = this.calledMethods;
                int value3 = (value | 0);
                Integer integer2 = Integer.valueOf(value3);
                map2.put((Object) name, (Object) integer2);
                int value4 = (0 ^ 1);
                return (value4 != 0);
            }
            java.util.Map map3 = this.calledMethods;
            int value5 = (value | 0);
            Integer integer3 = Integer.valueOf(value5);
            map3.put((Object) name, (Object) integer3);
            int value6 = (1 ^ 1);
            return (value6 != 0);
        }
        int value7 = integer.intValue();
        int value8 = (value7 & value);
        if (value8 == 0) {
            java.util.Map map4 = this.calledMethods;
            int value9 = (value | value7);
            Integer integer4 = Integer.valueOf(value9);
            map4.put((Object) name, (Object) integer4);
            int value10 = (0 ^ 1);
            return (value10 != 0);
        }
        java.util.Map map5 = this.calledMethods;
        int value11 = (value | value7);
        Integer integer5 = Integer.valueOf(value11);
        map5.put((Object) name, (Object) integer5);
        int value12 = (1 ^ 1);
        return (value12 != 0);
    }
}
