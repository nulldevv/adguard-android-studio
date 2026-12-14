package lowered.O4;

/** O4.d */
public final class d {
    /** LO4/d$a; */
    public static Object h;
    /** LC3/a; */
    public static Object i;
    /** LO4/e; */
    public Object a;
    public String b;
    /** Lt7/a; */
    public Object c;
    /** Lkotlin/jvm/functions/Function1; */
    public Object d;
    /** Lkotlin/jvm/functions/Function1; */
    public Object e;
    public boolean f;
    /** Lj3/a; */
    public Object g;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.O4.d$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.O4.d$a) o0).$init(o1);
        api.O4.d.h = o0;
        o0 = api.C3.a.$allocate();
        o1 = api.C3.q.a;
        o2 = api.O4.d.class;
        o2 = api.kotlin.jvm.internal.H.b(o2);
        o1 = ((api.C3.q) o1).b(o2);
        ((api.C3.a) o0).$init(o1);
        api.O4.d.i = o0;
        return;
    }

    /** <init>(LO4/e;Ljava/lang/String;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        o0 = "id";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "name";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "primaryTransformFunction";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "secondaryTransformFunction";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        ((api.java.lang.Object) self).$init();
        ((api.O4.d) self).a = arg1;
        ((api.O4.d) self).b = arg2;
        ((api.O4.d) self).c = arg3;
        ((api.O4.d) self).d = arg4;
        ((api.O4.d) self).e = arg5;
        ((api.O4.d) self).f = arg6;
        arg1 = api.j3.a.$allocate();
        o2 = api.j3.b$b.b;
        o5 = api.O4.d$d.$allocate();
        ((api.O4.d$d) o5).$init(self);
        i6 = 4;
        i7 = 0;
        o7 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o1 = arg1;
        ((api.j3.a) o1).$init(o2, i3, i4, o5, i6, o7);
        ((api.O4.d) self).g = arg1;
        return;
    }

    /** a(LO4/d;)Ljava/lang/String; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.O4.d) arg1).b;
        return arg1;
    }

    /** b(LO4/d;)Lt7/a; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.O4.d) arg1).c;
        return arg1;
    }

    /** c(Ljava/util/List;LN4/S;)V */
    public static void c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entitiesToAdd";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.O4.d) self).g;
                        o0 = ((api.j3.a) o0).b();
                        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                        if (o0 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        arg1 = api.O4.d.i;
                        arg2 = api.O4.d$b.$allocate();
                        ((api.O4.d$b) arg2).$init(self);
                        ((api.C3.a) arg1).k(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(self);
                    return;
                case 4:
                    arg1 = caughtError;
                    block = 12; continue;
                case 5:
                    if (arg2 == null) { block = 7; continue; }
                case 6:
                    try {
                        iA2 = ((api.java.util.List) o0).indexOf(arg2);
                        iA2 = iA2 + 1;
                        iA2 = ((api.O4.d) self).j(iA2, o0);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        iA2 = 0;
                        arg2 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        ((api.java.util.List) o0).addAll(iA2, arg1);
                        arg1 = ((api.O4.d) self).d;
                        if (arg1 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    try {
                        arg1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 11:
                    bridge.Runtime.unlock(self);
                    return;
                case 12:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** d(LN4/S;I)Le7/E; */
    public static Object d(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entityToAdd";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.O4.d) self).g;
                        o0 = ((api.j3.a) o0).b();
                        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                        if (o0 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        arg1 = api.O4.d.i;
                        oA2 = ((api.O4.d) self).b;
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        ((api.java.lang.StringBuilder) o0).append(oA2);
                        oA2 = ": Can\'t add an entity, the entities cache doesn\'t exist";
                        ((api.java.lang.StringBuilder) o0).append(oA2);
                        oA2 = ((api.java.lang.StringBuilder) o0).$toString();
                        ((api.C3.a) arg1).n(oA2);
                        arg1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(self);
                    return arg1;
                case 4:
                    arg1 = caughtError;
                    block = 10; continue;
                case 5:
                    try {
                        arg2 = ((api.O4.d) self).j(arg2, o0);
                        ((api.java.util.List) o0).add(arg2, arg1);
                        arg1 = ((api.O4.d) self).d;
                        if (arg1 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
                        arg1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    block = 9; continue;
                case 8:
                    iA1 = 0;
                    arg1 = null;
                case 9:
                    bridge.Runtime.unlock(self);
                    return arg1;
                case 10:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** e(LN4/S;LN4/S;)Le7/E; */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entityToAdd";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.O4.d) self).g;
                        o0 = ((api.j3.a) o0).b();
                        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                        if (o0 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        arg1 = api.O4.d.i;
                        arg2 = ((api.O4.d) self).b;
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        ((api.java.lang.StringBuilder) o0).append(arg2);
                        arg2 = ": Can\'t add an entity, the entities cache doesn\'t exist";
                        ((api.java.lang.StringBuilder) o0).append(arg2);
                        arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                        ((api.C3.a) arg1).n(arg2);
                        arg1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(self);
                    return arg1;
                case 4:
                    arg1 = caughtError;
                    block = 13; continue;
                case 5:
                    if (arg2 == null) { block = 7; continue; }
                case 6:
                    try {
                        iA2 = ((api.java.util.List) o0).indexOf(arg2);
                        iA2 = iA2 + 1;
                        iA2 = ((api.O4.d) self).j(iA2, o0);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        iA2 = 0;
                        arg2 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        ((api.java.util.List) o0).add(iA2, arg1);
                        arg1 = ((api.O4.d) self).d;
                        if (arg1 == null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
                        arg1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    block = 12; continue;
                case 11:
                    iA1 = 0;
                    arg1 = null;
                case 12:
                    bridge.Runtime.unlock(self);
                    return arg1;
                case 13:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** f()Z */
    public static int f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = api.O4.d.i;
                        o1 = api.O4.d$c.$allocate();
                        ((api.O4.d$c) o1).$init(self);
                        ((api.C3.a) o0).o(o1);
                        o0 = ((api.O4.d) self).g;
                        i0 = ((api.j3.a) o0).d();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    i0 = i0 ^ 1;
                    bridge.Runtime.unlock(self);
                    return i0;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** g()Ljava/util/List; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = api.O4.d.i;
                        o1 = api.O4.d$e.$allocate();
                        ((api.O4.d$e) o1).$init(self);
                        ((api.C3.a) o0).o(o1);
                        o1 = ((api.O4.d) self).g;
                        o1 = ((api.j3.a) o1).b();
                        o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                        if (o1 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = api.f7.q.m();
                        o2 = ((api.O4.d) self).b;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Can\'t get entities to show, the cache returned null, name: ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        o2 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.C3.a) o0).n(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(self);
                    return o1;
                case 4:
                    o0 = caughtError;
                    block = 7; continue;
                case 5:
                    try {
                        o0 = ((api.O4.d) self).e;
                        o0 = ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 7:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** h()LO4/e; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O4.d) self).a;
        return o0;
    }

    /** i(LN4/S;)I */
    public static int i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entity";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.O4.d) self).g;
                        o0 = ((api.j3.a) o0).b();
                        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                        if (o0 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        arg1 = api.O4.d.i;
                        o0 = ((api.O4.d) self).b;
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        ((api.java.lang.StringBuilder) o1).append(o0);
                        o0 = ": Can\'t get an index, the entities cache doesn\'t exist";
                        ((api.java.lang.StringBuilder) o1).append(o0);
                        o0 = ((api.java.lang.StringBuilder) o1).$toString();
                        ((api.C3.a) arg1).n(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(self);
                    iA1 = -1;
                    return iA1;
                case 4:
                    arg1 = caughtError;
                    block = 7; continue;
                case 5:
                    try {
                        iA1 = ((api.java.util.List) o0).indexOf(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(self);
                    return iA1;
                case 7:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** j(ILjava/util/List;)I */
    public static int j(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg2).size();
                    if (arg1 < i0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.util.List) arg2).size();
                    block = 4; continue;
                case 2:
                    if (arg1 > 0) { block = 4; continue; }
                case 3:
                    arg1 = 0;
                    oA1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** k(Z)V */
    public static void k(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = api.O4.d.i;
                        o1 = api.O4.d$f.$allocate();
                        ((api.O4.d$f) o1).$init(arg1, self);
                        ((api.C3.a) o0).o(o1);
                        i0 = ((api.O4.d) self).f;
                        if (i0 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        if (arg1 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        oA1 = ((api.O4.d) self).g;
                        ((api.j3.a) oA1).g();
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        oA1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        oA1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(self);
                    return;
                case 7:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) oA1;
            }
        }
    }

    /** l(Ljava/util/List;)Z */
    public static int l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entitiesToRemove";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.O4.d) self).g;
                        o0 = ((api.j3.a) o0).b();
                        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                        if (o0 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        arg1 = api.O4.d.i;
                        o0 = ((api.O4.d) self).b;
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        ((api.java.lang.StringBuilder) o1).append(o0);
                        o0 = ": Can\'t remove entities, the entities cache doesn\'t exist";
                        ((api.java.lang.StringBuilder) o1).append(o0);
                        o0 = ((api.java.lang.StringBuilder) o1).$toString();
                        ((api.C3.a) arg1).n(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(self);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 4:
                    arg1 = caughtError;
                    block = 8; continue;
                case 5:
                    try {
                        iA1 = ((api.java.util.List) o0).removeAll(arg1);
                        o1 = ((api.O4.d) self).d;
                        if (o1 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        ((api.kotlin.jvm.functions.Function1) o1).invoke(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    bridge.Runtime.unlock(self);
                    return iA1;
                case 8:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** m(LN4/S;)I */
    public static int m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entity";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.O4.d) self).g;
                        o0 = ((api.j3.a) o0).b();
                        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                        i1 = -1;
                        if (o0 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        arg1 = api.O4.d.i;
                        o0 = ((api.O4.d) self).b;
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        ((api.java.lang.StringBuilder) o2).append(o0);
                        o0 = ": Can\'t remove an entity, the entities cache doesn\'t exist";
                        ((api.java.lang.StringBuilder) o2).append(o0);
                        o0 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.C3.a) arg1).n(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(self);
                    return i1;
                case 4:
                    arg1 = caughtError;
                    block = 10; continue;
                case 5:
                    try {
                        iA1 = ((api.java.util.List) o0).indexOf(arg1);
                        if (iA1 == i1) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        ((api.java.util.List) o0).remove(iA1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        o1 = ((api.O4.d) self).d;
                        if (o1 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        ((api.kotlin.jvm.functions.Function1) o1).invoke(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    bridge.Runtime.unlock(self);
                    return iA1;
                case 10:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** n(LN4/S;LN4/S;)Le7/E; */
    public static Object n(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "newEntity";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "entityToResolvePosition";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.O4.d) self).g;
                        o0 = ((api.j3.a) o0).b();
                        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                        if (o0 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        arg1 = api.O4.d.i;
                        arg2 = api.O4.d$g.$allocate();
                        ((api.O4.d$g) arg2).$init(self);
                        ((api.C3.a) arg1).k(arg2);
                        arg1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(self);
                    return arg1;
                case 4:
                    arg1 = caughtError;
                    block = 13; continue;
                case 5:
                    try {
                        iA2 = ((api.java.util.List) o0).indexOf(arg2);
                        arg2 = api.java.lang.Integer.valueOf(iA2);
                        i1 = ((api.java.lang.Number) arg2).intValue();
                        i2 = -1;
                        i3 = 0;
                        o3 = null;
                        if (i1 != i2) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        arg2 = o3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        if (arg2 == null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        iA2 = ((api.java.lang.Integer) arg2).intValue();
                        ((api.java.util.List) o0).set(iA2, arg1);
                        arg1 = ((api.O4.d) self).d;
                        if (arg1 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
                        o3 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    bridge.Runtime.unlock(self);
                    return o3;
                case 11:
                    try {
                        arg1 = api.O4.d.i;
                        arg2 = api.O4.d$h.$allocate();
                        ((api.O4.d$h) arg2).$init(self);
                        ((api.C3.a) arg1).e(arg2);
                        arg1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 12:
                    bridge.Runtime.unlock(self);
                    return arg1;
                case 13:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** o()V */
    public static void o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O4.d) self).g;
        ((api.j3.a) o0).g();
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O4.d) self).b;
        return o0;
    }
}
