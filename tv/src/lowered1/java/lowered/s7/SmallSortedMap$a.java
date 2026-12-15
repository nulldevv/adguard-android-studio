package lowered.s7;

/** SmallSortedMap.java (s7.v$a) */
public final class SmallSortedMap$a {

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.s7.SmallSortedMap) self).$init(arg1, o0);
        return;
    }

    /** m()V */
    public static void m(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.s7.SmallSortedMap) self).l();
                    if (i0 != 0) { block = 10; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                case 2:
                    i1 = ((api.s7.SmallSortedMap) self).i();
                    if (i0 >= i1) { block = 6; continue; }
                case 3:
                    o1 = ((api.s7.SmallSortedMap) self).h(i0);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.s7.FieldSet$b.class);
                    i2 = ((api.s7.FieldSet$b) o2).isRepeated();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.java.util.Map$Entry) o1).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    o2 = api.java.util.Collections.unmodifiableList(o2);
                    ((api.java.util.Map$Entry) o1).setValue(o2);
                case 5:
                    i0 = i0 + 1;
                    block = 2; continue;
                case 6:
                    o0 = ((api.s7.SmallSortedMap) self).j();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 7:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 10; continue; }
                case 8:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.s7.FieldSet$b.class);
                    i2 = ((api.s7.FieldSet$b) o2).isRepeated();
                    if (i2 == 0) { block = 7; continue; }
                case 9:
                    o2 = ((api.java.util.Map$Entry) o1).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    o2 = api.java.util.Collections.unmodifiableList(o2);
                    ((api.java.util.Map$Entry) o1).setValue(o2);
                    block = 7; continue;
                case 10:
                    ((api.s7.SmallSortedMap) self).$parent$m();
                    return;
            }
        }
    }

    /** put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object put(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.s7.FieldSet$b.class);
        arg1 = ((api.s7.SmallSortedMap) self).$parent$o(arg1, arg2);
        return arg1;
    }
}
