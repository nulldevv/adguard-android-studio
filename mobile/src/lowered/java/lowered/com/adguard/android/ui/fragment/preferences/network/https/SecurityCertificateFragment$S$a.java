package lowered.com.adguard.android.ui.fragment.preferences.network.https;

/** SecurityCertificateFragment.kt (com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$S$a) */
public final class SecurityCertificateFragment$S$a {
    /** LC5/b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment; */
    public Object i;

    /** <init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/network/https/SecurityCertificateFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$S$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$S$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$S$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$S$a) self).e;
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.S2.SecurityCertificateViewModel$d.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$c.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$S$a) self).i;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$c) o1).$init(o2, o0);
                    ((api.java.util.List) arg1).add(o1);
                    i1 = (o0 instanceof api.S2.SecurityCertificateViewModel$d$a$b ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$S$a) self).i;
                    o0 = bridge.Runtime.cast(o0, api.S2.SecurityCertificateViewModel$d$a$b.class);
                    o0 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.D(o1, o0);
                    ((api.java.util.List) arg1).addAll(o0);
                    block = 32; continue;
                case 4:
                    i1 = (o0 instanceof api.S2.SecurityCertificateViewModel$d$a$a ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$S$a) self).i;
                    o0 = bridge.Runtime.cast(o0, api.S2.SecurityCertificateViewModel$d$a$a.class);
                    o0 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.C(o1, o0);
                    ((api.java.util.List) arg1).addAll(o0);
                    block = 32; continue;
                case 6:
                    i1 = (o0 instanceof api.S2.SecurityCertificateViewModel$d$b$g ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$S$a) self).i;
                    o0 = bridge.Runtime.cast(o0, api.S2.SecurityCertificateViewModel$d$b$g.class);
                    o0 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.K(o1, o0);
                    ((api.java.util.List) arg1).addAll(o0);
                    block = 32; continue;
                case 8:
                    i1 = (o0 instanceof api.S2.SecurityCertificateViewModel$d$b$d ? 1 : 0);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$S$a) self).i;
                    o0 = bridge.Runtime.cast(o0, api.S2.SecurityCertificateViewModel$d$b$d.class);
                    o0 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.H(o1, o0);
                    ((api.java.util.List) arg1).addAll(o0);
                    block = 32; continue;
                case 10:
                    i1 = (o0 instanceof api.S2.SecurityCertificateViewModel$d$b$e ? 1 : 0);
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$S$a) self).i;
                    o0 = bridge.Runtime.cast(o0, api.S2.SecurityCertificateViewModel$d$b$e.class);
                    o0 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.I(o1, o0);
                    ((api.java.util.List) arg1).addAll(o0);
                    block = 32; continue;
                case 12:
                    i1 = (o0 instanceof api.S2.SecurityCertificateViewModel$d$b$h ? 1 : 0);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$S$a) self).i;
                    o0 = bridge.Runtime.cast(o0, api.S2.SecurityCertificateViewModel$d$b$h.class);
                    o0 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.L(o1, o0);
                    ((api.java.util.List) arg1).addAll(o0);
                    block = 32; continue;
                case 14:
                    i1 = (o0 instanceof api.S2.SecurityCertificateViewModel$d$b$a ? 1 : 0);
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$S$a) self).i;
                    o0 = bridge.Runtime.cast(o0, api.S2.SecurityCertificateViewModel$d$b$a.class);
                    o0 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.E(o1, o0);
                    ((api.java.util.List) arg1).addAll(o0);
                    block = 32; continue;
                case 16:
                    i1 = (o0 instanceof api.S2.SecurityCertificateViewModel$d$b$b ? 1 : 0);
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$S$a) self).i;
                    o0 = bridge.Runtime.cast(o0, api.S2.SecurityCertificateViewModel$d$b$b.class);
                    o0 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.F(o1, o0);
                    ((api.java.util.List) arg1).addAll(o0);
                    block = 32; continue;
                case 18:
                    i1 = (o0 instanceof api.S2.SecurityCertificateViewModel$d$b$f ? 1 : 0);
                    if (i1 == 0) { block = 20; continue; }
                case 19:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$S$a) self).i;
                    o0 = bridge.Runtime.cast(o0, api.S2.SecurityCertificateViewModel$d$b$f.class);
                    o0 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.J(o1, o0);
                    ((api.java.util.List) arg1).addAll(o0);
                    block = 32; continue;
                case 20:
                    i1 = (o0 instanceof api.S2.SecurityCertificateViewModel$d$b$i ? 1 : 0);
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$S$a) self).i;
                    o0 = bridge.Runtime.cast(o0, api.S2.SecurityCertificateViewModel$d$b$i.class);
                    o0 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.M(o1, o0);
                    ((api.java.util.List) arg1).addAll(o0);
                    block = 32; continue;
                case 22:
                    i1 = (o0 instanceof api.S2.SecurityCertificateViewModel$d$b$c ? 1 : 0);
                    if (i1 == 0) { block = 24; continue; }
                case 23:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$S$a) self).i;
                    o0 = bridge.Runtime.cast(o0, api.S2.SecurityCertificateViewModel$d$b$c.class);
                    o0 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.G(o1, o0);
                    ((api.java.util.List) arg1).addAll(o0);
                    block = 32; continue;
                case 24:
                    i1 = (o0 instanceof api.S2.SecurityCertificateViewModel$d$b$j ? 1 : 0);
                    if (i1 == 0) { block = 26; continue; }
                case 25:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$S$a) self).i;
                    o0 = bridge.Runtime.cast(o0, api.S2.SecurityCertificateViewModel$d$b$j.class);
                    o0 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.N(o1, o0);
                    ((api.java.util.List) arg1).addAll(o0);
                    block = 32; continue;
                case 26:
                    i1 = (o0 instanceof api.S2.SecurityCertificateViewModel$d$b$k ? 1 : 0);
                    if (i1 == 0) { block = 28; continue; }
                case 27:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$S$a) self).i;
                    o0 = bridge.Runtime.cast(o0, api.S2.SecurityCertificateViewModel$d$b$k.class);
                    o0 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.O(o1, o0);
                    ((api.java.util.List) arg1).addAll(o0);
                    block = 32; continue;
                case 28:
                    i1 = (o0 instanceof api.S2.SecurityCertificateViewModel$d$b$l ? 1 : 0);
                    if (i1 == 0) { block = 30; continue; }
                case 29:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$S$a) self).i;
                    o0 = bridge.Runtime.cast(o0, api.S2.SecurityCertificateViewModel$d$b$l.class);
                    o0 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.P(o1, o0);
                    ((api.java.util.List) arg1).addAll(o0);
                    block = 32; continue;
                case 30:
                    i1 = (o0 instanceof api.S2.SecurityCertificateViewModel$d$b$m ? 1 : 0);
                    if (i1 == 0) { block = 32; continue; }
                case 31:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment$S$a) self).i;
                    o0 = bridge.Runtime.cast(o0, api.S2.SecurityCertificateViewModel$d$b$m.class);
                    o0 = api.com.adguard.android.ui.fragment.preferences.network.https.SecurityCertificateFragment.Q(o1, o0);
                    ((api.java.util.List) arg1).addAll(o0);
                case 32:
                    return;
            }
        }
    }
}
