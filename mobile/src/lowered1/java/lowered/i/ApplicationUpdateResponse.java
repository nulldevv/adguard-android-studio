package lowered.i;

/** ApplicationUpdateResponse.kt (i.e) */
public final class ApplicationUpdateResponse {
    /** Li/e$a; */
    public static Object m;
    public String version;
    public String versionTitle;
    public String updateUrl;
    public String releaseNotes;
    /** Ljava/lang/Boolean; */
    public Object forced;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.i.ApplicationUpdateResponse$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.i.ApplicationUpdateResponse$a) o0).$init(o1);
        api.i.ApplicationUpdateResponse.m = o0;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V */
    public static void initialize(Object self, Object version, Object versionTitle, Object updateUrl, Object releaseNotes, Object forced) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.i.ApplicationUpdateResponse) self).version = version;
        ((api.i.ApplicationUpdateResponse) self).versionTitle = versionTitle;
        ((api.i.ApplicationUpdateResponse) self).updateUrl = updateUrl;
        ((api.i.ApplicationUpdateResponse) self).releaseNotes = releaseNotes;
        ((api.i.ApplicationUpdateResponse) self).forced = forced;
        return;
    }

    /** a()Ljava/lang/String; */
    public static Object getReleaseNotes(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.i.ApplicationUpdateResponse) self).releaseNotes;
        return o0;
    }

    /** b()Ljava/lang/String; */
    public static Object getUpdateUrl(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.i.ApplicationUpdateResponse) self).updateUrl;
        return o0;
    }

    /** c()Ljava/lang/String; */
    public static Object getVersion(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.i.ApplicationUpdateResponse) self).version;
        return o0;
    }

    /** d()Ljava/lang/String; */
    public static Object getVersionTitle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.i.ApplicationUpdateResponse) self).versionTitle;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.i.ApplicationUpdateResponse ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.i.ApplicationUpdateResponse.class);
                    o1 = ((api.i.ApplicationUpdateResponse) self).version;
                    o3 = ((api.i.ApplicationUpdateResponse) other).version;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.i.ApplicationUpdateResponse) self).versionTitle;
                    o3 = ((api.i.ApplicationUpdateResponse) other).versionTitle;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.i.ApplicationUpdateResponse) self).updateUrl;
                    o3 = ((api.i.ApplicationUpdateResponse) other).updateUrl;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.i.ApplicationUpdateResponse) self).releaseNotes;
                    o3 = ((api.i.ApplicationUpdateResponse) other).releaseNotes;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.i.ApplicationUpdateResponse) self).forced;
                    other = ((api.i.ApplicationUpdateResponse) other).forced;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
                    if (iA1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i.ApplicationUpdateResponse) self).version;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.lang.String) o0).$hashCode();
                case 3:
                    i0 = i0 * 31;
                    o2 = ((api.i.ApplicationUpdateResponse) self).versionTitle;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    i2 = i1;
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.i.ApplicationUpdateResponse) self).updateUrl;
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    i2 = i1;
                    block = 9; continue;
                case 8:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.i.ApplicationUpdateResponse) self).releaseNotes;
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    i2 = i1;
                    block = 12; continue;
                case 11:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 12:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.i.ApplicationUpdateResponse) self).forced;
                    if (o2 != null) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i1 = ((api.java.lang.Object) o2).$hashCode();
                case 15:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** serialize(Lc4/b;)V */
    public static void serialize(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        o0 = "version";
        o1 = ((api.i.ApplicationUpdateResponse) self).version;
        ((api.c4.SerializedJsonView) view).e(o0, o1);
        o0 = "versionTitle";
        o1 = ((api.i.ApplicationUpdateResponse) self).versionTitle;
        ((api.c4.SerializedJsonView) view).e(o0, o1);
        o0 = "updateURL";
        o1 = ((api.i.ApplicationUpdateResponse) self).updateUrl;
        ((api.c4.SerializedJsonView) view).e(o0, o1);
        o0 = "releaseNotes";
        o1 = ((api.i.ApplicationUpdateResponse) self).releaseNotes;
        ((api.c4.SerializedJsonView) view).e(o0, o1);
        o0 = "forced";
        o1 = ((api.i.ApplicationUpdateResponse) self).forced;
        ((api.c4.SerializedJsonView) view).o(o0, o1);
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o0 = ((api.i.ApplicationUpdateResponse) self).version;
        o1 = ((api.i.ApplicationUpdateResponse) self).versionTitle;
        o2 = ((api.i.ApplicationUpdateResponse) self).updateUrl;
        o3 = ((api.i.ApplicationUpdateResponse) self).releaseNotes;
        o4 = ((api.i.ApplicationUpdateResponse) self).forced;
        o5 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o5).$init();
        o6 = "ApplicationUpdateResponse(version=";
        ((api.java.lang.StringBuilder) o5).append(o6);
        ((api.java.lang.StringBuilder) o5).append(o0);
        o0 = ", versionTitle=";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append(o1);
        o0 = ", updateUrl=";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append(o2);
        o0 = ", releaseNotes=";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append(o3);
        o0 = ", forced=";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append$2(o4);
        o0 = ")";
        ((api.java.lang.StringBuilder) o5).append(o0);
        o0 = ((api.java.lang.StringBuilder) o5).$toString();
        return o0;
    }
}
