package p242a7;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.ActionConst;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p070H6._Ranges;
import p347j7.SignatureBuildingComponents;
import p376m6.Tuples;
import p376m6.Tuples3;
import p386n6.Iterables2;
import p386n6.Maps2;
import p386n6.MapsJVM;
import p386n6.Sets2;
import p386n6._Collections;
import p386n6._Sets;
import p417q7.Name2;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p507z7.JvmPrimitiveType;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a7.I, reason: use source file name */
/* JADX INFO: compiled from: SpecialGenericSignatures.kt */
/* JADX INFO: loaded from: classes3.dex */
public class SpecialGenericSignatures {

    /* JADX INFO: renamed from: a */
    public static final a f7021a = new a(null);

    /* JADX INFO: renamed from: b */
    public static final List<a.C7738a> f7022b;

    /* JADX INFO: renamed from: c */
    public static final List<String> f7023c;

    /* JADX INFO: renamed from: d */
    public static final List<String> f7024d;

    /* JADX INFO: renamed from: e */
    public static final Map<a.C7738a, c> f7025e;

    /* JADX INFO: renamed from: f */
    public static final Map<String, c> f7026f;

    /* JADX INFO: renamed from: g */
    public static final Set<Name2> f7027g;

    /* JADX INFO: renamed from: h */
    public static final Set<String> f7028h;

    /* JADX INFO: renamed from: i */
    public static final a.C7738a f7029i;

    /* JADX INFO: renamed from: j */
    public static final Map<a.C7738a, Name2> f7030j;

    /* JADX INFO: renamed from: k */
    public static final Map<String, Name2> f7031k;

    /* JADX INFO: renamed from: l */
    public static final Set<String> f7032l;

    /* JADX INFO: renamed from: m */
    public static final List<Name2> f7033m;

    /* JADX INFO: renamed from: n */
    public static final Map<Name2, Name2> f7034n;

    /* JADX INFO: renamed from: a7.I$a */
    /* JADX INFO: compiled from: SpecialGenericSignatures.kt */
    public static final class a {

        /* JADX INFO: renamed from: a7.I$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SpecialGenericSignatures.kt */
        public static final class C7738a {

            /* JADX INFO: renamed from: a */
            public final String f7035a;

            /* JADX INFO: renamed from: b */
            public final Name2 f7036b;

            /* JADX INFO: renamed from: c */
            public final String f7037c;

            /* JADX INFO: renamed from: d */
            public final String f7038d;

            /* JADX INFO: renamed from: e */
            public final String f7039e;

            public C7738a(String classInternalName, Name2 name, String parameters, String returnType) {
                Intrinsics.m19859f(classInternalName, "classInternalName");
                Intrinsics.m19859f(name, "name");
                Intrinsics.m19859f(parameters, "parameters");
                Intrinsics.m19859f(returnType, "returnType");
                this.f7035a = classInternalName;
                this.f7036b = name;
                this.f7037c = parameters;
                this.f7038d = returnType;
                this.f7039e = SignatureBuildingComponents.f16287a.m18872k(classInternalName, name + CoreConstants.LEFT_PARENTHESIS_CHAR + parameters + CoreConstants.RIGHT_PARENTHESIS_CHAR + returnType);
            }

            /* JADX INFO: renamed from: b */
            public static /* synthetic */ C7738a m8777b(C7738a c7738a, String str, Name2 name2, String str2, String str3, int i9, Object obj) {
                if ((i9 & 1) != 0) {
                    str = c7738a.f7035a;
                }
                if ((i9 & 2) != 0) {
                    name2 = c7738a.f7036b;
                }
                if ((i9 & 4) != 0) {
                    str2 = c7738a.f7037c;
                }
                if ((i9 & 8) != 0) {
                    str3 = c7738a.f7038d;
                }
                return c7738a.m8778a(str, name2, str2, str3);
            }

            /* JADX INFO: renamed from: a */
            public final C7738a m8778a(String classInternalName, Name2 name, String parameters, String returnType) {
                Intrinsics.m19859f(classInternalName, "classInternalName");
                Intrinsics.m19859f(name, "name");
                Intrinsics.m19859f(parameters, "parameters");
                Intrinsics.m19859f(returnType, "returnType");
                return new C7738a(classInternalName, name, parameters, returnType);
            }

            /* JADX INFO: renamed from: c */
            public final Name2 m8779c() {
                return this.f7036b;
            }

