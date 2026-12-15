package lowered.w6;

/** IFramePlayerOptions.kt (w6.a$a) */
public final class IFramePlayerOptions$a {
    /** Lw6/a$a$a; */
    public static Object b;
    /** Lorg/json/JSONObject; */
    public Object builderOptions;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.w6.IFramePlayerOptions$a$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.w6.IFramePlayerOptions$a$a) o0).$init(o1);
        api.w6.IFramePlayerOptions$a.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.org.json.JSONObject.$allocate();
        ((api.org.json.JSONObject) o0).$init();
        ((api.w6.IFramePlayerOptions$a) self).builderOptions = o0;
        o0 = "autoplay";
        i1 = 0;
        o1 = null;
        ((api.w6.IFramePlayerOptions$a) self).a(o0, i1);
        o0 = "mute";
        ((api.w6.IFramePlayerOptions$a) self).a(o0, i1);
        o0 = "controls";
        ((api.w6.IFramePlayerOptions$a) self).a(o0, i1);
        o0 = "enablejsapi";
        i2 = 1;
        ((api.w6.IFramePlayerOptions$a) self).a(o0, i2);
        o0 = "fs";
        ((api.w6.IFramePlayerOptions$a) self).a(o0, i2);
        o0 = "origin";
        o3 = "https://m.youtube.com";
        ((api.w6.IFramePlayerOptions$a) self).b(o0, o3);
        o0 = "rel";
        ((api.w6.IFramePlayerOptions$a) self).a(o0, i1);
        o0 = "showinfo";
        ((api.w6.IFramePlayerOptions$a) self).a(o0, i1);
        o0 = "iv_load_policy";
        i3 = 3;
        ((api.w6.IFramePlayerOptions$a) self).a(o0, i3);
        o0 = "modestbranding";
        ((api.w6.IFramePlayerOptions$a) self).a(o0, i2);
        o0 = "cc_load_policy";
        ((api.w6.IFramePlayerOptions$a) self).a(o0, i1);
        return;
    }

    /** a(Ljava/lang/String;I)V */
    public static void a(Object self, Object key, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.w6.IFramePlayerOptions$a) self).builderOptions;
                        ((api.org.json.JSONObject) o0).put(key, arg2);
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
                    ((api.java.lang.StringBuilder) o1).append(key);
                    key = ": ";
                    ((api.java.lang.StringBuilder) o1).append(key);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    key = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.RuntimeException) o0).$init(key);
                    throw (Throwable) o0;
            }
        }
    }

    /** b(Ljava/lang/String;Ljava/lang/String;)V */
    public static void b(Object self, Object key, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.w6.IFramePlayerOptions$a) self).builderOptions;
                        ((api.org.json.JSONObject) o0).put(key, arg2);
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
                    ((api.java.lang.StringBuilder) o1).append(key);
                    key = ": ";
                    ((api.java.lang.StringBuilder) o1).append(key);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    key = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.RuntimeException) o0).$init(key);
                    throw (Throwable) o0;
            }
        }
    }

    /** c()Lw6/a; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.w6.IFramePlayerOptions.$allocate();
        o1 = ((api.w6.IFramePlayerOptions$a) self).builderOptions;
        i2 = 0;
        o2 = null;
        ((api.w6.IFramePlayerOptions) o0).$init(o1, o2);
        return o0;
    }

    /** d(I)Lw6/a$a; */
    public static Object d(Object self, int controls) throws Throwable {
        Object o0 = null;
        o0 = "controls";
        ((api.w6.IFramePlayerOptions$a) self).a(o0, controls);
        return self;
    }
}
