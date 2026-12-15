package com.google.android.material.color.utilities;

public final class MaterialDynamicColors {
    private static final double CONTAINER_ACCENT_TONE_DELTA = 15.0;
    public static final DynamicColor background = DynamicColor.fromPalette(new G0(), new C1());
    public static final DynamicColor controlActivated = DynamicColor.fromPalette(new Y0(), new Z0(), null);
    public static final DynamicColor controlHighlight = new DynamicColor(new d1(), new e1(), new f1(), new g1(), null, new h1(), new j1(), null);
    public static final DynamicColor controlNormal = DynamicColor.fromPalette(new a1(), new b1());
    public static final DynamicColor error = DynamicColor.fromPalette(new k0(), new l0(), new o0(), new p0());
    public static final DynamicColor errorContainer = DynamicColor.fromPalette(new e0(), new f0(), new g0());
    public static final DynamicColor onBackground = DynamicColor.fromPalette(new O1(), new a2(), new m2());
    public static final DynamicColor onError = DynamicColor.fromPalette(new q0(), new r0(), new s0());
    public static final DynamicColor onErrorContainer = DynamicColor.fromPalette(new h0(), new i0(), new j0());
    public static final DynamicColor onPrimary = DynamicColor.fromPalette(new u(), new v(), new w());
    public static final DynamicColor onPrimaryContainer = DynamicColor.fromPalette(new e2(), new g2(), new h2(), null);
    public static final DynamicColor onPrimaryFixed = DynamicColor.fromPalette(new c1(), new n1(), new y1());
    public static final DynamicColor onPrimaryFixedVariant = DynamicColor.fromPalette(new J1(), new U1(), new f2());
    public static final DynamicColor onSecondary = DynamicColor.fromPalette(new J(), new K(), new L());
    public static final DynamicColor onSecondaryContainer = DynamicColor.fromPalette(new A(), new C(), new D());
    public static final DynamicColor onSecondaryFixed = DynamicColor.fromPalette(new C0(), new D0(), new E0());
    public static final DynamicColor onSecondaryFixedVariant = DynamicColor.fromPalette(new F0(), new H0(), new I0());
    public static final DynamicColor onSurface = DynamicColor.fromPalette(new G1(), new H1(), new I1());
    public static final DynamicColor onSurfaceInverse = DynamicColor.fromPalette(new K1(), new L1(), new M1());
    public static final DynamicColor onSurfaceVariant = DynamicColor.fromPalette(new Q1(), new R1(), new S1());
    public static final DynamicColor onTertiary = DynamicColor.fromPalette(new Z(), new c0(), new d0());
    public static final DynamicColor onTertiaryContainer = DynamicColor.fromPalette(new S(), new T(), new U());
    public static final DynamicColor onTertiaryFixed = DynamicColor.fromPalette(new Q0(), new S0(), new T0());
    public static final DynamicColor onTertiaryFixedVariant = DynamicColor.fromPalette(new U0(), new V0(), new X0());
    public static final DynamicColor outline = DynamicColor.fromPalette(new T1(), new V1(), new W1());
    public static final DynamicColor outlineVariant = DynamicColor.fromPalette(new X1(), new Y1(), new Z1());
    public static final DynamicColor primary = DynamicColor.fromPalette(new i2(), new j2(), new k2(), new l2());
    public static final DynamicColor primaryContainer = DynamicColor.fromPalette(new b2(), new c2(), new d2());
    public static final DynamicColor primaryFixed = DynamicColor.fromPalette(new t0(), new u0(), new v0());
    public static final DynamicColor primaryFixedDarker = DynamicColor.fromPalette(new w0(), new y0(), new R0());
    public static final DynamicColor primaryInverse = DynamicColor.fromPalette(new n2(), new o2(), new p2());
    public static final DynamicColor secondary = DynamicColor.fromPalette(new F(), new G(), new H(), new I());
    public static final DynamicColor secondaryContainer = DynamicColor.fromPalette(new x(), new y(), new z());
    public static final DynamicColor secondaryFixed = DynamicColor.fromPalette(new q2(), new E(), new P());
    public static final DynamicColor secondaryFixedDarker = DynamicColor.fromPalette(new m0(), new x0(), new B0());
    public static final DynamicColor surface = DynamicColor.fromPalette(new B(), new N());
    public static final DynamicColor surfaceAdd1 = DynamicColor.fromPalette(new B1(), new D1());
    public static final DynamicColor surfaceAdd2 = DynamicColor.fromPalette(new E1(), new F1());
    public static final DynamicColor surfaceBright = DynamicColor.fromPalette(new z0(), new b0());
    public static final DynamicColor surfaceContainer = DynamicColor.fromPalette(new z1(), new A1());
    public static final DynamicColor surfaceDim = DynamicColor.fromPalette(new K0(), new W0());
    public static final DynamicColor surfaceInverse = DynamicColor.fromPalette(new a0(), new n0());
    public static final DynamicColor surfaceSub1 = DynamicColor.fromPalette(new w1(), new x1());
    public static final DynamicColor surfaceSub2 = DynamicColor.fromPalette(new i1(), new u1());
    public static final DynamicColor surfaceVariant = DynamicColor.fromPalette(new N1(), new P1());
    public static final DynamicColor tertiary = DynamicColor.fromPalette(new V(), new W(), new X(), new Y());
    public static final DynamicColor tertiaryContainer = DynamicColor.fromPalette(new M(), new O(), new Q());
    public static final DynamicColor tertiaryFixed = DynamicColor.fromPalette(new J0(), new L0(), new M0());
    public static final DynamicColor tertiaryFixedDarker = DynamicColor.fromPalette(new N0(), new O0(), new P0());
    public static final DynamicColor textHintInverse = DynamicColor.fromPalette(new t1(), new v1());
    public static final DynamicColor textPrimaryInverse = DynamicColor.fromPalette(new k1(), new l1());
    public static final DynamicColor textPrimaryInverseDisableOnly = DynamicColor.fromPalette(new p1(), new q1());
    public static final DynamicColor textSecondaryAndTertiaryInverse = DynamicColor.fromPalette(new m1(), new o1());
    public static final DynamicColor textSecondaryAndTertiaryInverseDisabled = DynamicColor.fromPalette(new r1(), new s1());

    private MaterialDynamicColors() {
    }

    public static Double A(DynamicScheme dynamicScheme) {
        return lambda$static$38(dynamicScheme);
    }

    public static TonalPalette A0(DynamicScheme dynamicScheme) {
        return lambda$static$2(dynamicScheme);
    }

    public static Double A1(DynamicScheme dynamicScheme) {
        return lambda$static$41(dynamicScheme);
    }

    public static Double B(DynamicScheme dynamicScheme) {
        return lambda$static$126(dynamicScheme);
    }

