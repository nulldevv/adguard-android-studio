package I2;

/** FilterDetailsViewModel.kt */
public final class x$a {
    public final p1.d a;
    public final Integer b;
    public final q1.a c;
    public final java.util.Map d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final X4.a j;

    public x$a(p1.d item, Integer integer, q1.a item2, java.util.Map tags, boolean flag, boolean flag2, boolean flag3, boolean flag4, boolean flag5, X4.a colorStrategy) {
        kotlin.jvm.internal.p.g((Object) tags, "tags");
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        this.a = item;
        this.b = integer;
        this.c = item2;
        this.d = tags;
        this.e = flag;
        this.f = flag2;
        this.g = flag3;
        this.h = flag4;
        this.i = flag5;
        this.j = colorStrategy;
    }

    public final boolean a() {
        return this.f;
    }

    public final boolean b() {
        return this.h;
    }

    public final X4.a c() {
        return this.j;
    }

    public final q1.a d() {
        return this.c;
    }

    public final Integer e() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.x$a;
            if (flag) {
                I2.x$a item = (I2.x$a) object;
                p1.d item2 = this.a;
                p1.d item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                if (flag2) {
                    Integer integer = this.b;
                    Integer integer2 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) integer, (Object) integer2);
                    if (flag3) {
                        q1.a item4 = this.c;
                        q1.a item5 = item.c;
                        boolean flag4 = kotlin.jvm.internal.p.b((Object) item4, (Object) item5);
                        if (flag4) {
                            java.util.Map map = this.d;
                            java.util.Map map2 = item.d;
                            boolean flag5 = kotlin.jvm.internal.p.b((Object) map, (Object) map2);
                            if (flag5) {
                                boolean flag6 = this.e;
                                boolean flag7 = item.e;
                                if (flag6 == flag7) {
                                    boolean flag8 = this.f;
                                    boolean flag9 = item.f;
                                    if (flag8 == flag9) {
                                        boolean flag10 = this.g;
                                        boolean flag11 = item.g;
                                        if (flag10 == flag11) {
                                            boolean flag12 = this.h;
                                            boolean flag13 = item.h;
                                            if (flag12 == flag13) {
                                                boolean flag14 = this.i;
                                                boolean flag15 = item.i;
                                                if (flag14 == flag15) {
                                                    X4.a item6 = this.j;
                                                    X4.a item7 = item.j;
                                                    if (item6 == item7) {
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

    public final p1.d f() {
        return this.a;
    }

    public final boolean g() {
        return this.e;
    }

    public final boolean h() {
        return this.g;
    }

    public int hashCode() {
        p1.d item = this.a;
        if (item != null) {
            int value = item.hashCode();
            int value2 = (value * 31);
            Integer integer = this.b;
            if (integer != null) {
                int value3 = integer.hashCode();
                int value4 = (value2 + value3);
                int value5 = (value4 * 31);
                q1.a item2 = this.c;
                if (item2 != null) {
                    int value6 = item2.hashCode();
                    int value7 = (value5 + value6);
                    int value8 = (value7 * 31);
                    java.util.Map map = this.d;
                    int value9 = map.hashCode();
                    int value10 = (value8 + value9);
                    int value11 = (value10 * 31);
                    boolean flag = this.e;
                    int value12 = Boolean.hashCode(flag);
                    int value13 = (value11 + value12);
                    int value14 = (value13 * 31);
                    boolean flag2 = this.f;
                    int value15 = Boolean.hashCode(flag2);
                    int value16 = (value14 + value15);
                    int value17 = (value16 * 31);
                    boolean flag3 = this.g;
                    int value18 = Boolean.hashCode(flag3);
                    int value19 = (value17 + value18);
                    int value20 = (value19 * 31);
                    boolean flag4 = this.h;
                    int value21 = Boolean.hashCode(flag4);
                    int value22 = (value20 + value21);
                    int value23 = (value22 * 31);
                    boolean flag5 = this.i;
                    int value24 = Boolean.hashCode(flag5);
                    int value25 = (value23 + value24);
                    int value26 = (value25 * 31);
                    X4.a item3 = this.j;
                    int value27 = item3.hashCode();
                    return (value26 + value27);
                }
                int value28 = (value5 + 0);
                int value29 = (value28 * 31);
                java.util.Map map2 = this.d;
                int value30 = map2.hashCode();
                int value31 = (value29 + value30);
                int value32 = (value31 * 31);
                boolean flag6 = this.e;
                int value33 = Boolean.hashCode(flag6);
                int value34 = (value32 + value33);
                int value35 = (value34 * 31);
                boolean flag7 = this.f;
                int value36 = Boolean.hashCode(flag7);
                int value37 = (value35 + value36);
                int value38 = (value37 * 31);
                boolean flag8 = this.g;
                int value39 = Boolean.hashCode(flag8);
                int value40 = (value38 + value39);
                int value41 = (value40 * 31);
                boolean flag9 = this.h;
                int value42 = Boolean.hashCode(flag9);
                int value43 = (value41 + value42);
                int value44 = (value43 * 31);
                boolean flag10 = this.i;
                int value45 = Boolean.hashCode(flag10);
                int value46 = (value44 + value45);
                int value47 = (value46 * 31);
                X4.a item4 = this.j;
                int value48 = item4.hashCode();
                return (value47 + value48);
            }
            int value49 = (value2 + 0);
            int value50 = (value49 * 31);
            q1.a item5 = this.c;
            if (item5 != null) {
                int value51 = item5.hashCode();
                int value52 = (value50 + value51);
                int value53 = (value52 * 31);
                java.util.Map map3 = this.d;
                int value54 = map3.hashCode();
                int value55 = (value53 + value54);
                int value56 = (value55 * 31);
                boolean flag11 = this.e;
                int value57 = Boolean.hashCode(flag11);
                int value58 = (value56 + value57);
                int value59 = (value58 * 31);
                boolean flag12 = this.f;
                int value60 = Boolean.hashCode(flag12);
                int value61 = (value59 + value60);
                int value62 = (value61 * 31);
                boolean flag13 = this.g;
                int value63 = Boolean.hashCode(flag13);
                int value64 = (value62 + value63);
                int value65 = (value64 * 31);
                boolean flag14 = this.h;
                int value66 = Boolean.hashCode(flag14);
                int value67 = (value65 + value66);
                int value68 = (value67 * 31);
                boolean flag15 = this.i;
                int value69 = Boolean.hashCode(flag15);
                int value70 = (value68 + value69);
                int value71 = (value70 * 31);
                X4.a item6 = this.j;
                int value72 = item6.hashCode();
                return (value71 + value72);
            }
            int value73 = (value50 + 0);
            int value74 = (value73 * 31);
            java.util.Map map4 = this.d;
            int value75 = map4.hashCode();
            int value76 = (value74 + value75);
            int value77 = (value76 * 31);
            boolean flag16 = this.e;
            int value78 = Boolean.hashCode(flag16);
            int value79 = (value77 + value78);
            int value80 = (value79 * 31);
            boolean flag17 = this.f;
            int value81 = Boolean.hashCode(flag17);
            int value82 = (value80 + value81);
            int value83 = (value82 * 31);
            boolean flag18 = this.g;
            int value84 = Boolean.hashCode(flag18);
            int value85 = (value83 + value84);
            int value86 = (value85 * 31);
            boolean flag19 = this.h;
            int value87 = Boolean.hashCode(flag19);
            int value88 = (value86 + value87);
            int value89 = (value88 * 31);
            boolean flag20 = this.i;
            int value90 = Boolean.hashCode(flag20);
            int value91 = (value89 + value90);
            int value92 = (value91 * 31);
            X4.a item7 = this.j;
            int value93 = item7.hashCode();
            return (value92 + value93);
        }
        int value94 = (0 * 31);
        Integer integer2 = this.b;
        if (integer2 != null) {
            int value95 = integer2.hashCode();
            int value96 = (value94 + value95);
            int value97 = (value96 * 31);
            q1.a item8 = this.c;
            if (item8 != null) {
                int value98 = item8.hashCode();
                int value99 = (value97 + value98);
                int value100 = (value99 * 31);
                java.util.Map map5 = this.d;
                int value101 = map5.hashCode();
                int value102 = (value100 + value101);
                int value103 = (value102 * 31);
                boolean flag21 = this.e;
                int value104 = Boolean.hashCode(flag21);
                int value105 = (value103 + value104);
                int value106 = (value105 * 31);
                boolean flag22 = this.f;
                int value107 = Boolean.hashCode(flag22);
                int value108 = (value106 + value107);
                int value109 = (value108 * 31);
                boolean flag23 = this.g;
                int value110 = Boolean.hashCode(flag23);
                int value111 = (value109 + value110);
                int value112 = (value111 * 31);
                boolean flag24 = this.h;
                int value113 = Boolean.hashCode(flag24);
                int value114 = (value112 + value113);
                int value115 = (value114 * 31);
                boolean flag25 = this.i;
                int value116 = Boolean.hashCode(flag25);
                int value117 = (value115 + value116);
                int value118 = (value117 * 31);
                X4.a item9 = this.j;
                int value119 = item9.hashCode();
                return (value118 + value119);
            }
            int value120 = (value97 + 0);
            int value121 = (value120 * 31);
            java.util.Map map6 = this.d;
            int value122 = map6.hashCode();
            int value123 = (value121 + value122);
            int value124 = (value123 * 31);
            boolean flag26 = this.e;
            int value125 = Boolean.hashCode(flag26);
            int value126 = (value124 + value125);
            int value127 = (value126 * 31);
            boolean flag27 = this.f;
            int value128 = Boolean.hashCode(flag27);
            int value129 = (value127 + value128);
            int value130 = (value129 * 31);
            boolean flag28 = this.g;
            int value131 = Boolean.hashCode(flag28);
            int value132 = (value130 + value131);
            int value133 = (value132 * 31);
            boolean flag29 = this.h;
            int value134 = Boolean.hashCode(flag29);
            int value135 = (value133 + value134);
            int value136 = (value135 * 31);
            boolean flag30 = this.i;
            int value137 = Boolean.hashCode(flag30);
            int value138 = (value136 + value137);
            int value139 = (value138 * 31);
            X4.a item10 = this.j;
            int value140 = item10.hashCode();
            return (value139 + value140);
        }
        int value141 = (value94 + 0);
        int value142 = (value141 * 31);
        q1.a item11 = this.c;
        if (item11 != null) {
            int value143 = item11.hashCode();
            int value144 = (value142 + value143);
            int value145 = (value144 * 31);
            java.util.Map map7 = this.d;
            int value146 = map7.hashCode();
            int value147 = (value145 + value146);
            int value148 = (value147 * 31);
            boolean flag31 = this.e;
            int value149 = Boolean.hashCode(flag31);
            int value150 = (value148 + value149);
            int value151 = (value150 * 31);
            boolean flag32 = this.f;
            int value152 = Boolean.hashCode(flag32);
            int value153 = (value151 + value152);
            int value154 = (value153 * 31);
            boolean flag33 = this.g;
            int value155 = Boolean.hashCode(flag33);
            int value156 = (value154 + value155);
            int value157 = (value156 * 31);
            boolean flag34 = this.h;
            int value158 = Boolean.hashCode(flag34);
            int value159 = (value157 + value158);
            int value160 = (value159 * 31);
            boolean flag35 = this.i;
            int value161 = Boolean.hashCode(flag35);
            int value162 = (value160 + value161);
            int value163 = (value162 * 31);
            X4.a item12 = this.j;
            int value164 = item12.hashCode();
            return (value163 + value164);
        }
        int value165 = (value142 + 0);
        int value166 = (value165 * 31);
        java.util.Map map8 = this.d;
        int value167 = map8.hashCode();
        int value168 = (value166 + value167);
        int value169 = (value168 * 31);
        boolean flag36 = this.e;
        int value170 = Boolean.hashCode(flag36);
        int value171 = (value169 + value170);
        int value172 = (value171 * 31);
        boolean flag37 = this.f;
        int value173 = Boolean.hashCode(flag37);
        int value174 = (value172 + value173);
        int value175 = (value174 * 31);
        boolean flag38 = this.g;
        int value176 = Boolean.hashCode(flag38);
        int value177 = (value175 + value176);
        int value178 = (value177 * 31);
        boolean flag39 = this.h;
        int value179 = Boolean.hashCode(flag39);
        int value180 = (value178 + value179);
        int value181 = (value180 * 31);
        boolean flag40 = this.i;
        int value182 = Boolean.hashCode(flag40);
        int value183 = (value181 + value182);
        int value184 = (value183 * 31);
        X4.a item13 = this.j;
        int value185 = item13.hashCode();
        return (value184 + value185);
    }

    public final java.util.Map i() {
        return this.d;
    }

    public final boolean j() {
        return this.i;
    }

    public String toString() {
        p1.d item = this.a;
        Integer integer = this.b;
        q1.a item2 = this.c;
        java.util.Map map = this.d;
        boolean flag = this.e;
        boolean flag2 = this.f;
        boolean flag3 = this.g;
        boolean flag4 = this.h;
        boolean flag5 = this.i;
        X4.a item3 = this.j;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Configuration(filterWithMeta=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", filterRulesCount=");
        stringBuilder.append((Object) integer);
        stringBuilder.append(", filterLocalization=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(", tags=");
        stringBuilder.append((Object) map);
        stringBuilder.append(", fullFunctionalityAvailable=");
        stringBuilder.append(flag);
        stringBuilder.append(", adBlockingEnabled=");
        stringBuilder.append(flag2);
        stringBuilder.append(", languageSpecificAdBlockingEnabled=");
        stringBuilder.append(flag3);
        stringBuilder.append(", annoyancesBlockingEnabled=");
        stringBuilder.append(flag4);
        stringBuilder.append(", trackingProtectionEnabled=");
        stringBuilder.append(flag5);
        stringBuilder.append(", colorStrategy=");
        stringBuilder.append((Object) item3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
