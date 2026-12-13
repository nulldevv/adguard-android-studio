package p188S7;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.ActionConst;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p284b8.SignatureBuildingComponents;
import p323e7.Tuples;
import p323e7.Tuples3;
import p334f7.Iterables2;
import p334f7.Maps2;
import p334f7.MapsJVM;
import p334f7.Sets2;
import p334f7._Collections;
import p334f7._Sets;
import p368i8.Name2;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p467r8.JvmPrimitiveType;
import p552z7._Ranges;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: S7.I, reason: use source file name */
/* JADX INFO: compiled from: SpecialGenericSignatures.kt */
/* JADX INFO: loaded from: classes3.dex */
public class SpecialGenericSignatures {

    /* JADX INFO: renamed from: a */
    public static final a f9457a = new a(null);

    /* JADX INFO: renamed from: b */
    public static final List<a.C10977a> f9458b;

    /* JADX INFO: renamed from: c */
    public static final List<String> f9459c;

    /* JADX INFO: renamed from: d */
    public static final List<String> f9460d;

    /* JADX INFO: renamed from: e */
    public static final Map<a.C10977a, c> f9461e;

    /* JADX INFO: renamed from: f */
    public static final Map<String, c> f9462f;

    /* JADX INFO: renamed from: g */
    public static final Set<Name2> f9463g;

    /* JADX INFO: renamed from: h */
    public static final Set<String> f9464h;

    /* JADX INFO: renamed from: i */
    public static final a.C10977a f9465i;

    /* JADX INFO: renamed from: j */
    public static final Map<a.C10977a, Name2> f9466j;

    /* JADX INFO: renamed from: k */
    public static final Map<String, Name2> f9467k;

    /* JADX INFO: renamed from: l */
    public static final Set<String> f9468l;

    /* JADX INFO: renamed from: m */
    public static final List<Name2> f9469m;

    /* JADX INFO: renamed from: n */
    public static final Map<Name2, Name2> f9470n;

    /* JADX INFO: renamed from: S7.I$a */
    /* JADX INFO: compiled from: SpecialGenericSignatures.kt */
    public static final class a {

        /* JADX INFO: renamed from: S7.I$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SpecialGenericSignatures.kt */
        public static final class C10977a {

            /* JADX INFO: renamed from: a */
            public final String f9471a;

            /* JADX INFO: renamed from: b */
            public final Name2 f9472b;

            /* JADX INFO: renamed from: c */
            public final String f9473c;

            /* JADX INFO: renamed from: d */
            public final String f9474d;

            /* JADX INFO: renamed from: e */
            public final String f9475e;

            public C10977a(String classInternalName, Name2 name, String parameters, String returnType) {
                Intrinsics3.m34267g(classInternalName, "classInternalName");
                Intrinsics3.m34267g(name, "name");
                Intrinsics3.m34267g(parameters, "parameters");
                Intrinsics3.m34267g(returnType, "returnType");
                this.f9471a = classInternalName;
                this.f9472b = name;
                this.f9473c = parameters;
                this.f9474d = returnType;
                this.f9475e = SignatureBuildingComponents.f14322a.m15701k(classInternalName, name + CoreConstants.LEFT_PARENTHESIS_CHAR + parameters + CoreConstants.RIGHT_PARENTHESIS_CHAR + returnType);
            }

            /* JADX INFO: renamed from: b */
            public static /* synthetic */ C10977a m10906b(C10977a c10977a, String str, Name2 name2, String str2, String str3, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = c10977a.f9471a;
                }
                if ((i10 & 2) != 0) {
                    name2 = c10977a.f9472b;
                }
                if ((i10 & 4) != 0) {
                    str2 = c10977a.f9473c;
                }
                if ((i10 & 8) != 0) {
                    str3 = c10977a.f9474d;
                }
                return c10977a.m10907a(str, name2, str2, str3);
            }

            /* JADX INFO: renamed from: a */
            public final C10977a m10907a(String classInternalName, Name2 name, String parameters, String returnType) {
                Intrinsics3.m34267g(classInternalName, "classInternalName");
                Intrinsics3.m34267g(name, "name");
                Intrinsics3.m34267g(parameters, "parameters");
                Intrinsics3.m34267g(returnType, "returnType");
                return new C10977a(classInternalName, name, parameters, returnType);
            }

            /* JADX INFO: renamed from: c */
            public final Name2 m10908c() {
                return this.f9472b;
            }

