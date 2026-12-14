package L1;

/** Filter_N93_3707ec4543.kt */
public final class q implements X3.b {
    public static final L1.q$a r;
    public int e;
    public int i;
    public String j;
    public String k;
    public String l;
    public L1.k m;
    public String n;
    public String o;
    public java.util.List p;
    public java.util.Date q;

    static {
        L1.q$a item = new L1.q$a((kotlin.jvm.internal.h) null);
        r = item;
    }

    public q(int value, int value2, String name, String text, String version, L1.k item, String text2, String homepage, java.util.List list, java.util.Date date) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) version, "version");
        kotlin.jvm.internal.p.g((Object) homepage, "homepage");
        this.e = value;
        this.i = value2;
        this.j = name;
        this.k = text;
        this.l = version;
        this.m = item;
        this.n = text2;
        this.o = homepage;
        this.p = list;
        this.q = date;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof L1.q;
            if (flag) {
                L1.q item = (L1.q) object;
                int value = this.e;
                int value2 = item.e;
                if (value == value2) {
                    int value3 = this.i;
                    int value4 = item.i;
                    if (value3 == value4) {
                        String text = this.j;
                        String text2 = item.j;
                        boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                        if (flag2) {
                            String text3 = this.k;
                            String text4 = item.k;
                            boolean flag3 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
                            if (flag3) {
                                String text5 = this.l;
                                String text6 = item.l;
                                boolean flag4 = kotlin.jvm.internal.p.b((Object) text5, (Object) text6);
                                if (flag4) {
                                    L1.k item2 = this.m;
                                    L1.k item3 = item.m;
                                    if (item2 == item3) {
                                        String text7 = this.n;
                                        String text8 = item.n;
                                        boolean flag5 = kotlin.jvm.internal.p.b((Object) text7, (Object) text8);
                                        if (flag5) {
                                            String text9 = this.o;
                                            String text10 = item.o;
                                            boolean flag6 = kotlin.jvm.internal.p.b((Object) text9, (Object) text10);
                                            if (flag6) {
                                                java.util.List list = this.p;
                                                java.util.List list2 = item.p;
                                                boolean flag7 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                                                if (flag7) {
                                                    java.util.Date date = this.q;
                                                    java.util.Date date2 = item.q;
                                                    boolean flag8 = kotlin.jvm.internal.p.b((Object) date, (Object) date2);
                                                    if (flag8) {
                                                        return true;
                                                    }
                                                    return false;
                                                }
                                                return false;
                                            }
                                            return false;
                                        }
                                        return false;
                                    }
                                    return false;
                                }
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int value = this.e;
        int value2 = Integer.hashCode(value);
        int value3 = (value2 * 31);
        int value4 = this.i;
        int value5 = Integer.hashCode(value4);
        int value6 = (value3 + value5);
        int value7 = (value6 * 31);
        String text = this.j;
        int value8 = text.hashCode();
        int value9 = (value7 + value8);
        int value10 = (value9 * 31);
        String text2 = this.k;
        if (text2 != null) {
            int value11 = text2.hashCode();
            int value12 = (value10 + value11);
            int value13 = (value12 * 31);
            String text3 = this.l;
            int value14 = text3.hashCode();
            int value15 = (value13 + value14);
            int value16 = (value15 * 31);
            L1.k item = this.m;
            if (item != null) {
                int value17 = item.hashCode();
                int value18 = (value16 + value17);
                int value19 = (value18 * 31);
                String text4 = this.n;
                if (text4 != null) {
                    int value20 = text4.hashCode();
                    int value21 = (value19 + value20);
                    int value22 = (value21 * 31);
                    String text5 = this.o;
                    int value23 = text5.hashCode();
                    int value24 = (value22 + value23);
                    int value25 = (value24 * 31);
                    java.util.List list = this.p;
                    if (list != null) {
                        int value26 = list.hashCode();
                        int value27 = (value25 + value26);
                        int value28 = (value27 * 31);
                        java.util.Date date = this.q;
                        if (date != null) {
                            int value29 = date.hashCode();
                            return (value28 + value29);
                        }
                        return (value28 + 0);
                    }
                    int value30 = (value25 + 0);
                    int value31 = (value30 * 31);
                    java.util.Date date2 = this.q;
                    if (date2 != null) {
                        int value32 = date2.hashCode();
                        return (value31 + value32);
                    }
                    return (value31 + 0);
                }
                int value33 = (value19 + 0);
                int value34 = (value33 * 31);
                String text6 = this.o;
                int value35 = text6.hashCode();
                int value36 = (value34 + value35);
                int value37 = (value36 * 31);
                java.util.List list2 = this.p;
                if (list2 != null) {
                    int value38 = list2.hashCode();
                    int value39 = (value37 + value38);
                    int value40 = (value39 * 31);
                    java.util.Date date3 = this.q;
                    if (date3 != null) {
                        int value41 = date3.hashCode();
                        return (value40 + value41);
                    }
                    return (value40 + 0);
                }
                int value42 = (value37 + 0);
                int value43 = (value42 * 31);
                java.util.Date date4 = this.q;
                if (date4 != null) {
                    int value44 = date4.hashCode();
                    return (value43 + value44);
                }
                return (value43 + 0);
            }
            int value45 = (value16 + 0);
            int value46 = (value45 * 31);
            String text7 = this.n;
            if (text7 != null) {
                int value47 = text7.hashCode();
                int value48 = (value46 + value47);
                int value49 = (value48 * 31);
                String text8 = this.o;
                int value50 = text8.hashCode();
                int value51 = (value49 + value50);
                int value52 = (value51 * 31);
                java.util.List list3 = this.p;
                if (list3 != null) {
                    int value53 = list3.hashCode();
                    int value54 = (value52 + value53);
                    int value55 = (value54 * 31);
                    java.util.Date date5 = this.q;
                    if (date5 != null) {
                        int value56 = date5.hashCode();
                        return (value55 + value56);
                    }
                    return (value55 + 0);
                }
                int value57 = (value52 + 0);
                int value58 = (value57 * 31);
                java.util.Date date6 = this.q;
                if (date6 != null) {
                    int value59 = date6.hashCode();
                    return (value58 + value59);
                }
                return (value58 + 0);
            }
            int value60 = (value46 + 0);
            int value61 = (value60 * 31);
            String text9 = this.o;
            int value62 = text9.hashCode();
            int value63 = (value61 + value62);
            int value64 = (value63 * 31);
            java.util.List list4 = this.p;
            if (list4 != null) {
                int value65 = list4.hashCode();
                int value66 = (value64 + value65);
                int value67 = (value66 * 31);
                java.util.Date date7 = this.q;
                if (date7 != null) {
                    int value68 = date7.hashCode();
                    return (value67 + value68);
                }
                return (value67 + 0);
            }
            int value69 = (value64 + 0);
            int value70 = (value69 * 31);
            java.util.Date date8 = this.q;
            if (date8 != null) {
                int value71 = date8.hashCode();
                return (value70 + value71);
            }
            return (value70 + 0);
        }
        int value72 = (value10 + 0);
        int value73 = (value72 * 31);
        String text10 = this.l;
        int value74 = text10.hashCode();
        int value75 = (value73 + value74);
        int value76 = (value75 * 31);
        L1.k item2 = this.m;
        if (item2 != null) {
            int value77 = item2.hashCode();
            int value78 = (value76 + value77);
            int value79 = (value78 * 31);
            String text11 = this.n;
            if (text11 != null) {
                int value80 = text11.hashCode();
                int value81 = (value79 + value80);
                int value82 = (value81 * 31);
                String text12 = this.o;
                int value83 = text12.hashCode();
                int value84 = (value82 + value83);
                int value85 = (value84 * 31);
                java.util.List list5 = this.p;
                if (list5 != null) {
                    int value86 = list5.hashCode();
                    int value87 = (value85 + value86);
                    int value88 = (value87 * 31);
                    java.util.Date date9 = this.q;
                    if (date9 != null) {
                        int value89 = date9.hashCode();
                        return (value88 + value89);
                    }
                    return (value88 + 0);
                }
                int value90 = (value85 + 0);
                int value91 = (value90 * 31);
                java.util.Date date10 = this.q;
                if (date10 != null) {
                    int value92 = date10.hashCode();
                    return (value91 + value92);
                }
                return (value91 + 0);
            }
            int value93 = (value79 + 0);
            int value94 = (value93 * 31);
            String text13 = this.o;
            int value95 = text13.hashCode();
            int value96 = (value94 + value95);
            int value97 = (value96 * 31);
            java.util.List list6 = this.p;
            if (list6 != null) {
                int value98 = list6.hashCode();
                int value99 = (value97 + value98);
                int value100 = (value99 * 31);
                java.util.Date date11 = this.q;
                if (date11 != null) {
                    int value101 = date11.hashCode();
                    return (value100 + value101);
                }
                return (value100 + 0);
            }
            int value102 = (value97 + 0);
            int value103 = (value102 * 31);
            java.util.Date date12 = this.q;
            if (date12 != null) {
                int value104 = date12.hashCode();
                return (value103 + value104);
            }
            return (value103 + 0);
        }
        int value105 = (value76 + 0);
        int value106 = (value105 * 31);
        String text14 = this.n;
        if (text14 != null) {
            int value107 = text14.hashCode();
            int value108 = (value106 + value107);
            int value109 = (value108 * 31);
            String text15 = this.o;
            int value110 = text15.hashCode();
            int value111 = (value109 + value110);
            int value112 = (value111 * 31);
            java.util.List list7 = this.p;
            if (list7 != null) {
                int value113 = list7.hashCode();
                int value114 = (value112 + value113);
                int value115 = (value114 * 31);
                java.util.Date date13 = this.q;
                if (date13 != null) {
                    int value116 = date13.hashCode();
                    return (value115 + value116);
                }
                return (value115 + 0);
            }
            int value117 = (value112 + 0);
            int value118 = (value117 * 31);
            java.util.Date date14 = this.q;
            if (date14 != null) {
                int value119 = date14.hashCode();
                return (value118 + value119);
            }
            return (value118 + 0);
        }
        int value120 = (value106 + 0);
        int value121 = (value120 * 31);
        String text16 = this.o;
        int value122 = text16.hashCode();
        int value123 = (value121 + value122);
        int value124 = (value123 * 31);
        java.util.List list8 = this.p;
        if (list8 != null) {
            int value125 = list8.hashCode();
            int value126 = (value124 + value125);
            int value127 = (value126 * 31);
            java.util.Date date15 = this.q;
            if (date15 != null) {
                int value128 = date15.hashCode();
                return (value127 + value128);
            }
            return (value127 + 0);
        }
        int value129 = (value124 + 0);
        int value130 = (value129 * 31);
        java.util.Date date16 = this.q;
        if (date16 != null) {
            int value131 = date16.hashCode();
            return (value130 + value131);
        }
        return (value130 + 0);
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        int value = this.e;
        Integer integer = Integer.valueOf(value);
        view.j("id", integer);
        int value2 = this.i;
        Integer integer2 = Integer.valueOf(value2);
        view.j("displayOrder", integer2);
        String text = this.j;
        view.e("name", text);
        String text2 = this.k;
        view.e("description", text2);
        String text3 = this.l;
        view.e("version", text3);
        String text4 = this.n;
        view.e("subscriptionUrl", text4);
        String text5 = this.o;
        view.e("homepage", text5);
        L1.k item = this.m;
        if (item == null) {
            java.util.List list = this.p;
            if (list == null) {
                java.util.Date date = this.q;
                if (date == null) {
                    return;
                }
                long value3 = date.getTime();
                Long item2 = Long.valueOf(value3);
                view.f("lastTimeDownloaded", item2);
                return;
            }
            view.p("tags", (Iterable) list);
            java.util.Date date2 = this.q;
            if (date2 == null) {
                return;
            }
            long value4 = date2.getTime();
            Long item3 = Long.valueOf(value4);
            view.f("lastTimeDownloaded", item3);
            return;
        }
        String text6 = item.toJsonString();
        view.e("group", text6);
        java.util.List list2 = this.p;
        if (list2 == null) {
            java.util.Date date3 = this.q;
            if (date3 == null) {
                return;
            }
            long value5 = date3.getTime();
            Long item4 = Long.valueOf(value5);
            view.f("lastTimeDownloaded", item4);
            return;
        }
        view.p("tags", (Iterable) list2);
        java.util.Date date4 = this.q;
        if (date4 == null) {
            return;
        }
        long value6 = date4.getTime();
        Long item5 = Long.valueOf(value6);
        view.f("lastTimeDownloaded", item5);
    }

    public String toString() {
        int value = this.e;
        int value2 = this.i;
        String text = this.j;
        String text2 = this.k;
        String text3 = this.l;
        L1.k item = this.m;
        String text4 = this.n;
        String text5 = this.o;
        java.util.List list = this.p;
        java.util.Date date = this.q;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Filter_N93_3707ec4543(id=");
        stringBuilder.append(value);
        stringBuilder.append(", displayOrder=");
        stringBuilder.append(value2);
        stringBuilder.append(", name=");
        stringBuilder.append(text);
        stringBuilder.append(", description=");
        stringBuilder.append(text2);
        stringBuilder.append(", version=");
        stringBuilder.append(text3);
        stringBuilder.append(", group=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", subscriptionUrl=");
        stringBuilder.append(text4);
        stringBuilder.append(", homepage=");
        stringBuilder.append(text5);
        stringBuilder.append(", tags=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", lastTimeDownloaded=");
        stringBuilder.append((Object) date);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
