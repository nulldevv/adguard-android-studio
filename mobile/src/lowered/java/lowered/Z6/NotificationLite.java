package lowered.Z6;

/** NotificationLite.java (Z6.b) */
public final class NotificationLite {
    /** [LZ6/b; */
    public static Object[] $VALUES;
    /** LZ6/b; */
    public static Object COMPLETE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.Z6.NotificationLite.$allocate();
        o1 = "COMPLETE";
        i2 = 0;
        o2 = null;
        ((api.Z6.NotificationLite) o0).$init(o1, i2);
        api.Z6.NotificationLite.COMPLETE = o0;
        o0 = new api.Z6.NotificationLite[] {(api.Z6.NotificationLite) o0};
        api.Z6.NotificationLite.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** accept(Ljava/lang/Object;LP6/f;)Z */
    public static int accept(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Z6.NotificationLite.COMPLETE;
                    i1 = 1;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    ((api.P6.Observer) arg2).a();
                    return i1;
                case 2:
                    i0 = (arg1 instanceof api.Z6.NotificationLite$b ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.Z6.NotificationLite$b.class);
                    arg1 = ((api.Z6.NotificationLite$b) arg1).e;
                    ((api.P6.Observer) arg2).onError(arg1);
                    return i1;
                case 4:
                    ((api.P6.Observer) arg2).c(arg1);
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** accept(Ljava/lang/Object;Ln9/a;)Z */
    public static int accept$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Z6.NotificationLite.COMPLETE;
                    i1 = 1;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    ((api.n9.Subscriber) arg2).a();
                    return i1;
                case 2:
                    i0 = (arg1 instanceof api.Z6.NotificationLite$b ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.Z6.NotificationLite$b.class);
                    arg1 = ((api.Z6.NotificationLite$b) arg1).e;
                    ((api.n9.Subscriber) arg2).onError(arg1);
                    return i1;
                case 4:
                    ((api.n9.Subscriber) arg2).c(arg1);
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** acceptFull(Ljava/lang/Object;LP6/f;)Z */
    public static int acceptFull(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Z6.NotificationLite.COMPLETE;
                    i1 = 1;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    ((api.P6.Observer) arg2).a();
                    return i1;
                case 2:
                    i0 = (arg1 instanceof api.Z6.NotificationLite$b ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.Z6.NotificationLite$b.class);
                    arg1 = ((api.Z6.NotificationLite$b) arg1).e;
                    ((api.P6.Observer) arg2).onError(arg1);
                    return i1;
                case 4:
                    i0 = (arg1 instanceof api.Z6.NotificationLite$a ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.Z6.NotificationLite$a.class);
                    arg1 = ((api.Z6.NotificationLite$a) arg1).e;
                    ((api.P6.Observer) arg2).b(arg1);
                    return i1;
                case 6:
                    ((api.P6.Observer) arg2).c(arg1);
                    return i1;
            }
        }
    }

    /** acceptFull(Ljava/lang/Object;Ln9/a;)Z */
    public static int acceptFull$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Z6.NotificationLite.COMPLETE;
                    i1 = 1;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    ((api.n9.Subscriber) arg2).a();
                    return i1;
                case 2:
                    i0 = (arg1 instanceof api.Z6.NotificationLite$b ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.Z6.NotificationLite$b.class);
                    arg1 = ((api.Z6.NotificationLite$b) arg1).e;
                    ((api.n9.Subscriber) arg2).onError(arg1);
                    return i1;
                case 4:
                    i0 = (arg1 instanceof api.Z6.NotificationLite$c ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.Z6.NotificationLite$c.class);
                    arg1 = ((api.Z6.NotificationLite$c) arg1).e;
                    ((api.n9.Subscriber) arg2).b(arg1);
                    return i1;
                case 6:
                    ((api.n9.Subscriber) arg2).c(arg1);
                    return i1;
            }
        }
    }

    /** complete()Ljava/lang/Object; */
    public static Object complete() throws Throwable {
        Object o0 = null;
        o0 = api.Z6.NotificationLite.COMPLETE;
        return o0;
    }

    /** disposable(LQ6/b;)Ljava/lang/Object; */
    public static Object disposable(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.Z6.NotificationLite$a.$allocate();
        ((api.Z6.NotificationLite$a) o0).$init(arg1);
        return o0;
    }

    /** error(Ljava/lang/Throwable;)Ljava/lang/Object; */
    public static Object error(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.Z6.NotificationLite$b.$allocate();
        ((api.Z6.NotificationLite$b) o0).$init(arg1);
        return o0;
    }

    /** getDisposable(Ljava/lang/Object;)LQ6/b; */
    public static Object getDisposable(Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.Z6.NotificationLite$a.class);
        arg1 = ((api.Z6.NotificationLite$a) arg1).e;
        return arg1;
    }

    /** getError(Ljava/lang/Object;)Ljava/lang/Throwable; */
    public static Object getError(Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.Z6.NotificationLite$b.class);
        arg1 = ((api.Z6.NotificationLite$b) arg1).e;
        return arg1;
    }

    /** getSubscription(Ljava/lang/Object;)Ln9/b; */
    public static Object getSubscription(Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.Z6.NotificationLite$c.class);
        arg1 = ((api.Z6.NotificationLite$c) arg1).e;
        return arg1;
    }

    /** getValue(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object getValue(Object arg1) throws Throwable {
        return arg1;
    }

    /** isComplete(Ljava/lang/Object;)Z */
    public static int isComplete(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Z6.NotificationLite.COMPLETE;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** isDisposable(Ljava/lang/Object;)Z */
    public static int isDisposable(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = (arg1 instanceof api.Z6.NotificationLite$a ? 1 : 0);
        return iA0;
    }

    /** isError(Ljava/lang/Object;)Z */
    public static int isError(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = (arg1 instanceof api.Z6.NotificationLite$b ? 1 : 0);
        return iA0;
    }

    /** isSubscription(Ljava/lang/Object;)Z */
    public static int isSubscription(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = (arg1 instanceof api.Z6.NotificationLite$c ? 1 : 0);
        return iA0;
    }

    /** next(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object next(Object arg1) throws Throwable {
        return arg1;
    }

    /** subscription(Ln9/b;)Ljava/lang/Object; */
    public static Object subscription(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.Z6.NotificationLite$c.$allocate();
        ((api.Z6.NotificationLite$c) o0).$init(arg1);
        return o0;
    }

    /** valueOf(Ljava/lang/String;)LZ6/b; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.Z6.NotificationLite.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.Z6.NotificationLite.class);
        return arg1;
    }

    /** values()[LZ6/b; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.Z6.NotificationLite.$VALUES;
        o0 = ((api.arrays.api_Z6_b$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.Z6.NotificationLite[].class);
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = "NotificationLite.Complete";
        return o0;
    }
}
