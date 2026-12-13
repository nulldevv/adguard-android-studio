package p489t8;

import ch.qos.logback.core.CoreConstants;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p334f7.Collections4;
import p334f7._Collections;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: t8.d, reason: use source file name */
/* JADX INFO: compiled from: MemberScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class MemberScope2 {

    /* JADX INFO: renamed from: c */
    public static final a f40012c;

    /* JADX INFO: renamed from: d */
    public static int f40013d;

    /* JADX INFO: renamed from: e */
    public static final int f40014e;

    /* JADX INFO: renamed from: f */
    public static final int f40015f;

    /* JADX INFO: renamed from: g */
    public static final int f40016g;

    /* JADX INFO: renamed from: h */
    public static final int f40017h;

    /* JADX INFO: renamed from: i */
    public static final int f40018i;

    /* JADX INFO: renamed from: j */
    public static final int f40019j;

    /* JADX INFO: renamed from: k */
    public static final int f40020k;

    /* JADX INFO: renamed from: l */
    public static final int f40021l;

    /* JADX INFO: renamed from: m */
    public static final int f40022m;

    /* JADX INFO: renamed from: n */
    public static final int f40023n;

    /* JADX INFO: renamed from: o */
    public static final MemberScope2 f40024o;

    /* JADX INFO: renamed from: p */
    public static final MemberScope2 f40025p;

    /* JADX INFO: renamed from: q */
    public static final MemberScope2 f40026q;

    /* JADX INFO: renamed from: r */
    public static final MemberScope2 f40027r;

    /* JADX INFO: renamed from: s */
    public static final MemberScope2 f40028s;

    /* JADX INFO: renamed from: t */
    public static final MemberScope2 f40029t;

    /* JADX INFO: renamed from: u */
    public static final MemberScope2 f40030u;

    /* JADX INFO: renamed from: v */
    public static final MemberScope2 f40031v;

    /* JADX INFO: renamed from: w */
    public static final MemberScope2 f40032w;

    /* JADX INFO: renamed from: x */
    public static final MemberScope2 f40033x;

    /* JADX INFO: renamed from: y */
    public static final List<a.C11689a> f40034y;

    /* JADX INFO: renamed from: z */
    public static final List<a.C11689a> f40035z;

    /* JADX INFO: renamed from: a */
    public final List<MemberScope> f40036a;

    /* JADX INFO: renamed from: b */
    public final int f40037b;

    /* JADX INFO: renamed from: t8.d$a */
    /* JADX INFO: compiled from: MemberScope.kt */
    public static final class a {

        /* JADX INFO: renamed from: t8.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MemberScope.kt */
        public static final class C11689a {

            /* JADX INFO: renamed from: a */
            public final int f40038a;

            /* JADX INFO: renamed from: b */
            public final String f40039b;

            public C11689a(int i10, String name) {
                Intrinsics3.m34267g(name, "name");
                this.f40038a = i10;
                this.f40039b = name;
            }

            /* JADX INFO: renamed from: a */
            public final int m38210a() {
                return this.f40038a;
            }

            /* JADX INFO: renamed from: b */
            public final String m38211b() {
                return this.f40039b;
            }
        }

        public a() {
        }

        /* JADX INFO: renamed from: b */
        public final int m38201b() {
            return MemberScope2.f40020k;
        }

        /* JADX INFO: renamed from: c */
        public final int m38202c() {
            return MemberScope2.f40021l;
        }

        /* JADX INFO: renamed from: d */
        public final int m38203d() {
            return MemberScope2.f40018i;
        }

        /* JADX INFO: renamed from: e */
        public final int m38204e() {
            return MemberScope2.f40014e;
        }

        /* JADX INFO: renamed from: f */
        public final int m38205f() {
            return MemberScope2.f40017h;
        }

        /* JADX INFO: renamed from: g */
        public final int m38206g() {
            return MemberScope2.f40015f;
        }

        /* JADX INFO: renamed from: h */
        public final int m38207h() {
            return MemberScope2.f40016g;
        }

        /* JADX INFO: renamed from: i */
        public final int m38208i() {
            return MemberScope2.f40019j;
        }

        /* JADX INFO: renamed from: j */
        public final int m38209j() {
            int i10 = MemberScope2.f40013d;
            MemberScope2.f40013d <<= 1;
            return i10;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        a.C11689a c11689a;
        a.C11689a c11689a2;
        a aVar = new a(null);
        f40012c = aVar;
        f40013d = 1;
        int iM38209j = aVar.m38209j();
        f40014e = iM38209j;
        int iM38209j2 = aVar.m38209j();
        f40015f = iM38209j2;
        int iM38209j3 = aVar.m38209j();
        f40016g = iM38209j3;
        int iM38209j4 = aVar.m38209j();
        f40017h = iM38209j4;
        int iM38209j5 = aVar.m38209j();
        f40018i = iM38209j5;
        int iM38209j6 = aVar.m38209j();
        f40019j = iM38209j6;
        int iM38209j7 = aVar.m38209j() - 1;
        f40020k = iM38209j7;
        int i10 = iM38209j | iM38209j2 | iM38209j3;
        f40021l = i10;
        int i11 = iM38209j2 | iM38209j5 | iM38209j6;
        f40022m = i11;
        int i12 = iM38209j5 | iM38209j6;
        f40023n = i12;
        int i13 = 2;
        f40024o = new MemberScope2(iM38209j7, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        f40025p = new MemberScope2(i12, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        f40026q = new MemberScope2(iM38209j, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        f40027r = new MemberScope2(iM38209j2, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        f40028s = new MemberScope2(iM38209j3, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        f40029t = new MemberScope2(i10, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        f40030u = new MemberScope2(iM38209j4, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        f40031v = new MemberScope2(iM38209j5, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        f40032w = new MemberScope2(iM38209j6, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        f40033x = new MemberScope2(i11, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        Field[] fields = MemberScope2.class.getFields();
        Intrinsics3.m34266f(fields, "getFields(...)");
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
                int i14 = memberScope2.f40037b;
                String name = field2.getName();
                Intrinsics3.m34266f(name, "getName(...)");
                c11689a2 = new a.C11689a(i14, name);
            } else {
                c11689a2 = null;
            }
            if (c11689a2 != null) {
                arrayList2.add(c11689a2);
            }
        }
        f40034y = arrayList2;
        Field[] fields2 = MemberScope2.class.getFields();
        Intrinsics3.m34266f(fields2, "getFields(...)");
        ArrayList arrayList3 = new ArrayList();
        for (Field field3 : fields2) {
            if (Modifier.isStatic(field3.getModifiers())) {
                arrayList3.add(field3);
            }
        }
        ArrayList<Field> arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (Intrinsics3.m34262b(((Field) obj2).getType(), Integer.TYPE)) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Field field4 : arrayList4) {
            Object obj3 = field4.get(null);
            Intrinsics3.m34265e(obj3, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj3).intValue();
            if (iIntValue == ((-iIntValue) & iIntValue)) {
                String name2 = field4.getName();
                Intrinsics3.m34266f(name2, "getName(...)");
                c11689a = new a.C11689a(iIntValue, name2);
            } else {
                c11689a = null;
            }
            if (c11689a != null) {
                arrayList5.add(c11689a);
            }
        }
        f40035z = arrayList5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MemberScope2(int i10, List<? extends MemberScope> excludes) {
        Intrinsics3.m34267g(excludes, "excludes");
        this.f40036a = excludes;
        Iterator it = excludes.iterator();
        while (it.hasNext()) {
            i10 &= ~((MemberScope) it.next()).mo38185a();
        }
        this.f40037b = i10;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m38196a(int i10) {
        return (i10 & this.f40037b) != 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics3.m34262b(MemberScope2.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics3.m34265e(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.DescriptorKindFilter");
        MemberScope2 memberScope2 = (MemberScope2) obj;
        return Intrinsics3.m34262b(this.f40036a, memberScope2.f40036a) && this.f40037b == memberScope2.f40037b;
    }

    public int hashCode() {
        return (this.f40036a.hashCode() * 31) + this.f40037b;
    }

    /* JADX INFO: renamed from: l */
    public final List<MemberScope> m38197l() {
        return this.f40036a;
    }

    /* JADX INFO: renamed from: m */
    public final int m38198m() {
        return this.f40037b;
    }

    /* JADX INFO: renamed from: n */
    public final MemberScope2 m38199n(int i10) {
        int i11 = i10 & this.f40037b;
        if (i11 == 0) {
            return null;
        }
        return new MemberScope2(i11, this.f40036a);
    }

    public String toString() {
        Object next;
        Iterator<T> it = f40034y.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((a.C11689a) next).m38210a() != this.f40037b);
        a.C11689a c11689a = (a.C11689a) next;
        String strM38211b = c11689a != null ? c11689a.m38211b() : null;
        if (strM38211b == null) {
            List<a.C11689a> list = f40035z;
            ArrayList arrayList = new ArrayList();
            for (a.C11689a c11689a2 : list) {
                String strM38211b2 = m38196a(c11689a2.m38210a()) ? c11689a2.m38211b() : null;
                if (strM38211b2 != null) {
                    arrayList.add(strM38211b2);
                }
            }
            strM38211b = _Collections.m28223u0(arrayList, " | ", null, null, 0, null, null, 62, null);
        }
        return "DescriptorKindFilter(" + strM38211b + ", " + this.f40036a + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public /* synthetic */ MemberScope2(int i10, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i11 & 2) != 0 ? Collections4.m28624m() : list);
    }
}
