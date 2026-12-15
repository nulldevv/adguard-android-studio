package lowered.s1;

/** Tab.kt (s1.d) */
public final class Tab {
    public String sessionId;
    public String url;
    public String title;
    /** Landroid/graphics/drawable/Drawable; */
    public Object icon;
    /** Lv2/k; */
    public Object filteringState;
    public boolean keepEnabled;
    public boolean sitePermissionExist;
    /** LH0/a; */
    public Object certInfo;
    /** Ljava/lang/Integer; */
    public Object blockedCount;
    public boolean pendingDelete;

    /** <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;Lv2/k;ZZLH0/a;Ljava/lang/Integer;Z)V */
    public static void initialize(Object self, Object sessionId, Object url, Object title, Object icon, Object filteringState, int keepEnabled, int sitePermissionExist, Object certInfo, Object blockedCount, int pendingDelete) throws Throwable {
        Object o0 = null;
        o0 = "sessionId";
        api.kotlin.jvm.internal.Intrinsics.g(sessionId, o0);
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.g(url, o0);
        ((api.java.lang.Object) self).$init();
        ((api.s1.Tab) self).sessionId = sessionId;
        ((api.s1.Tab) self).url = url;
        ((api.s1.Tab) self).title = title;
        ((api.s1.Tab) self).icon = icon;
        ((api.s1.Tab) self).filteringState = filteringState;
        ((api.s1.Tab) self).keepEnabled = keepEnabled;
        ((api.s1.Tab) self).sitePermissionExist = sitePermissionExist;
        ((api.s1.Tab) self).certInfo = certInfo;
        ((api.s1.Tab) self).blockedCount = blockedCount;
        ((api.s1.Tab) self).pendingDelete = pendingDelete;
        return;
    }