    public static TonalPalette B0(DynamicScheme dynamicScheme) {
        return lambda$static$19(dynamicScheme);
    }

    public static Double B1(DynamicScheme dynamicScheme) {
        return lambda$static$67(dynamicScheme);
    }

    public static DynamicColor C(DynamicScheme dynamicScheme) {
        return lambda$static$106(dynamicScheme);
    }

    public static TonalPalette C0(DynamicScheme dynamicScheme) {
        return lambda$static$7(dynamicScheme);
    }

    public static Double C1(DynamicScheme dynamicScheme) {
        return lambda$static$108(dynamicScheme);
    }

    public static TonalPalette D(DynamicScheme dynamicScheme) {
        return lambda$static$95(dynamicScheme);
    }

    public static Double D0(DynamicScheme dynamicScheme) {
        return lambda$static$93(dynamicScheme);
    }

    public static Double D1(DynamicScheme dynamicScheme) {
        return lambda$static$47(dynamicScheme);
    }

    public static DynamicColor E(DynamicScheme dynamicScheme) {
        return lambda$static$25(dynamicScheme);
    }

    public static Double E0(DynamicScheme dynamicScheme) {
        return lambda$static$111(dynamicScheme);
    }

    public static Double E1(DynamicScheme dynamicScheme) {
        return lambda$static$35(dynamicScheme);
    }

    public static DynamicColor F(DynamicScheme dynamicScheme) {
        return lambda$static$103(dynamicScheme);
    }

    public static Double F0(DynamicScheme dynamicScheme) {
        return lambda$static$152(dynamicScheme);
    }

    public static TonalPalette F1(DynamicScheme dynamicScheme) {
        return lambda$static$50(dynamicScheme);
    }

    public static Double G(DynamicScheme dynamicScheme) {
        return lambda$static$140(dynamicScheme);
    }

    public static DynamicColor G0(DynamicScheme dynamicScheme) {
        return lambda$static$64(dynamicScheme);
    }

    public static Double G1(DynamicScheme dynamicScheme) {
        return lambda$static$146(dynamicScheme);
    }

    public static Double H(DynamicScheme dynamicScheme) {
        return lambda$static$96(dynamicScheme);
    }

    public static DynamicColor H0(DynamicScheme dynamicScheme) {
        return lambda$static$115(dynamicScheme);
    }

    public static Double H1(DynamicScheme dynamicScheme) {
        return lambda$static$148(dynamicScheme);
    }

    public static DynamicColor I(DynamicScheme dynamicScheme) {
        return lambda$static$61(dynamicScheme);
    }

    public static TonalPalette I0(DynamicScheme dynamicScheme) {
        return lambda$static$122(dynamicScheme);
    }

    public static Double I1(DynamicScheme dynamicScheme) {
        return lambda$static$60(dynamicScheme);
    }

    public static TonalPalette J(DynamicScheme dynamicScheme) {
        return lambda$static$75(dynamicScheme);
    }

    public static Double J0(DynamicScheme dynamicScheme) {
        return lambda$static$144(dynamicScheme);
    }

    public static TonalPalette J1(DynamicScheme dynamicScheme) {
        return lambda$static$147(dynamicScheme);
    }

    public static TonalPalette K(DynamicScheme dynamicScheme) {
        return lambda$static$133(dynamicScheme);
    }

    public static Double K0(DynamicScheme dynamicScheme) {
        return lambda$static$83(dynamicScheme);
    }

    public static TonalPalette K1(DynamicScheme dynamicScheme) {
        return lambda$static$69(dynamicScheme);
    }

    public static TonalPalette L(DynamicScheme dynamicScheme) {
        return lambda$static$46(dynamicScheme);
    }

    public static Double L0(DynamicScheme dynamicScheme) {
        return lambda$static$105(dynamicScheme);
    }

    public static DynamicColor L1(DynamicScheme dynamicScheme) {
        return lambda$static$33(dynamicScheme);
    }

    public static DynamicColor M(DynamicScheme dynamicScheme) {
        return lambda$static$4(dynamicScheme);
    }

    public static TonalPalette M0(DynamicScheme dynamicScheme) {
        return lambda$static$15(dynamicScheme);
    }

    public static Double M1(DynamicScheme dynamicScheme) {
        return lambda$static$51(dynamicScheme);
    }

    public static TonalPalette N(DynamicScheme dynamicScheme) {
        return lambda$static$98(dynamicScheme);
    }

    public static Double N0(DynamicScheme dynamicScheme) {
        return lambda$static$150(dynamicScheme);
    }

    public static DynamicColor N1(DynamicScheme dynamicScheme) {
        return lambda$static$48(dynamicScheme);
    }

    public static Double O(DynamicScheme dynamicScheme) {
        return lambda$static$102(dynamicScheme);
    }

    public static DynamicColor O0(DynamicScheme dynamicScheme) {
        return lambda$static$130(dynamicScheme);
    }

    public static DynamicColor O1(DynamicScheme dynamicScheme) {
        return lambda$static$77(dynamicScheme);
    }

    public static Double P(DynamicScheme dynamicScheme) {
        return lambda$static$63(dynamicScheme);
    }

    public static DynamicColor P0(DynamicScheme dynamicScheme) {
        return lambda$static$97(dynamicScheme);
    }

    public static TonalPalette P1(DynamicScheme dynamicScheme) {
        return lambda$static$17(dynamicScheme);
    }

    public static DynamicColor Q(DynamicScheme dynamicScheme) {
        return lambda$static$55(dynamicScheme);
    }

    public static Double Q0(DynamicScheme dynamicScheme) {
        return lambda$static$10(dynamicScheme);
    }

    public static TonalPalette Q1(DynamicScheme dynamicScheme) {
        return lambda$static$116(dynamicScheme);
    }

    public static DynamicColor R(DynamicScheme dynamicScheme) {
        return lambda$static$109(dynamicScheme);
    }

    public static Double R0(DynamicScheme dynamicScheme) {
        return lambda$static$73(dynamicScheme);
    }

    public static TonalPalette R1(DynamicScheme dynamicScheme) {
        return lambda$static$34(dynamicScheme);
    }

    public static TonalPalette S(DynamicScheme dynamicScheme) {
        return lambda$static$85(dynamicScheme);
    }

    public static Double S0(DynamicScheme dynamicScheme) {
        return lambda$static$70(dynamicScheme);
    }

    public static DynamicColor S1(DynamicScheme dynamicScheme) {
        return lambda$static$68(dynamicScheme);
    }

    public static TonalPalette T(DynamicScheme dynamicScheme) {
        return lambda$static$62(dynamicScheme);
    }

    public static Double T0(DynamicScheme dynamicScheme) {
        return lambda$static$12(dynamicScheme);
    }

    public static Double T1(DynamicScheme dynamicScheme) {
        return lambda$static$54(dynamicScheme);
    }

