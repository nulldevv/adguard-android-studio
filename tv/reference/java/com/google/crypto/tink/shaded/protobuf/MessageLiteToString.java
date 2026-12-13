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
/* JADX INFO: loaded from: classes2.dex */
public final class MessageLiteToString {

    /* JADX INFO: renamed from: a */
    public static final char[] f11766a;

    static {
        char[] cArr = new char[80];
        f11766a = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* JADX INFO: renamed from: a */
    public static void m13090a(int i9, StringBuilder sb) {
        while (i9 > 0) {
            char[] cArr = f11766a;
            int length = i9 > cArr.length ? cArr.length : i9;
            sb.append(cArr, 0, length);
            i9 -= length;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m13091b(Object obj) {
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
        if (obj instanceof ByteString) {
            return obj.equals(ByteString.f11815i);
        }
        if (obj instanceof MessageLite) {
            return obj == ((MessageLite) obj).mo13089a();
        }
        return (obj instanceof Enum) && ((Enum) obj).ordinal() == 0;
    }

    /* JADX INFO: renamed from: c */
    public static String m13092c(String str) {
        if (str.isEmpty()) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(Character.toLowerCase(str.charAt(0)));
        for (int i9 = 1; i9 < str.length(); i9++) {
            char cCharAt = str.charAt(i9);
            if (Character.isUpperCase(cCharAt)) {
                sb.append("_");
            }
            sb.append(Character.toLowerCase(cCharAt));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: d */
    public static void m13093d(StringBuilder sb, int i9, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m13093d(sb, i9, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m13093d(sb, i9, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        m13090a(i9, sb);
        sb.append(m13092c(str));
        if (obj instanceof String) {
            sb.append(": \"");
            sb.append(TextFormatEscaper.m13666c((String) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof ByteString) {
            sb.append(": \"");
            sb.append(TextFormatEscaper.m13664a((ByteString) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof GeneratedMessageLite) {
            sb.append(" {");
            m13094e((GeneratedMessageLite) obj, sb, i9 + 2);
            sb.append("\n");
            m13090a(i9, sb);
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
        int i10 = i9 + 2;
        m13093d(sb, i10, Action.KEY_ATTRIBUTE, entry.getKey());
        m13093d(sb, i10, "value", entry.getValue());
        sb.append("\n");
        m13090a(i9, sb);
        sb.append("}");
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0172  */
    /* JADX WARN: Code duplicated, block: B:65:0x018f  */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x0172, please report this as an issue */
    /* JADX INFO: renamed from: e */
    public static void m13094e(MessageLite messageLite, StringBuilder sb, int i9) {
        int i10;
        int i11;
        Method method;
        Method method2;
        Object objM13901C;
        Method method3;
        Method method4;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = messageLite.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i12 = 0;
        while (true) {
            i10 = 3;
            if (i12 >= length) {
                break;
            }
            Method method5 = declaredMethods[i12];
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
            i12++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i10);
            if (!strSubstring.endsWith("List") || strSubstring.endsWith("OrBuilderList") || strSubstring.equals("List") || (method4 = (Method) entry.getValue()) == null || !method4.getReturnType().equals(List.class)) {
                if (!strSubstring.endsWith("Map") || strSubstring.equals("Map") || (method3 = (Method) entry.getValue()) == null || !method3.getReturnType().equals(Map.class) || method3.isAnnotationPresent(Deprecated.class) || !Modifier.isPublic(method3.getModifiers())) {
                    i11 = 3;
                    if (hashSet.contains("set" + strSubstring)) {
                        if (strSubstring.endsWith("Bytes")) {
                            if (!treeMap.containsKey("get" + strSubstring.substring(0, strSubstring.length() - 5))) {
                                method = (Method) entry.getValue();
                                method2 = (Method) map.get("has" + strSubstring);
                                if (method != null) {
                                    objM13901C = GeneratedMessageLite.m13901C(method, messageLite, new Object[0]);
                                    if (method2 == null ? ((Boolean) GeneratedMessageLite.m13901C(method2, messageLite, new Object[0])).booleanValue() : !m13091b(objM13901C)) {
                                        m13093d(sb, i9, strSubstring, objM13901C);
                                    }
                                }
                            }
                        } else {
                            method = (Method) entry.getValue();
                            method2 = (Method) map.get("has" + strSubstring);
                            if (method != null) {
                                objM13901C = GeneratedMessageLite.m13901C(method, messageLite, new Object[0]);
                                if (method2 == null) {
                                    m13093d(sb, i9, strSubstring, objM13901C);
                                } else {
                                    m13093d(sb, i9, strSubstring, objM13901C);
                                }
                            }
                        }
                    }
                } else {
                    i11 = 3;
                    m13093d(sb, i9, strSubstring.substring(0, strSubstring.length() - 3), GeneratedMessageLite.m13901C(method3, messageLite, new Object[0]));
                }
                i10 = i11;
            } else {
                m13093d(sb, i9, strSubstring.substring(0, strSubstring.length() - 4), GeneratedMessageLite.m13901C(method4, messageLite, new Object[0]));
                i10 = 3;
            }
        }
        if (messageLite instanceof GeneratedMessageLite.c) {
            Iterator<Map.Entry<T, Object>> itM13875s = ((GeneratedMessageLite.c) messageLite).extensions.m13875s();
            while (itM13875s.hasNext()) {
                Map.Entry entry2 = (Map.Entry) itM13875s.next();
                m13093d(sb, i9, "[" + ((GeneratedMessageLite.d) entry2.getKey()).getNumber() + "]", entry2.getValue());
            }
        }
        UnknownFieldSetLite unknownFieldSetLite = ((GeneratedMessageLite) messageLite).unknownFields;
        if (unknownFieldSetLite != null) {
            unknownFieldSetLite.m13708m(sb, i9);
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m13095f(MessageLite messageLite, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(str);
        m13094e(messageLite, sb, 0);
        return sb.toString();
    }
}
