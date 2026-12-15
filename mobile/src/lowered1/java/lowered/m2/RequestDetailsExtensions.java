package lowered.m2;

/** RequestDetailsExtensions.kt (m2.b) */
public final class RequestDetailsExtensions {

    /** a(Ljava/util/EnumSet;Landroid/content/Context;)Ljava/lang/String; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null;
        int i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.com.adguard.corelibs.proxy.AppliedStealthmodeOptions.NONE;
                    o0 = new api.com.adguard.corelibs.proxy.AppliedStealthmodeOptions[] {(api.com.adguard.corelibs.proxy.AppliedStealthmodeOptions) o0};
                    o0 = api.f7.i.y0(o0);
                    o1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 28; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    i2 = ((api.java.util.Collection) o0).contains(o2);
                    if (i2 != 0) { block = 1; continue; }
                case 3:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.util.AbstractCollection) arg1).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 23; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.corelibs.proxy.AppliedStealthmodeOptions.class);
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    i1 = -1;
                    block = 8; continue;
                case 7:
                    o2 = api.m2.RequestDetailsExtensions$a.a;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i1 = ((int[]) o2)[i1];
                case 8:
                    switch (i1) {
                        case -1: block = 4; continue;
                        case 0: block = 9; continue;
                        case 1: block = 22; continue;
                        case 2: block = 21; continue;
                        case 3: block = 20; continue;
                        case 4: block = 19; continue;
                        case 5: block = 18; continue;
                        case 6: block = 17; continue;
                        case 7: block = 16; continue;
                        case 8: block = 15; continue;
                        case 9: block = 14; continue;
                        case 10: block = 13; continue;
                        case 11: block = 12; continue;
                        case 12: block = 11; continue;
                        case 13: block = 10; continue;
                    }
                case 9:
                    block = 4; continue;
                case 10:
                    i1 = api.e.l.jy;
                    o1 = ((api.android.content.Context) arg2).getString(i1);
                    ((api.java.util.ArrayList) o0).add(o1);
                    block = 4; continue;
                case 11:
                    i1 = api.e.l.oy;
                    o1 = ((api.android.content.Context) arg2).getString(i1);
                    ((api.java.util.ArrayList) o0).add(o1);
                    block = 4; continue;
                case 12:
                    i1 = api.e.l.ky;
                    o1 = ((api.android.content.Context) arg2).getString(i1);
                    ((api.java.util.ArrayList) o0).add(o1);
                    block = 4; continue;
                case 13:
                    i1 = api.e.l.ny;
                    o1 = ((api.android.content.Context) arg2).getString(i1);
                    ((api.java.util.ArrayList) o0).add(o1);
                    block = 4; continue;
                case 14:
                    i1 = api.e.l.qy;
                    o1 = ((api.android.content.Context) arg2).getString(i1);
                    ((api.java.util.ArrayList) o0).add(o1);
                    block = 4; continue;
                case 15:
                    i1 = api.e.l.my;
                    o1 = ((api.android.content.Context) arg2).getString(i1);
                    ((api.java.util.ArrayList) o0).add(o1);
                    block = 4; continue;
                case 16:
                    i1 = api.e.l.iy;
                    o1 = ((api.android.content.Context) arg2).getString(i1);
                    ((api.java.util.ArrayList) o0).add(o1);
                    block = 4; continue;
                case 17:
                    i1 = api.e.l.ty;
                    o1 = ((api.android.content.Context) arg2).getString(i1);
                    ((api.java.util.ArrayList) o0).add(o1);
                    block = 4; continue;
                case 18:
                    i1 = api.e.l.ly;
                    o1 = ((api.android.content.Context) arg2).getString(i1);
                    ((api.java.util.ArrayList) o0).add(o1);
                    block = 4; continue;
                case 19:
                    i1 = api.e.l.uy;
                    o1 = ((api.android.content.Context) arg2).getString(i1);
                    ((api.java.util.ArrayList) o0).add(o1);
                    block = 4; continue;
                case 20:
                    i1 = api.e.l.sy;
                    o1 = ((api.android.content.Context) arg2).getString(i1);
                    ((api.java.util.ArrayList) o0).add(o1);
                    block = 4; continue;
                case 21:
                    i1 = api.e.l.py;
                    o1 = ((api.android.content.Context) arg2).getString(i1);
                    ((api.java.util.ArrayList) o0).add(o1);
                    block = 4; continue;
                case 22:
                    i1 = api.e.l.ry;
                    o1 = ((api.android.content.Context) arg2).getString(i1);
                    ((api.java.util.ArrayList) o0).add(o1);
                    block = 4; continue;
                case 23:
                    iA0 = ((api.java.util.Collection) o0).isEmpty();
                    iA0 = iA0 ^ 1;
                    if (iA0 == 0) { block = 25; continue; }
                case 24:
                    o4 = o0;
                    block = 26; continue;
                case 25:
                    o4 = o3;
                case 26:
                    if (o4 == null) { block = 28; continue; }
                case 27:
                    i11 = 62;
                    i12 = 0;
                    o12 = null;
                    o5 = "\n";
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    o3 = api.f7.q.u0(o4, o5, o6, o7, i8, o9, o10, i11, o12);
                case 28:
                    return o3;
            }
        }
    }

    /** b(Ljava/util/EnumSet;Landroid/content/Context;)Ljava/lang/String; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null;
        int i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.com.adguard.corelibs.proxy.ModifiedContentReason.NONE;
                    o0 = new api.com.adguard.corelibs.proxy.ModifiedContentReason[] {(api.com.adguard.corelibs.proxy.ModifiedContentReason) o0};
                    o0 = api.f7.i.y0(o0);
                    o1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 23; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    i2 = ((api.java.util.Collection) o0).contains(o2);
                    if (i2 != 0) { block = 1; continue; }
                case 3:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = ((api.java.util.AbstractCollection) arg1).size();
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.util.AbstractCollection) arg1).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 18; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.corelibs.proxy.ModifiedContentReason.class);
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    i1 = -1;
                    block = 8; continue;
                case 7:
                    o2 = api.m2.RequestDetailsExtensions$a.c;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i1 = ((int[]) o2)[i1];
                case 8:
                    o2 = "getString(...)";
                    switch (i1) {
                        case -1: block = 4; continue;
                        case 0: block = 9; continue;
                        case 1: block = 16; continue;
                        case 2: block = 15; continue;
                        case 3: block = 14; continue;
                        case 4: block = 13; continue;
                        case 5: block = 12; continue;
                        case 6: block = 11; continue;
                        case 7: block = 10; continue;
                        case 8: block = 4; continue;
                    }
                case 9:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 10:
                    i1 = api.e.l.zx;
                    o1 = ((api.android.content.Context) arg2).getString(i1);
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    block = 17; continue;
                case 11:
                    i1 = api.e.l.Cx;
                    o1 = ((api.android.content.Context) arg2).getString(i1);
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    block = 17; continue;
                case 12:
                    i1 = api.e.l.sx;
                    o1 = ((api.android.content.Context) arg2).getString(i1);
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    block = 17; continue;
                case 13:
                    i1 = api.e.l.qx;
                    o1 = ((api.android.content.Context) arg2).getString(i1);
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    block = 17; continue;
                case 14:
                    i1 = api.e.l.ox;
                    o1 = ((api.android.content.Context) arg2).getString(i1);
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    block = 17; continue;
                case 15:
                    i1 = api.e.l.rx;
                    o1 = ((api.android.content.Context) arg2).getString(i1);
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    block = 17; continue;
                case 16:
                    i1 = api.e.l.yx;
                    o1 = ((api.android.content.Context) arg2).getString(i1);
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                case 17:
                    ((api.java.util.List) o0).add(o1);
                    block = 4; continue;
                case 18:
                    iA0 = ((api.java.util.Collection) o0).isEmpty();
                    iA0 = iA0 ^ 1;
                    if (iA0 == 0) { block = 20; continue; }
                case 19:
                    o4 = o0;
                    block = 21; continue;
                case 20:
                    o4 = o3;
                case 21:
                    if (o4 == null) { block = 23; continue; }
                case 22:
                    i11 = 62;
                    i12 = 0;
                    o12 = null;
                    o5 = "\n";
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    o3 = api.f7.q.u0(o4, o5, o6, o7, i8, o9, o10, i11, o12);
                case 23:
                    return o3;
            }
        }
    }

    /** c(Ljava/util/EnumSet;Landroid/content/Context;)Ljava/lang/String; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null;
        int i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.com.adguard.corelibs.proxy.ModifiedMetaReason.NONE;
                    o0 = new api.com.adguard.corelibs.proxy.ModifiedMetaReason[] {(api.com.adguard.corelibs.proxy.ModifiedMetaReason) o0};
                    o0 = api.f7.i.y0(o0);
                    o1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 25; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    i2 = ((api.java.util.Collection) o0).contains(o2);
                    if (i2 != 0) { block = 1; continue; }
                case 3:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = ((api.java.util.AbstractCollection) arg1).size();
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.util.AbstractCollection) arg1).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 20; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.corelibs.proxy.ModifiedMetaReason.class);
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    i1 = -1;
                    block = 8; continue;
                case 7:
                    o2 = api.m2.RequestDetailsExtensions$a.d;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i1 = ((int[]) o2)[i1];
                case 8:
                    o2 = "getString(...)";
                    switch (i1) {
                        case -1: block = 4; continue;
                        case 0: block = 9; continue;
                        case 1: block = 18; continue;
                        case 2: block = 17; continue;
                        case 3: block = 16; continue;
                        case 4: block = 15; continue;
                        case 5: block = 14; continue;
                        case 6: block = 13; continue;
                        case 7: block = 12; continue;
                        case 8: block = 11; continue;
                        case 9: block = 10; continue;
                        case 10: block = 4; continue;
                    }
                case 9:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 10:
                    i1 = api.e.l.Bx;
                    o1 = ((api.android.content.Context) arg2).getString(i1);
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    block = 19; continue;
                case 11:
                    i1 = api.e.l.vx;
                    o1 = ((api.android.content.Context) arg2).getString(i1);
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    block = 19; continue;
                case 12:
                    i1 = api.e.l.ux;
                    o1 = ((api.android.content.Context) arg2).getString(i1);
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    block = 19; continue;
                case 13:
                    i1 = api.e.l.xx;
                    o1 = ((api.android.content.Context) arg2).getString(i1);
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    block = 19; continue;
                case 14:
                    i1 = api.e.l.wx;
                    o1 = ((api.android.content.Context) arg2).getString(i1);
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    block = 19; continue;
                case 15:
                    i1 = api.e.l.tx;
                    o1 = ((api.android.content.Context) arg2).getString(i1);
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    block = 19; continue;
                case 16:
                    i1 = api.e.l.Ax;
                    o1 = ((api.android.content.Context) arg2).getString(i1);
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    block = 19; continue;
                case 17:
                    i1 = api.e.l.nx;
                    o1 = ((api.android.content.Context) arg2).getString(i1);
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    block = 19; continue;
                case 18:
                    i1 = api.e.l.px;
                    o1 = ((api.android.content.Context) arg2).getString(i1);
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                case 19:
                    ((api.java.util.List) o0).add(o1);
                    block = 4; continue;
                case 20:
                    iA0 = ((api.java.util.Collection) o0).isEmpty();
                    iA0 = iA0 ^ 1;
                    if (iA0 == 0) { block = 22; continue; }
                case 21:
                    o4 = o0;
                    block = 23; continue;
                case 22:
                    o4 = o3;
                case 23:
                    if (o4 == null) { block = 25; continue; }
                case 24:
                    i11 = 62;
                    i12 = 0;
                    o12 = null;
                    o5 = "\n";
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    o3 = api.f7.q.u0(o4, o5, o6, o7, i8, o9, o10, i11, o12);
                case 25:
                    return o3;
            }
        }
    }

    /** d(Ljava/util/EnumSet;Landroid/content/Context;)Ljava/lang/String; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null;
        int i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.com.adguard.corelibs.proxy.RequestBlockedReason.NONE;
                    o0 = new api.com.adguard.corelibs.proxy.RequestBlockedReason[] {(api.com.adguard.corelibs.proxy.RequestBlockedReason) o0};
                    o0 = api.f7.i.y0(o0);
                    o1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 22; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    i2 = ((api.java.util.Collection) o0).contains(o2);
                    if (i2 != 0) { block = 1; continue; }
                case 3:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 17; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.corelibs.proxy.RequestBlockedReason.class);
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    i1 = -1;
                    block = 8; continue;
                case 7:
                    o2 = api.m2.RequestDetailsExtensions$a.g;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i1 = ((int[]) o2)[i1];
                case 8:
                    switch (i1) {
                        case -1: block = 14; continue;
                        case 0: block = 9; continue;
                        case 1: block = 14; continue;
                        case 2: block = 14; continue;
                        case 3: block = 13; continue;
                        case 4: block = 12; continue;
                        case 5: block = 11; continue;
                        case 6: block = 10; continue;
                    }
                case 9:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 10:
                    i1 = api.e.l.Jv;
                    o1 = ((api.android.content.Context) arg2).getString(i1);
                    block = 15; continue;
                case 11:
                    i1 = api.e.l.Iv;
                    o1 = ((api.android.content.Context) arg2).getString(i1);
                    block = 15; continue;
                case 12:
                    i1 = api.e.l.Kv;
                    o1 = ((api.android.content.Context) arg2).getString(i1);
                    block = 15; continue;
                case 13:
                    i1 = api.e.l.Lv;
                    o1 = ((api.android.content.Context) arg2).getString(i1);
                    block = 15; continue;
                case 14:
                    o1 = o3;
                case 15:
                    if (o1 == null) { block = 4; continue; }
                case 16:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 4; continue;
                case 17:
                    iA0 = ((api.java.util.Collection) o0).isEmpty();
                    iA0 = iA0 ^ 1;
                    if (iA0 == 0) { block = 19; continue; }
                case 18:
                    o4 = o0;
                    block = 20; continue;
                case 19:
                    o4 = o3;
                case 20:
                    if (o4 == null) { block = 22; continue; }
                case 21:
                    i11 = 62;
                    i12 = 0;
                    o12 = null;
                    o5 = "\n";
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    o3 = api.f7.q.u0(o4, o5, o6, o7, i8, o9, o10, i11, o12);
                case 22:
                    return o3;
            }
        }
    }

    /** e(Ljava/util/EnumSet;Landroid/content/Context;)Ljava/lang/String; */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.com.adguard.corelibs.proxy.RequestFailedReason.NONE;
                    o0 = new api.com.adguard.corelibs.proxy.RequestFailedReason[] {(api.com.adguard.corelibs.proxy.RequestFailedReason) o0};
                    o0 = api.f7.i.y0(o0);
                    o1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 27; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    i2 = ((api.java.util.Collection) o0).contains(o2);
                    if (i2 != 0) { block = 1; continue; }
                case 3:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    i2 = 1;
                    if (i1 == 0) { block = 22; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.corelibs.proxy.RequestFailedReason.class);
                    i4 = -1;
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    i1 = i4;
                    block = 8; continue;
                case 7:
                    o5 = api.m2.RequestDetailsExtensions$a.h;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i1 = ((int[]) o5)[i1];
                case 8:
                    if (i1 == i4) { block = 19; continue; }
                case 9:
                    if (i1 == i2) { block = 19; continue; }
                case 10:
                    i2 = 2;
                    if (i1 == i2) { block = 18; continue; }
                case 11:
                    i2 = 3;
                    if (i1 == i2) { block = 17; continue; }
                case 12:
                    i2 = 4;
                    if (i1 == i2) { block = 16; continue; }
                case 13:
                    i2 = 5;
                    if (i1 != i2) { block = 15; continue; }
                case 14:
                    i1 = api.e.l.Fw;
                    o1 = ((api.android.content.Context) arg2).getString(i1);
                    block = 20; continue;
                case 15:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 16:
                    i1 = api.e.l.Ew;
                    o1 = ((api.android.content.Context) arg2).getString(i1);
                    block = 20; continue;
                case 17:
                    i1 = api.e.l.Dw;
                    o1 = ((api.android.content.Context) arg2).getString(i1);
                    block = 20; continue;
                case 18:
                    i1 = api.e.l.Gw;
                    o1 = ((api.android.content.Context) arg2).getString(i1);
                    block = 20; continue;
                case 19:
                    o1 = o3;
                case 20:
                    if (o1 == null) { block = 4; continue; }
                case 21:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 4; continue;
                case 22:
                    iA0 = ((api.java.util.Collection) o0).isEmpty();
                    iA0 = iA0 ^ i2;
                    if (iA0 == 0) { block = 24; continue; }
                case 23:
                    o4 = o0;
                    block = 25; continue;
                case 24:
                    o4 = o3;
                case 25:
                    if (o4 == null) { block = 27; continue; }
                case 26:
                    i11 = 62;
                    i12 = 0;
                    o12 = null;
                    o5 = "\n";
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    o3 = api.f7.q.u0(o4, o5, o6, o7, i8, o9, o10, i11, o12);
                case 27:
                    return o3;
            }
        }
    }

    /** f(Ljava/util/EnumSet;Landroid/content/Context;)Ljava/lang/String; */
    public static Object f(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.d3.ResourceType.class);
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    o1 = api.m2.RequestDetailsExtensions.k(o1, arg2);
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 4:
                    arg1 = api.x3.CollectionExtensions.b(o0);
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    i7 = 62;
                    i8 = 0;
                    o8 = null;
                    o1 = "\n";
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    arg1 = api.f7.q.u0(o0, o1, o2, o3, i4, o5, o6, i7, o8);
                    block = 7; continue;
                case 6:
                    iA0 = 0;
                    arg1 = null;
                case 7:
                    return arg1;
            }
        }
    }

    /** g(LH/w;)I */
    public static int g(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = (arg1 instanceof api.H.FirewallStrategies$k ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = api.e.l.Tw;
                    block = 20; continue;
                case 2:
                    i0 = (arg1 instanceof api.H.FirewallStrategies$l ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA0 = api.e.l.Uw;
                    block = 20; continue;
                case 4:
                    i0 = (arg1 instanceof api.H.FirewallStrategies$n ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    iA0 = api.e.l.Ww;
                    block = 20; continue;
                case 6:
                    i0 = (arg1 instanceof api.H.FirewallStrategies$o ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    iA0 = api.e.l.Xw;
                    block = 20; continue;
                case 8:
                    i0 = (arg1 instanceof api.H.FirewallStrategies$p ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    iA0 = api.e.l.Yw;
                    block = 20; continue;
                case 10:
                    i0 = (arg1 instanceof api.H.FirewallStrategies$q ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    iA0 = api.e.l.Zw;
                    block = 20; continue;
                case 12:
                    i0 = (arg1 instanceof api.H.FirewallStrategies$s ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    iA0 = api.e.l.bx;
                    block = 20; continue;
                case 14:
                    i0 = (arg1 instanceof api.H.FirewallStrategies$t ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    iA0 = api.e.l.cx;
                    block = 20; continue;
                case 16:
                    i0 = (arg1 instanceof api.H.FirewallStrategies$m ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    iA0 = api.e.l.Vw;
                    block = 20; continue;
                case 18:
                    iA0 = (arg1 instanceof api.H.FirewallStrategies$r ? 1 : 0);
                    if (iA0 == 0) { block = 21; continue; }
                case 19:
                    iA0 = api.e.l.ax;
                case 20:
                    return iA0;
                case 21:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** h(LG/q;Landroid/content/Context;)Ljava/lang/String; */
    public static Object h(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.m2.RequestDetailsExtensions$a.b;
                    iA0 = ((api.java.lang.Enum) arg1).ordinal();
                    iA0 = ((int[]) o0)[iA0];
                    i0 = 1;
                    if (iA0 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (iA0 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (iA0 != i0) { block = 4; continue; }
                case 3:
                    iA0 = api.e.l.ww;
                    block = 7; continue;
                case 4:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 5:
                    iA0 = api.e.l.Aw;
                    block = 7; continue;
                case 6:
                    iA0 = api.e.l.Bw;
                case 7:
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                    arg2 = "getString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** i(LG/r;Landroid/content/Context;)Ljava/lang/String; */
    public static Object i(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = api.e.l.Ay;
                    o2 = ((api.G.TlsConnectionDetails) arg1).c();
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                    o1 = ((api.android.content.Context) arg2).getString(i1, o2);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "\n";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i2 = api.e.l.xy;
                    o3 = ((api.G.TlsConnectionDetails) arg1).a();
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                    o2 = ((api.android.content.Context) arg2).getString(i2, o3);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    iA0 = ((api.G.TlsConnectionDetails) arg1).b();
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = api.e.l.yy;
                    block = 3; continue;
                case 2:
                    iA0 = api.e.l.zy;
                case 3:
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    arg2 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** j(Lcom/adguard/dnslibs/proxy/DnsBlockingReason;Landroid/content/Context;)Ljava/lang/String; */
    public static Object j(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.m2.RequestDetailsExtensions$a.e;
                    iA0 = ((api.java.lang.Enum) arg1).ordinal();
                    iA0 = ((int[]) o0)[iA0];
                    switch (iA0) {
                        case 1: block = 9; continue;
                        case 2: block = 8; continue;
                        case 3: block = 7; continue;
                        case 4: block = 6; continue;
                        case 5: block = 5; continue;
                        case 6: block = 4; continue;
                        case 7: block = 3; continue;
                        case 8: block = 2; continue;
                    }
                case 1:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 2:
                    iA0 = api.e.l.kw;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                    block = 10; continue;
                case 3:
                    iA0 = api.e.l.lw;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                    block = 10; continue;
                case 4:
                    iA0 = api.e.l.iw;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                    block = 10; continue;
                case 5:
                    iA0 = api.e.l.ow;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                    block = 10; continue;
                case 6:
                    iA0 = api.e.l.mw;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                    block = 10; continue;
                case 7:
                    iA0 = api.e.l.jw;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                    block = 10; continue;
                case 8:
                    iA0 = api.e.l.nw;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                    block = 10; continue;
                case 9:
                    iA0 = 0;
                    arg1 = null;
                case 10:
                    return arg1;
            }
        }
    }

    /** k(Ld3/a;Landroid/content/Context;)Ljava/lang/String; */
    public static Object k(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.m2.RequestDetailsExtensions$a.f;
                    iA0 = ((api.java.lang.Enum) arg1).ordinal();
                    iA0 = ((int[]) o0)[iA0];
                    switch (iA0) {
                        case 1: block = 14; continue;
                        case 2: block = 13; continue;
                        case 3: block = 12; continue;
                        case 4: block = 11; continue;
                        case 5: block = 10; continue;
                        case 6: block = 9; continue;
                        case 7: block = 8; continue;
                        case 8: block = 7; continue;
                        case 9: block = 6; continue;
                        case 10: block = 5; continue;
                        case 11: block = 4; continue;
                        case 12: block = 3; continue;
                        case 13: block = 2; continue;
                    }
                case 1:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    block = 15; continue;
                case 3:
                    iA0 = api.e.l.Yv;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                    block = 15; continue;
                case 4:
                    iA0 = api.e.l.Wv;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                    block = 15; continue;
                case 5:
                    iA0 = api.e.l.Zv;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                    block = 15; continue;
                case 6:
                    iA0 = api.e.l.Qv;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                    block = 15; continue;
                case 7:
                    iA0 = api.e.l.Rv;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                    block = 15; continue;
                case 8:
                    iA0 = api.e.l.Tv;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                    block = 15; continue;
                case 9:
                    iA0 = api.e.l.Ov;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                    block = 15; continue;
                case 10:
                    iA0 = api.e.l.Uv;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                    block = 15; continue;
                case 11:
                    iA0 = api.e.l.Pv;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                    block = 15; continue;
                case 12:
                    iA0 = api.e.l.Xv;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                    block = 15; continue;
                case 13:
                    iA0 = api.e.l.Sv;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                    block = 15; continue;
                case 14:
                    iA0 = api.e.l.Vv;
                    arg1 = ((api.android.content.Context) arg2).getString(iA0);
                case 15:
                    return arg1;
            }
        }
    }

    /** l(Ljava/lang/String;)Ljava/lang/String; */
    public static Object l(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i0 = api.N8.o.k1(arg1);
                    i1 = 46;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    arg1 = api.N8.o.i1(arg1, i0);
                case 3:
                    return arg1;
            }
        }
    }

    /** m(LH/w;)Z */
    public static int getGlobalRule(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = (arg1 instanceof api.H.FirewallStrategies$k ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 9; continue;
                case 2:
                    i0 = (arg1 instanceof api.H.FirewallStrategies$l ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 9; continue;
                case 4:
                    i0 = (arg1 instanceof api.H.FirewallStrategies$n ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 9; continue;
                case 6:
                    i0 = (arg1 instanceof api.H.FirewallStrategies$m ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i0 = (arg1 instanceof api.H.FirewallStrategies$o ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    iA0 = 0;
                    arg1 = null;
                    block = 20; continue;
                case 10:
                    i0 = (arg1 instanceof api.H.FirewallStrategies$p ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    block = 19; continue;
                case 12:
                    i0 = (arg1 instanceof api.H.FirewallStrategies$q ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    block = 19; continue;
                case 14:
                    i0 = (arg1 instanceof api.H.FirewallStrategies$s ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    block = 19; continue;
                case 16:
                    i0 = (arg1 instanceof api.H.FirewallStrategies$r ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    iA0 = (arg1 instanceof api.H.FirewallStrategies$t ? 1 : 0);
                    if (iA0 == 0) { block = 21; continue; }
                case 19:
                    iA0 = 1;
                case 20:
                    return iA0;
                case 21:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }
}