    public static Double U(DynamicScheme dynamicScheme) {
        return lambda$static$89(dynamicScheme);
    }

    public static Double U0(DynamicScheme dynamicScheme) {
        return lambda$static$22(dynamicScheme);
    }

    public static TonalPalette U1(DynamicScheme dynamicScheme) {
        return lambda$static$40(dynamicScheme);
    }

    public static Double V(DynamicScheme dynamicScheme) {
        return lambda$static$18(dynamicScheme);
    }

    public static Double V0(DynamicScheme dynamicScheme) {
        return lambda$static$117(dynamicScheme);
    }

    public static Double V1(DynamicScheme dynamicScheme) {
        return lambda$static$44(dynamicScheme);
    }

    public static ToneDeltaConstraint W(DynamicScheme dynamicScheme) {
        return lambda$static$91(dynamicScheme);
    }

    public static TonalPalette W0(DynamicScheme dynamicScheme) {
        return lambda$static$151(dynamicScheme);
    }

    public static DynamicColor W1(DynamicScheme dynamicScheme) {
        return lambda$static$84(dynamicScheme);
    }

    public static TonalPalette X(DynamicScheme dynamicScheme) {
        return lambda$static$110(dynamicScheme);
    }

    public static TonalPalette X0(DynamicScheme dynamicScheme) {
        return lambda$static$104(dynamicScheme);
    }

    public static Double Y(DynamicScheme dynamicScheme) {
        return lambda$static$6(dynamicScheme);
    }

    public static DynamicColor Y0(DynamicScheme dynamicScheme) {
        return lambda$static$36(dynamicScheme);
    }

    public static TonalPalette Z(DynamicScheme dynamicScheme) {
        return lambda$static$88(dynamicScheme);
    }

    public static TonalPalette Z0(DynamicScheme dynamicScheme) {
        return lambda$static$119(dynamicScheme);
    }

    public static TonalPalette a(DynamicScheme dynamicScheme) {
        return lambda$static$145(dynamicScheme);
    }

    public static Double a0(DynamicScheme dynamicScheme) {
        return lambda$static$80(dynamicScheme);
    }

    public static DynamicColor a1(DynamicScheme dynamicScheme) {
        return lambda$static$58(dynamicScheme);
    }

    public static Double b(DynamicScheme dynamicScheme) {
        return lambda$static$134(dynamicScheme);
    }

    public static Double b0(DynamicScheme dynamicScheme) {
        return lambda$static$129(dynamicScheme);
    }

    public static Double b1(DynamicScheme dynamicScheme) {
        return lambda$static$138(dynamicScheme);
    }

    public static DynamicColor c(DynamicScheme dynamicScheme) {
        return lambda$static$52(dynamicScheme);
    }

    public static Double c0(DynamicScheme dynamicScheme) {
        return lambda$static$8(dynamicScheme);
    }

    public static Double c1(DynamicScheme dynamicScheme) {
        return lambda$static$16(dynamicScheme);
    }

    public static DynamicColor d(DynamicScheme dynamicScheme) {
        return lambda$static$28(dynamicScheme);
    }

    public static Double d0(DynamicScheme dynamicScheme) {
        return lambda$static$139(dynamicScheme);
    }

    public static TonalPalette d1(DynamicScheme dynamicScheme) {
        return lambda$static$31(dynamicScheme);
    }

    public static TonalPalette e(DynamicScheme dynamicScheme) {
        return lambda$static$56(dynamicScheme);
    }

    public static TonalPalette e0(DynamicScheme dynamicScheme) {
        return lambda$static$82(dynamicScheme);
    }

    public static TonalPalette e1(DynamicScheme dynamicScheme) {
        return lambda$static$26(dynamicScheme);
    }

    public static TonalPalette f(DynamicScheme dynamicScheme) {
        return lambda$static$11(dynamicScheme);
    }

    public static Double f0(DynamicScheme dynamicScheme) {
        return lambda$static$132(dynamicScheme);
    }

    public static DynamicColor f1(DynamicScheme dynamicScheme) {
        return lambda$static$121(dynamicScheme);
    }

    public static double findDesiredChromaByTone(double amount, double amount2, double amount3, boolean flag) {
        Hct hct = Hct.from(amount, amount2, amount3);
        if (hct.getChroma() < amount2) {
            double chroma = hct.getChroma();

            while (hct.getChroma() < amount2) {
                double amount4;
                if (flag) {
                    amount4 = -1.0;
                } else {
                    amount4 = 1.0;
                }

                amount3 += amount4;
                Hct hct2 = Hct.from(amount, amount2, amount3);
                if (chroma > hct2.getChroma()) {
                    return amount3;
                }

                if (Math.abs(hct2.getChroma() - amount2) < 0.4) {
                    return amount3;
                }

                Hct hct3 = hct;
                if (Math.abs(hct2.getChroma() - amount2) < Math.abs(hct.getChroma() - amount2)) {
                    hct3 = hct2;
                }

                chroma = Math.max(chroma, hct2.getChroma());
                hct = hct3;
            }

            amount = amount3;
        } else {
            amount = amount3;
        }

        return amount;
    }

    public static Double g(DynamicScheme dynamicScheme) {
        return lambda$static$20(dynamicScheme);
    }

    public static Double g0(DynamicScheme dynamicScheme) {
        return lambda$static$136(dynamicScheme);
    }

    public static Double g1(DynamicScheme dynamicScheme) {
        return lambda$static$27(dynamicScheme);
    }

    public static Double h(DynamicScheme dynamicScheme) {
        return lambda$static$76(dynamicScheme);
    }

    public static DynamicColor h0(DynamicScheme dynamicScheme) {
        return lambda$static$81(dynamicScheme);
    }

    public static TonalPalette h1(DynamicScheme dynamicScheme) {
        return lambda$static$143(dynamicScheme);
    }

    public static DynamicColor highestSurface(DynamicScheme dynamicScheme) {
        DynamicColor surfaceBright2;
        if (dynamicScheme.isDark) {
            surfaceBright2 = surfaceBright;
        } else {
            surfaceBright2 = surfaceDim;
        }

        return surfaceBright2;
    }

    public static Double i(DynamicScheme dynamicScheme) {
        return lambda$static$3(dynamicScheme);
    }

    public static DynamicColor i0(DynamicScheme dynamicScheme) {
        return lambda$static$112(dynamicScheme);
    }

    public static TonalPalette i1(DynamicScheme dynamicScheme) {
        return lambda$static$0(dynamicScheme);
    }

    private static boolean isFidelity(DynamicScheme dynamicScheme) {
        Variant variant = dynamicScheme.variant;
        boolean flag;
        if (variant != Variant.FIDELITY && variant != Variant.CONTENT) {
            flag = false;
        } else {
            flag = true;
        }

        return flag;
    }

