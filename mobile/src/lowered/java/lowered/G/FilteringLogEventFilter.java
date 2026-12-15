package lowered.G;

/** FilteringLogEventFilter.kt (G.k) */
public final class FilteringLogEventFilter {
    /** LG/k$a; */
    public static Object f;
    /** Ljava/util/Set; */
    public Object requestTypes;
    /** Ljava/util/Set; */
    public Object requestOrigins;
    /** Ljava/util/Set; */
    public Object eventTypes;
    /** Ljava/util/Set; */
    public Object resourceTypes;
    /** Ljava/util/Set; */
    public Object apps;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.G.FilteringLogEventFilter$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.G.FilteringLogEventFilter$a) o0).$init(o1);
        api.G.FilteringLogEventFilter.f = o0;
        return;
    }

    /** <init>(Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;)V */
    public static void initialize(Object self, Object requestTypes, Object requestOrigins, Object eventTypes, Object resourceTypes, Object apps) throws Throwable {
        Object o0 = null;
        o0 = "requestTypes";
        api.kotlin.jvm.internal.Intrinsics.g(requestTypes, o0);
        o0 = "requestOrigins";
        api.kotlin.jvm.internal.Intrinsics.g(requestOrigins, o0);
        o0 = "eventTypes";
        api.kotlin.jvm.internal.Intrinsics.g(eventTypes, o0);
        o0 = "resourceTypes";
        api.kotlin.jvm.internal.Intrinsics.g(resourceTypes, o0);
        o0 = "apps";
        api.kotlin.jvm.internal.Intrinsics.g(apps, o0);
        ((api.java.lang.Object) self).$init();
        ((api.G.FilteringLogEventFilter) self).requestTypes = requestTypes;
        ((api.G.FilteringLogEventFilter) self).requestOrigins = requestOrigins;
        ((api.G.FilteringLogEventFilter) self).eventTypes = eventTypes;
        ((api.G.FilteringLogEventFilter) self).resourceTypes = resourceTypes;
        ((api.G.FilteringLogEventFilter) self).apps = apps;
        return;
    }

    /** a(LG/h$o;LG/g;)Z */
    public static int a(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.G.FilteringLogEvents$o) arg1).b();
                    iA1 = ((api.G.ProxyRequestInfo) arg1).getThirdPartyRequest();
                    iA1 = ((api.G.FilteringLogEventFilter) self).c(iA1);
                    if (iA1 == 0) { block = 3; continue; }
                case 1:
                    arg1 = ((api.G.FilteringLogEventFilter) self).requestTypes;
                    iA1 = ((api.java.util.Set) arg1).contains(arg2);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** b(LG/h;)Z */
    public static int b(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.Intrinsics.g(event, o0);
                    o0 = api.G.FilteringLogEventFilter.f;
                    o1 = ((api.G.FilteringLogEventFilter$a) o0).a(event);
                    o2 = ((api.G.FilteringLogEventFilter) self).eventTypes;
                    i2 = ((api.java.util.Set) o2).isEmpty();
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    return i3;
                case 2:
                    o2 = ((api.G.FilteringLogEventFilter) self).eventTypes;
                    i2 = ((api.java.util.Set) o2).contains(o1);
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    return i3;
                case 4:
                    o2 = api.G.FilterEventType.WebRequest;
                    if (o1 != o2) { block = 15; continue; }
                case 5:
                    o1 = ((api.G.FilteringLogEventFilter) self).resourceTypes;
                    i1 = ((api.java.util.Set) o1).isEmpty();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    return i3;
                case 7:
                    o0 = ((api.G.FilteringLogEventFilter$a) o0).d(event);
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    if (i1 == 0) { block = 10; continue; }
                case 8:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    block = 14; continue;
                case 10:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 11:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 14; continue; }
                case 12:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.d3.ResourceType.class);
                    o2 = ((api.G.FilteringLogEventFilter) self).resourceTypes;
                    i1 = ((api.java.util.Set) o2).contains(o1);
                    if (i1 == 0) { block = 11; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    return i3;
                case 15:
                    o0 = ((api.G.FilteringLogEventFilter) self).apps;
                    i0 = ((api.java.util.Collection) o0).isEmpty();
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 18; continue; }
                case 16:
                    o0 = ((api.G.FilteringLogEventFilter) self).apps;
                    o1 = api.G.FilteringLogEventFilter.f;
                    o1 = ((api.G.FilteringLogEventFilter$a) o1).b(event);
                    i0 = ((api.java.util.Set) o0).contains(o1);
                    if (i0 != 0) { block = 18; continue; }
                case 17:
                    return i3;
                case 18:
                    i0 = (event instanceof api.G.FilteringLogEvents$c ? 1 : 0);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    event = ((api.G.FilteringLogEventFilter) self).requestTypes;
                    o0 = api.G.FilterRequestType.Blocked;
                    iA1 = ((api.java.util.Set) event).contains(o0);
                    block = 50; continue;
                case 20:
                    i0 = (event instanceof api.G.FilteringLogEvents$d ? 1 : 0);
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    event = ((api.G.FilteringLogEventFilter) self).requestTypes;
                    o0 = api.G.FilterRequestType.Blocked;
                    iA1 = ((api.java.util.Set) event).contains(o0);
                    block = 50; continue;
                case 22:
                    i0 = (event instanceof api.G.FilteringLogEvents$f ? 1 : 0);
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    event = ((api.G.FilteringLogEventFilter) self).requestTypes;
                    o0 = api.G.FilterRequestType.Blocked;
                    iA1 = ((api.java.util.Set) event).contains(o0);
                    block = 50; continue;
                case 24:
                    i0 = (event instanceof api.G.FilteringLogEvents$h ? 1 : 0);
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    event = ((api.G.FilteringLogEventFilter) self).requestTypes;
                    o0 = api.G.FilterRequestType.Bypassed;
                    iA1 = ((api.java.util.Set) event).contains(o0);
                    block = 50; continue;
                case 26:
                    i0 = (event instanceof api.G.FilteringLogEvents$s ? 1 : 0);
                    if (i0 == 0) { block = 28; continue; }
                case 27:
                    event = ((api.G.FilteringLogEventFilter) self).requestTypes;
                    o0 = api.G.FilterRequestType.Whitelisted;
                    iA1 = ((api.java.util.Set) event).contains(o0);
                    block = 50; continue;
                case 28:
                    i0 = (event instanceof api.G.FilteringLogEvents$g ? 1 : 0);
                    if (i0 == 0) { block = 30; continue; }
                case 29:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$o.class);
                    o0 = api.G.FilterRequestType.Blocked;
                    iA1 = ((api.G.FilteringLogEventFilter) self).a(event, o0);
                    block = 50; continue;
                case 30:
                    i0 = (event instanceof api.G.FilteringLogEvents$b ? 1 : 0);
                    if (i0 == 0) { block = 32; continue; }
                case 31:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$o.class);
                    o0 = api.G.FilterRequestType.Whitelisted;
                    iA1 = ((api.G.FilteringLogEventFilter) self).a(event, o0);
                    block = 50; continue;
                case 32:
                    i0 = (event instanceof api.G.FilteringLogEvents$m ? 1 : 0);
                    if (i0 == 0) { block = 34; continue; }
                case 33:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$o.class);
                    o0 = api.G.FilterRequestType.MetaModified;
                    iA1 = ((api.G.FilteringLogEventFilter) self).a(event, o0);
                    block = 50; continue;
                case 34:
                    i0 = (event instanceof api.G.FilteringLogEvents$j ? 1 : 0);
                    if (i0 == 0) { block = 36; continue; }
                case 35:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$o.class);
                    o0 = api.G.FilterRequestType.Modified;
                    iA1 = ((api.G.FilteringLogEventFilter) self).a(event, o0);
                    block = 50; continue;
                case 36:
                    i0 = (event instanceof api.G.FilteringLogEvents$q ? 1 : 0);
                    if (i0 == 0) { block = 38; continue; }
                case 37:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$o.class);
                    o0 = api.G.FilterRequestType.Regular;
                    iA1 = ((api.G.FilteringLogEventFilter) self).a(event, o0);
                    block = 50; continue;
                case 38:
                    i0 = (event instanceof api.G.FilteringLogEvents$l ? 1 : 0);
                    if (i0 == 0) { block = 40; continue; }
                case 39:
                    event = bridge.Runtime.cast(event, api.G.FilteringLogEvents$o.class);
                    o0 = api.G.FilterRequestType.Failed;
                    iA1 = ((api.G.FilteringLogEventFilter) self).a(event, o0);
                    block = 50; continue;
                case 40:
                    i0 = (event instanceof api.G.FilteringLogEvents$r ? 1 : 0);
                    if (i0 == 0) { block = 42; continue; }
                case 41:
                    event = ((api.G.FilteringLogEventFilter) self).requestTypes;
                    o0 = api.G.FilterRequestType.Blocked;
                    iA1 = ((api.java.util.Set) event).contains(o0);
                    block = 50; continue;
                case 42:
                    i0 = (event instanceof api.G.FilteringLogEvents$n ? 1 : 0);
                    if (i0 == 0) { block = 44; continue; }
                case 43:
                    event = ((api.G.FilteringLogEventFilter) self).requestTypes;
                    o0 = api.G.FilterRequestType.Modified;
                    iA1 = ((api.java.util.Set) event).contains(o0);
                    block = 50; continue;
                case 44:
                    i0 = (event instanceof api.G.FilteringLogEvents$e ? 1 : 0);
                    if (i0 == 0) { block = 46; continue; }
                case 45:
                    event = ((api.G.FilteringLogEventFilter) self).requestTypes;
                    o0 = api.G.FilterRequestType.Blocked;
                    iA1 = ((api.java.util.Set) event).contains(o0);
                    block = 50; continue;
                case 46:
                    i0 = (event instanceof api.G.FilteringLogEvents$a ? 1 : 0);
                    if (i0 == 0) { block = 48; continue; }
                case 47:
                    event = ((api.G.FilteringLogEventFilter) self).requestTypes;
                    o0 = api.G.FilterRequestType.Whitelisted;
                    iA1 = ((api.java.util.Set) event).contains(o0);
                    block = 50; continue;
                case 48:
                    iA1 = (event instanceof api.G.FilteringLogEvents$p ? 1 : 0);
                    if (iA1 == 0) { block = 51; continue; }
                case 49:
                    event = ((api.G.FilteringLogEventFilter) self).requestTypes;
                    o0 = api.G.FilterRequestType.Regular;
                    iA1 = ((api.java.util.Set) event).contains(o0);
                case 50:
                    return iA1;
                case 51:
                    event = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) event).$init();
                    throw (Throwable) event;
            }
        }
    }

    /** c(Z)Z */
    public static int c(Object self, int thirdPartyRequest) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.FilteringLogEventFilter) self).requestOrigins;
                    i0 = ((api.java.util.Set) o0).isEmpty();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    if (thirdPartyRequest != 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.G.FilteringLogEventFilter) self).requestOrigins;
                    o2 = api.G.FilterRequestOrigin.FirstParty;
                    i0 = ((api.java.util.Set) o0).contains(o2);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    return i1;
                case 5:
                    if (thirdPartyRequest == 0) { block = 8; continue; }
                case 6:
                    oA1 = ((api.G.FilteringLogEventFilter) self).requestOrigins;
                    o0 = api.G.FilterRequestOrigin.ThirdParty;
                    thirdPartyRequest = ((api.java.util.Set) oA1).contains(o0);
                    if (thirdPartyRequest != 0) { block = 8; continue; }
                case 7:
                    return i1;
                case 8:
                    thirdPartyRequest = 1;
                    return thirdPartyRequest;
            }
        }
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
                    i1 = (other instanceof api.G.FilteringLogEventFilter ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.G.FilteringLogEventFilter.class);
                    o1 = ((api.G.FilteringLogEventFilter) self).requestTypes;
                    o3 = ((api.G.FilteringLogEventFilter) other).requestTypes;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.G.FilteringLogEventFilter) self).requestOrigins;
                    o3 = ((api.G.FilteringLogEventFilter) other).requestOrigins;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.G.FilteringLogEventFilter) self).eventTypes;
                    o3 = ((api.G.FilteringLogEventFilter) other).eventTypes;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.G.FilteringLogEventFilter) self).resourceTypes;
                    o3 = ((api.G.FilteringLogEventFilter) other).resourceTypes;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.G.FilteringLogEventFilter) self).apps;
                    other = ((api.G.FilteringLogEventFilter) other).apps;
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
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.G.FilteringLogEventFilter) self).requestTypes;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.G.FilteringLogEventFilter) self).requestOrigins;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.G.FilteringLogEventFilter) self).eventTypes;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.G.FilteringLogEventFilter) self).resourceTypes;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.G.FilteringLogEventFilter) self).apps;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o0 = ((api.G.FilteringLogEventFilter) self).requestTypes;
        o1 = ((api.G.FilteringLogEventFilter) self).requestOrigins;
        o2 = ((api.G.FilteringLogEventFilter) self).eventTypes;
        o3 = ((api.G.FilteringLogEventFilter) self).resourceTypes;
        o4 = ((api.G.FilteringLogEventFilter) self).apps;
        o5 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o5).$init();
        o6 = "FilteringLogEventFilter(requestTypes=";
        ((api.java.lang.StringBuilder) o5).append(o6);
        ((api.java.lang.StringBuilder) o5).append$2(o0);
        o0 = ", requestOrigins=";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append$2(o1);
        o0 = ", eventTypes=";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append$2(o2);
        o0 = ", resourceTypes=";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append$2(o3);
        o0 = ", apps=";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append$2(o4);
        o0 = ")";
        ((api.java.lang.StringBuilder) o5).append(o0);
        o0 = ((api.java.lang.StringBuilder) o5).$toString();
        return o0;
    }
}
