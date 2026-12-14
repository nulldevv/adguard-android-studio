package J;

/** HttpsFilteringChecker.kt */
public final class h {
    public final J.l a;
    public java.util.Map b;
    public final java.util.List c;
    public final o0.a d;

    public h(J.l httpsFilteringState, java.util.Map filteringPermissionsList, java.util.List defaultInclusions, o0.a processInfoProvider) {
        kotlin.jvm.internal.p.g((Object) httpsFilteringState, "httpsFilteringState");
        kotlin.jvm.internal.p.g((Object) filteringPermissionsList, "filteringPermissionsList");
        kotlin.jvm.internal.p.g((Object) defaultInclusions, "defaultInclusions");
        kotlin.jvm.internal.p.g((Object) processInfoProvider, "processInfoProvider");
        this.a = httpsFilteringState;
        this.b = filteringPermissionsList;
        this.c = defaultInclusions;
        this.d = processInfoProvider;
    }

    public static boolean d(J.h item, int value, boolean flag, boolean flag2, int value2, Object object) {
        int value3 = (value2 & 2);
        if (value3 == 0) {
            int value4 = (value2 & 4);
            if (value4 == 0) {
                return item.c(value, flag, flag2);
            }
            return item.c(value, flag, true);
        }
        int value5 = (value2 & 4);
        if (value5 == 0) {
            return item.c(value, true, flag2);
        }
        return item.c(value, true, true);
    }

    public final boolean a(J.l item) {
        boolean flag = item.e();
        if (!flag) {
            return true;
        }
        boolean flag2 = item.f();
        if (flag2) {
            return false;
        }
        return true;
    }

    public final boolean b() {
        J.l item = this.a;
        return item.b();
    }

