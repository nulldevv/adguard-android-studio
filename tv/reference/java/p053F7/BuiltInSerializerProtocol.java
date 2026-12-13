package p053F7;

import ch.qos.logback.core.CoreConstants;
import com.fasterxml.jackson.core.JsonPointer;
import java.util.List;
import p035D7.SerializerExtensionProtocol;
import p197V7.StringsJVM;
import p367l7.C6528b;
import p367l7.C6529c;
import p367l7.C6530d;
import p367l7.C6533g;
import p367l7.C6535i;
import p367l7.C6538l;
import p367l7.C6540n;
import p367l7.C6543q;
import p367l7.C6545s;
import p367l7.C6547u;
import p377m7.BuiltInsProtoBuf;
import p417q7.FqName;
import p437s7.ExtensionRegistryLite2;
import p437s7.GeneratedMessageLite2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: F7.a, reason: use source file name */
/* JADX INFO: compiled from: BuiltInSerializerProtocol.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class BuiltInSerializerProtocol extends SerializerExtensionProtocol {

    /* JADX INFO: renamed from: r */
    public static final BuiltInSerializerProtocol f1354r = new BuiltInSerializerProtocol();

    /* JADX WARN: Illegal instructions before constructor call */
    public BuiltInSerializerProtocol() {
        ExtensionRegistryLite2 extensionRegistryLite2M24086d = ExtensionRegistryLite2.m24086d();
        BuiltInsProtoBuf.m21681a(extensionRegistryLite2M24086d);
        Intrinsics.m19858e(extensionRegistryLite2M24086d, "apply(...)");
        GeneratedMessageLite2.f<C6538l, Integer> packageFqName = BuiltInsProtoBuf.f18596a;
        Intrinsics.m19858e(packageFqName, "packageFqName");
        GeneratedMessageLite2.f<C6530d, List<C6528b>> constructorAnnotation = BuiltInsProtoBuf.f18598c;
        Intrinsics.m19858e(constructorAnnotation, "constructorAnnotation");
        GeneratedMessageLite2.f<C6529c, List<C6528b>> classAnnotation = BuiltInsProtoBuf.f18597b;
        Intrinsics.m19858e(classAnnotation, "classAnnotation");
        GeneratedMessageLite2.f<C6535i, List<C6528b>> functionAnnotation = BuiltInsProtoBuf.f18599d;
        Intrinsics.m19858e(functionAnnotation, "functionAnnotation");
        GeneratedMessageLite2.f<C6540n, List<C6528b>> propertyAnnotation = BuiltInsProtoBuf.f18600e;
        Intrinsics.m19858e(propertyAnnotation, "propertyAnnotation");
        GeneratedMessageLite2.f<C6540n, List<C6528b>> propertyGetterAnnotation = BuiltInsProtoBuf.f18601f;
        Intrinsics.m19858e(propertyGetterAnnotation, "propertyGetterAnnotation");
        GeneratedMessageLite2.f<C6540n, List<C6528b>> propertySetterAnnotation = BuiltInsProtoBuf.f18602g;
        Intrinsics.m19858e(propertySetterAnnotation, "propertySetterAnnotation");
        GeneratedMessageLite2.f<C6533g, List<C6528b>> enumEntryAnnotation = BuiltInsProtoBuf.f18604i;
        Intrinsics.m19858e(enumEntryAnnotation, "enumEntryAnnotation");
        GeneratedMessageLite2.f<C6540n, C6528b.b.c> compileTimeValue = BuiltInsProtoBuf.f18603h;
        Intrinsics.m19858e(compileTimeValue, "compileTimeValue");
        GeneratedMessageLite2.f<C6547u, List<C6528b>> parameterAnnotation = BuiltInsProtoBuf.f18605j;
        Intrinsics.m19858e(parameterAnnotation, "parameterAnnotation");
        GeneratedMessageLite2.f<C6543q, List<C6528b>> typeAnnotation = BuiltInsProtoBuf.f18606k;
        Intrinsics.m19858e(typeAnnotation, "typeAnnotation");
        GeneratedMessageLite2.f<C6545s, List<C6528b>> typeParameterAnnotation = BuiltInsProtoBuf.f18607l;
        Intrinsics.m19858e(typeParameterAnnotation, "typeParameterAnnotation");
        super(extensionRegistryLite2M24086d, packageFqName, constructorAnnotation, classAnnotation, functionAnnotation, null, propertyAnnotation, propertyGetterAnnotation, propertySetterAnnotation, null, null, null, enumEntryAnnotation, compileTimeValue, parameterAnnotation, typeAnnotation, typeParameterAnnotation);
    }

    /* JADX INFO: renamed from: q */
    public final String m1660q(FqName fqName) {
        Intrinsics.m19859f(fqName, "fqName");
        return m1662s(fqName) + ".kotlin_builtins";
    }

    /* JADX INFO: renamed from: r */
    public final String m1661r(FqName fqName) {
        Intrinsics.m19859f(fqName, "fqName");
        StringBuilder sb = new StringBuilder();
        String strM23562b = fqName.m23562b();
        Intrinsics.m19858e(strM23562b, "asString(...)");
        sb.append(StringsJVM.m7127D(strM23562b, CoreConstants.DOT, JsonPointer.SEPARATOR, false, 4, null));
        sb.append(JsonPointer.SEPARATOR);
        sb.append(m1660q(fqName));
        return sb.toString();
    }

    /* JADX INFO: renamed from: s */
    public final String m1662s(FqName fqName) {
        if (fqName.m23564d()) {
            return "default-package";
        }
        String strM23597e = fqName.m23567g().m23597e();
        Intrinsics.m19858e(strM23597e, "asString(...)");
        return strM23597e;
    }
}
