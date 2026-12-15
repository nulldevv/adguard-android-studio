package lowered.n6;

/** SlidingWindow.kt (n6.Z$a) */
public final class SlidingWindow$a$Z$a {
    /** Ljava/lang/Object; */
    public Object e;
    /** Ljava/lang/Object; */
    public Object i;
    public int j;
    public int k;
    /** Ljava/lang/Object; */
    public Object l;
    public int m;
    public int n;
    /** Ljava/util/Iterator; */
    public Object o;
    public boolean p;
    public boolean q;

    /** <init>(IILjava/util/Iterator;ZZLr6/d;)V */
    public static void initialize(Object self, int arg1, int arg2, Object arg3, int arg4, int arg5, Object arg6) throws Throwable {
        ((api.n6.SlidingWindow$a$Z$a) self).m = arg1;
        ((api.n6.SlidingWindow$a$Z$a) self).n = arg2;
        ((api.n6.SlidingWindow$a$Z$a) self).o = arg3;
        ((api.n6.SlidingWindow$a$Z$a) self).p = arg4;
        ((api.n6.SlidingWindow$a$Z$a) self).q = arg5;
        arg1 = 2;
        ((api.t6.ContinuationImpl$k) self).$init(arg1, arg6);
        return;
    }

    /** create(Ljava/lang/Object;Lr6/d;)Lr6/d; */
    public static Object create(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o3 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        o7 = api.n6.SlidingWindow$a$Z$a.$allocate();
        i1 = ((api.n6.SlidingWindow$a$Z$a) self).m;
        i2 = ((api.n6.SlidingWindow$a$Z$a) self).n;
        o3 = ((api.n6.SlidingWindow$a$Z$a) self).o;
        i4 = ((api.n6.SlidingWindow$a$Z$a) self).p;
        i5 = ((api.n6.SlidingWindow$a$Z$a) self).q;
        o0 = o7;
        o6 = arg2;
        ((api.n6.SlidingWindow$a$Z$a) o0).$init(i1, i2, o3, i4, i5, o6);
        ((api.n6.SlidingWindow$a$Z$a) o7).l = arg1;
        return o7;
    }

