package p347j7;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p386n6._Collections;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: j7.A, reason: use source file name */
/* JADX INFO: compiled from: SignatureBuildingComponents.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class SignatureBuildingComponents {

    /* JADX INFO: renamed from: a */
    public static final SignatureBuildingComponents f16287a = new SignatureBuildingComponents();

    /* JADX INFO: renamed from: j7.A$a */
    /* JADX INFO: compiled from: SignatureBuildingComponents.kt */
    public static final class a extends Lambda implements Function1<String, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final a f16288e = new a();

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return SignatureBuildingComponents.f16287a.m18864c(it);
        }
    }

    /* JADX INFO: renamed from: b */
    public final String[] m18863b(String... signatures) {
        Intrinsics.m19859f(signatures, "signatures");
        ArrayList arrayList = new ArrayList(signatures.length);
        for (String str : signatures) {
            arrayList.add("<init>(" + str + ")V");
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    /* JADX INFO: renamed from: c */
    public final String m18864c(String str) {
        if (str.length() <= 1) {
            return str;
        }
        return 'L' + str + ';';
    }

    /* JADX INFO: renamed from: d */
    public final Set<String> m18865d(String internalName, String... signatures) {
        Intrinsics.m19859f(internalName, "internalName");
        Intrinsics.m19859f(signatures, "signatures");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str : signatures) {
            linkedHashSet.add(internalName + CoreConstants.DOT + str);
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: e */
    public final Set<String> m18866e(String name, String... signatures) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(signatures, "signatures");
        return m18865d(m18869h(name), (String[]) Arrays.copyOf(signatures, signatures.length));
    }

    /* JADX INFO: renamed from: f */
    public final Set<String> m18867f(String name, String... signatures) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(signatures, "signatures");
        return m18865d(m18870i(name), (String[]) Arrays.copyOf(signatures, signatures.length));
    }

    /* JADX INFO: renamed from: g */
    public final String m18868g(String name) {
        Intrinsics.m19859f(name, "name");
        return "java/util/function/" + name;
    }

    /* JADX INFO: renamed from: h */
    public final String m18869h(String name) {
        Intrinsics.m19859f(name, "name");
        return "java/lang/" + name;
    }

    /* JADX INFO: renamed from: i */
    public final String m18870i(String name) {
        Intrinsics.m19859f(name, "name");
        return "java/util/" + name;
    }

    /* JADX INFO: renamed from: j */
    public final String m18871j(String name, List<String> parameters, String ret) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(parameters, "parameters");
        Intrinsics.m19859f(ret, "ret");
        return name + CoreConstants.LEFT_PARENTHESIS_CHAR + _Collections.m21932v0(parameters, "", null, null, 0, null, a.f16288e, 30, null) + CoreConstants.RIGHT_PARENTHESIS_CHAR + m18864c(ret);
    }

    /* JADX INFO: renamed from: k */
    public final String m18872k(String internalName, String jvmDescriptor) {
        Intrinsics.m19859f(internalName, "internalName");
        Intrinsics.m19859f(jvmDescriptor, "jvmDescriptor");
        return internalName + CoreConstants.DOT + jvmDescriptor;
    }
}