    public final boolean c(int value, boolean flag, boolean flag2) {
        java.util.Map map = this.b;
        Integer integer = Integer.valueOf(value);
        Object object = map.get((Object) integer);
        F.a item = (F.a) object;
        if (item == null) {
            boolean flag3 = this.b();
            if (!flag3) {
                o0.a item2 = this.d;
                boolean flag4 = item2.a(value);
                return (flag4 ^ true);
            }
            return true;
        }
        if (!flag) {
            if (!flag2) {
                Boolean item3 = ((z1.m) item).b();
                Boolean item4 = Boolean.TRUE;
                boolean flag5 = kotlin.jvm.internal.p.b((Object) item3, (Object) item4);
                if (!flag5) {
                    Boolean item5 = Boolean.FALSE;
                    boolean flag6 = kotlin.jvm.internal.p.b((Object) item3, (Object) item5);
                    if (!flag6) {
                        boolean flag7 = this.b();
                        if (!flag7) {
                            o0.a item6 = this.d;
                            boolean flag8 = item6.a(value);
                            return (flag8 ^ true);
                        }
                        return true;
                    }
                    return false;
                }
                return true;
            }
            Boolean item7 = ((z1.m) item).a();
            Boolean item8 = Boolean.FALSE;
            boolean flag9 = kotlin.jvm.internal.p.b((Object) item7, (Object) item8);
            if (!flag9) {
                Boolean item9 = ((z1.m) item).b();
                Boolean item10 = Boolean.TRUE;
                boolean flag10 = kotlin.jvm.internal.p.b((Object) item9, (Object) item10);
                if (!flag10) {
                    Boolean item11 = Boolean.FALSE;
                    boolean flag11 = kotlin.jvm.internal.p.b((Object) item9, (Object) item11);
                    if (!flag11) {
                        boolean flag12 = this.b();
                        if (!flag12) {
                            o0.a item12 = this.d;
                            boolean flag13 = item12.a(value);
                            return (flag13 ^ true);
                        }
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return false;
        }
        Boolean item13 = ((z1.m) item).c();
        Boolean item14 = Boolean.FALSE;
        boolean flag14 = kotlin.jvm.internal.p.b((Object) item13, (Object) item14);
        if (!flag14) {
            if (!flag2) {
                Boolean item15 = ((z1.m) item).b();
                Boolean item16 = Boolean.TRUE;
                boolean flag15 = kotlin.jvm.internal.p.b((Object) item15, (Object) item16);
                if (!flag15) {
                    Boolean item17 = Boolean.FALSE;
                    boolean flag16 = kotlin.jvm.internal.p.b((Object) item15, (Object) item17);
                    if (!flag16) {
                        boolean flag17 = this.b();
                        if (!flag17) {
                            o0.a item18 = this.d;
                            boolean flag18 = item18.a(value);
                            return (flag18 ^ true);
                        }
                        return true;
                    }
                    return false;
                }
                return true;
            }
            Boolean item19 = ((z1.m) item).a();
            Boolean item20 = Boolean.FALSE;
            boolean flag19 = kotlin.jvm.internal.p.b((Object) item19, (Object) item20);
            if (!flag19) {
                Boolean item21 = ((z1.m) item).b();
                Boolean item22 = Boolean.TRUE;
                boolean flag20 = kotlin.jvm.internal.p.b((Object) item21, (Object) item22);
                if (!flag20) {
                    Boolean item23 = Boolean.FALSE;
                    boolean flag21 = kotlin.jvm.internal.p.b((Object) item21, (Object) item23);
                    if (!flag21) {
                        boolean flag22 = this.b();
                        if (!flag22) {
                            o0.a item24 = this.d;
                            boolean flag23 = item24.a(value);
                            return (flag23 ^ true);
                        }
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final void e(java.util.Map list) {
        kotlin.jvm.internal.p.g((Object) list, "list");
        this.b = list;
    }

    public boolean equals(Object object) {
        if (this != object) {
            if (object == null) {
                Class type = J.h.class;
                boolean flag = kotlin.jvm.internal.p.b((Object) type, (Object) null);
                if (flag) {
                    kotlin.jvm.internal.p.e(object, "null cannot be cast to non-null type com.adguard.android.management.https.HttpsFilteringChecker");
                    J.h item = (J.h) object;
                    J.l item2 = this.a;
                    boolean flag2 = this.a(item2);
                    if (!flag2) {
                        J.l item3 = this.a;
                        J.l item4 = item.a;
                        boolean flag3 = kotlin.jvm.internal.p.b((Object) item3, (Object) item4);
                        if (flag3) {
                            java.util.Map map = this.b;
                            java.util.Map map2 = item.b;
                            boolean flag4 = kotlin.jvm.internal.p.b((Object) map, (Object) map2);
                            if (flag4) {
                                java.util.List list = this.c;
                                java.util.List list2 = item.c;
                                boolean flag5 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                                if (flag5) {
                                    return true;
                                }
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }
                    J.l item5 = item.a;
                    boolean flag6 = this.a(item5);
                    if (!flag6) {
                        J.l item6 = this.a;
                        J.l item7 = item.a;
                        boolean flag7 = kotlin.jvm.internal.p.b((Object) item6, (Object) item7);
                        if (flag7) {
                            java.util.Map map3 = this.b;
                            java.util.Map map4 = item.b;
                            boolean flag8 = kotlin.jvm.internal.p.b((Object) map3, (Object) map4);
                            if (flag8) {
                                java.util.List list3 = this.c;
                                java.util.List list4 = item.c;
                                boolean flag9 = kotlin.jvm.internal.p.b((Object) list3, (Object) list4);
                                if (flag9) {
                                    return true;
                                }
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }
                    return true;
                }
                return false;
            }
            Class type2 = object.getClass();
            Class type3 = J.h.class;
            boolean flag10 = kotlin.jvm.internal.p.b((Object) type3, (Object) type2);
            if (flag10) {
                kotlin.jvm.internal.p.e(object, "null cannot be cast to non-null type com.adguard.android.management.https.HttpsFilteringChecker");
                J.h item8 = (J.h) object;
                J.l item9 = this.a;
                boolean flag11 = this.a(item9);
                if (!flag11) {
                    J.l item10 = this.a;
                    J.l item11 = item8.a;
                    boolean flag12 = kotlin.jvm.internal.p.b((Object) item10, (Object) item11);
                    if (flag12) {
                        java.util.Map map5 = this.b;
                        java.util.Map map6 = item8.b;
                        boolean flag13 = kotlin.jvm.internal.p.b((Object) map5, (Object) map6);
                        if (flag13) {
                            java.util.List list5 = this.c;
                            java.util.List list6 = item8.c;
                            boolean flag14 = kotlin.jvm.internal.p.b((Object) list5, (Object) list6);
                            if (flag14) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                J.l item12 = item8.a;
                boolean flag15 = this.a(item12);
                if (!flag15) {
                    J.l item13 = this.a;
                    J.l item14 = item8.a;
                    boolean flag16 = kotlin.jvm.internal.p.b((Object) item13, (Object) item14);
                    if (flag16) {
                        java.util.Map map7 = this.b;
                        java.util.Map map8 = item8.b;
                        boolean flag17 = kotlin.jvm.internal.p.b((Object) map7, (Object) map8);
                        if (flag17) {
                            java.util.List list7 = this.c;
                            java.util.List list8 = item8.c;
                            boolean flag18 = kotlin.jvm.internal.p.b((Object) list7, (Object) list8);
                            if (flag18) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        J.l item = this.a;
        boolean flag = this.a(item);
        if (!flag) {
            J.l item2 = this.a;
            int value = item2.hashCode();
            int value2 = (value * 31);
            java.util.Map map = this.b;
            int value3 = map.hashCode();
            int value4 = (value2 + value3);
            int value5 = (value4 * 31);
            java.util.List list = this.c;
            int value6 = list.hashCode();
            return (value5 + value6);
        }
        return 0;
    }
}