    /** invoke(LU7/j;Lr6/d;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.n6.SlidingWindow$a$Z$a) self).create(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.n6.SlidingWindow$a$Z$a.class);
        arg2 = api.m6.Unit.a;
        arg1 = ((api.n6.SlidingWindow$a$Z$a) arg1).invokeSuspend(arg2);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.U7.SequenceBuilder$j.class);
        arg2 = bridge.Runtime.cast(arg2, api.r6.Continuation$d.class);
        arg1 = ((api.n6.SlidingWindow$a$Z$a) self).invoke(arg1, arg2);
        return arg1;
    }

    /** invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invokeSuspend(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.s6.b.d();
                    i1 = ((api.n6.SlidingWindow$a$Z$a) self).k;
                    i2 = 5;
                    i3 = 4;
                    i4 = 3;
                    i5 = 2;
                    i6 = 1;
                    i7 = 0;
                    o7 = null;
                    if (i1 == 0) { block = 13; continue; }
                case 1:
                    if (i1 == i6) { block = 11; continue; }
                case 2:
                    if (i1 == i5) { block = 10; continue; }
                case 3:
                    if (i1 == i4) { block = 9; continue; }
                case 4:
                    if (i1 == i3) { block = 8; continue; }
                case 5:
                    if (i1 != i2) { block = 7; continue; }
                case 6:
                    block = 10; continue;
                case 7:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "call to \'resume\' before \'invoke\' with coroutine";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 8:
                    o1 = ((api.n6.SlidingWindow$a$Z$a) self).e;
                    o1 = bridge.Runtime.cast(o1, api.n6.SlidingWindow$U.class);
                    o4 = ((api.n6.SlidingWindow$a$Z$a) self).l;
                    o4 = bridge.Runtime.cast(o4, api.U7.SequenceBuilder$j.class);
                    api.m6.Result$p.b(arg1);
                    block = 49; continue;
                case 9:
                    o1 = ((api.n6.SlidingWindow$a$Z$a) self).i;
                    o1 = bridge.Runtime.cast(o1, api.java.util.Iterator.class);
                    o5 = ((api.n6.SlidingWindow$a$Z$a) self).e;
                    o5 = bridge.Runtime.cast(o5, api.n6.SlidingWindow$U.class);
                    o8 = ((api.n6.SlidingWindow$a$Z$a) self).l;
                    o8 = bridge.Runtime.cast(o8, api.U7.SequenceBuilder$j.class);
                    api.m6.Result$p.b(arg1);
                    block = 40; continue;
                case 10:
                    api.m6.Result$p.b(arg1);
                    block = 53; continue;
                case 11:
                    i1 = ((api.n6.SlidingWindow$a$Z$a) self).j;
                    o2 = ((api.n6.SlidingWindow$a$Z$a) self).i;
                    o2 = bridge.Runtime.cast(o2, api.java.util.Iterator.class);
                    o3 = ((api.n6.SlidingWindow$a$Z$a) self).e;
                    o3 = bridge.Runtime.cast(o3, api.java.util.ArrayList.class);
                    o4 = ((api.n6.SlidingWindow$a$Z$a) self).l;
                    o4 = bridge.Runtime.cast(o4, api.U7.SequenceBuilder$j.class);
                    api.m6.Result$p.b(arg1);
                case 12:
                    iA1 = i1;
                    block = 21; continue;
                case 13:
                    api.m6.Result$p.b(arg1);
                    arg1 = ((api.n6.SlidingWindow$a$Z$a) self).l;
                    arg1 = bridge.Runtime.cast(arg1, api.U7.SequenceBuilder$j.class);
                    i1 = ((api.n6.SlidingWindow$a$Z$a) self).m;
                    i8 = 1024;
                    i1 = api.H6.l.e(i1, i8);
                    i8 = ((api.n6.SlidingWindow$a$Z$a) self).n;
                    i9 = ((api.n6.SlidingWindow$a$Z$a) self).m;
                    i8 = i8 - i9;
                    if (i8 < 0) { block = 30; continue; }
                case 14:
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init(i1);
                    o1 = ((api.n6.SlidingWindow$a$Z$a) self).o;
                    i3 = 0;
                    o3 = null;
                    o4 = arg1;
                    iA1 = i3;
                    o3 = o2;
                    o2 = o1;
                    i1 = i8;
                case 15:
                    i8 = ((api.java.util.Iterator) o2).hasNext();
                    if (i8 == 0) { block = 25; continue; }
                case 16:
                    o8 = ((api.java.util.Iterator) o2).next();
                    if (iA1 <= 0) { block = 18; continue; }
                case 17:
                    iA1 = iA1 + -1;
                    block = 15; continue;
                case 18:
                    ((api.java.util.ArrayList) o3).add(o8);
                    i8 = ((api.java.util.ArrayList) o3).size();
                    i9 = ((api.n6.SlidingWindow$a$Z$a) self).m;
                    if (i8 != i9) { block = 15; continue; }
                case 19:
                    ((api.n6.SlidingWindow$a$Z$a) self).l = o4;
                    ((api.n6.SlidingWindow$a$Z$a) self).e = o3;
                    ((api.n6.SlidingWindow$a$Z$a) self).i = o2;
                    ((api.n6.SlidingWindow$a$Z$a) self).j = i1;
                    ((api.n6.SlidingWindow$a$Z$a) self).k = i6;
                    arg1 = ((api.U7.SequenceBuilder$j) o4).a(o3, self);
                    if (arg1 != o0) { block = 12; continue; }
                case 20:
                    return o0;
                case 21:
                    i1 = ((api.n6.SlidingWindow$a$Z$a) self).p;
                    if (i1 == 0) { block = 23; continue; }
                case 22:
                    ((api.java.util.ArrayList) o3).clear();
                    block = 24; continue;
                case 23:
                    o1 = api.java.util.ArrayList.$allocate();
                    i3 = ((api.n6.SlidingWindow$a$Z$a) self).m;
                    ((api.java.util.ArrayList) o1).$init(i3);
                    o3 = o1;
                case 24:
                    i1 = iA1;
                    block = 15; continue;
                case 25:
                    iA1 = ((api.java.util.Collection) o3).isEmpty();
                    iA1 = iA1 ^ i6;
                    if (iA1 == 0) { block = 53; continue; }
                case 26:
                    iA1 = ((api.n6.SlidingWindow$a$Z$a) self).q;
                    if (iA1 != 0) { block = 28; continue; }
                case 27:
                    iA1 = ((api.java.util.ArrayList) o3).size();
                    i1 = ((api.n6.SlidingWindow$a$Z$a) self).m;
                    if (iA1 != i1) { block = 53; continue; }
                case 28:
                    ((api.n6.SlidingWindow$a$Z$a) self).l = o7;
                    ((api.n6.SlidingWindow$a$Z$a) self).e = o7;
                    ((api.n6.SlidingWindow$a$Z$a) self).i = o7;
                    ((api.n6.SlidingWindow$a$Z$a) self).k = i5;
                    arg1 = ((api.U7.SequenceBuilder$j) o4).a(o3, self);
                    if (arg1 != o0) { block = 53; continue; }
                case 29:
                    return o0;
                case 30:
                    o5 = api.n6.SlidingWindow$U.$allocate();
                    ((api.n6.SlidingWindow$U) o5).$init(i1);
                    o1 = ((api.n6.SlidingWindow$a$Z$a) self).o;
                    o8 = arg1;
                case 31:
                    iA1 = ((api.java.util.Iterator) o1).hasNext();
                    if (iA1 == 0) { block = 41; continue; }
                case 32:
                    arg1 = ((api.java.util.Iterator) o1).next();
                    ((api.n6.SlidingWindow$U) o5).e(arg1);
                    iA1 = ((api.n6.SlidingWindow$U) o5).h();
                    if (iA1 == 0) { block = 31; continue; }
                case 33:
                    iA1 = ((api.n6.AbstractCollection) o5).size();
                    i9 = ((api.n6.SlidingWindow$a$Z$a) self).m;
                    if (iA1 >= i9) { block = 35; continue; }
                case 34:
                    o5 = ((api.n6.SlidingWindow$U) o5).g(i9);
                    block = 31; continue;
                case 35:
                    iA1 = ((api.n6.SlidingWindow$a$Z$a) self).p;
                    if (iA1 == 0) { block = 37; continue; }
                case 36:
                    arg1 = o5;
                    block = 38; continue;
                case 37:
                    arg1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg1).$init(o5);
                case 38:
                    ((api.n6.SlidingWindow$a$Z$a) self).l = o8;
                    ((api.n6.SlidingWindow$a$Z$a) self).e = o5;
                    ((api.n6.SlidingWindow$a$Z$a) self).i = o1;
                    ((api.n6.SlidingWindow$a$Z$a) self).k = i4;
                    arg1 = ((api.U7.SequenceBuilder$j) o8).a(arg1, self);
                    if (arg1 != o0) { block = 40; continue; }
                case 39:
                    return o0;
                case 40:
                    iA1 = ((api.n6.SlidingWindow$a$Z$a) self).n;
                    ((api.n6.SlidingWindow$U) o5).j(iA1);
                    block = 31; continue;
                case 41:
                    iA1 = ((api.n6.SlidingWindow$a$Z$a) self).q;
                    if (iA1 == 0) { block = 53; continue; }
                case 42:
                    o1 = o5;
                    o4 = o8;
                case 43:
                    iA1 = ((api.n6.AbstractCollection) o1).size();
                    i5 = ((api.n6.SlidingWindow$a$Z$a) self).n;
                    if (iA1 <= i5) { block = 50; continue; }
                case 44:
                    iA1 = ((api.n6.SlidingWindow$a$Z$a) self).p;
                    if (iA1 == 0) { block = 46; continue; }
                case 45:
                    arg1 = o1;
                    block = 47; continue;
                case 46:
                    arg1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg1).$init(o1);
                case 47:
                    ((api.n6.SlidingWindow$a$Z$a) self).l = o4;
                    ((api.n6.SlidingWindow$a$Z$a) self).e = o1;
                    ((api.n6.SlidingWindow$a$Z$a) self).i = o7;
                    ((api.n6.SlidingWindow$a$Z$a) self).k = i3;
                    arg1 = ((api.U7.SequenceBuilder$j) o4).a(arg1, self);
                    if (arg1 != o0) { block = 49; continue; }
                case 48:
                    return o0;
                case 49:
                    iA1 = ((api.n6.SlidingWindow$a$Z$a) self).n;
                    ((api.n6.SlidingWindow$U) o1).j(iA1);
                    block = 43; continue;
                case 50:
                    iA1 = ((api.java.util.Collection) o1).isEmpty();
                    iA1 = iA1 ^ i6;
                    if (iA1 == 0) { block = 53; continue; }
                case 51:
                    ((api.n6.SlidingWindow$a$Z$a) self).l = o7;
                    ((api.n6.SlidingWindow$a$Z$a) self).e = o7;
                    ((api.n6.SlidingWindow$a$Z$a) self).i = o7;
                    ((api.n6.SlidingWindow$a$Z$a) self).k = i2;
                    arg1 = ((api.U7.SequenceBuilder$j) o4).a(o1, self);
                    if (arg1 != o0) { block = 53; continue; }
                case 52:
                    return o0;
                case 53:
                    arg1 = api.m6.Unit.a;
                    return arg1;
            }
        }
    }
}