    public static TonalPalette j(DynamicScheme dynamicScheme) {
        return lambda$static$9(dynamicScheme);
    }

    public static DynamicColor j0(DynamicScheme dynamicScheme) {
        return lambda$static$74(dynamicScheme);
    }

    public static TonalPalette j1(DynamicScheme dynamicScheme) {
        return lambda$static$72(dynamicScheme);
    }

    public static TonalPalette k(DynamicScheme dynamicScheme) {
        return lambda$static$43(dynamicScheme);
    }

    public static TonalPalette k0(DynamicScheme dynamicScheme) {
        return lambda$static$5(dynamicScheme);
    }

    public static Double k1(DynamicScheme dynamicScheme) {
        return lambda$static$135(dynamicScheme);
    }

    public static TonalPalette l(DynamicScheme dynamicScheme) {
        return lambda$static$59(dynamicScheme);
    }

    public static TonalPalette l0(DynamicScheme dynamicScheme) {
        return lambda$static$13(dynamicScheme);
    }

    public static DynamicColor l1(DynamicScheme dynamicScheme) {
        return lambda$static$39(dynamicScheme);
    }

    private static TonalPalette lambda$static$0(DynamicScheme dynamicScheme) {
        return dynamicScheme.neutralPalette;
    }

    private static Double lambda$static$1(DynamicScheme dynamicScheme) {
        double amount;
        if (dynamicScheme.isDark) {
            amount = 6.0;
        } else {
            amount = 98.0;
        }

        return amount;
    }

    private static Double lambda$static$10(DynamicScheme dynamicScheme) {
        double amount;
        if (dynamicScheme.isDark) {
            amount = 24.0;
        } else {
            amount = 98.0;
        }

        return amount;
    }

    private static DynamicColor lambda$static$100(DynamicScheme dynamicScheme) {
        return highestSurface(dynamicScheme);
    }

    private static TonalPalette lambda$static$101(DynamicScheme dynamicScheme) {
        return dynamicScheme.primaryPalette;
    }

    private static Double lambda$static$102(DynamicScheme dynamicScheme) {
        return 10.0;
    }

    private static DynamicColor lambda$static$103(DynamicScheme dynamicScheme) {
        return primaryFixedDarker;
    }

    private static TonalPalette lambda$static$104(DynamicScheme dynamicScheme) {
        return dynamicScheme.primaryPalette;
    }

    private static Double lambda$static$105(DynamicScheme dynamicScheme) {
        return 30.0;
    }

    private static DynamicColor lambda$static$106(DynamicScheme dynamicScheme) {
        return primaryFixedDarker;
    }

    private static TonalPalette lambda$static$107(DynamicScheme dynamicScheme) {
        return dynamicScheme.secondaryPalette;
    }

    private static Double lambda$static$108(DynamicScheme dynamicScheme) {
        return 90.0;
    }

    private static DynamicColor lambda$static$109(DynamicScheme dynamicScheme) {
        return highestSurface(dynamicScheme);
    }

    private static TonalPalette lambda$static$11(DynamicScheme dynamicScheme) {
        return dynamicScheme.neutralPalette;
    }

    private static TonalPalette lambda$static$110(DynamicScheme dynamicScheme) {
        return dynamicScheme.secondaryPalette;
    }

    private static Double lambda$static$111(DynamicScheme dynamicScheme) {
        return 80.0;
    }

    private static DynamicColor lambda$static$112(DynamicScheme dynamicScheme) {
        return highestSurface(dynamicScheme);
    }

    private static TonalPalette lambda$static$113(DynamicScheme dynamicScheme) {
        return dynamicScheme.secondaryPalette;
    }

    private static Double lambda$static$114(DynamicScheme dynamicScheme) {
        return 10.0;
    }

    private static DynamicColor lambda$static$115(DynamicScheme dynamicScheme) {
        return secondaryFixedDarker;
    }

    private static TonalPalette lambda$static$116(DynamicScheme dynamicScheme) {
        return dynamicScheme.secondaryPalette;
    }

    private static Double lambda$static$117(DynamicScheme dynamicScheme) {
        return 30.0;
    }

    private static DynamicColor lambda$static$118(DynamicScheme dynamicScheme) {
        return secondaryFixedDarker;
    }

    private static TonalPalette lambda$static$119(DynamicScheme dynamicScheme) {
        return dynamicScheme.tertiaryPalette;
    }

    private static Double lambda$static$12(DynamicScheme dynamicScheme) {
        double amount;
        if (dynamicScheme.isDark) {
            amount = 6.0;
        } else {
            amount = 87.0;
        }

        return amount;
    }

    private static Double lambda$static$120(DynamicScheme dynamicScheme) {
        return 90.0;
    }

    private static DynamicColor lambda$static$121(DynamicScheme dynamicScheme) {
        return highestSurface(dynamicScheme);
    }

    private static TonalPalette lambda$static$122(DynamicScheme dynamicScheme) {
        return dynamicScheme.tertiaryPalette;
    }

    private static Double lambda$static$123(DynamicScheme dynamicScheme) {
        return 80.0;
    }

    private static DynamicColor lambda$static$124(DynamicScheme dynamicScheme) {
        return highestSurface(dynamicScheme);
    }

    private static TonalPalette lambda$static$125(DynamicScheme dynamicScheme) {
        return dynamicScheme.tertiaryPalette;
    }

    private static Double lambda$static$126(DynamicScheme dynamicScheme) {
        return 10.0;
    }

    private static DynamicColor lambda$static$127(DynamicScheme dynamicScheme) {
        return tertiaryFixedDarker;
    }

    private static TonalPalette lambda$static$128(DynamicScheme dynamicScheme) {
        return dynamicScheme.tertiaryPalette;
    }

    private static Double lambda$static$129(DynamicScheme dynamicScheme) {
        return 30.0;
    }

    private static TonalPalette lambda$static$13(DynamicScheme dynamicScheme) {
        return dynamicScheme.neutralPalette;
    }

    private static DynamicColor lambda$static$130(DynamicScheme dynamicScheme) {
        return tertiaryFixedDarker;
    }

    private static TonalPalette lambda$static$131(DynamicScheme dynamicScheme) {
        return dynamicScheme.primaryPalette;
    }

    private static Double lambda$static$132(DynamicScheme dynamicScheme) {
        double amount;
        if (dynamicScheme.isDark) {
            amount = 30.0;
        } else {
            amount = 90.0;
        }

        return amount;
    }

    private static TonalPalette lambda$static$133(DynamicScheme dynamicScheme) {
        return dynamicScheme.neutralVariantPalette;
    }

    private static Double lambda$static$134(DynamicScheme dynamicScheme) {
        double amount;
        if (dynamicScheme.isDark) {
            amount = 80.0;
        } else {
            amount = 30.0;
        }

        return amount;
    }