            /* JADX INFO: renamed from: d */
            public final String m10909d() {
                return this.f9475e;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C10977a)) {
                    return false;
                }
                C10977a c10977a = (C10977a) obj;
                return Intrinsics3.m34262b(this.f9471a, c10977a.f9471a) && Intrinsics3.m34262b(this.f9472b, c10977a.f9472b) && Intrinsics3.m34262b(this.f9473c, c10977a.f9473c) && Intrinsics3.m34262b(this.f9474d, c10977a.f9474d);
            }

            public int hashCode() {
                return (((((this.f9471a.hashCode() * 31) + this.f9472b.hashCode()) * 31) + this.f9473c.hashCode()) * 31) + this.f9474d.hashCode();
            }

            public String toString() {
                return "NameAndSignature(classInternalName=" + this.f9471a + ", name=" + this.f9472b + ", parameters=" + this.f9473c + ", returnType=" + this.f9474d + CoreConstants.RIGHT_PARENTHESIS_CHAR;
            }
        }

        public a() {
        }

        /* JADX INFO: renamed from: b */
        public final Name2 m10894b(Name2 name) {
            Intrinsics3.m34267g(name, "name");
            return m10898f().get(name);
        }

        /* JADX INFO: renamed from: c */
        public final List<String> m10895c() {
            return SpecialGenericSignatures.f9459c;
        }

        /* JADX INFO: renamed from: d */
        public final Set<Name2> m10896d() {
            return SpecialGenericSignatures.f9463g;
        }

        /* JADX INFO: renamed from: e */
        public final Set<String> m10897e() {
            return SpecialGenericSignatures.f9464h;
        }

        /* JADX INFO: renamed from: f */
        public final Map<Name2, Name2> m10898f() {
            return SpecialGenericSignatures.f9470n;
        }

        /* JADX INFO: renamed from: g */
        public final List<Name2> m10899g() {
            return SpecialGenericSignatures.f9469m;
        }

        /* JADX INFO: renamed from: h */
        public final C10977a m10900h() {
            return SpecialGenericSignatures.f9465i;
        }

        /* JADX INFO: renamed from: i */
        public final Map<String, c> m10901i() {
            return SpecialGenericSignatures.f9462f;
        }

        /* JADX INFO: renamed from: j */
        public final Map<String, Name2> m10902j() {
            return SpecialGenericSignatures.f9467k;
        }

        /* JADX INFO: renamed from: k */
        public final boolean m10903k(Name2 name2) {
            Intrinsics3.m34267g(name2, "<this>");
            return m10899g().contains(name2);
        }

        /* JADX INFO: renamed from: l */
        public final b m10904l(String builtinSignature) {
            Intrinsics3.m34267g(builtinSignature, "builtinSignature");
            if (m10895c().contains(builtinSignature)) {
                return b.ONE_COLLECTION_PARAMETER;
            }
            return ((c) Maps2.m28279i(m10901i(), builtinSignature)) == c.NULL ? b.OBJECT_PARAMETER_GENERIC : b.OBJECT_PARAMETER_NON_GENERIC;
        }

        /* JADX INFO: renamed from: m */
        public final C10977a m10905m(String str, String str2, String str3, String str4) {
            Name2 name2M29897j = Name2.m29897j(str2);
            Intrinsics3.m34266f(name2M29897j, "identifier(...)");
            return new C10977a(str, name2M29897j, str3, str4);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: S7.I$b */
    /* JADX INFO: compiled from: SpecialGenericSignatures.kt */
    public enum b {
        ONE_COLLECTION_PARAMETER("Ljava/util/Collection<+Ljava/lang/Object;>;", false),
        OBJECT_PARAMETER_NON_GENERIC(null, true),
        OBJECT_PARAMETER_GENERIC("Ljava/lang/Object;", true);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());
        private final boolean isObjectReplacedWithTypeParameter;
        private final String valueParametersSignature;

        b(String str, boolean z9) {
            this.valueParametersSignature = str;
            this.isObjectReplacedWithTypeParameter = z9;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: S7.I$c */
    /* JADX INFO: compiled from: SpecialGenericSignatures.kt */
    public static final class c {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;
        private final Object defaultValue;
        public static final c NULL = new c(ActionConst.NULL, 0, null);
        public static final c INDEX = new c("INDEX", 1, -1);
        public static final c FALSE = new c("FALSE", 2, Boolean.FALSE);
        public static final c MAP_GET_OR_DEFAULT = new a("MAP_GET_OR_DEFAULT", 3);

        /* JADX INFO: renamed from: S7.I$c$a */
        /* JADX INFO: compiled from: SpecialGenericSignatures.kt */
        public static final class a extends c {
            /* JADX WARN: Illegal instructions before constructor call */
            public a(String str, int i10) {
                DefaultConstructorMarker defaultConstructorMarker = null;
                super(str, i10, defaultConstructorMarker, defaultConstructorMarker);
            }
        }

        private static final /* synthetic */ c[] $values() {
            return new c[]{NULL, INDEX, FALSE, MAP_GET_OR_DEFAULT};
        }

        static {
            c[] cVarArr$values = $values();
            $VALUES = cVarArr$values;
            $ENTRIES = EnumEntries2.m35125a(cVarArr$values);
        }

        public /* synthetic */ c(String str, int i10, Object obj, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i10, obj);
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }

        private c(String str, int i10, Object obj) {
            super(str, i10);
            this.defaultValue = obj;
        }
    }

    static {
        Set<String> setM28326i = Sets2.m28326i("containsAll", "removeAll", "retainAll");
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(setM28326i, 10));
        for (String str : setM28326i) {
            a aVar = f9457a;
            String desc = JvmPrimitiveType.BOOLEAN.getDesc();
            Intrinsics3.m34266f(desc, "getDesc(...)");
            arrayList.add(aVar.m10905m("java/util/Collection", str, "Ljava/util/Collection;", desc));
        }
        f9458b = arrayList;
        ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((a.C10977a) it.next()).m10909d());
        }
        f9459c = arrayList2;
        List<a.C10977a> list = f9458b;
        ArrayList arrayList3 = new ArrayList(Iterables2.m28635x(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((a.C10977a) it2.next()).m10908c().m29900d());
        }
        f9460d = arrayList3;
        SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f14322a;
        a aVar2 = f9457a;
        String strM15699i = signatureBuildingComponents.m15699i("Collection");
        JvmPrimitiveType jvmPrimitiveType = JvmPrimitiveType.BOOLEAN;
        String desc2 = jvmPrimitiveType.getDesc();
        Intrinsics3.m34266f(desc2, "getDesc(...)");
        a.C10977a c10977aM10905m = aVar2.m10905m(strM15699i, "contains", "Ljava/lang/Object;", desc2);
        c cVar = c.FALSE;
        Tuples tuplesM27680a = Tuples3.m27680a(c10977aM10905m, cVar);
        String strM15699i2 = signatureBuildingComponents.m15699i("Collection");
        String desc3 = jvmPrimitiveType.getDesc();
        Intrinsics3.m34266f(desc3, "getDesc(...)");
        Tuples tuplesM27680a2 = Tuples3.m27680a(aVar2.m10905m(strM15699i2, "remove", "Ljava/lang/Object;", desc3), cVar);
        String strM15699i3 = signatureBuildingComponents.m15699i("Map");
        String desc4 = jvmPrimitiveType.getDesc();
        Intrinsics3.m34266f(desc4, "getDesc(...)");
        Tuples tuplesM27680a3 = Tuples3.m27680a(aVar2.m10905m(strM15699i3, "containsKey", "Ljava/lang/Object;", desc4), cVar);
        String strM15699i4 = signatureBuildingComponents.m15699i("Map");
        String desc5 = jvmPrimitiveType.getDesc();
        Intrinsics3.m34266f(desc5, "getDesc(...)");
        Tuples tuplesM27680a4 = Tuples3.m27680a(aVar2.m10905m(strM15699i4, "containsValue", "Ljava/lang/Object;", desc5), cVar);
        String strM15699i5 = signatureBuildingComponents.m15699i("Map");
        String desc6 = jvmPrimitiveType.getDesc();
        Intrinsics3.m34266f(desc6, "getDesc(...)");
        Tuples tuplesM27680a5 = Tuples3.m27680a(aVar2.m10905m(strM15699i5, "remove", "Ljava/lang/Object;Ljava/lang/Object;", desc6), cVar);
        Tuples tuplesM27680a6 = Tuples3.m27680a(aVar2.m10905m(signatureBuildingComponents.m15699i("Map"), "getOrDefault", "Ljava/lang/Object;Ljava/lang/Object;", "Ljava/lang/Object;"), c.MAP_GET_OR_DEFAULT);
        a.C10977a c10977aM10905m2 = aVar2.m10905m(signatureBuildingComponents.m15699i("Map"), "get", "Ljava/lang/Object;", "Ljava/lang/Object;");
        c cVar2 = c.NULL;
        Tuples tuplesM27680a7 = Tuples3.m27680a(c10977aM10905m2, cVar2);
        Tuples tuplesM27680a8 = Tuples3.m27680a(aVar2.m10905m(signatureBuildingComponents.m15699i("Map"), "remove", "Ljava/lang/Object;", "Ljava/lang/Object;"), cVar2);
        String strM15699i6 = signatureBuildingComponents.m15699i("List");
        JvmPrimitiveType jvmPrimitiveType2 = JvmPrimitiveType.INT;
        String desc7 = jvmPrimitiveType2.getDesc();
        Intrinsics3.m34266f(desc7, "getDesc(...)");
        a.C10977a c10977aM10905m3 = aVar2.m10905m(strM15699i6, "indexOf", "Ljava/lang/Object;", desc7);
        c cVar3 = c.INDEX;
        Tuples tuplesM27680a9 = Tuples3.m27680a(c10977aM10905m3, cVar3);
        String strM15699i7 = signatureBuildingComponents.m15699i("List");
        String desc8 = jvmPrimitiveType2.getDesc();
        Intrinsics3.m34266f(desc8, "getDesc(...)");
        Map<a.C10977a, c> mapM28281k = Maps2.m28281k(tuplesM27680a, tuplesM27680a2, tuplesM27680a3, tuplesM27680a4, tuplesM27680a5, tuplesM27680a6, tuplesM27680a7, tuplesM27680a8, tuplesM27680a9, Tuples3.m27680a(aVar2.m10905m(strM15699i7, "lastIndexOf", "Ljava/lang/Object;", desc8), cVar3));
        f9461e = mapM28281k;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsJVM.m28274d(mapM28281k.size()));
        Iterator<T> it3 = mapM28281k.entrySet().iterator();
        while (it3.hasNext()) {
            Map.Entry entry = (Map.Entry) it3.next();
            linkedHashMap.put(((a.C10977a) entry.getKey()).m10909d(), entry.getValue());
        }
        f9462f = linkedHashMap;
        Set setM28329l = _Sets.m28329l(f9461e.keySet(), f9458b);
        ArrayList arrayList4 = new ArrayList(Iterables2.m28635x(setM28329l, 10));
        Iterator it4 = setM28329l.iterator();
        while (it4.hasNext()) {
            arrayList4.add(((a.C10977a) it4.next()).m10908c());
        }
        f9463g = _Collections.m28202d1(arrayList4);
        ArrayList arrayList5 = new ArrayList(Iterables2.m28635x(setM28329l, 10));
        Iterator it5 = setM28329l.iterator();
        while (it5.hasNext()) {
            arrayList5.add(((a.C10977a) it5.next()).m10909d());
        }
        f9464h = _Collections.m28202d1(arrayList5);
        a aVar3 = f9457a;
        JvmPrimitiveType jvmPrimitiveType3 = JvmPrimitiveType.INT;
        String desc9 = jvmPrimitiveType3.getDesc();
        Intrinsics3.m34266f(desc9, "getDesc(...)");
        a.C10977a c10977aM10905m4 = aVar3.m10905m("java/util/List", "removeAt", desc9, "Ljava/lang/Object;");
        f9465i = c10977aM10905m4;
        SignatureBuildingComponents signatureBuildingComponents2 = SignatureBuildingComponents.f14322a;
        String strM15698h = signatureBuildingComponents2.m15698h("Number");
        String desc10 = JvmPrimitiveType.BYTE.getDesc();
        Intrinsics3.m34266f(desc10, "getDesc(...)");
        Tuples tuplesM27680a10 = Tuples3.m27680a(aVar3.m10905m(strM15698h, "toByte", "", desc10), Name2.m29897j("byteValue"));
        String strM15698h2 = signatureBuildingComponents2.m15698h("Number");
        String desc11 = JvmPrimitiveType.SHORT.getDesc();
        Intrinsics3.m34266f(desc11, "getDesc(...)");
        Tuples tuplesM27680a11 = Tuples3.m27680a(aVar3.m10905m(strM15698h2, "toShort", "", desc11), Name2.m29897j("shortValue"));
        String strM15698h3 = signatureBuildingComponents2.m15698h("Number");
        String desc12 = jvmPrimitiveType3.getDesc();
        Intrinsics3.m34266f(desc12, "getDesc(...)");
        Tuples tuplesM27680a12 = Tuples3.m27680a(aVar3.m10905m(strM15698h3, "toInt", "", desc12), Name2.m29897j("intValue"));
        String strM15698h4 = signatureBuildingComponents2.m15698h("Number");
        String desc13 = JvmPrimitiveType.LONG.getDesc();
        Intrinsics3.m34266f(desc13, "getDesc(...)");
        Tuples tuplesM27680a13 = Tuples3.m27680a(aVar3.m10905m(strM15698h4, "toLong", "", desc13), Name2.m29897j("longValue"));
        String strM15698h5 = signatureBuildingComponents2.m15698h("Number");
        String desc14 = JvmPrimitiveType.FLOAT.getDesc();
        Intrinsics3.m34266f(desc14, "getDesc(...)");
        Tuples tuplesM27680a14 = Tuples3.m27680a(aVar3.m10905m(strM15698h5, "toFloat", "", desc14), Name2.m29897j("floatValue"));
        String strM15698h6 = signatureBuildingComponents2.m15698h("Number");
        String desc15 = JvmPrimitiveType.DOUBLE.getDesc();
        Intrinsics3.m34266f(desc15, "getDesc(...)");
        Tuples tuplesM27680a15 = Tuples3.m27680a(aVar3.m10905m(strM15698h6, "toDouble", "", desc15), Name2.m29897j("doubleValue"));
        Tuples tuplesM27680a16 = Tuples3.m27680a(c10977aM10905m4, Name2.m29897j("remove"));
        String strM15698h7 = signatureBuildingComponents2.m15698h("CharSequence");
        String desc16 = jvmPrimitiveType3.getDesc();
        Intrinsics3.m34266f(desc16, "getDesc(...)");
        String desc17 = JvmPrimitiveType.CHAR.getDesc();
        Intrinsics3.m34266f(desc17, "getDesc(...)");
        Map<a.C10977a, Name2> mapM28281k2 = Maps2.m28281k(tuplesM27680a10, tuplesM27680a11, tuplesM27680a12, tuplesM27680a13, tuplesM27680a14, tuplesM27680a15, tuplesM27680a16, Tuples3.m27680a(aVar3.m10905m(strM15698h7, "get", desc16, desc17), Name2.m29897j("charAt")));
        f9466j = mapM28281k2;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsJVM.m28274d(mapM28281k2.size()));
        Iterator<T> it6 = mapM28281k2.entrySet().iterator();
        while (it6.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it6.next();
            linkedHashMap2.put(((a.C10977a) entry2.getKey()).m10909d(), entry2.getValue());
        }
        f9467k = linkedHashMap2;
        Map<a.C10977a, Name2> map = f9466j;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry<a.C10977a, Name2> entry3 : map.entrySet()) {
            linkedHashSet.add(a.C10977a.m10906b(entry3.getKey(), null, entry3.getValue(), null, null, 13, null).m10909d());
        }
        f9468l = linkedHashSet;
        Set<a.C10977a> setKeySet = f9466j.keySet();
        ArrayList arrayList6 = new ArrayList(Iterables2.m28635x(setKeySet, 10));
        Iterator<T> it7 = setKeySet.iterator();
        while (it7.hasNext()) {
            arrayList6.add(((a.C10977a) it7.next()).m10908c());
        }
        f9469m = arrayList6;
        Set<Map.Entry<a.C10977a, Name2>> setEntrySet = f9466j.entrySet();
        ArrayList<Tuples> arrayList7 = new ArrayList(Iterables2.m28635x(setEntrySet, 10));
        Iterator<T> it8 = setEntrySet.iterator();
        while (it8.hasNext()) {
            Map.Entry entry4 = (Map.Entry) it8.next();
            arrayList7.add(new Tuples(((a.C10977a) entry4.getKey()).m10908c(), entry4.getValue()));
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(Iterables2.m28635x(arrayList7, 10)), 16));
        for (Tuples tuples : arrayList7) {
            linkedHashMap3.put((Name2) tuples.m27667d(), (Name2) tuples.m27666c());
        }
        f9470n = linkedHashMap3;
    }
}
