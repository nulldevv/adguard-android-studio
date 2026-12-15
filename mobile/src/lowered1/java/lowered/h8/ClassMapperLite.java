package lowered.h8;

/** ClassMapperLite.kt (h8.b) */
public final class ClassMapperLite {
    /** Lh8/b; */
    public static Object a;
    public static String b;
    /** Ljava/util/Map; */
    public static Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.h8.ClassMapperLite.$allocate();
                    ((api.h8.ClassMapperLite) o0).$init();
                    api.h8.ClassMapperLite.a = o0;
                    i0 = 107;
                    o1 = api.java.lang.Character.valueOf(i0);
                    i0 = 111;
                    o2 = api.java.lang.Character.valueOf(i0);
                    i0 = 116;
                    o3 = api.java.lang.Character.valueOf(i0);
                    i0 = 108;
                    o4 = api.java.lang.Character.valueOf(i0);
                    i0 = 105;
                    o5 = api.java.lang.Character.valueOf(i0);
                    i0 = 110;
                    o6 = api.java.lang.Character.valueOf(i0);
                    o0 = new api.java.lang.Character[] {(api.java.lang.Character) o1, (api.java.lang.Character) o2, (api.java.lang.Character) o3, (api.java.lang.Character) o4, (api.java.lang.Character) o5, (api.java.lang.Character) o6};
                    o1 = api.f7.q.p(o0);
                    i8 = 62;
                    i9 = 0;
                    o9 = null;
                    o2 = "";
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o0 = api.f7.q.u0(o1, o2, o3, o4, i5, o6, o7, i8, o9);
                    api.h8.ClassMapperLite.b = o0;
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                    o15 = "Double";
                    o16 = "D";
                    o1 = "Boolean";
                    o2 = "Z";
                    o3 = "Char";
                    o4 = "C";
                    o5 = "Byte";
                    o6 = "B";
                    o7 = "Short";
                    o8 = "S";
                    o9 = "Int";
                    o10 = "I";
                    o11 = "Float";
                    o12 = "F";
                    o13 = "Long";
                    o14 = "J";
                    o1 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8, (api.java.lang.String) o9, (api.java.lang.String) o10, (api.java.lang.String) o11, (api.java.lang.String) o12, (api.java.lang.String) o13, (api.java.lang.String) o14, (api.java.lang.String) o15, (api.java.lang.String) o16};
                    o1 = api.f7.q.p(o1);
                    i2 = ((api.java.util.List) o1).size();
                    i2 = i2 + -1;
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    i2 = api.n7.c.c(i4, i2, i3);
                    if (i2 < 0) { block = 4; continue; }
                case 1:
                    i3 = i4;
                case 2:
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = api.h8.ClassMapperLite.b;
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    i7 = 47;
                    ((api.java.lang.StringBuilder) o5).append$3(i7);
                    o8 = ((api.java.util.List) o1).get(i3);
                    o8 = bridge.Runtime.cast(o8, api.java.lang.String.class);
                    ((api.java.lang.StringBuilder) o5).append(o8);
                    o5 = ((api.java.lang.StringBuilder) o5).$toString();
                    i8 = i3 + 1;
                    o9 = ((api.java.util.List) o1).get(i8);
                    ((api.java.util.Map) o0).put(o5, o9);
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append$3(i7);
                    o6 = ((api.java.util.List) o1).get(i3);
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    o6 = "Array";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    o5 = ((api.java.lang.StringBuilder) o5).$toString();
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    i7 = 91;
                    ((api.java.lang.StringBuilder) o6).append$3(i7);
                    o7 = ((api.java.util.List) o1).get(i8);
                    o7 = bridge.Runtime.cast(o7, api.java.lang.String.class);
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    o6 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.java.util.Map) o0).put(o5, o6);
                    if (i3 == i2) { block = 4; continue; }
                case 3:
                    i3 = i3 + 2;
                    block = 2; continue;
                case 4:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = api.h8.ClassMapperLite.b;
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = "/Unit";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o2 = "V";
                    ((api.java.util.Map) o0).put(o1, o2);
                    o1 = "Any";
                    o2 = "java/lang/Object";
                    api.h8.ClassMapperLite.a(o0, o1, o2);
                    o1 = "Nothing";
                    o2 = "java/lang/Void";
                    api.h8.ClassMapperLite.a(o0, o1, o2);
                    o1 = "Annotation";
                    o2 = "java/lang/annotation/Annotation";
                    api.h8.ClassMapperLite.a(o0, o1, o2);
                    o10 = "Comparable";
                    o11 = "Enum";
                    o5 = "String";
                    o6 = "CharSequence";
                    o7 = "Throwable";
                    o8 = "Cloneable";
                    o9 = "Number";
                    o1 = new api.java.lang.String[] {(api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8, (api.java.lang.String) o9, (api.java.lang.String) o10, (api.java.lang.String) o11};
                    o1 = api.f7.q.p(o1);
                    o1 = ((api.java.util.List) o1).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o5 = "java/lang/";
                    ((api.java.lang.StringBuilder) o3).append(o5);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    api.h8.ClassMapperLite.a(o0, o2, o3);
                    block = 5; continue;
                case 7:
                    o9 = "Map";
                    o10 = "ListIterator";
                    o5 = "Iterator";
                    o6 = "Collection";
                    o7 = "List";
                    o8 = "Set";
                    o1 = new api.java.lang.String[] {(api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8, (api.java.lang.String) o9, (api.java.lang.String) o10};
                    o1 = api.f7.q.p(o1);
                    o1 = ((api.java.util.List) o1).iterator();
                case 8:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o5 = "collections/";
                    ((api.java.lang.StringBuilder) o3).append(o5);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "java/util/";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    o5 = ((api.java.lang.StringBuilder) o5).$toString();
                    api.h8.ClassMapperLite.a(o0, o3, o5);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o5 = "collections/Mutable";
                    ((api.java.lang.StringBuilder) o3).append(o5);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o5).$toString();
                    api.h8.ClassMapperLite.a(o0, o3, o2);
                    block = 8; continue;
                case 10:
                    o1 = "collections/Iterable";
                    o2 = "java/lang/Iterable";
                    api.h8.ClassMapperLite.a(o0, o1, o2);
                    o1 = "collections/MutableIterable";
                    api.h8.ClassMapperLite.a(o0, o1, o2);
                    o1 = "collections/Map.Entry";
                    o2 = "java/util/Map$Entry";
                    api.h8.ClassMapperLite.a(o0, o1, o2);
                    o1 = "collections/MutableMap.MutableEntry";
                    api.h8.ClassMapperLite.a(o0, o1, o2);
                case 11:
                    i1 = 23;
                    if (i4 >= i1) { block = 13; continue; }
                case 12:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Function";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(i4);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = api.h8.ClassMapperLite.b;
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o5 = "/jvm/functions/Function";
                    ((api.java.lang.StringBuilder) o2).append(o5);
                    ((api.java.lang.StringBuilder) o2).append(i4);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    api.h8.ClassMapperLite.a(o0, o1, o2);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "reflect/KFunction";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(i4);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = "/reflect/KFunction";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    api.h8.ClassMapperLite.a(o0, o1, o2);
                    i4 = i4 + 1;
                    block = 11; continue;
                case 13:
                    o12 = "String";
                    o13 = "Enum";
                    o5 = "Char";
                    o6 = "Byte";
                    o7 = "Short";
                    o8 = "Int";
                    o9 = "Float";
                    o10 = "Long";
                    o11 = "Double";
                    o1 = new api.java.lang.String[] {(api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8, (api.java.lang.String) o9, (api.java.lang.String) o10, (api.java.lang.String) o11, (api.java.lang.String) o12, (api.java.lang.String) o13};
                    o1 = api.f7.q.p(o1);
                    o1 = ((api.java.util.List) o1).iterator();
                case 14:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 16; continue; }
                case 15:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o4 = ".Companion";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = api.h8.ClassMapperLite.b;
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o5 = "/jvm/internal/";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o2 = "CompanionObject";
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    api.h8.ClassMapperLite.a(o0, o3, o2);
                    block = 14; continue;
                case 16:
                    api.h8.ClassMapperLite.c = o0;
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = api.h8.ClassMapperLite.b;
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 47;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        ((api.java.lang.StringBuilder) o0).append(arg2);
        arg2 = ((api.java.lang.StringBuilder) o0).$toString();
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        i1 = 76;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        ((api.java.lang.StringBuilder) o0).append(arg3);
        iA2 = 59;
        ((api.java.lang.StringBuilder) o0).append$3(iA2);
        arg3 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.java.util.Map) arg1).put(arg2, arg3);
        return;
    }

    /** b(Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o5 = null, o7 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "classId";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.h8.ClassMapperLite.c;
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = 76;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i3 = 46;
                    i4 = 36;
                    i5 = 0;
                    o5 = null;
                    o2 = arg1;
                    arg1 = api.N8.o.D(o2, i3, i4, i5, i6, o7);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    iA0 = 59;
                    ((api.java.lang.StringBuilder) o0).append$3(iA0);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                case 2:
                    return o0;
            }
        }
    }
}