    private static Double lambda$static$135(DynamicScheme dynamicScheme) {
        return 0.0;
    }

    private static Double lambda$static$136(DynamicScheme dynamicScheme) {
        return 0.0;
    }

    private static Double lambda$static$137(DynamicScheme dynamicScheme) {
        double amount;
        if (dynamicScheme.isDark) {
            amount = 100.0;
        } else {
            amount = 0.0;
        }

        return amount;
    }

    private static Double lambda$static$138(DynamicScheme dynamicScheme) {
        double amount;
        if (dynamicScheme.isDark) {
            amount = 0.2;
        } else {
            amount = 0.12;
        }

        return amount;
    }

    private static Double lambda$static$139(DynamicScheme dynamicScheme) {
        double amount;
        if (dynamicScheme.isDark) {
            amount = 100.0;
        } else {
            amount = 0.0;
        }

        return amount;
    }

    private static Double lambda$static$14(DynamicScheme dynamicScheme) {
        double amount;
        if (dynamicScheme.isDark) {
            amount = 4.0;
        } else {
            amount = 100.0;
        }

        return amount;
    }

    private static Double lambda$static$140(DynamicScheme dynamicScheme) {
        return DynamicColor.toneMinContrastDefault(new t(), null, dynamicScheme, null);
    }

    private static Double lambda$static$141(DynamicScheme dynamicScheme) {
        double amount;
        if (dynamicScheme.isDark) {
            amount = 100.0;
        } else {
            amount = 0.0;
        }

        return amount;
    }

    private static Double lambda$static$142(DynamicScheme dynamicScheme) {
        return DynamicColor.toneMaxContrastDefault(new A0(), null, dynamicScheme, null);
    }

    private static TonalPalette lambda$static$143(DynamicScheme dynamicScheme) {
        return dynamicScheme.neutralPalette;
    }

    private static Double lambda$static$144(DynamicScheme dynamicScheme) {
        double amount;
        if (dynamicScheme.isDark) {
            amount = 10.0;
        } else {
            amount = 90.0;
        }

        return amount;
    }

    private static TonalPalette lambda$static$145(DynamicScheme dynamicScheme) {
        return dynamicScheme.neutralVariantPalette;
    }

    private static Double lambda$static$146(DynamicScheme dynamicScheme) {
        double amount;
        if (dynamicScheme.isDark) {
            amount = 30.0;
        } else {
            amount = 80.0;
        }

        return amount;
    }

    private static TonalPalette lambda$static$147(DynamicScheme dynamicScheme) {
        return dynamicScheme.neutralPalette;
    }

    private static Double lambda$static$148(DynamicScheme dynamicScheme) {
        double amount;
        if (dynamicScheme.isDark) {
            amount = 10.0;
        } else {
            amount = 90.0;
        }

        return amount;
    }

    private static TonalPalette lambda$static$149(DynamicScheme dynamicScheme) {
        return dynamicScheme.neutralPalette;
    }

    private static TonalPalette lambda$static$15(DynamicScheme dynamicScheme) {
        return dynamicScheme.neutralPalette;
    }

    private static Double lambda$static$150(DynamicScheme dynamicScheme) {
        double amount;
        if (dynamicScheme.isDark) {
            amount = 10.0;
        } else {
            amount = 90.0;
        }

        return amount;
    }

    private static TonalPalette lambda$static$151(DynamicScheme dynamicScheme) {
        return dynamicScheme.neutralPalette;
    }

    private static Double lambda$static$152(DynamicScheme dynamicScheme) {
        double amount;
        if (dynamicScheme.isDark) {
            amount = 10.0;
        } else {
            amount = 90.0;
        }

        return amount;
    }

    private static Double lambda$static$16(DynamicScheme dynamicScheme) {
        double amount;
        if (dynamicScheme.isDark) {
            amount = 10.0;
        } else {
            amount = 96.0;
        }

        return amount;
    }

    private static TonalPalette lambda$static$17(DynamicScheme dynamicScheme) {
        return dynamicScheme.neutralPalette;
    }

    private static Double lambda$static$18(DynamicScheme dynamicScheme) {
        double amount;
        if (dynamicScheme.isDark) {
            amount = 12.0;
        } else {
            amount = 94.0;
        }

        return amount;
    }

    private static TonalPalette lambda$static$19(DynamicScheme dynamicScheme) {
        return dynamicScheme.neutralPalette;
    }

    private static TonalPalette lambda$static$2(DynamicScheme dynamicScheme) {
        return dynamicScheme.neutralPalette;
    }

    private static Double lambda$static$20(DynamicScheme dynamicScheme) {
        double amount;
        if (dynamicScheme.isDark) {
            amount = 17.0;
        } else {
            amount = 92.0;
        }

        return amount;
    }

    private static TonalPalette lambda$static$21(DynamicScheme dynamicScheme) {
        return dynamicScheme.neutralPalette;
    }

    private static Double lambda$static$22(DynamicScheme dynamicScheme) {
        double amount;
        if (dynamicScheme.isDark) {
            amount = 22.0;
        } else {
            amount = 90.0;
        }

        return amount;
    }

    private static TonalPalette lambda$static$23(DynamicScheme dynamicScheme) {
        return dynamicScheme.neutralPalette;
    }

    private static Double lambda$static$24(DynamicScheme dynamicScheme) {
        double amount;
        if (dynamicScheme.isDark) {
            amount = 90.0;
        } else {
            amount = 10.0;
        }

        return amount;
    }

    private static DynamicColor lambda$static$25(DynamicScheme dynamicScheme) {
        return highestSurface(dynamicScheme);
    }

    private static TonalPalette lambda$static$26(DynamicScheme dynamicScheme) {
        return dynamicScheme.neutralPalette;
    }

    private static Double lambda$static$27(DynamicScheme dynamicScheme) {
        double amount;
        if (dynamicScheme.isDark) {
            amount = 20.0;
        } else {
            amount = 95.0;
        }

        return amount;
    }

    private static DynamicColor lambda$static$28(DynamicScheme dynamicScheme) {
        return surfaceInverse;
    }

    private static TonalPalette lambda$static$29(DynamicScheme dynamicScheme) {
        return dynamicScheme.neutralVariantPalette;
    }

    private static Double lambda$static$3(DynamicScheme dynamicScheme) {
        double amount;
        if (dynamicScheme.isDark) {
            amount = 90.0;
        } else {
            amount = 10.0;
        }

        return amount;
    }

    private static Double lambda$static$30(DynamicScheme dynamicScheme) {
        double amount;
        if (dynamicScheme.isDark) {
            amount = 30.0;
        } else {
            amount = 90.0;
        }

        return amount;
    }