    /** a()Ljava/lang/Integer; */
    public static Object getBlockedCount(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s1.Tab) self).blockedCount;
        return o0;
    }

    /** b()LH0/a; */
    public static Object getCertInfo(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s1.Tab) self).certInfo;
        return o0;
    }

    /** c()Lv2/k; */
    public static Object getFilteringState(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s1.Tab) self).filteringState;
        return o0;
    }

    /** d()Landroid/graphics/drawable/Drawable; */
    public static Object getIcon(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s1.Tab) self).icon;
        return o0;
    }

    /** e()Z */
    public static int getKeepEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.s1.Tab) self).keepEnabled;
        return i0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.s1.Tab ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.s1.Tab.class);
                    o1 = ((api.s1.Tab) self).sessionId;
                    o3 = ((api.s1.Tab) other).sessionId;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.s1.Tab) self).url;
                    o3 = ((api.s1.Tab) other).url;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.s1.Tab) self).title;
                    o3 = ((api.s1.Tab) other).title;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.s1.Tab) self).icon;
                    o3 = ((api.s1.Tab) other).icon;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.s1.Tab) self).filteringState;
                    o3 = ((api.s1.Tab) other).filteringState;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    i1 = ((api.s1.Tab) self).keepEnabled;
                    i3 = ((api.s1.Tab) other).keepEnabled;
                    if (i1 == i3) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    i1 = ((api.s1.Tab) self).sitePermissionExist;
                    i3 = ((api.s1.Tab) other).sitePermissionExist;
                    if (i1 == i3) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    o1 = ((api.s1.Tab) self).certInfo;
                    o3 = ((api.s1.Tab) other).certInfo;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    o1 = ((api.s1.Tab) self).blockedCount;
                    o3 = ((api.s1.Tab) other).blockedCount;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    i1 = ((api.s1.Tab) self).pendingDelete;
                    iA1 = ((api.s1.Tab) other).pendingDelete;
                    if (i1 == iA1) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    return i0;
            }
        }
    }

    /** f()Z */
    public static int getPendingDelete(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.s1.Tab) self).pendingDelete;
        return i0;
    }

    /** g()Ljava/lang/String; */
    public static Object getSessionId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s1.Tab) self).sessionId;
        return o0;
    }

    /** h()Ljava/lang/String; */
    public static Object getTitle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s1.Tab) self).title;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s1.Tab) self).sessionId;
                    i0 = ((api.java.lang.String) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.s1.Tab) self).url;
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.s1.Tab) self).title;
                    i2 = 0;
                    o2 = null;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = i2;
                    block = 3; continue;
                case 2:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 3:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.s1.Tab) self).icon;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    i1 = i2;
                    block = 6; continue;
                case 5:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 6:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.s1.Tab) self).filteringState;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    i1 = i2;
                    block = 9; continue;
                case 8:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 9:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.s1.Tab) self).keepEnabled;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.s1.Tab) self).sitePermissionExist;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.s1.Tab) self).certInfo;
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    i1 = i2;
                    block = 12; continue;
                case 11:
                    i1 = ((api.H0.OriginalCertificateInfo) o1).$hashCode();
                case 12:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.s1.Tab) self).blockedCount;
                    if (o1 != null) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i2 = ((api.java.lang.Object) o1).$hashCode();
                case 15:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    i1 = ((api.s1.Tab) self).pendingDelete;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** i()Ljava/lang/String; */
    public static Object getUrl(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s1.Tab) self).url;
        return o0;
    }

    /** j(Ljava/lang/Integer;)V */
    public static void setBlockedCount(Object self, Object arg1) throws Throwable {
        ((api.s1.Tab) self).blockedCount = arg1;
        return;
    }

    /** k(LH0/a;)V */
    public static void setCertInfo(Object self, Object arg1) throws Throwable {
        ((api.s1.Tab) self).certInfo = arg1;
        return;
    }

    /** l(Lv2/k;)V */
    public static void setFilteringState(Object self, Object arg1) throws Throwable {
        ((api.s1.Tab) self).filteringState = arg1;
        return;
    }

    /** m(Landroid/graphics/drawable/Drawable;)V */
    public static void setIcon(Object self, Object arg1) throws Throwable {
        ((api.s1.Tab) self).icon = arg1;
        return;
    }

    /** n(Z)V */
    public static void setPendingDelete(Object self, int arg1) throws Throwable {
        ((api.s1.Tab) self).pendingDelete = arg1;
        return;
    }

    /** o(Ljava/lang/String;)V */
    public static void setTitle(Object self, Object arg1) throws Throwable {
        ((api.s1.Tab) self).title = arg1;
        return;
    }

    /** p(Ljava/lang/String;)V */
    public static void setUrl(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.s1.Tab) self).url = arg1;
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, o8 = null, o10 = null, o11 = null;
        int i5 = 0, i6 = 0, i9 = 0;
        o0 = ((api.s1.Tab) self).sessionId;
        o1 = ((api.s1.Tab) self).url;
        o2 = ((api.s1.Tab) self).title;
        o3 = ((api.s1.Tab) self).icon;
        o4 = ((api.s1.Tab) self).filteringState;
        i5 = ((api.s1.Tab) self).keepEnabled;
        i6 = ((api.s1.Tab) self).sitePermissionExist;
        o7 = ((api.s1.Tab) self).certInfo;
        o8 = ((api.s1.Tab) self).blockedCount;
        i9 = ((api.s1.Tab) self).pendingDelete;
        o10 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o10).$init();
        o11 = "Tab(sessionId=";
        ((api.java.lang.StringBuilder) o10).append(o11);
        ((api.java.lang.StringBuilder) o10).append(o0);
        o0 = ", url=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append(o1);
        o0 = ", title=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append(o2);
        o0 = ", icon=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(o3);
        o0 = ", filteringState=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(o4);
        o0 = ", keepEnabled=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(i5);
        o0 = ", sitePermissionExist=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(i6);
        o0 = ", certInfo=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(o7);
        o0 = ", blockedCount=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(o8);
        o0 = ", pendingDelete=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(i9);
        o0 = ")";
        ((api.java.lang.StringBuilder) o10).append(o0);
        o0 = ((api.java.lang.StringBuilder) o10).$toString();
        return o0;
    }
}
