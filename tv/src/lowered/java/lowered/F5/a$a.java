package lowered.F5;

/** F5.a$a */
public final class a$a {
    /** LF5/a$a$a; */
    public static Object b;
    /** Lorg/json/JSONObject; */
    public Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.F5.a$a$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.F5.a$a$a) o0).$init(o1);
        api.F5.a$a.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.org.json.JSONObject.$allocate();
        ((api.org.json.JSONObject) o0).$init();
        ((api.F5.a$a) self).a = o0;
        o0 = "autoplay";
        i1 = 0;
        o1 = null;
        ((api.F5.a$a) self).a(o0, i1);
        o0 = "mute";
        ((api.F5.a$a) self).a(o0, i1);
        o0 = "controls";
        ((api.F5.a$a) self).a(o0, i1);
        o0 = "enablejsapi";
        i2 = 1;
        ((api.F5.a$a) self).a(o0, i2);
        o0 = "fs";
        ((api.F5.a$a) self).a(o0, i2);
        o0 = "origin";
        o3 = "https://m.youtube.com";
        ((api.F5.a$a) self).b(o0, o3);
        o0 = "rel";
        ((api.F5.a$a) self).a(o0, i1);
        o0 = "showinfo";
        ((api.F5.a$a) self).a(o0, i1);
        o0 = "iv_load_policy";
        i3 = 3;
        ((api.F5.a$a) self).a(o0, i3);
        o0 = "modestbranding";
        ((api.F5.a$a) self).a(o0, i2);
        o0 = "cc_load_policy";
        ((api.F5.a$a) self).a(o0, i1);
        return;
    }

    /** a(Ljava/lang/String;I)V */
    public static void a(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.F5.a$a) self).a;
                        ((api.org.json.JSONObject) o0).put(arg1, arg2);
                    } catch (caught.api.org.json.JSONException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return;
                case 2:
                    o0 = api.java.lang.RuntimeException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Illegal JSON value ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ": ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.RuntimeException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** b(Ljava/lang/String;Ljava/lang/String;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.F5.a$a) self).a;
                        ((api.org.json.JSONObject) o0).put(arg1, arg2);
                    } catch (caught.api.org.json.JSONException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return;
                case 2:
                    o0 = api.java.lang.RuntimeException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Illegal JSON value ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ": ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.RuntimeException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** c()LF5/a; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.F5.a.$allocate();
        o1 = ((api.F5.a$a) self).a;
        i2 = 0;
        o2 = null;
        ((api.F5.a) o0).$init(o1, o2);
        return o0;
    }

    /** d(I)LF5/a$a; */
    public static Object d(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = "controls";
        ((api.F5.a$a) self).a(o0, arg1);
        return self;
    }
}