    private static TonalPalette lambda$static$31(DynamicScheme dynamicScheme) {
        return dynamicScheme.neutralVariantPalette;
    }

    private static Double lambda$static$32(DynamicScheme dynamicScheme) {
        double amount;
        if (dynamicScheme.isDark) {
            amount = 80.0;
        } else {
            amount = 30.0;
        }

        return amount;
    }

    private static DynamicColor lambda$static$33(DynamicScheme dynamicScheme) {
        return surfaceVariant;
    }

    private static TonalPalette lambda$static$34(DynamicScheme dynamicScheme) {
        return dynamicScheme.neutralVariantPalette;
    }

    private static Double lambda$static$35(DynamicScheme dynamicScheme) {
        return 50.0;
    }

    private static DynamicColor lambda$static$36(DynamicScheme dynamicScheme) {
        return highestSurface(dynamicScheme);
    }

    private static TonalPalette lambda$static$37(DynamicScheme dynamicScheme) {
        return dynamicScheme.neutralVariantPalette;
    }

    private static Double lambda$static$38(DynamicScheme dynamicScheme) {
        return 80.0;
    }

    private static DynamicColor lambda$static$39(DynamicScheme dynamicScheme) {
        return highestSurface(dynamicScheme);
    }

    private static DynamicColor lambda$static$4(DynamicScheme dynamicScheme) {
        return background;
    }

    private static TonalPalette lambda$static$40(DynamicScheme dynamicScheme) {
        return dynamicScheme.primaryPalette;
    }

    private static Double lambda$static$41(DynamicScheme dynamicScheme) {
        if (!isFidelity(dynamicScheme)) {
            double amount;
            if (dynamicScheme.isDark) {
                amount = 30.0;
            } else {
                amount = 90.0;
            }

            return amount;
        } else {
            return performAlbers(dynamicScheme.sourceColorHct, dynamicScheme);
        }
    }

    private static DynamicColor lambda$static$42(DynamicScheme dynamicScheme) {
        return highestSurface(dynamicScheme);
    }

    private static TonalPalette lambda$static$43(DynamicScheme dynamicScheme) {
        return dynamicScheme.primaryPalette;
    }

    private static Double lambda$static$44(DynamicScheme dynamicScheme) {
        if (!isFidelity(dynamicScheme)) {
            double amount;
            if (dynamicScheme.isDark) {
                amount = 90.0;
            } else {
                amount = 10.0;
            }

            return amount;
        } else {
            return DynamicColor.contrastingTone(primaryContainer.getTone(dynamicScheme), 4.5);
        }
    }

    private static DynamicColor lambda$static$45(DynamicScheme dynamicScheme) {
        return primaryContainer;
    }

    private static TonalPalette lambda$static$46(DynamicScheme dynamicScheme) {
        return dynamicScheme.primaryPalette;
    }

    private static Double lambda$static$47(DynamicScheme dynamicScheme) {
        double amount;
        if (dynamicScheme.isDark) {
            amount = 80.0;
        } else {
            amount = 40.0;
        }

        return amount;
    }

    private static DynamicColor lambda$static$48(DynamicScheme dynamicScheme) {
        return highestSurface(dynamicScheme);
    }

    private static ToneDeltaConstraint lambda$static$49(DynamicScheme dynamicScheme) {
        DynamicColor primaryContainer2 = primaryContainer;
        TonePolarity tonePolarity;
        if (dynamicScheme.isDark) {
            tonePolarity = TonePolarity.DARKER;
        } else {
            tonePolarity = TonePolarity.LIGHTER;
        }

        return new ToneDeltaConstraint(15.0, primaryContainer2, tonePolarity);
    }

    private static TonalPalette lambda$static$5(DynamicScheme dynamicScheme) {
        return dynamicScheme.neutralPalette;
    }

    private static TonalPalette lambda$static$50(DynamicScheme dynamicScheme) {
        return dynamicScheme.primaryPalette;
    }

    private static Double lambda$static$51(DynamicScheme dynamicScheme) {
        double amount;
        if (dynamicScheme.isDark) {
            amount = 40.0;
        } else {
            amount = 80.0;
        }

        return amount;
    }

    private static DynamicColor lambda$static$52(DynamicScheme dynamicScheme) {
        return surfaceInverse;
    }

    private static TonalPalette lambda$static$53(DynamicScheme dynamicScheme) {
        return dynamicScheme.primaryPalette;
    }

    private static Double lambda$static$54(DynamicScheme dynamicScheme) {
        double amount;
        if (dynamicScheme.isDark) {
            amount = 20.0;
        } else {
            amount = 100.0;
        }

        return amount;
    }

    private static DynamicColor lambda$static$55(DynamicScheme dynamicScheme) {
        return primary;
    }

    private static TonalPalette lambda$static$56(DynamicScheme dynamicScheme) {
        return dynamicScheme.secondaryPalette;
    }

    private static Double lambda$static$57(DynamicScheme dynamicScheme) {
        double amount;
        if (dynamicScheme.isDark) {
            amount = 30.0;
        } else {
            amount = 90.0;
        }

        if (!isFidelity(dynamicScheme)) {
            return amount;
        } else {
            amount = findDesiredChromaByTone(dynamicScheme.secondaryPalette.getHue(), dynamicScheme.secondaryPalette.getChroma(), amount, dynamicScheme.isDark ^ true);
            return performAlbers(dynamicScheme.secondaryPalette.getHct(amount), dynamicScheme);
        }
    }

    private static DynamicColor lambda$static$58(DynamicScheme dynamicScheme) {
        return highestSurface(dynamicScheme);
    }

    private static TonalPalette lambda$static$59(DynamicScheme dynamicScheme) {
        return dynamicScheme.secondaryPalette;
    }

    private static Double lambda$static$6(DynamicScheme dynamicScheme) {
        double amount;
        if (dynamicScheme.isDark) {
            amount = 6.0;
        } else {
            amount = 98.0;
        }

        return amount;
    }

    private static Double lambda$static$60(DynamicScheme dynamicScheme) {
        if (!isFidelity(dynamicScheme)) {
            double amount;
            if (dynamicScheme.isDark) {
                amount = 90.0;
            } else {
                amount = 10.0;
            }

            return amount;
        } else {
            return DynamicColor.contrastingTone(secondaryContainer.getTone(dynamicScheme), 4.5);
        }
    }

    private static DynamicColor lambda$static$61(DynamicScheme dynamicScheme) {
        return secondaryContainer;
    }

    private static TonalPalette lambda$static$62(DynamicScheme dynamicScheme) {
        return dynamicScheme.secondaryPalette;
    }

    private static Double lambda$static$63(DynamicScheme dynamicScheme) {
        double amount;
        if (dynamicScheme.isDark) {
            amount = 80.0;
        } else {
            amount = 40.0;
        }

        return amount;
    }