            /* JADX INFO: renamed from: d */
            public final String m8780d() {
                return this.f7039e;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C7738a)) {
                    return false;
                }
                C7738a c7738a = (C7738a) obj;
                return Intrinsics.m19854a(this.f7035a, c7738a.f7035a) && Intrinsics.m19854a(this.f7036b, c7738a.f7036b) && Intrinsics.m19854a(this.f7037c, c7738a.f7037c) && Intrinsics.m19854a(this.f7038d, c7738a.f7038d);
            }

            public int hashCode() {
                return (((((this.f7035a.hashCode() * 31) + this.f7036b.hashCode()) * 31) + this.f7037c.hashCode()) * 31) + this.f7038d.hashCode();
            }

            public String toString() {
                return "NameAndSignature(classInternalName=" + this.f7035a + ", name=" + this.f7036b + ", parameters=" + this.f7037c + ", returnType=" + this.f7038d + CoreConstants.RIGHT_PARENTHESIS_CHAR;
            }
        }

        public a() {
        }

        /* JADX INFO: renamed from: b */
        public final Name2 m8765b(Name2 name) {
            Intrinsics.m19859f(name, "name");
            return m8769f().get(name);
        }

        /* JADX INFO: renamed from: c */
        public final List<String> m8766c() {
            return SpecialGenericSignatures.f7023c;
        }

        /* JADX INFO: renamed from: d */
        public final Set<Name2> m8767d() {
            return SpecialGenericSignatures.f7027g;
        }

        /* JADX INFO: renamed from: e */
        public final Set<String> m8768e() {
            return SpecialGenericSignatures.f7028h;
        }

        /* JADX INFO: renamed from: f */
        public final Map<Name2, Name2> m8769f() {
            return SpecialGenericSignatures.f7034n;
        }

        /* JADX INFO: renamed from: g */
        public final List<Name2> m8770g() {
            return SpecialGenericSignatures.f7033m;
        }

        /* JADX INFO: renamed from: h */
        public final C7738a m8771h() {
            return SpecialGenericSignatures.f7029i;
        }

        /* JADX INFO: renamed from: i */
        public final Map<String, c> m8772i() {
            return SpecialGenericSignatures.f7026f;
        }

        /* JADX INFO: renamed from: j */
        public final Map<String, Name2> m8773j() {
            return SpecialGenericSignatures.f7031k;
        }

        /* JADX INFO: renamed from: k */
        public final boolean m8774k(Name2 name2) {
            Intrinsics.m19859f(name2, "<this>");
            return m8770g().contains(name2);
        }

        /* JADX INFO: renamed from: l */
        public final b m8775l(String builtinSignature) {
            Intrinsics.m19859f(builtinSignature, "builtinSignature");
            if (m8766c().contains(builtinSignature)) {
                return b.ONE_COLLECTION_PARAMETER;
            }
            return ((c) Maps2.m21987i(m8772i(), builtinSignature)) == c.NULL ? b.OBJECT_PARAMETER_GENERIC : b.OBJECT_PARAMETER_NON_GENERIC;
        }

        /* JADX INFO: renamed from: m */
        public final C7738a m8776m(String str, String str2, String str3, String str4) {
            Name2 name2M23594j = Name2.m23594j(str2);
            Intrinsics.m19858e(name2M23594j, "identifier(...)");
            return new C7738a(str, name2M23594j, str3, str4);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: a7.I$b */
    /* JADX INFO: compiled from: SpecialGenericSignatures.kt */
    public enum b {
        ONE_COLLECTION_PARAMETER("Ljava/util/Collection<+Ljava/lang/Object;>;", false),
        OBJECT_PARAMETER_NON_GENERIC(null, true),
        OBJECT_PARAMETER_GENERIC("Ljava/lang/Object;", true);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());
        private final boolean isObjectReplacedWithTypeParameter;
        private final String valueParametersSignature;

        b(String str, boolean z9) {
            this.valueParametersSignature = str;
            this.isObjectReplacedWithTypeParameter = z9;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: a7.I$c */
    /* JADX INFO: compiled from: SpecialGenericSignatures.kt */
    public static final class c {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;
        private final Object defaultValue;
        public static final c NULL = new c(ActionConst.NULL, 0, null);
        public static final c INDEX = new c("INDEX", 1, -1);
        public static final c FALSE = new c("FALSE", 2, Boolean.FALSE);
        public static final c MAP_GET_OR_DEFAULT = new a("MAP_GET_OR_DEFAULT", 3);

        /* JADX INFO: renamed from: a7.I$c$a */
        /* JADX INFO: compiled from: SpecialGenericSignatures.kt */
        public static final class a extends c {
            /* JADX WARN: Illegal instructions before constructor call */
            public a(String str, int i9) {
                DefaultConstructorMarker defaultConstructorMarker = null;
                super(str, i9, defaultConstructorMarker, defaultConstructorMarker);
            }
        }

        private static final /* synthetic */ c[] $values() {
            return new c[]{NULL, INDEX, FALSE, MAP_GET_OR_DEFAULT};
        }

        static {
            c[] cVarArr$values = $values();
            $VALUES = cVarArr$values;
            $ENTRIES = EnumEntries2.m25252a(cVarArr$values);
        }

        public /* synthetic */ c(String str, int i9, Object obj, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i9, obj);
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }

        private c(String str, int i9, Object obj) {
            super(str, i9);
            this.defaultValue = obj;
        }
    }

    static {
        Set<String> setM22034i = Sets2.m22034i("containsAll", "removeAll", "retainAll");
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(setM22034i, 10));
        for (String str : setM22034i) {
            a aVar = f7021a;
            String desc = JvmPrimitiveType.BOOLEAN.getDesc();
            Intrinsics.m19858e(desc, "getDesc(...)");
            arrayList.add(aVar.m8776m("java/util/Collection", str, "Ljava/util/Collection;", desc));
        }
        f7022b = arrayList;
        ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((a.C7738a) it.next()).m8780d());
        }
        f7023c = arrayList2;
        List<a.C7738a> list = f7022b;
        ArrayList arrayList3 = new ArrayList(Iterables2.m22336x(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((a.C7738a) it2.next()).m8779c().m23597e());
        }
        f7024d = arrayList3;
        SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f16287a;
        a aVar2 = f7021a;
        String strM18870i = signatureBuildingComponents.m18870i("Collection");
        JvmPrimitiveType jvmPrimitiveType = JvmPrimitiveType.BOOLEAN;
        String desc2 = jvmPrimitiveType.getDesc();
        Intrinsics.m19858e(desc2, "getDesc(...)");
        a.C7738a c7738aM8776m = aVar2.m8776m(strM18870i, "contains", "Ljava/lang/Object;", desc2);
        c cVar = c.FALSE;
        Tuples tuplesM21624a = Tuples3.m21624a(c7738aM8776m, cVar);
        String strM18870i2 = signatureBuildingComponents.m18870i("Collection");
        String desc3 = jvmPrimitiveType.getDesc();
        Intrinsics.m19858e(desc3, "getDesc(...)");
        Tuples tuplesM21624a2 = Tuples3.m21624a(aVar2.m8776m(strM18870i2, "remove", "Ljava/lang/Object;", desc3), cVar);
        String strM18870i3 = signatureBuildingComponents.m18870i("Map");
        String desc4 = jvmPrimitiveType.getDesc();
        Intrinsics.m19858e(desc4, "getDesc(...)");
        Tuples tuplesM21624a3 = Tuples3.m21624a(aVar2.m8776m(strM18870i3, "containsKey", "Ljava/lang/Object;", desc4), cVar);
        String strM18870i4 = signatureBuildingComponents.m18870i("Map");
        String desc5 = jvmPrimitiveType.getDesc();
        Intrinsics.m19858e(desc5, "getDesc(...)");
        Tuples tuplesM21624a4 = Tuples3.m21624a(aVar2.m8776m(strM18870i4, "containsValue", "Ljava/lang/Object;", desc5), cVar);
        String strM18870i5 = signatureBuildingComponents.m18870i("Map");
        String desc6 = jvmPrimitiveType.getDesc();
        Intrinsics.m19858e(desc6, "getDesc(...)");
        Tuples tuplesM21624a5 = Tuples3.m21624a(aVar2.m8776m(strM18870i5, "remove", "Ljava/lang/Object;Ljava/lang/Object;", desc6), cVar);
        Tuples tuplesM21624a6 = Tuples3.m21624a(aVar2.m8776m(signatureBuildingComponents.m18870i("Map"), "getOrDefault", "Ljava/lang/Object;Ljava/lang/Object;", "Ljava/lang/Object;"), c.MAP_GET_OR_DEFAULT);
        a.C7738a c7738aM8776m2 = aVar2.m8776m(signatureBuildingComponents.m18870i("Map"), "get", "Ljava/lang/Object;", "Ljava/lang/Object;");
        c cVar2 = c.NULL;
        Tuples tuplesM21624a7 = Tuples3.m21624a(c7738aM8776m2, cVar2);
        Tuples tuplesM21624a8 = Tuples3.m21624a(aVar2.m8776m(signatureBuildingComponents.m18870i("Map"), "remove", "Ljava/lang/Object;", "Ljava/lang/Object;"), cVar2);
        String strM18870i6 = signatureBuildingComponents.m18870i("List");
        JvmPrimitiveType jvmPrimitiveType2 = JvmPrimitiveType.INT;
        String desc7 = jvmPrimitiveType2.getDesc();
        Intrinsics.m19858e(desc7, "getDesc(...)");
        a.C7738a c7738aM8776m3 = aVar2.m8776m(strM18870i6, "indexOf", "Ljava/lang/Object;", desc7);
        c cVar3 = c.INDEX;
        Tuples tuplesM21624a9 = Tuples3.m21624a(c7738aM8776m3, cVar3);
        String strM18870i7 = signatureBuildingComponents.m18870i("List");
        String desc8 = jvmPrimitiveType2.getDesc();
        Intrinsics.m19858e(desc8, "getDesc(...)");
        Map<a.C7738a, c> mapM21989k = Maps2.m21989k(tuplesM21624a, tuplesM21624a2, tuplesM21624a3, tuplesM21624a4, tuplesM21624a5, tuplesM21624a6, tuplesM21624a7, tuplesM21624a8, tuplesM21624a9, Tuples3.m21624a(aVar2.m8776m(strM18870i7, "lastIndexOf", "Ljava/lang/Object;", desc8), cVar3));
        f7025e = mapM21989k;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsJVM.m21982d(mapM21989k.size()));
        Iterator<T> it3 = mapM21989k.entrySet().iterator();
        while (it3.hasNext()) {
            Map.Entry entry = (Map.Entry) it3.next();
            linkedHashMap.put(((a.C7738a) entry.getKey()).m8780d(), entry.getValue());
        }
        f7026f = linkedHashMap;
        Set setM22037l = _Sets.m22037l(f7025e.keySet(), f7022b);
        ArrayList arrayList4 = new ArrayList(Iterables2.m22336x(setM22037l, 10));
        Iterator it4 = setM22037l.iterator();
        while (it4.hasNext()) {
            arrayList4.add(((a.C7738a) it4.next()).m8779c());
        }
        f7027g = _Collections.m21910d1(arrayList4);
        ArrayList arrayList5 = new ArrayList(Iterables2.m22336x(setM22037l, 10));
        Iterator it5 = setM22037l.iterator();
        while (it5.hasNext()) {
            arrayList5.add(((a.C7738a) it5.next()).m8780d());
        }
        f7028h = _Collections.m21910d1(arrayList5);
        a aVar3 = f7021a;
        JvmPrimitiveType jvmPrimitiveType3 = JvmPrimitiveType.INT;
        String desc9 = jvmPrimitiveType3.getDesc();
        Intrinsics.m19858e(desc9, "getDesc(...)");
        a.C7738a c7738aM8776m4 = aVar3.m8776m("java/util/List", "removeAt", desc9, "Ljava/lang/Object;");
        f7029i = c7738aM8776m4;
        SignatureBuildingComponents signatureBuildingComponents2 = SignatureBuildingComponents.f16287a;
        String strM18869h = signatureBuildingComponents2.m18869h("Number");
        String desc10 = JvmPrimitiveType.BYTE.getDesc();
        Intrinsics.m19858e(desc10, "getDesc(...)");
        Tuples tuplesM21624a10 = Tuples3.m21624a(aVar3.m8776m(strM18869h, "toByte", "", desc10), Name2.m23594j("byteValue"));
        String strM18869h2 = signatureBuildingComponents2.m18869h("Number");
        String desc11 = JvmPrimitiveType.SHORT.getDesc();
        Intrinsics.m19858e(desc11, "getDesc(...)");
        Tuples tuplesM21624a11 = Tuples3.m21624a(aVar3.m8776m(strM18869h2, "toShort", "", desc11), Name2.m23594j("shortValue"));
        String strM18869h3 = signatureBuildingComponents2.m18869h("Number");
        String desc12 = jvmPrimitiveType3.getDesc();
        Intrinsics.m19858e(desc12, "getDesc(...)");
        Tuples tuplesM21624a12 = Tuples3.m21624a(aVar3.m8776m(strM18869h3, "toInt", "", desc12), Name2.m23594j("intValue"));
        String strM18869h4 = signatureBuildingComponents2.m18869h("Number");
        String desc13 = JvmPrimitiveType.LONG.getDesc();
        Intrinsics.m19858e(desc13, "getDesc(...)");
        Tuples tuplesM21624a13 = Tuples3.m21624a(aVar3.m8776m(strM18869h4, "toLong", "", desc13), Name2.m23594j("longValue"));
        String strM18869h5 = signatureBuildingComponents2.m18869h("Number");
        String desc14 = JvmPrimitiveType.FLOAT.getDesc();
        Intrinsics.m19858e(desc14, "getDesc(...)");
        Tuples tuplesM21624a14 = Tuples3.m21624a(aVar3.m8776m(strM18869h5, "toFloat", "", desc14), Name2.m23594j("floatValue"));
        String strM18869h6 = signatureBuildingComponents2.m18869h("Number");
        String desc15 = JvmPrimitiveType.DOUBLE.getDesc();
        Intrinsics.m19858e(desc15, "getDesc(...)");
        Tuples tuplesM21624a15 = Tuples3.m21624a(aVar3.m8776m(strM18869h6, "toDouble", "", desc15), Name2.m23594j("doubleValue"));
        Tuples tuplesM21624a16 = Tuples3.m21624a(c7738aM8776m4, Name2.m23594j("remove"));
        String strM18869h7 = signatureBuildingComponents2.m18869h("CharSequence");
        String desc16 = jvmPrimitiveType3.getDesc();
        Intrinsics.m19858e(desc16, "getDesc(...)");
        String desc17 = JvmPrimitiveType.CHAR.getDesc();
        Intrinsics.m19858e(desc17, "getDesc(...)");
        Map<a.C7738a, Name2> mapM21989k2 = Maps2.m21989k(tuplesM21624a10, tuplesM21624a11, tuplesM21624a12, tuplesM21624a13, tuplesM21624a14, tuplesM21624a15, tuplesM21624a16, Tuples3.m21624a(aVar3.m8776m(strM18869h7, "get", desc16, desc17), Name2.m23594j("charAt")));
        f7030j = mapM21989k2;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsJVM.m21982d(mapM21989k2.size()));
        Iterator<T> it6 = mapM21989k2.entrySet().iterator();
        while (it6.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it6.next();
            linkedHashMap2.put(((a.C7738a) entry2.getKey()).m8780d(), entry2.getValue());
        }
        f7031k = linkedHashMap2;
        Map<a.C7738a, Name2> map = f7030j;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry<a.C7738a, Name2> entry3 : map.entrySet()) {
            linkedHashSet.add(a.C7738a.m8777b(entry3.getKey(), null, entry3.getValue(), null, null, 13, null).m8780d());
        }
        f7032l = linkedHashSet;
        Set<a.C7738a> setKeySet = f7030j.keySet();
        ArrayList arrayList6 = new ArrayList(Iterables2.m22336x(setKeySet, 10));
        Iterator<T> it7 = setKeySet.iterator();
        while (it7.hasNext()) {
            arrayList6.add(((a.C7738a) it7.next()).m8779c());
        }
        f7033m = arrayList6;
        Set<Map.Entry<a.C7738a, Name2>> setEntrySet = f7030j.entrySet();
        ArrayList<Tuples> arrayList7 = new ArrayList(Iterables2.m22336x(setEntrySet, 10));
        Iterator<T> it8 = setEntrySet.iterator();
        while (it8.hasNext()) {
            Map.Entry entry4 = (Map.Entry) it8.next();
            arrayList7.add(new Tuples(((a.C7738a) entry4.getKey()).m8779c(), entry4.getValue()));
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(_Ranges.m2279c(MapsJVM.m21982d(Iterables2.m22336x(arrayList7, 10)), 16));
        for (Tuples tuples : arrayList7) {
            linkedHashMap3.put((Name2) tuples.m21611d(), (Name2) tuples.m21610c());
        }
        f7034n = linkedHashMap3;
    }
}
