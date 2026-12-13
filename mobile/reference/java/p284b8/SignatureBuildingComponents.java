package p284b8;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p334f7._Collections;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: b8.A, reason: use source file name */
/* JADX INFO: compiled from: SignatureBuildingComponents.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class SignatureBuildingComponents {

    /* JADX INFO: renamed from: a */
    public static final SignatureBuildingComponents f14322a = new SignatureBuildingComponents();

    /* JADX INFO: renamed from: b8.A$a */
    /* JADX INFO: compiled from: SignatureBuildingComponents.kt */
    public static final class a extends Lambda implements Function1<String, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final a f14323e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return SignatureBuildingComponents.f14322a.m15693c(it);
        }
    }

    /* JADX INFO: renamed from: b */
    public final String[] m15692b(String... signatures) {
        Intrinsics3.m34267g(signatures, "signatures");
        ArrayList arrayList = new ArrayList(signatures.length);
        for (String str : signatures) {
            arrayList.add("<init>(" + str + ")V");
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    /* JADX INFO: renamed from: c */
    public final String m15693c(String str) {
        if (str.length() <= 1) {
            return str;
        }
        return 'L' + str + ';';
    }

    /* JADX INFO: renamed from: d */
    public final Set<String> m15694d(String internalName, String... signatures) {
        Intrinsics3.m34267g(internalName, "internalName");
        Intrinsics3.m34267g(signatures, "signatures");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str : signatures) {
            linkedHashSet.add(internalName + CoreConstants.DOT + str);
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: e */
    public final Set<String> m15695e(String name, String... signatures) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(signatures, "signatures");
        return m15694d(m15698h(name), (String[]) Arrays.copyOf(signatures, signatures.length));
    }

    /* JADX INFO: renamed from: f */
    public final Set<String> m15696f(String name, String... signatures) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(signatures, "signatures");
        return m15694d(m15699i(name), (String[]) Arrays.copyOf(signatures, signatures.length));
    }

    /* JADX INFO: renamed from: g */
    public final String m15697g(String name) {
        Intrinsics3.m34267g(name, "name");
        return "java/util/function/" + name;
    }

    /* JADX INFO: renamed from: h */
    public final String m15698h(String name) {
        Intrinsics3.m34267g(name, "name");
        return "java/lang/" + name;
    }

    /* JADX INFO: renamed from: i */
    public final String m15699i(String name) {
        Intrinsics3.m34267g(name, "name");
        return "java/util/" + name;
    }

    /* JADX INFO: renamed from: j */
    public final String m15700j(String name, List<String> parameters, String ret) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(parameters, "parameters");
        Intrinsics3.m34267g(ret, "ret");
        return name + CoreConstants.LEFT_PARENTHESIS_CHAR + _Collections.m28223u0(parameters, "", null, null, 0, null, a.f14323e, 30, null) + CoreConstants.RIGHT_PARENTHESIS_CHAR + m15693c(ret);
    }

    /* JADX INFO: renamed from: k */
    public final String m15701k(String internalName, String jvmDescriptor) {
        Intrinsics3.m34267g(internalName, "internalName");
        Intrinsics3.m34267g(jvmDescriptor, "jvmDescriptor");
        return internalName + CoreConstants.DOT + jvmDescriptor;
    }
}