    private static DynamicColor lambda$static$64(DynamicScheme dynamicScheme) {
        return highestSurface(dynamicScheme);
    }

    private static ToneDeltaConstraint lambda$static$65(DynamicScheme dynamicScheme) {
        DynamicColor secondaryContainer2 = secondaryContainer;
        TonePolarity tonePolarity;
        if (dynamicScheme.isDark) {
            tonePolarity = TonePolarity.DARKER;
        } else {
            tonePolarity = TonePolarity.LIGHTER;
        }

        return new ToneDeltaConstraint(15.0, secondaryContainer2, tonePolarity);
    }

    private static TonalPalette lambda$static$66(DynamicScheme dynamicScheme) {
        return dynamicScheme.secondaryPalette;
    }

    private static Double lambda$static$67(DynamicScheme dynamicScheme) {
        double amount;
        if (dynamicScheme.isDark) {
            amount = 20.0;
        } else {
            amount = 100.0;
        }

        return amount;
    }

    private static DynamicColor lambda$static$68(DynamicScheme dynamicScheme) {
        return secondary;
    }

    private static TonalPalette lambda$static$69(DynamicScheme dynamicScheme) {
        return dynamicScheme.tertiaryPalette;
    }

    private static TonalPalette lambda$static$7(DynamicScheme dynamicScheme) {
        return dynamicScheme.neutralPalette;
    }

    private static Double lambda$static$70(DynamicScheme dynamicScheme) {
        if (!isFidelity(dynamicScheme)) {
            double amount;
            if (dynamicScheme.isDark) {
                amount = 30.0;
            } else {
                amount = 90.0;
            }

            return amount;
        } else {
            double amount2 = performAlbers(dynamicScheme.tertiaryPalette.getHct(dynamicScheme.sourceColorHct.getTone()), dynamicScheme);
            return DislikeAnalyzer.fixIfDisliked(dynamicScheme.tertiaryPalette.getHct(amount2)).getTone();
        }
    }

    private static DynamicColor lambda$static$71(DynamicScheme dynamicScheme) {
        return highestSurface(dynamicScheme);
    }

    private static TonalPalette lambda$static$72(DynamicScheme dynamicScheme) {
        return dynamicScheme.tertiaryPalette;
    }

    private static Double lambda$static$73(DynamicScheme dynamicScheme) {
        if (!isFidelity(dynamicScheme)) {
            double amount;
            if (dynamicScheme.isDark) {
                amount = 90.0;
            } else {
                amount = 10.0;
            }

            return amount;
        } else {
            return DynamicColor.contrastingTone(tertiaryContainer.getTone(dynamicScheme), 4.5);
        }
    }

    private static DynamicColor lambda$static$74(DynamicScheme dynamicScheme) {
        return tertiaryContainer;
    }

    private static TonalPalette lambda$static$75(DynamicScheme dynamicScheme) {
        return dynamicScheme.tertiaryPalette;
    }

    private static Double lambda$static$76(DynamicScheme dynamicScheme) {
        double amount;
        if (dynamicScheme.isDark) {
            amount = 80.0;
        } else {
            amount = 40.0;
        }

        return amount;
    }

    private static DynamicColor lambda$static$77(DynamicScheme dynamicScheme) {
        return highestSurface(dynamicScheme);
    }

    private static ToneDeltaConstraint lambda$static$78(DynamicScheme dynamicScheme) {
        DynamicColor tertiaryContainer2 = tertiaryContainer;
        TonePolarity tonePolarity;
        if (dynamicScheme.isDark) {
            tonePolarity = TonePolarity.DARKER;
        } else {
            tonePolarity = TonePolarity.LIGHTER;
        }

        return new ToneDeltaConstraint(15.0, tertiaryContainer2, tonePolarity);
    }

    private static TonalPalette lambda$static$79(DynamicScheme dynamicScheme) {
        return dynamicScheme.tertiaryPalette;
    }

    private static Double lambda$static$8(DynamicScheme dynamicScheme) {
        double amount;
        if (dynamicScheme.isDark) {
            amount = 90.0;
        } else {
            amount = 20.0;
        }

        return amount;
    }

    private static Double lambda$static$80(DynamicScheme dynamicScheme) {
        double amount;
        if (dynamicScheme.isDark) {
            amount = 20.0;
        } else {
            amount = 100.0;
        }

        return amount;
    }

    private static DynamicColor lambda$static$81(DynamicScheme dynamicScheme) {
        return tertiary;
    }

    private static TonalPalette lambda$static$82(DynamicScheme dynamicScheme) {
        return dynamicScheme.errorPalette;
    }

    private static Double lambda$static$83(DynamicScheme dynamicScheme) {
        double amount;
        if (dynamicScheme.isDark) {
            amount = 30.0;
        } else {
            amount = 90.0;
        }

        return amount;
    }

    private static DynamicColor lambda$static$84(DynamicScheme dynamicScheme) {
        return highestSurface(dynamicScheme);
    }

    private static TonalPalette lambda$static$85(DynamicScheme dynamicScheme) {
        return dynamicScheme.errorPalette;
    }

    private static Double lambda$static$86(DynamicScheme dynamicScheme) {
        double amount;
        if (dynamicScheme.isDark) {
            amount = 90.0;
        } else {
            amount = 10.0;
        }

        return amount;
    }

    private static DynamicColor lambda$static$87(DynamicScheme dynamicScheme) {
        return errorContainer;
    }

    private static TonalPalette lambda$static$88(DynamicScheme dynamicScheme) {
        return dynamicScheme.errorPalette;
    }

    private static Double lambda$static$89(DynamicScheme dynamicScheme) {
        double amount;
        if (dynamicScheme.isDark) {
            amount = 80.0;
        } else {
            amount = 40.0;
        }

        return amount;
    }

    private static TonalPalette lambda$static$9(DynamicScheme dynamicScheme) {
        return dynamicScheme.neutralPalette;
    }

    private static DynamicColor lambda$static$90(DynamicScheme dynamicScheme) {
        return highestSurface(dynamicScheme);
    }

    private static ToneDeltaConstraint lambda$static$91(DynamicScheme dynamicScheme) {
        DynamicColor errorContainer2 = errorContainer;
        TonePolarity tonePolarity;
        if (dynamicScheme.isDark) {
            tonePolarity = TonePolarity.DARKER;
        } else {
            tonePolarity = TonePolarity.LIGHTER;
        }

        return new ToneDeltaConstraint(15.0, errorContainer2, tonePolarity);
    }

    private static TonalPalette lambda$static$92(DynamicScheme dynamicScheme) {
        return dynamicScheme.errorPalette;
    }

    private static Double lambda$static$93(DynamicScheme dynamicScheme) {
        double amount;
        if (dynamicScheme.isDark) {
            amount = 20.0;
        } else {
            amount = 100.0;
        }

        return amount;
    }

