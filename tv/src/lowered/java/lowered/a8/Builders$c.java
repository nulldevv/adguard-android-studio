package lowered.a8;

/** Builders.kt (a8.c) */
public final class Builders$c {
    /** Lkotlin/jvm/functions/Function2; */
    public Object k;

    /** <init>(Lkotlin/jvm/functions/Function2;Lr6/g;ILZ7/a;)V */
    public static void initialize(Object self, Object arg1, Object context, int capacity, Object onBufferOverflow) throws Throwable {
        ((api.b8.ChannelFlow$d) self).$init(context, capacity, onBufferOverflow);
        ((api.a8.Builders$c) self).k = arg1;
        return;
    }

    /** j(La8/c;LZ7/r;Lr6/d;)Ljava/lang/Object; */
    public static Object j(Object arg1, Object arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.a8.Builders$c) arg1).k;
                    arg1 = ((api.kotlin.jvm.functions.Function2) arg1).invoke(arg2, arg3);
                    arg2 = api.s6.b.d();
                    if (arg1 != arg2) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = api.m6.Unit.a;
                    return arg1;
            }
        }
    }

    /** e(LZ7/r;Lr6/d;)Ljava/lang/Object; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.a8.Builders$c.j(self, arg1, arg2);
        return arg1;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "block[";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.a8.Builders$c) self).k;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = "] -> ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.b8.ChannelFlow$d) self).$parent$$toString();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
