package lowered.s7;

/** GeneratedMessageLite.java (s7.i$d$a) */
public final class GeneratedMessageLite$d$a {
    /** Ljava/util/Iterator; */
    public Object a;
    /** Ljava/util/Map$Entry; */
    public Object b;
    public boolean c;
    /** Ls7/i$d; */
    public Object d;

    /** <init>(Ls7/i$d;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.s7.GeneratedMessageLite$d$a) self).d = arg1;
                    ((api.java.lang.Object) self).$init();
                    arg1 = api.s7.GeneratedMessageLite$d.r(arg1);
                    arg1 = ((api.s7.FieldSet) arg1).p();
                    ((api.s7.GeneratedMessageLite$d$a) self).a = arg1;
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.util.Iterator) arg1).next();
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Map$Entry.class);
                    ((api.s7.GeneratedMessageLite$d$a) self).b = arg1;
                case 2:
                    ((api.s7.GeneratedMessageLite$d$a) self).c = arg2;
                    return;
            }
        }
    }

    /** <init>(Ls7/i$d;ZLs7/i$a;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.s7.GeneratedMessageLite$d$a) self).$init(arg1, arg2);
        return;
    }

    /** a(ILs7/f;)V */
    public static void a(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s7.GeneratedMessageLite$d$a) self).b;
                    if (o0 == null) { block = 10; continue; }
                case 1:
                    o0 = ((api.java.util.Map$Entry) o0).getKey();
                    o0 = bridge.Runtime.cast(o0, api.s7.GeneratedMessageLite$e.class);
                    i0 = ((api.s7.GeneratedMessageLite$e) o0).getNumber();
                    if (i0 >= arg1) { block = 10; continue; }
                case 2:
                    o0 = ((api.s7.GeneratedMessageLite$d$a) self).b;
                    o0 = ((api.java.util.Map$Entry) o0).getKey();
                    o0 = bridge.Runtime.cast(o0, api.s7.GeneratedMessageLite$e.class);
                    i1 = ((api.s7.GeneratedMessageLite$d$a) self).c;
                    if (i1 == 0) { block = 6; continue; }
                case 3:
                    o1 = ((api.s7.GeneratedMessageLite$e) o0).b();
                    o2 = api.s7.WireFormat$c.MESSAGE;
                    if (o1 != o2) { block = 6; continue; }
                case 4:
                    i1 = ((api.s7.GeneratedMessageLite$e) o0).isRepeated();
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    i0 = ((api.s7.GeneratedMessageLite$e) o0).getNumber();
                    o1 = ((api.s7.GeneratedMessageLite$d$a) self).b;
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.s7.MessageLite.class);
                    ((api.s7.CodedOutputStream) arg2).f0(i0, o1);
                    block = 7; continue;
                case 6:
                    o1 = ((api.s7.GeneratedMessageLite$d$a) self).b;
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    api.s7.FieldSet.z(o0, o1, arg2);
                case 7:
                    o0 = ((api.s7.GeneratedMessageLite$d$a) self).a;
                    i0 = ((api.java.util.Iterator) o0).hasNext();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.s7.GeneratedMessageLite$d$a) self).a;
                    o0 = ((api.java.util.Iterator) o0).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    ((api.s7.GeneratedMessageLite$d$a) self).b = o0;
                    block = 0; continue;
                case 9:
                    i0 = 0;
                    o0 = null;
                    ((api.s7.GeneratedMessageLite$d$a) self).b = o0;
                    block = 0; continue;
                case 10:
                    return;
            }
        }
    }
}
