package p533x8;

import ch.qos.logback.core.CoreConstants;
import com.fasterxml.jackson.core.JsonPointer;
import java.util.List;
import p139N8.StringsJVM;
import p313d8.C7958b;
import p313d8.C7959c;
import p313d8.C7960d;
import p313d8.C7963g;
import p313d8.C7965i;
import p313d8.C7968l;
import p313d8.C7970n;
import p313d8.C7973q;
import p313d8.C7975s;
import p313d8.C7977u;
import p324e8.BuiltInsProtoBuf;
import p368i8.FqName;
import p390k8.ExtensionRegistryLite2;
import p390k8.GeneratedMessageLite2;
import p511v8.SerializerExtensionProtocol;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: x8.a, reason: use source file name */
/* JADX INFO: compiled from: BuiltInSerializerProtocol.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class BuiltInSerializerProtocol extends SerializerExtensionProtocol {

    /* JADX INFO: renamed from: r */
    public static final BuiltInSerializerProtocol f41837r = new BuiltInSerializerProtocol();

    /* JADX WARN: Illegal instructions before constructor call */
    public BuiltInSerializerProtocol() {
        ExtensionRegistryLite2 extensionRegistryLite2M34026d = ExtensionRegistryLite2.m34026d();
        BuiltInsProtoBuf.m27737a(extensionRegistryLite2M34026d);
        Intrinsics3.m34266f(extensionRegistryLite2M34026d, "apply(...)");
        GeneratedMessageLite2.f<C7968l, Integer> packageFqName = BuiltInsProtoBuf.f31277a;
        Intrinsics3.m34266f(packageFqName, "packageFqName");
        GeneratedMessageLite2.f<C7960d, List<C7958b>> constructorAnnotation = BuiltInsProtoBuf.f31279c;
        Intrinsics3.m34266f(constructorAnnotation, "constructorAnnotation");
        GeneratedMessageLite2.f<C7959c, List<C7958b>> classAnnotation = BuiltInsProtoBuf.f31278b;
        Intrinsics3.m34266f(classAnnotation, "classAnnotation");
        GeneratedMessageLite2.f<C7965i, List<C7958b>> functionAnnotation = BuiltInsProtoBuf.f31280d;
        Intrinsics3.m34266f(functionAnnotation, "functionAnnotation");
        GeneratedMessageLite2.f<C7970n, List<C7958b>> propertyAnnotation = BuiltInsProtoBuf.f31281e;
        Intrinsics3.m34266f(propertyAnnotation, "propertyAnnotation");
        GeneratedMessageLite2.f<C7970n, List<C7958b>> propertyGetterAnnotation = BuiltInsProtoBuf.f31282f;
        Intrinsics3.m34266f(propertyGetterAnnotation, "propertyGetterAnnotation");
        GeneratedMessageLite2.f<C7970n, List<C7958b>> propertySetterAnnotation = BuiltInsProtoBuf.f31283g;
        Intrinsics3.m34266f(propertySetterAnnotation, "propertySetterAnnotation");
        GeneratedMessageLite2.f<C7963g, List<C7958b>> enumEntryAnnotation = BuiltInsProtoBuf.f31285i;
        Intrinsics3.m34266f(enumEntryAnnotation, "enumEntryAnnotation");
        GeneratedMessageLite2.f<C7970n, C7958b.b.c> compileTimeValue = BuiltInsProtoBuf.f31284h;
        Intrinsics3.m34266f(compileTimeValue, "compileTimeValue");
        GeneratedMessageLite2.f<C7977u, List<C7958b>> parameterAnnotation = BuiltInsProtoBuf.f31286j;
        Intrinsics3.m34266f(parameterAnnotation, "parameterAnnotation");
        GeneratedMessageLite2.f<C7973q, List<C7958b>> typeAnnotation = BuiltInsProtoBuf.f31287k;
        Intrinsics3.m34266f(typeAnnotation, "typeAnnotation");
        GeneratedMessageLite2.f<C7975s, List<C7958b>> typeParameterAnnotation = BuiltInsProtoBuf.f31288l;
        Intrinsics3.m34266f(typeParameterAnnotation, "typeParameterAnnotation");
        super(extensionRegistryLite2M34026d, packageFqName, constructorAnnotation, classAnnotation, functionAnnotation, null, propertyAnnotation, propertyGetterAnnotation, propertySetterAnnotation, null, null, null, enumEntryAnnotation, compileTimeValue, parameterAnnotation, typeAnnotation, typeParameterAnnotation);
    }

    /* JADX INFO: renamed from: q */
    public final String m40010q(FqName fqName) {
        Intrinsics3.m34267g(fqName, "fqName");
        return m40012s(fqName) + ".kotlin_builtins";
    }

    /* JADX INFO: renamed from: r */
    public final String m40011r(FqName fqName) {
        Intrinsics3.m34267g(fqName, "fqName");
        StringBuilder sb = new StringBuilder();
        String strM29865b = fqName.m29865b();
        Intrinsics3.m34266f(strM29865b, "asString(...)");
        sb.append(StringsJVM.m8981D(strM29865b, CoreConstants.DOT, JsonPointer.SEPARATOR, false, 4, null));
        sb.append(JsonPointer.SEPARATOR);
        sb.append(m40010q(fqName));
        return sb.toString();
    }

    /* JADX INFO: renamed from: s */
    public final String m40012s(FqName fqName) {
        if (fqName.m29867d()) {
            return "default-package";
        }
        String strM29900d = fqName.m29870g().m29900d();
        Intrinsics3.m34266f(strM29900d, "asString(...)");
        return strM29900d;
    }
}
