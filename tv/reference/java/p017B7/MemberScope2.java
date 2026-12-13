package p017B7;

import ch.qos.logback.core.CoreConstants;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p386n6.Collections5;
import p386n6._Collections;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: B7.d, reason: use source file name */
/* JADX INFO: compiled from: MemberScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class MemberScope2 {

    /* JADX INFO: renamed from: c */
    public static final a f295c;

    /* JADX INFO: renamed from: d */
    public static int f296d;

    /* JADX INFO: renamed from: e */
    public static final int f297e;

    /* JADX INFO: renamed from: f */
    public static final int f298f;

    /* JADX INFO: renamed from: g */
    public static final int f299g;

    /* JADX INFO: renamed from: h */
    public static final int f300h;

    /* JADX INFO: renamed from: i */
    public static final int f301i;

    /* JADX INFO: renamed from: j */
    public static final int f302j;

    /* JADX INFO: renamed from: k */
    public static final int f303k;

    /* JADX INFO: renamed from: l */
    public static final int f304l;

    /* JADX INFO: renamed from: m */
    public static final int f305m;

    /* JADX INFO: renamed from: n */
    public static final int f306n;

    /* JADX INFO: renamed from: o */
    public static final MemberScope2 f307o;

    /* JADX INFO: renamed from: p */
    public static final MemberScope2 f308p;

    /* JADX INFO: renamed from: q */
    public static final MemberScope2 f309q;

    /* JADX INFO: renamed from: r */
    public static final MemberScope2 f310r;

    /* JADX INFO: renamed from: s */
    public static final MemberScope2 f311s;

    /* JADX INFO: renamed from: t */
    public static final MemberScope2 f312t;

    /* JADX INFO: renamed from: u */
    public static final MemberScope2 f313u;

    /* JADX INFO: renamed from: v */
    public static final MemberScope2 f314v;

    /* JADX INFO: renamed from: w */
    public static final MemberScope2 f315w;

    /* JADX INFO: renamed from: x */
    public static final MemberScope2 f316x;

    /* JADX INFO: renamed from: y */
    public static final List<a.C7654a> f317y;

    /* JADX INFO: renamed from: z */
    public static final List<a.C7654a> f318z;

    /* JADX INFO: renamed from: a */
    public final List<MemberScope> f319a;

    /* JADX INFO: renamed from: b */
    public final int f320b;

    /* JADX INFO: renamed from: B7.d$a */
    /* JADX INFO: compiled from: MemberScope.kt */
    public static final class a {

        /* JADX INFO: renamed from: B7.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MemberScope.kt */
        public static final class C7654a {

            /* JADX INFO: renamed from: a */
            public final int f321a;

            /* JADX INFO: renamed from: b */
            public final String f322b;

            public C7654a(int i9, String name) {
                Intrinsics.m19859f(name, "name");
                this.f321a = i9;
                this.f322b = name;
            }

            /* JADX INFO: renamed from: a */
            public final int m419a() {
                return this.f321a;
            }

            /* JADX INFO: renamed from: b */
            public final String m420b() {
                return this.f322b;
            }
        }

        public a() {
        }

        /* JADX INFO: renamed from: b */
        public final int m410b() {
            return MemberScope2.f303k;
        }

        /* JADX INFO: renamed from: c */
        public final int m411c() {
            return MemberScope2.f304l;
        }

        /* JADX INFO: renamed from: d */
        public final int m412d() {
            return MemberScope2.f301i;
        }

        /* JADX INFO: renamed from: e */
        public final int m413e() {
            return MemberScope2.f297e;
        }

        /* JADX INFO: renamed from: f */
        public final int m414f() {
            return MemberScope2.f300h;
        }

        /* JADX INFO: renamed from: g */
        public final int m415g() {
            return MemberScope2.f298f;
        }

        /* JADX INFO: renamed from: h */
        public final int m416h() {
            return MemberScope2.f299g;
        }

        /* JADX INFO: renamed from: i */
        public final int m417i() {
            return MemberScope2.f302j;
        }

        /* JADX INFO: renamed from: j */
        public final int m418j() {
            int i9 = MemberScope2.f296d;
            MemberScope2.f296d <<= 1;
            return i9;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        a.C7654a c7654a;
        a.C7654a c7654a2;
        a aVar = new a(null);
        f295c = aVar;
        f296d = 1;
        int iM418j = aVar.m418j();
        f297e = iM418j;
        int iM418j2 = aVar.m418j();
        f298f = iM418j2;
        int iM418j3 = aVar.m418j();
        f299g = iM418j3;
        int iM418j4 = aVar.m418j();
        f300h = iM418j4;
        int iM418j5 = aVar.m418j();
        f301i = iM418j5;
        int iM418j6 = aVar.m418j();
        f302j = iM418j6;
        int iM418j7 = aVar.m418j() - 1;
        f303k = iM418j7;
        int i9 = iM418j | iM418j2 | iM418j3;
        f304l = i9;
        int i10 = iM418j2 | iM418j5 | iM418j6;
        f305m = i10;
        int i11 = iM418j5 | iM418j6;
        f306n = i11;
        int i12 = 2;
        f307o = new MemberScope2(iM418j7, 0 == true ? 1 : 0, i12, 0 == true ? 1 : 0);
        f308p = new MemberScope2(i11, 0 == true ? 1 : 0, i12, 0 == true ? 1 : 0);
        f309q = new MemberScope2(iM418j, 0 == true ? 1 : 0, i12, 0 == true ? 1 : 0);
        f310r = new MemberScope2(iM418j2, 0 == true ? 1 : 0, i12, 0 == true ? 1 : 0);
        f311s = new MemberScope2(iM418j3, 0 == true ? 1 : 0, i12, 0 == true ? 1 : 0);
        f312t = new MemberScope2(i9, 0 == true ? 1 : 0, i12, 0 == true ? 1 : 0);
        f313u = new MemberScope2(iM418j4, 0 == true ? 1 : 0, i12, 0 == true ? 1 : 0);
        f314v = new MemberScope2(iM418j5, 0 == true ? 1 : 0, i12, 0 == true ? 1 : 0);
        f315w = new MemberScope2(iM418j6, 0 == true ? 1 : 0, i12, 0 == true ? 1 : 0);
        f316x = new MemberScope2(i10, 0 == true ? 1 : 0, i12, 0 == true ? 1 : 0);
        Field[] fields = MemberScope2.class.getFields();
        Intrinsics.m19858e(fields, "getFields(...)");
        ArrayList<Field> arrayList = new ArrayList();
        for (Field field : fields) {
            if (Modifier.isStatic(field.getModifiers())) {
                arrayList.add(field);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Field field2 : arrayList) {
            Object obj = field2.get(null);
            MemberScope2 memberScope2 = obj instanceof MemberScope2 ? (MemberScope2) obj : null;
            if (memberScope2 != null) {
                int i13 = memberScope2.f320b;
                String name = field2.getName();
                Intrinsics.m19858e(name, "getName(...)");
                c7654a2 = new a.C7654a(i13, name);
            } else {
                c7654a2 = null;
            }
            if (c7654a2 != null) {
                arrayList2.add(c7654a2);
            }
        }
        f317y = arrayList2;
        Field[] fields2 = MemberScope2.class.getFields();
        Intrinsics.m19858e(fields2, "getFields(...)");
        ArrayList arrayList3 = new ArrayList();
        for (Field field3 : fields2) {
            if (Modifier.isStatic(field3.getModifiers())) {
                arrayList3.add(field3);
            }
        }
        ArrayList<Field> arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (Intrinsics.m19854a(((Field) obj2).getType(), Integer.TYPE)) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Field field4 : arrayList4) {
            Object obj3 = field4.get(null);
            Intrinsics.m19857d(obj3, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj3).intValue();
            if (iIntValue == ((-iIntValue) & iIntValue)) {
                String name2 = field4.getName();
                Intrinsics.m19858e(name2, "getName(...)");
                c7654a = new a.C7654a(iIntValue, name2);
            } else {
                c7654a = null;
            }
            if (c7654a != null) {
                arrayList5.add(c7654a);
            }
        }
        f318z = arrayList5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MemberScope2(int i9, List<? extends MemberScope> excludes) {
        Intrinsics.m19859f(excludes, "excludes");
        this.f319a = excludes;
        Iterator it = excludes.iterator();
        while (it.hasNext()) {
            i9 &= ~((MemberScope) it.next()).mo394a();
        }
        this.f320b = i9;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m405a(int i9) {
        return (i9 & this.f320b) != 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.m19854a(MemberScope2.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.m19857d(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.DescriptorKindFilter");
        MemberScope2 memberScope2 = (MemberScope2) obj;
        return Intrinsics.m19854a(this.f319a, memberScope2.f319a) && this.f320b == memberScope2.f320b;
    }

    public int hashCode() {
        return (this.f319a.hashCode() * 31) + this.f320b;
    }

    /* JADX INFO: renamed from: l */
    public final List<MemberScope> m406l() {
        return this.f319a;
    }

    /* JADX INFO: renamed from: m */
    public final int m407m() {
        return this.f320b;
    }

    /* JADX INFO: renamed from: n */
    public final MemberScope2 m408n(int i9) {
        int i10 = i9 & this.f320b;
        if (i10 == 0) {
            return null;
        }
        return new MemberScope2(i10, this.f319a);
    }

    public String toString() {
        Object next;
        Iterator<T> it = f317y.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((a.C7654a) next).m419a() != this.f320b);
        a.C7654a c7654a = (a.C7654a) next;
        String strM420b = c7654a != null ? c7654a.m420b() : null;
        if (strM420b == null) {
            List<a.C7654a> list = f318z;
            ArrayList arrayList = new ArrayList();
            for (a.C7654a c7654a2 : list) {
                String strM420b2 = m405a(c7654a2.m419a()) ? c7654a2.m420b() : null;
                if (strM420b2 != null) {
                    arrayList.add(strM420b2);
                }
            }
            strM420b = _Collections.m21932v0(arrayList, " | ", null, null, 0, null, null, 62, null);
        }
        return "DescriptorKindFilter(" + strM420b + ", " + this.f319a + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public /* synthetic */ MemberScope2(int i9, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i9, (i10 & 2) != 0 ? Collections5.m22325m() : list);
    }
}
