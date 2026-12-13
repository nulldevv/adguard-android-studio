package com.google.crypto.tink.shaded.protobuf;

import ch.qos.logback.core.joran.action.Action;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.U, reason: use source file name */
/* JADX INFO: compiled from: MessageLiteToString.java */
/* JADX INFO: loaded from: classes3.dex */
public final class MessageLiteToString {

    /* JADX INFO: renamed from: a */
    public static final char[] f26153a;

    static {
        char[] cArr = new char[80];
        f26153a = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* JADX INFO: renamed from: a */
    public static void m25069a(int i10, StringBuilder sb) {
        while (i10 > 0) {
            char[] cArr = f26153a;
            int length = i10 > cArr.length ? cArr.length : i10;
            sb.append(cArr, 0, length);
            i10 -= length;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m25070b(Object obj) {
        if (obj instanceof Boolean) {
            return !((Boolean) obj).booleanValue();
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue() == 0;
        }
        if (obj instanceof Float) {
            return Float.floatToRawIntBits(((Float) obj).floatValue()) == 0;
        }
        if (obj instanceof Double) {
            return Double.doubleToRawLongBits(((Double) obj).doubleValue()) == 0;
        }
        if (obj instanceof String) {
            return obj.equals("");
        }
        if (obj instanceof ByteString3) {
            return obj.equals(ByteString3.f26202i);
        }
        if (obj instanceof MessageLite) {
            return obj == ((MessageLite) obj).mo25068a();
        }
        return (obj instanceof Enum) && ((Enum) obj).ordinal() == 0;
    }

    /* JADX INFO: renamed from: c */
    public static String m25071c(String str) {
        if (str.isEmpty()) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(Character.toLowerCase(str.charAt(0)));
        for (int i10 = 1; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (Character.isUpperCase(cCharAt)) {
                sb.append("_");
            }
            sb.append(Character.toLowerCase(cCharAt));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: d */
    public static void m25072d(StringBuilder sb, int i10, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m25072d(sb, i10, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m25072d(sb, i10, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        m25069a(i10, sb);
        sb.append(m25071c(str));
        if (obj instanceof String) {
            sb.append(": \"");
            sb.append(TextFormatEscaper.m25645c((String) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof ByteString3) {
            sb.append(": \"");
            sb.append(TextFormatEscaper.m25643a((ByteString3) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof GeneratedMessageLite) {
            sb.append(" {");
            m25073e((GeneratedMessageLite) obj, sb, i10 + 2);
            sb.append("\n");
            m25069a(i10, sb);
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i11 = i10 + 2;
        m25072d(sb, i11, Action.KEY_ATTRIBUTE, entry.getKey());
        m25072d(sb, i11, "value", entry.getValue());
        sb.append("\n");
        m25069a(i10, sb);
        sb.append("}");
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0172  */
    /* JADX WARN: Code duplicated, block: B:65:0x018f  */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x0172, please report this as an issue */
    /* JADX INFO: renamed from: e */
    public static void m25073e(MessageLite messageLite, StringBuilder sb, int i10) {
        int i11;
        int i12;
        Method method;
        Method method2;
        Object objM25880C;
        Method method3;
        Method method4;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = messageLite.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i13 = 0;
        while (true) {
            i11 = 3;
            if (i13 >= length) {
                break;
            }
            Method method5 = declaredMethods[i13];
            if (!Modifier.isStatic(method5.getModifiers()) && method5.getName().length() >= 3) {
                if (method5.getName().startsWith("set")) {
                    hashSet.add(method5.getName());
                } else if (Modifier.isPublic(method5.getModifiers()) && method5.getParameterTypes().length == 0) {
                    if (method5.getName().startsWith("has")) {
                        map.put(method5.getName(), method5);
                    } else if (method5.getName().startsWith("get")) {
                        treeMap.put(method5.getName(), method5);
                    }
                }
            }
            i13++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i11);
            if (!strSubstring.endsWith("List") || strSubstring.endsWith("OrBuilderList") || strSubstring.equals("List") || (method4 = (Method) entry.getValue()) == null || !method4.getReturnType().equals(List.class)) {
                if (!strSubstring.endsWith("Map") || strSubstring.equals("Map") || (method3 = (Method) entry.getValue()) == null || !method3.getReturnType().equals(Map.class) || method3.isAnnotationPresent(Deprecated.class) || !Modifier.isPublic(method3.getModifiers())) {
                    i12 = 3;
                    if (hashSet.contains("set" + strSubstring)) {
                        if (strSubstring.endsWith("Bytes")) {
                            if (!treeMap.containsKey("get" + strSubstring.substring(0, strSubstring.length() - 5))) {
                                method = (Method) entry.getValue();
                                method2 = (Method) map.get("has" + strSubstring);
                                if (method != null) {
                                    objM25880C = GeneratedMessageLite.m25880C(method, messageLite, new Object[0]);
                                    if (method2 == null ? ((Boolean) GeneratedMessageLite.m25880C(method2, messageLite, new Object[0])).booleanValue() : !m25070b(objM25880C)) {
                                        m25072d(sb, i10, strSubstring, objM25880C);
                                    }
                                }
                            }
                        } else {
                            method = (Method) entry.getValue();
                            method2 = (Method) map.get("has" + strSubstring);
                            if (method != null) {
                                objM25880C = GeneratedMessageLite.m25880C(method, messageLite, new Object[0]);
                                if (method2 == null) {
                                    m25072d(sb, i10, strSubstring, objM25880C);
                                } else {
                                    m25072d(sb, i10, strSubstring, objM25880C);
                                }
                            }
                        }
                    }
                } else {
                    i12 = 3;
                    m25072d(sb, i10, strSubstring.substring(0, strSubstring.length() - 3), GeneratedMessageLite.m25880C(method3, messageLite, new Object[0]));
                }
                i11 = i12;
            } else {
                m25072d(sb, i10, strSubstring.substring(0, strSubstring.length() - 4), GeneratedMessageLite.m25880C(method4, messageLite, new Object[0]));
                i11 = 3;
            }
        }
        if (messageLite instanceof GeneratedMessageLite.c) {
            Iterator<Map.Entry<T, Object>> itM25854s = ((GeneratedMessageLite.c) messageLite).extensions.m25854s();
            while (itM25854s.hasNext()) {
                Map.Entry entry2 = (Map.Entry) itM25854s.next();
                m25072d(sb, i10, "[" + ((GeneratedMessageLite.d) entry2.getKey()).getNumber() + "]", entry2.getValue());
            }
        }
        UnknownFieldSetLite unknownFieldSetLite = ((GeneratedMessageLite) messageLite).unknownFields;
        if (unknownFieldSetLite != null) {
            unknownFieldSetLite.m25687m(sb, i10);
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m25074f(MessageLite messageLite, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(str);
        m25073e(messageLite, sb, 0);
        return sb.toString();
    }
}
