package p009A8;

import p008A7.KProperty4;
import p108K7.Annotations3;
import p521w7.Interfaces;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.PropertyReference1Impl;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: A8.k, reason: use source file name */
/* JADX INFO: compiled from: AnnotationsTypeAttribute.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class AnnotationsTypeAttribute2 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ KProperty4<Object>[] f389a = {Reflection.m34222h(new PropertyReference1Impl(Reflection.m34218d(AnnotationsTypeAttribute2.class, "descriptors"), "annotationsAttribute", "getAnnotationsAttribute(Lorg/jetbrains/kotlin/types/TypeAttributes;)Lorg/jetbrains/kotlin/types/AnnotationsTypeAttribute;"))};

    /* JADX INFO: renamed from: b */
    public static final Interfaces f390b;

    static {
        Interfaces interfacesM4500c = TypeAttributes2.f335i.m4500c(Reflection.m34216b(AnnotationsTypeAttribute.class));
        Intrinsics3.m34265e(interfacesM4500c, "null cannot be cast to non-null type kotlin.properties.ReadOnlyProperty<org.jetbrains.kotlin.types.TypeAttributes, T of org.jetbrains.kotlin.types.TypeAttributes.Companion.attributeAccessor?>");
        f390b = interfacesM4500c;
    }

    /* JADX INFO: renamed from: a */
    public static final Annotations3 m500a(TypeAttributes2 typeAttributes2) {
        Annotations3 annotations3M496e;
        Intrinsics3.m34267g(typeAttributes2, "<this>");
        AnnotationsTypeAttribute annotationsTypeAttributeM501b = m501b(typeAttributes2);
        return (annotationsTypeAttributeM501b == null || (annotations3M496e = annotationsTypeAttributeM501b.m496e()) == null) ? Annotations3.f6132a.m7218b() : annotations3M496e;
    }

    /* JADX INFO: renamed from: b */
    public static final AnnotationsTypeAttribute m501b(TypeAttributes2 typeAttributes2) {
        Intrinsics3.m34267g(typeAttributes2, "<this>");
        return (AnnotationsTypeAttribute) f390b.mo4486a(typeAttributes2, f389a[0]);
    }
}