    private static DynamicColor lambda$static$94(DynamicScheme dynamicScheme) {
        return error;
    }

    private static TonalPalette lambda$static$95(DynamicScheme dynamicScheme) {
        return dynamicScheme.primaryPalette;
    }

    private static Double lambda$static$96(DynamicScheme dynamicScheme) {
        return 90.0;
    }

    private static DynamicColor lambda$static$97(DynamicScheme dynamicScheme) {
        return highestSurface(dynamicScheme);
    }

    private static TonalPalette lambda$static$98(DynamicScheme dynamicScheme) {
        return dynamicScheme.primaryPalette;
    }

    private static Double lambda$static$99(DynamicScheme dynamicScheme) {
        return 80.0;
    }

    public static DynamicColor m(DynamicScheme dynamicScheme) {
        return lambda$static$127(dynamicScheme);
    }

    public static Double m0(DynamicScheme dynamicScheme) {
        return lambda$static$114(dynamicScheme);
    }

    public static Double m1(DynamicScheme dynamicScheme) {
        return lambda$static$141(dynamicScheme);
    }

    public static DynamicColor n(DynamicScheme dynamicScheme) {
        return lambda$static$71(dynamicScheme);
    }

    public static DynamicColor n0(DynamicScheme dynamicScheme) {
        return lambda$static$124(dynamicScheme);
    }

    public static TonalPalette n1(DynamicScheme dynamicScheme) {
        return lambda$static$29(dynamicScheme);
    }

    public static TonalPalette o(DynamicScheme dynamicScheme) {
        return lambda$static$128(dynamicScheme);
    }

    public static TonalPalette o0(DynamicScheme dynamicScheme) {
        return lambda$static$107(dynamicScheme);
    }

    public static Double o1(DynamicScheme dynamicScheme) {
        return lambda$static$99(dynamicScheme);
    }

    public static Double p(DynamicScheme dynamicScheme) {
        return lambda$static$30(dynamicScheme);
    }

    public static TonalPalette p0(DynamicScheme dynamicScheme) {
        return lambda$static$125(dynamicScheme);
    }

    public static TonalPalette p1(DynamicScheme dynamicScheme) {
        return lambda$static$113(dynamicScheme);
    }

    public static double performAlbers(Hct hct, DynamicScheme dynamicScheme) {
        Hct hct2 = hct.inViewingConditions(viewingConditionsForAlbers(dynamicScheme));
        return DynamicColor.tonePrefersLightForeground(hct.getTone()) && !DynamicColor.toneAllowsLightForeground(hct2.getTone())
            ? DynamicColor.enableLightForeground(hct.getTone())
            : DynamicColor.enableLightForeground(hct2.getTone());
    }

    public static Double q(DynamicScheme dynamicScheme) {
        return lambda$static$24(dynamicScheme);
    }

    public static Double q0(DynamicScheme dynamicScheme) {
        return lambda$static$57(dynamicScheme);
    }

    public static TonalPalette q1(DynamicScheme dynamicScheme) {
        return lambda$static$149(dynamicScheme);
    }

    public static Double r(DynamicScheme dynamicScheme) {
        return lambda$static$120(dynamicScheme);
    }

    public static Double r0(DynamicScheme dynamicScheme) {
        return lambda$static$1(dynamicScheme);
    }

    public static Double r1(DynamicScheme dynamicScheme) {
        return lambda$static$123(dynamicScheme);
    }

    public static Double s(DynamicScheme dynamicScheme) {
        return lambda$static$137(dynamicScheme);
    }

    public static Double s0(DynamicScheme dynamicScheme) {
        return lambda$static$86(dynamicScheme);
    }

    public static TonalPalette s1(DynamicScheme dynamicScheme) {
        return lambda$static$79(dynamicScheme);
    }

    public static DynamicColor t(DynamicScheme dynamicScheme) {
        return lambda$static$87(dynamicScheme);
    }

    public static DynamicColor t0(DynamicScheme dynamicScheme) {
        return lambda$static$94(dynamicScheme);
    }

    public static Double t1(DynamicScheme dynamicScheme) {
        return lambda$static$32(dynamicScheme);
    }

    public static ToneDeltaConstraint u(DynamicScheme dynamicScheme) {
        return lambda$static$78(dynamicScheme);
    }

    public static TonalPalette u0(DynamicScheme dynamicScheme) {
        return lambda$static$131(dynamicScheme);
    }

    public static TonalPalette u1(DynamicScheme dynamicScheme) {
        return lambda$static$101(dynamicScheme);
    }

    public static TonalPalette v(DynamicScheme dynamicScheme) {
        return lambda$static$21(dynamicScheme);
    }

    public static TonalPalette v0(DynamicScheme dynamicScheme) {
        return lambda$static$23(dynamicScheme);
    }

    public static ToneDeltaConstraint v1(DynamicScheme dynamicScheme) {
        return lambda$static$65(dynamicScheme);
    }

    private static ViewingConditions viewingConditionsForAlbers(DynamicScheme dynamicScheme) {
        double amount;
        if (dynamicScheme.isDark) {
            amount = 30.0;
        } else {
            amount = 80.0;
        }

        return ViewingConditions.defaultWithBackgroundLstar(amount);
    }

    public static DynamicColor w(DynamicScheme dynamicScheme) {
        return lambda$static$118(dynamicScheme);
    }

    public static ToneDeltaConstraint w0(DynamicScheme dynamicScheme) {
        return lambda$static$49(dynamicScheme);
    }

    public static DynamicColor w1(DynamicScheme dynamicScheme) {
        return lambda$static$45(dynamicScheme);
    }

    public static TonalPalette x(DynamicScheme dynamicScheme) {
        return lambda$static$37(dynamicScheme);
    }

    public static DynamicColor x0(DynamicScheme dynamicScheme) {
        return lambda$static$42(dynamicScheme);
    }

    public static TonalPalette x1(DynamicScheme dynamicScheme) {
        return lambda$static$66(dynamicScheme);
    }

    public static Double y(DynamicScheme dynamicScheme) {
        return lambda$static$14(dynamicScheme);
    }

    public static TonalPalette y0(DynamicScheme dynamicScheme) {
        return lambda$static$92(dynamicScheme);
    }

    public static DynamicColor y1(DynamicScheme dynamicScheme) {
        return lambda$static$90(dynamicScheme);
    }

    public static TonalPalette z(DynamicScheme dynamicScheme) {
        return lambda$static$53(dynamicScheme);
    }

    public static DynamicColor z0(DynamicScheme dynamicScheme) {
        return lambda$static$100(dynamicScheme);
    }

    public static Double z1(DynamicScheme dynamicScheme) {
        return lambda$static$142(dynamicScheme);
    }
}
