package lowered.S;

/** FilteringLogImpExData.kt (S.a) */
public final class FilteringLogImpExData {
    /** Ljava/util/Set; */
    public Object filterRequestTypes;
    /** Ljava/util/Set; */
    public Object filterRequestOrigins;
    /** Ljava/util/Set; */
    public Object filterEventTypes;
    /** Ljava/util/Set; */
    public Object filterResourceTypes;
    /** Ljava/util/Set; */
    public Object filterApps;
    /** Ljava/util/Set; */
    public Object filterCompanies;
    /** Ljava/lang/Boolean; */
    public Object showUniqueUrlsOnly;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lf3/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.S.FilteringLogImpExData) self).b(arg1);
        return arg1;
    }

    /** b(Lf3/a;)LS/a; */
    public static Object b(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    o0 = api.J.DataKey.FilterRequestsTypes;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = api.S.FilteringLogImpExData$b.e;
                    o0 = ((api.f3.DeserializedJsonView) view).m(o0, o1);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = api.n6.q.j0(o0);
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o0 = api.n6.q.d1(o0);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.S.FilteringLogImpExData) self).filterRequestTypes = o0;
                case 4:
                    o0 = api.J.DataKey.FilterRequestsOrigins;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = api.S.FilteringLogImpExData$c.e;
                    o0 = ((api.f3.DeserializedJsonView) view).m(o0, o1);
                    if (o0 == null) { block = 8; continue; }
                case 5:
                    o0 = api.n6.q.j0(o0);
                    if (o0 == null) { block = 8; continue; }
                case 6:
                    o0 = api.n6.q.d1(o0);
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    ((api.S.FilteringLogImpExData) self).filterRequestOrigins = o0;
                case 8:
                    o0 = api.J.DataKey.FilterEventTypes;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = api.S.FilteringLogImpExData$d.e;
                    o0 = ((api.f3.DeserializedJsonView) view).m(o0, o1);
                    if (o0 == null) { block = 12; continue; }
                case 9:
                    o0 = api.n6.q.j0(o0);
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    o0 = api.n6.q.d1(o0);
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    ((api.S.FilteringLogImpExData) self).filterEventTypes = o0;
                case 12:
                    o0 = api.J.DataKey.FilterResourceTypes;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = api.S.FilteringLogImpExData$e.e;
                    o0 = ((api.f3.DeserializedJsonView) view).m(o0, o1);
                    if (o0 == null) { block = 16; continue; }
                case 13:
                    o0 = api.n6.q.j0(o0);
                    if (o0 == null) { block = 16; continue; }
                case 14:
                    o0 = api.n6.q.d1(o0);
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    ((api.S.FilteringLogImpExData) self).filterResourceTypes = o0;
                case 16:
                    o0 = api.J.DataKey.FilterApps;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = api.S.FilteringLogImpExData$f.e;
                    o0 = ((api.f3.DeserializedJsonView) view).m(o0, o1);
                    if (o0 == null) { block = 20; continue; }
                case 17:
                    o0 = api.n6.q.j0(o0);
                    if (o0 == null) { block = 20; continue; }
                case 18:
                    o0 = api.n6.q.d1(o0);
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    ((api.S.FilteringLogImpExData) self).filterApps = o0;
                case 20:
                    o0 = api.J.DataKey.FilterCompanies;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = api.S.FilteringLogImpExData$a.e;
                    o0 = ((api.f3.DeserializedJsonView) view).m(o0, o1);
                    if (o0 == null) { block = 24; continue; }
                case 21:
                    o0 = api.n6.q.j0(o0);
                    if (o0 == null) { block = 24; continue; }
                case 22:
                    o0 = api.n6.q.d1(o0);
                    if (o0 == null) { block = 24; continue; }
                case 23:
                    ((api.S.FilteringLogImpExData) self).filterCompanies = o0;
                case 24:
                    o0 = api.J.DataKey.ShowUniqueUrlsOnly;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    view = ((api.f3.DeserializedJsonView) view).g(o0);
                    if (view == null) { block = 26; continue; }
                case 25:
                    ((api.S.FilteringLogImpExData) self).showUniqueUrlsOnly = view;
                case 26:
                    return self;
            }
        }
    }

    /** c()Ljava/util/Set; */
    public static Object getFilterApps(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S.FilteringLogImpExData) self).filterApps;
        return o0;
    }

    /** d()Ljava/util/Set; */
    public static Object getFilterCompanies(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S.FilteringLogImpExData) self).filterCompanies;
        return o0;
    }

    /** e()Ljava/util/Set; */
    public static Object getFilterEventTypes(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S.FilteringLogImpExData) self).filterEventTypes;
        return o0;
    }

    /** f()Ljava/util/Set; */
    public static Object getFilterRequestOrigins(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S.FilteringLogImpExData) self).filterRequestOrigins;
        return o0;
    }

    /** g()Ljava/util/Set; */
    public static Object getFilterRequestTypes(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S.FilteringLogImpExData) self).filterRequestTypes;
        return o0;
    }

    /** h()Ljava/util/Set; */
    public static Object getFilterResourceTypes(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S.FilteringLogImpExData) self).filterResourceTypes;
        return o0;
    }

    /** i()Ljava/lang/Boolean; */
    public static Object getShowUniqueUrlsOnly(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S.FilteringLogImpExData) self).showUniqueUrlsOnly;
        return o0;
    }

    /** j(Ljava/util/Set;)V */
    public static void setFilterApps(Object self, Object arg1) throws Throwable {
        ((api.S.FilteringLogImpExData) self).filterApps = arg1;
        return;
    }

    /** k(Ljava/util/Set;)V */
    public static void setFilterCompanies(Object self, Object arg1) throws Throwable {
        ((api.S.FilteringLogImpExData) self).filterCompanies = arg1;
        return;
    }

    /** l(Ljava/util/Set;)V */
    public static void setFilterEventTypes(Object self, Object arg1) throws Throwable {
        ((api.S.FilteringLogImpExData) self).filterEventTypes = arg1;
        return;
    }

    /** m(Ljava/util/Set;)V */
    public static void setFilterRequestOrigins(Object self, Object arg1) throws Throwable {
        ((api.S.FilteringLogImpExData) self).filterRequestOrigins = arg1;
        return;
    }

    /** n(Ljava/util/Set;)V */
    public static void setFilterRequestTypes(Object self, Object arg1) throws Throwable {
        ((api.S.FilteringLogImpExData) self).filterRequestTypes = arg1;
        return;
    }

    /** o(Ljava/util/Set;)V */
    public static void setFilterResourceTypes(Object self, Object arg1) throws Throwable {
        ((api.S.FilteringLogImpExData) self).filterResourceTypes = arg1;
        return;
    }

    /** p(Ljava/lang/Boolean;)V */
    public static void setShowUniqueUrlsOnly(Object self, Object arg1) throws Throwable {
        ((api.S.FilteringLogImpExData) self).showUniqueUrlsOnly = arg1;
        return;
    }

    /** serialize(Lf3/b;)V */
    public static void serialize(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    o0 = ((api.S.FilteringLogImpExData) self).filterRequestTypes;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.J.DataKey.FilterRequestsTypes;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o0 = api.n6.q.Z0(o0);
                    o2 = api.S.FilteringLogImpExData$g.e;
                    ((api.f3.SerializedJsonView) view).e(o1, o0, o2);
                case 2:
                    o0 = ((api.S.FilteringLogImpExData) self).filterRequestOrigins;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = api.J.DataKey.FilterRequestsOrigins;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o0 = api.n6.q.Z0(o0);
                    o2 = api.S.FilteringLogImpExData$h.e;
                    ((api.f3.SerializedJsonView) view).e(o1, o0, o2);
                case 4:
                    o0 = ((api.S.FilteringLogImpExData) self).filterEventTypes;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = api.J.DataKey.FilterEventTypes;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o0 = api.n6.q.Z0(o0);
                    o2 = api.S.FilteringLogImpExData$i.e;
                    ((api.f3.SerializedJsonView) view).e(o1, o0, o2);
                case 6:
                    o0 = ((api.S.FilteringLogImpExData) self).filterResourceTypes;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o1 = api.J.DataKey.FilterResourceTypes;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o0 = api.n6.q.Z0(o0);
                    o2 = api.S.FilteringLogImpExData$j.e;
                    ((api.f3.SerializedJsonView) view).e(o1, o0, o2);
                case 8:
                    o0 = ((api.S.FilteringLogImpExData) self).filterApps;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o1 = api.J.DataKey.FilterApps;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o0 = api.n6.q.Z0(o0);
                    o2 = api.S.FilteringLogImpExData$k.e;
                    ((api.f3.SerializedJsonView) view).e(o1, o0, o2);
                case 10:
                    o0 = ((api.S.FilteringLogImpExData) self).filterCompanies;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o1 = api.J.DataKey.FilterCompanies;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    o0 = api.n6.q.Z0(o0);
                    o2 = api.S.FilteringLogImpExData$l.e;
                    ((api.f3.SerializedJsonView) view).e(o1, o0, o2);
                case 12:
                    o0 = api.J.DataKey.ShowUniqueUrlsOnly;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.S.FilteringLogImpExData) self).showUniqueUrlsOnly;
                    ((api.f3.SerializedJsonView) view).l(o0, o1);
                    return;
            }
        }
    }
}
