package p080I7;

import p043E6.Interfaces;
import p079I6.KProperty4;
import p169S6.Annotations3;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.PropertyReference1Impl;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: I7.k, reason: use source file name */
/* JADX INFO: compiled from: AnnotationsTypeAttribute.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class AnnotationsTypeAttribute2 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ KProperty4<Object>[] f2306a = {Reflection.m19815h(new PropertyReference1Impl(Reflection.m19811d(AnnotationsTypeAttribute2.class, "descriptors"), "annotationsAttribute", "getAnnotationsAttribute(Lorg/jetbrains/kotlin/types/TypeAttributes;)Lorg/jetbrains/kotlin/types/AnnotationsTypeAttribute;"))};

    /* JADX INFO: renamed from: b */
    public static final Interfaces f2307b;

    static {
        Interfaces interfacesM5296c = TypeAttributes2.f2252i.m5296c(Reflection.m19809b(AnnotationsTypeAttribute.class));
        Intrinsics.m19857d(interfacesM5296c, "null cannot be cast to non-null type kotlin.properties.ReadOnlyProperty<org.jetbrains.kotlin.types.TypeAttributes, T of org.jetbrains.kotlin.types.TypeAttributes.Companion.attributeAccessor?>");
        f2307b = interfacesM5296c;
    }

    /* JADX INFO: renamed from: a */
    public static final Annotations3 m2727a(TypeAttributes2 typeAttributes2) {
        Annotations3 annotations3M2723e;
        Intrinsics.m19859f(typeAttributes2, "<this>");
        AnnotationsTypeAttribute annotationsTypeAttributeM2728b = m2728b(typeAttributes2);
        return (annotationsTypeAttributeM2728b == null || (annotations3M2723e = annotationsTypeAttributeM2728b.m2723e()) == null) ? Annotations3.f5341b.m6144b() : annotations3M2723e;
    }

    /* JADX INFO: renamed from: b */
    public static final AnnotationsTypeAttribute m2728b(TypeAttributes2 typeAttributes2) {
        Intrinsics.m19859f(typeAttributes2, "<this>");
        return (AnnotationsTypeAttribute) f2307b.mo1189a(typeAttributes2, f2306a[0]);
    }
}
