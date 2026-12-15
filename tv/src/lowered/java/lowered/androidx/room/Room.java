package lowered.androidx.room;

/** Room.kt (androidx.room.Room) */
public final class Room {
    public static final String CURSOR_CONV_SUFFIX = "_CursorConverter";
    /** Landroidx/room/Room; */
    public static Object INSTANCE;
    public static final String LOG_TAG = "ROOM";
    public static final String MASTER_TABLE_NAME = "room_master_table";

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.room.Room.$allocate();
        ((api.androidx.room.Room) o0).$init();
        api.androidx.room.Room.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** databaseBuilder(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;)Landroidx/room/RoomDatabase$Builder; */
    public static Object databaseBuilder(Object context, Object klass, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(context, o0);
                    o0 = "klass";
                    api.kotlin.jvm.internal.Intrinsics.f(klass, o0);
                    i0 = 1;
                    if (arg3 == null) { block = 4; continue; }
                case 1:
                    i1 = api.V7.o.y(arg3);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i1 = 0;
                    o1 = null;
                    block = 5; continue;
                case 4:
                    i1 = i0;
                case 5:
                    i0 = i0 ^ i1;
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = api.androidx.room.RoomDatabase$Builder.$allocate();
                    ((api.androidx.room.RoomDatabase$Builder) o0).$init(context, klass, arg3);
                    return o0;
                case 7:
                    context = api.java.lang.IllegalArgumentException.$allocate();
                    klass = "Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder";
                    klass = ((api.java.lang.Object) klass).$toString();
                    ((api.java.lang.IllegalArgumentException) context).$init(klass);
                    throw (Throwable) context;
            }
        }
    }

    /** getGeneratedImplementation(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object; */
    public static Object getGeneratedImplementation(Object klass, Object suffix) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o8 = null, o10 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ".canonicalName";
                    o1 = "klass";
                    api.kotlin.jvm.internal.Intrinsics.f(klass, o1);
                    o1 = "suffix";
                    api.kotlin.jvm.internal.Intrinsics.f(suffix, o1);
                    o1 = ((api.java.lang.Class) klass).getPackage();
                    api.kotlin.jvm.internal.Intrinsics.c(o1);
                    o1 = ((api.java.lang.Package) o1).getName();
                    o2 = ((api.java.lang.Class) klass).getCanonicalName();
                    api.kotlin.jvm.internal.Intrinsics.c(o2);
                    o3 = "fullPackage";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o3);
                    i3 = ((api.java.lang.CharSequence) o1).length();
                    i4 = 1;
                    if (i3 != 0) { block = 2; continue; }
                case 1:
                    o5 = o2;
                    block = 3; continue;
                case 2:
                    i3 = ((api.java.lang.String) o1).length();
                    i3 = i3 + i4;
                    o2 = ((api.java.lang.String) o2).substring(i3);
                    o3 = "this as java.lang.String).substring(startIndex)";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    block = 1; continue;
                case 3:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    i9 = 4;
                    i10 = 0;
                    o10 = null;
                    i6 = 46;
                    i7 = 95;
                    i8 = 0;
                    o8 = null;
                    o3 = api.V7.o.D(o5, i6, i7, i8, i9, o10);
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(suffix);
                    suffix = ((api.java.lang.StringBuilder) o2).$toString();
                case 4:
                    try {
                        i2 = ((api.java.lang.CharSequence) o1).length();
                        if (i2 != 0) { block = 6; continue; }
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    try {
                        o1 = suffix;
                        block = 7; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        ((api.java.lang.StringBuilder) o2).append(o1);
                        i1 = 46;
                        ((api.java.lang.StringBuilder) o2).append$2(i1);
                        ((api.java.lang.StringBuilder) o2).append(suffix);
                        o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        o2 = ((api.java.lang.Class) klass).getClassLoader();
                        o1 = api.java.lang.Class.forName(o1, i4, o2);
                        o2 = "null cannot be cast to non-null type java.lang.Class<T of androidx.room.Room.getGeneratedImplementation>";
                        api.kotlin.jvm.internal.Intrinsics.d(o1, o2);
                        klass = ((api.java.lang.Class) o1).newInstance();
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    return klass;
                case 9:
                    suffix = api.java.lang.RuntimeException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to create an instance of ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(klass);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    klass = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.RuntimeException) suffix).$init(klass);
                    throw (Throwable) suffix;
                case 10:
                    suffix = api.java.lang.RuntimeException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Cannot access the constructor ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(klass);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    klass = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.RuntimeException) suffix).$init(klass);
                    throw (Throwable) suffix;
                case 11:
                    o0 = api.java.lang.RuntimeException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Cannot find implementation for ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    klass = ((api.java.lang.Class) klass).getCanonicalName();
                    ((api.java.lang.StringBuilder) o1).append(klass);
                    klass = ". ";
                    ((api.java.lang.StringBuilder) o1).append(klass);
                    ((api.java.lang.StringBuilder) o1).append(suffix);
                    klass = " does not exist";
                    ((api.java.lang.StringBuilder) o1).append(klass);
                    klass = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.RuntimeException) o0).$init(klass);
                    throw (Throwable) o0;
            }
        }
    }

    /** inMemoryDatabaseBuilder(Landroid/content/Context;Ljava/lang/Class;)Landroidx/room/RoomDatabase$Builder; */
    public static Object inMemoryDatabaseBuilder(Object context, Object klass) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = "klass";
        api.kotlin.jvm.internal.Intrinsics.f(klass, o0);
        o0 = api.androidx.room.RoomDatabase$Builder.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.room.RoomDatabase$Builder) o0).$init(context, klass, o1);
        return o0;
    }
}
