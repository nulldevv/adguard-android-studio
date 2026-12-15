package lowered.S7;

/** DFS.java (S7.b) */
public final class DFS {

    /** a(I)V */
    public static void a(int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    o0 = new api.java.lang.Object[i0];
                    i1 = 0;
                    o1 = null;
                    switch (arg1) {
                        case 1: block = 7; continue;
                        case 2: block = 6; continue;
                        case 3: block = 5; continue;
                        case 4: block = 1; continue;
                        case 5: block = 7; continue;
                        case 6: block = 5; continue;
                        case 7: block = 1; continue;
                        case 8: block = 7; continue;
                        case 9: block = 4; continue;
                        case 10: block = 3; continue;
                        case 11: block = 7; continue;
                        case 12: block = 6; continue;
                        case 13: block = 5; continue;
                        case 14: block = 3; continue;
                        case 15: block = 7; continue;
                        case 16: block = 6; continue;
                        case 17: block = 1; continue;
                        case 18: block = 7; continue;
                        case 19: block = 6; continue;
                        case 20: block = 1; continue;
                        case 21: block = 7; continue;
                        case 22: block = 2; continue;
                        case 23: block = 7; continue;
                        case 24: block = 6; continue;
                        case 25: block = 5; continue;
                    }
                case 1:
                    o2 = "nodes";
                    ((Object[]) o0)[i1] = o2;
                    block = 8; continue;
                case 2:
                    o2 = "current";
                    ((Object[]) o0)[i1] = o2;
                    block = 8; continue;
                case 3:
                    o2 = "node";
                    ((Object[]) o0)[i1] = o2;
                    block = 8; continue;
                case 4:
                    o2 = "predicate";
                    ((Object[]) o0)[i1] = o2;
                    block = 8; continue;
                case 5:
                    o2 = "handler";
                    ((Object[]) o0)[i1] = o2;
                    block = 8; continue;
                case 6:
                    o2 = "visited";
                    ((Object[]) o0)[i1] = o2;
                    block = 8; continue;
                case 7:
                    o2 = "neighbors";
                    ((Object[]) o0)[i1] = o2;
                case 8:
                    i1 = 1;
                    o2 = "kotlin/reflect/jvm/internal/impl/utils/DFS";
                    ((Object[]) o0)[i1] = o2;
                    i1 = 2;
                    switch (arg1) {
                        case 7: block = 13; continue;
                        case 8: block = 13; continue;
                        case 9: block = 13; continue;
                        case 10: block = 12; continue;
                        case 11: block = 12; continue;
                        case 12: block = 12; continue;
                        case 13: block = 12; continue;
                        case 14: block = 12; continue;
                        case 15: block = 12; continue;
                        case 16: block = 12; continue;
                        case 17: block = 11; continue;
                        case 18: block = 11; continue;
                        case 19: block = 11; continue;
                        case 20: block = 11; continue;
                        case 21: block = 11; continue;
                        case 22: block = 10; continue;
                        case 23: block = 10; continue;
                        case 24: block = 10; continue;
                        case 25: block = 10; continue;
                    }
                case 9:
                    oA0 = "dfs";
                    ((Object[]) o0)[i1] = oA0;
                    block = 14; continue;
                case 10:
                    oA0 = "doDfs";
                    ((Object[]) o0)[i1] = oA0;
                    block = 14; continue;
                case 11:
                    oA0 = "topologicalOrder";
                    ((Object[]) o0)[i1] = oA0;
                    block = 14; continue;
                case 12:
                    oA0 = "dfsFromNode";
                    ((Object[]) o0)[i1] = oA0;
                    block = 14; continue;
                case 13:
                    oA0 = "ifAny";
                    ((Object[]) o0)[i1] = oA0;
                case 14:
                    oA0 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    oA0 = api.java.lang.String.format(oA0, o0);
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA0);
                    throw (Throwable) o0;
            }
        }
    }

    /** b(Ljava/util/Collection;LS7/b$c;LS7/b$d;)Ljava/lang/Object; */
    public static Object b(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 4;
                    api.S7.DFS.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 5;
                    api.S7.DFS.a(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 6;
                    api.S7.DFS.a(i0);
                case 6:
                    o0 = api.S7.DFS$f.$allocate();
                    ((api.S7.DFS$f) o0).$init();
                    arg1 = api.S7.DFS.c(arg1, arg2, o0, arg3);
                    return arg1;
            }
        }
    }

    /** c(Ljava/util/Collection;LS7/b$c;LS7/b$e;LS7/b$d;)Ljava/lang/Object; */
    public static Object c(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    api.S7.DFS.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    api.S7.DFS.a(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 2;
                    api.S7.DFS.a(i0);
                case 6:
                    if (arg4 != null) { block = 8; continue; }
                case 7:
                    i0 = 3;
                    api.S7.DFS.a(i0);
                case 8:
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 9:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    api.S7.DFS.d(o0, arg2, arg3, arg4);
                    block = 9; continue;
                case 11:
                    arg1 = ((api.S7.DFS$d) arg4).a();
                    return arg1;
            }
        }
    }

    /** d(Ljava/lang/Object;LS7/b$c;LS7/b$e;LS7/b$d;)V */
    public static void d(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 22;
                    api.S7.DFS.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 23;
                    api.S7.DFS.a(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 24;
                    api.S7.DFS.a(i0);
                case 6:
                    if (arg4 != null) { block = 8; continue; }
                case 7:
                    i0 = 25;
                    api.S7.DFS.a(i0);
                case 8:
                    i0 = ((api.S7.DFS$e) arg3).a(arg1);
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    return;
                case 10:
                    i0 = ((api.S7.DFS$d) arg4).c(arg1);
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    return;
                case 12:
                    o0 = ((api.S7.DFS$c) arg2).a(arg1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 13:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 15; continue; }
                case 14:
                    o1 = ((api.java.util.Iterator) o0).next();
                    api.S7.DFS.d(o1, arg2, arg3, arg4);
                    block = 13; continue;
                case 15:
                    ((api.S7.DFS$d) arg4).b(arg1);
                    return;
            }
        }
    }

    /** e(Ljava/util/Collection;LS7/b$c;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean; */
    public static Object e(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 7;
                    api.S7.DFS.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 8;
                    api.S7.DFS.a(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 9;
                    api.S7.DFS.a(i0);
                case 6:
                    i0 = 1;
                    o0 = new boolean[i0];
                    o1 = api.S7.DFS$a.$allocate();
                    ((api.S7.DFS$a) o1).$init(arg3, o0);
                    arg1 = api.S7.DFS.b(arg1, arg2, o1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    return arg1;
            }
        }
    }
}
