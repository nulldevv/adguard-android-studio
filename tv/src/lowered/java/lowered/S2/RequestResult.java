package lowered.S2;

/** RequestResult.kt (S2.v) */
public final class RequestResult {
    /** Ljava/lang/Class; */
    public Object clazz;
    /** La3/a; */
    public Object deserializable;
    /** La3/c; */
    public Object jsonSerializer;
    public int responseCode;
    public String response;
    /** Ljava/lang/Exception; */
    public Object exception;
    public boolean success;
    public boolean retry;
    public String url;
    public String postData;

    /** <init>(Ljava/lang/Class;La3/a;La3/c;)V */
    public static void initialize(Object self, Object clazz, Object deserializable, Object jsonSerializer) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "clazz";
        api.kotlin.jvm.internal.Intrinsics.f(clazz, o0);
        ((api.java.lang.Object) self).$init();
        ((api.S2.RequestResult) self).clazz = clazz;
        ((api.S2.RequestResult) self).deserializable = deserializable;
        ((api.S2.RequestResult) self).jsonSerializer = jsonSerializer;
        iA1 = -1;
        ((api.S2.RequestResult) self).responseCode = iA1;
        return;
    }

    /** g(LS2/v;ZILjava/lang/Object;)Ljava/lang/Object; */
    public static Object g(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 0;
                    oA1 = null;
                case 2:
                    arg1 = ((api.S2.RequestResult) arg1).f(arg2);
                    return arg1;
            }
        }
    }

    /** a()Ljava/lang/Exception; */
    public static Object getException(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S2.RequestResult) self).exception;
        return o0;
    }

    /** b()Ljava/lang/String; */
    public static Object getResponse(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S2.RequestResult) self).response;
        return o0;
    }

    /** c()I */
    public static int getResponseCode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.S2.RequestResult) self).responseCode;
        return i0;
    }

    /** d()Ljava/lang/String; */
    public static Object getUrl(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S2.RequestResult) self).url;
        return o0;
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.S2.RequestResult) self).retry = i0;
        return;
    }

    /** f(Z)Ljava/lang/Object; */
    public static Object f(Object self, int throwOnCastException) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S2.RequestResult) self).clazz;
                    o1 = api.java.lang.String.class;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.S2.RequestResult) self).response;
                    return oA1;
                case 2:
                    o0 = ((api.S2.RequestResult) self).response;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    o2 = ((api.S2.RequestResult) self).deserializable;
                    if (o2 == null) { block = 7; continue; }
                case 5:
                    o3 = ((api.S2.RequestResult) self).jsonSerializer;
                    if (o3 == null) { block = 7; continue; }
                case 6:
                    o1 = ((api.a3.JsonSerializer) o3).a(o0, o2);
                case 7:
                    if (o1 != null) { block = 11; continue; }
                case 8:
                    if (throwOnCastException != 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    oA1 = ((api.S2.RequestResult) self).n();
                    throw (Throwable) oA1;
                case 11:
                    return o1;
            }
        }
    }

    /** h(Ljava/lang/Exception;)V */
    public static void setException(Object self, Object arg1) throws Throwable {
        ((api.S2.RequestResult) self).exception = arg1;
        return;
    }

    /** i(Ljava/lang/String;)V */
    public static void setPostData(Object self, Object arg1) throws Throwable {
        ((api.S2.RequestResult) self).postData = arg1;
        return;
    }

    /** j(Ljava/lang/String;)V */
    public static void setResponse(Object self, Object arg1) throws Throwable {
        ((api.S2.RequestResult) self).response = arg1;
        return;
    }

    /** k(I)V */
    public static void setResponseCode(Object self, int arg1) throws Throwable {
        ((api.S2.RequestResult) self).responseCode = arg1;
        return;
    }

    /** l(Ljava/lang/String;)V */
    public static void setUrl(Object self, Object arg1) throws Throwable {
        ((api.S2.RequestResult) self).url = arg1;
        return;
    }

    /** m()V */
    public static void m(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.S2.RequestResult) self).success = i0;
        return;
    }

    /** n()Ljava/lang/Exception; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S2.RequestResult) self).deserializable;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = ((api.S2.RequestResult) self).clazz;
                    o1 = ((api.java.lang.Class) o1).getName();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "No deserializable for ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    block = 5; continue;
                case 2:
                    o0 = ((api.S2.RequestResult) self).jsonSerializer;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = ((api.S2.RequestResult) self).clazz;
                    o1 = ((api.java.lang.Class) o1).getName();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "No JsonSerializer for ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    block = 5; continue;
                case 4:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = ((api.S2.RequestResult) self).clazz;
                    o1 = ((api.java.lang.Class) o1).getName();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Invalid JSON for ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                case 5:
                    return o0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "RequestResult(responseCode=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.S2.RequestResult) self).responseCode;
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o1 = ((api.S2.RequestResult) self).response;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o2 = ", response=";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 2:
                    o1 = ((api.S2.RequestResult) self).exception;
                    if (o1 == null) { block = 6; continue; }
                case 3:
                    o2 = ", exception=";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o2 = ((api.java.lang.Object) o1).$getClass();
                    o2 = ((api.java.lang.Class) o2).getName();
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o2 = ": ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o1 = ((api.java.lang.Throwable) o1).getMessage();
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    o1 = "";
                case 5:
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 6:
                    o1 = ", success=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.S2.RequestResult) self).success;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    o1 = ", retry=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.S2.RequestResult) self).retry;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    o1 = ((api.S2.RequestResult) self).url;
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    o2 = ", url=";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 8:
                    o1 = ((api.S2.RequestResult) self).postData;
                    if (o1 == null) { block = 10; continue; }
                case 9:
                    o2 = ", postData=";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 10:
                    i1 = 41;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    return o0;
            }
        }
    }
}
