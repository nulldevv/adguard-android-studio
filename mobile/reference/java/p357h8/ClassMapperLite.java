package p357h8;

import ch.qos.logback.core.CoreConstants;
import com.fasterxml.jackson.core.JsonPointer;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p139N8.StringsJVM;
import p334f7.Collections4;
import p334f7._Collections;
import p422n7.progressionUtil;
import p477s7.JvmPlatformAnnotations;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: h8.b, reason: use source file name */
/* JADX INFO: compiled from: ClassMapperLite.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ClassMapperLite {

    /* JADX INFO: renamed from: a */
    public static final ClassMapperLite f32830a = new ClassMapperLite();

    /* JADX INFO: renamed from: b */
    public static final String f32831b = _Collections.m28223u0(Collections4.m28627p('k', 'o', 't', 'l', 'i', 'n'), "", null, null, 0, null, null, 62, null);

    /* JADX INFO: renamed from: c */
    public static final Map<String, String> f32832c;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List listM28627p = Collections4.m28627p("Boolean", "Z", "Char", "C", "Byte", "B", "Short", "S", "Int", "I", "Float", "F", "Long", "J", "Double", "D");
        int iM35439c = progressionUtil.m35439c(0, listM28627p.size() - 1, 2);
        if (iM35439c >= 0) {
            int i10 = 0;
            while (true) {
                StringBuilder sb = new StringBuilder();
                String str = f32831b;
                sb.append(str);
                sb.append(JsonPointer.SEPARATOR);
                sb.append((String) listM28627p.get(i10));
                int i11 = i10 + 1;
                linkedHashMap.put(sb.toString(), listM28627p.get(i11));
                linkedHashMap.put(str + JsonPointer.SEPARATOR + ((String) listM28627p.get(i10)) + "Array", '[' + ((String) listM28627p.get(i11)));
                if (i10 == iM35439c) {
                    break;
                } else {
                    i10 += 2;
                }
            }
        }
        linkedHashMap.put(f32831b + "/Unit", "V");
        m29604a(linkedHashMap, "Any", "java/lang/Object");
        m29604a(linkedHashMap, "Nothing", "java/lang/Void");
        m29604a(linkedHashMap, "Annotation", "java/lang/annotation/Annotation");
        for (String str2 : Collections4.m28627p("String", "CharSequence", "Throwable", "Cloneable", "Number", "Comparable", "Enum")) {
            m29604a(linkedHashMap, str2, "java/lang/" + str2);
        }
        for (String str3 : Collections4.m28627p("Iterator", "Collection", "List", "Set", "Map", "ListIterator")) {
            m29604a(linkedHashMap, "collections/" + str3, "java/util/" + str3);
            m29604a(linkedHashMap, "collections/Mutable" + str3, "java/util/" + str3);
        }
        m29604a(linkedHashMap, "collections/Iterable", "java/lang/Iterable");
        m29604a(linkedHashMap, "collections/MutableIterable", "java/lang/Iterable");
        m29604a(linkedHashMap, "collections/Map.Entry", "java/util/Map$Entry");
        m29604a(linkedHashMap, "collections/MutableMap.MutableEntry", "java/util/Map$Entry");
        for (int i12 = 0; i12 < 23; i12++) {
            StringBuilder sb2 = new StringBuilder();
            String str4 = f32831b;
            sb2.append(str4);
            sb2.append("/jvm/functions/Function");
            sb2.append(i12);
            m29604a(linkedHashMap, "Function" + i12, sb2.toString());
            m29604a(linkedHashMap, "reflect/KFunction" + i12, str4 + "/reflect/KFunction");
        }
        for (String str5 : Collections4.m28627p("Char", "Byte", "Short", "Int", "Float", "Long", "Double", "String", "Enum")) {
            m29604a(linkedHashMap, str5 + ".Companion", f32831b + "/jvm/internal/" + str5 + "CompanionObject");
        }
        f32832c = linkedHashMap;
    }

    /* JADX INFO: renamed from: a */
    public static final void m29604a(Map<String, String> map, String str, String str2) {
        map.put(f32831b + JsonPointer.SEPARATOR + str, 'L' + str2 + ';');
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: b */
    public static final String m29605b(String classId) {
        Intrinsics3.m34267g(classId, "classId");
        String str = f32832c.get(classId);
        if (str != null) {
            return str;
        }
        return 'L' + StringsJVM.m8981D(classId, CoreConstants.DOT, CoreConstants.DOLLAR, false, 4, null) + ';';
    }
}
