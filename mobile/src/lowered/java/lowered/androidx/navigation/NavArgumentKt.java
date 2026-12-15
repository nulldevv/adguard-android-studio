package lowered.androidx.navigation;

/** NavArgument.kt (androidx.navigation.NavArgumentKt) */
public final class NavArgumentKt {

    /** missingRequiredArguments(Ljava/util/Map;Lkotlin/jvm/functions/Function1;)Ljava/util/List; */
    public static Object missingRequiredArguments(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "isArgumentMissing";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getValue();
                    o2 = bridge.Runtime.cast(o2, api.androidx.navigation.NavArgument.class);
                    if (o2 == null) { block = 1; continue; }
                case 3:
                    i3 = ((api.androidx.navigation.NavArgument) o2).isNullable();
                    if (i3 != 0) { block = 1; continue; }
                case 4:
                    i2 = ((api.androidx.navigation.NavArgument) o2).isDefaultValuePresent();
                    if (i2 != 0) { block = 1; continue; }
                case 5:
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    ((api.java.util.AbstractMap) o0).put(o2, o1);
                    block = 1; continue;
                case 6:
                    arg1 = ((api.java.util.Map) o0).keySet();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 7:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 10; continue; }
                case 8:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o2 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(o2);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                    i2 = ((api.java.lang.Boolean) o2).booleanValue();
                    if (i2 == 0) { block = 7; continue; }
                case 9:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 7; continue;
                case 10:
                    return o0;
            }
        }
    }
}
