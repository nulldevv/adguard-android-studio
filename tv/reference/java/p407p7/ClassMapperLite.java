package p407p7;

import ch.qos.logback.core.CoreConstants;
import com.fasterxml.jackson.core.JsonPointer;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p007A6.JvmPlatformAnnotations;
import p197V7.StringsJVM;
import p386n6.Collections5;
import p386n6._Collections;
import p466v6.progressionUtil;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: p7.b, reason: use source file name */
/* JADX INFO: compiled from: ClassMapperLite.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ClassMapperLite {

    /* JADX INFO: renamed from: a */
    public static final ClassMapperLite f19501a = new ClassMapperLite();

    /* JADX INFO: renamed from: b */
    public static final String f19502b = _Collections.m21932v0(Collections5.m22328p('k', 'o', 't', 'l', 'i', 'n'), "", null, null, 0, null, null, 62, null);

    /* JADX INFO: renamed from: c */
    public static final Map<String, String> f19503c;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List listM22328p = Collections5.m22328p("Boolean", "Z", "Char", "C", "Byte", "B", "Short", "S", "Int", "I", "Float", "F", "Long", "J", "Double", "D");
        int iM25464c = progressionUtil.m25464c(0, listM22328p.size() - 1, 2);
        if (iM25464c >= 0) {
            int i9 = 0;
            while (true) {
                StringBuilder sb = new StringBuilder();
                String str = f19502b;
                sb.append(str);
                sb.append(JsonPointer.SEPARATOR);
                sb.append((String) listM22328p.get(i9));
                int i10 = i9 + 1;
                linkedHashMap.put(sb.toString(), listM22328p.get(i10));
                linkedHashMap.put(str + JsonPointer.SEPARATOR + ((String) listM22328p.get(i9)) + "Array", '[' + ((String) listM22328p.get(i10)));
                if (i9 == iM25464c) {
                    break;
                } else {
                    i9 += 2;
                }
            }
        }
        linkedHashMap.put(f19502b + "/Unit", "V");
        m23204a(linkedHashMap, "Any", "java/lang/Object");
        m23204a(linkedHashMap, "Nothing", "java/lang/Void");
        m23204a(linkedHashMap, "Annotation", "java/lang/annotation/Annotation");
        for (String str2 : Collections5.m22328p("String", "CharSequence", "Throwable", "Cloneable", "Number", "Comparable", "Enum")) {
            m23204a(linkedHashMap, str2, "java/lang/" + str2);
        }
        for (String str3 : Collections5.m22328p("Iterator", "Collection", "List", "Set", "Map", "ListIterator")) {
            m23204a(linkedHashMap, "collections/" + str3, "java/util/" + str3);
            m23204a(linkedHashMap, "collections/Mutable" + str3, "java/util/" + str3);
        }
        m23204a(linkedHashMap, "collections/Iterable", "java/lang/Iterable");
        m23204a(linkedHashMap, "collections/MutableIterable", "java/lang/Iterable");
        m23204a(linkedHashMap, "collections/Map.Entry", "java/util/Map$Entry");
        m23204a(linkedHashMap, "collections/MutableMap.MutableEntry", "java/util/Map$Entry");
        for (int i11 = 0; i11 < 23; i11++) {
            StringBuilder sb2 = new StringBuilder();
            String str4 = f19502b;
            sb2.append(str4);
            sb2.append("/jvm/functions/Function");
            sb2.append(i11);
            m23204a(linkedHashMap, "Function" + i11, sb2.toString());
            m23204a(linkedHashMap, "reflect/KFunction" + i11, str4 + "/reflect/KFunction");
        }
        for (String str5 : Collections5.m22328p("Char", "Byte", "Short", "Int", "Float", "Long", "Double", "String", "Enum")) {
            m23204a(linkedHashMap, str5 + ".Companion", f19502b + "/jvm/internal/" + str5 + "CompanionObject");
        }
        f19503c = linkedHashMap;
    }

    /* JADX INFO: renamed from: a */
    public static final void m23204a(Map<String, String> map, String str, String str2) {
        map.put(f19502b + JsonPointer.SEPARATOR + str, 'L' + str2 + ';');
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: b */
    public static final String m23205b(String classId) {
        Intrinsics.m19859f(classId, "classId");
        String str = f19503c.get(classId);
        if (str != null) {
            return str;
        }
        return 'L' + StringsJVM.m7127D(classId, CoreConstants.DOT, CoreConstants.DOLLAR, false, 4, null) + ';';
    }
}
