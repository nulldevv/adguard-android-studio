package lowered.a7;

/** Jsr305Settings.kt (a7.z$a) */
public final class Jsr305Settings$a {
    /** La7/z; */
    public Object e;

    /** <init>(La7/z;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.a7.Jsr305Settings$a) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()[Ljava/lang/String; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a7.Jsr305Settings$a) self).e;
                    o1 = api.n6.q.c();
                    o2 = ((api.a7.Jsr305Settings) o0).a();
                    o2 = ((api.a7.ReportLevel) o2).getDescription();
                    ((api.java.util.List) o1).add(o2);
                    o2 = ((api.a7.Jsr305Settings) o0).b();
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "under-migration:";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o2 = ((api.a7.ReportLevel) o2).getDescription();
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.java.util.List) o1).add(o2);
                case 2:
                    o0 = ((api.a7.Jsr305Settings) o0).c();
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    i4 = 64;
                    ((api.java.lang.StringBuilder) o3).append$2(i4);
                    o4 = ((api.java.util.Map$Entry) o2).getKey();
                    ((api.java.lang.StringBuilder) o3).append$2(o4);
                    i4 = 58;
                    ((api.java.lang.StringBuilder) o3).append$2(i4);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.a7.ReportLevel.class);
                    o2 = ((api.a7.ReportLevel) o2).getDescription();
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.java.util.List) o1).add(o2);
                    block = 3; continue;
                case 5:
                    o0 = api.n6.q.a(o1);
                    i1 = 0;
                    o1 = null;
                    o1 = new api.java.lang.String[i1];
                    o0 = ((api.java.util.Collection) o0).toArray(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String[].class);
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a7.Jsr305Settings$a) self).a();
        return o0;
    }
}
