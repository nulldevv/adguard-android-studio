package p198T7;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p009A8.KotlinType2;
import p029C8.ErrorTypeKind;
import p029C8.ErrorUtils;
import p068G7.StandardNames;
import p098J7.ModuleDescriptor;
import p098J7.ValueParameterDescriptor;
import p108K7.KotlinRetention;
import p108K7.KotlinTarget;
import p258Z7.annotationArguments;
import p258Z7.annotationArguments5;
import p323e7.Tuples3;
import p334f7.Iterables2;
import p334f7.Maps2;
import p334f7.MutableCollections;
import p334f7.Sets2;
import p368i8.ClassId;
import p368i8.Name2;
import p434o8.AbstractC9874g;
import p434o8.C9869b;
import p434o8.C9877j;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: T7.d, reason: use source file name */
/* JADX INFO: compiled from: JavaAnnotationMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaAnnotationMapper3 {

    /* JADX INFO: renamed from: a */
    public static final JavaAnnotationMapper3 f10135a = new JavaAnnotationMapper3();

    /* JADX INFO: renamed from: b */
    public static final Map<String, EnumSet<KotlinTarget>> f10136b = Maps2.m28281k(Tuples3.m27680a("PACKAGE", EnumSet.noneOf(KotlinTarget.class)), Tuples3.m27680a("TYPE", EnumSet.of(KotlinTarget.CLASS, KotlinTarget.FILE)), Tuples3.m27680a("ANNOTATION_TYPE", EnumSet.of(KotlinTarget.ANNOTATION_CLASS)), Tuples3.m27680a("TYPE_PARAMETER", EnumSet.of(KotlinTarget.TYPE_PARAMETER)), Tuples3.m27680a("FIELD", EnumSet.of(KotlinTarget.FIELD)), Tuples3.m27680a("LOCAL_VARIABLE", EnumSet.of(KotlinTarget.LOCAL_VARIABLE)), Tuples3.m27680a("PARAMETER", EnumSet.of(KotlinTarget.VALUE_PARAMETER)), Tuples3.m27680a("CONSTRUCTOR", EnumSet.of(KotlinTarget.CONSTRUCTOR)), Tuples3.m27680a("METHOD", EnumSet.of(KotlinTarget.FUNCTION, KotlinTarget.PROPERTY_GETTER, KotlinTarget.PROPERTY_SETTER)), Tuples3.m27680a("TYPE_USE", EnumSet.of(KotlinTarget.TYPE)));

    /* JADX INFO: renamed from: c */
    public static final Map<String, KotlinRetention> f10137c = Maps2.m28281k(Tuples3.m27680a("RUNTIME", KotlinRetention.RUNTIME), Tuples3.m27680a("CLASS", KotlinRetention.BINARY), Tuples3.m27680a("SOURCE", KotlinRetention.SOURCE));

    /* JADX INFO: renamed from: T7.d$a */
    /* JADX INFO: compiled from: JavaAnnotationMapper.kt */
    public static final class a extends Lambda implements Function1<ModuleDescriptor, KotlinType2> {

        /* JADX INFO: renamed from: e */
        public static final a f10138e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType2 invoke(ModuleDescriptor module) {
            Intrinsics3.m34267g(module, "module");
            ValueParameterDescriptor valueParameterDescriptorM11630b = DescriptorResolverUtils.m11630b(JavaAnnotationMapper2.f10130a.m11646d(), module.mo1431o().m3991o(StandardNames.a.f2768H));
            KotlinType2 type = valueParameterDescriptorM11630b != null ? valueParameterDescriptorM11630b.getType() : null;
            return type == null ? ErrorUtils.m1470d(ErrorTypeKind.UNMAPPED_ANNOTATION_TARGET_TYPE, new String[0]) : type;
        }
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC9874g<?> m11648a(annotationArguments annotationarguments) {
        annotationArguments5 annotationarguments5 = annotationarguments instanceof annotationArguments5 ? (annotationArguments5) annotationarguments : null;
        if (annotationarguments5 == null) {
            return null;
        }
        Map<String, KotlinRetention> map = f10137c;
        Name2 name2Mo9796d = annotationarguments5.mo9796d();
        KotlinRetention kotlinRetention = map.get(name2Mo9796d != null ? name2Mo9796d.m29900d() : null);
        if (kotlinRetention == null) {
            return null;
        }
        ClassId classIdM29853m = ClassId.m29853m(StandardNames.a.f2774K);
        Intrinsics3.m34266f(classIdM29853m, "topLevel(...)");
        Name2 name2M29897j = Name2.m29897j(kotlinRetention.name());
        Intrinsics3.m34266f(name2M29897j, "identifier(...)");
        return new C9877j(classIdM29853m, name2M29897j);
    }

    /* JADX INFO: renamed from: b */
    public final Set<KotlinTarget> m11649b(String str) {
        EnumSet<KotlinTarget> enumSet = f10136b.get(str);
        return enumSet != null ? enumSet : Sets2.m28321d();
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC9874g<?> m11650c(List<? extends annotationArguments> arguments) {
        Intrinsics3.m34267g(arguments, "arguments");
        ArrayList<annotationArguments5> arrayList = new ArrayList();
        for (Object obj : arguments) {
            if (obj instanceof annotationArguments5) {
                arrayList.add(obj);
            }
        }
        ArrayList<KotlinTarget> arrayList2 = new ArrayList();
        for (annotationArguments5 annotationarguments5 : arrayList) {
            JavaAnnotationMapper3 javaAnnotationMapper3 = f10135a;
            Name2 name2Mo9796d = annotationarguments5.mo9796d();
            MutableCollections.m28640C(arrayList2, javaAnnotationMapper3.m11649b(name2Mo9796d != null ? name2Mo9796d.m29900d() : null));
        }
        ArrayList arrayList3 = new ArrayList(Iterables2.m28635x(arrayList2, 10));
        for (KotlinTarget kotlinTarget : arrayList2) {
            ClassId classIdM29853m = ClassId.m29853m(StandardNames.a.f2772J);
            Intrinsics3.m34266f(classIdM29853m, "topLevel(...)");
            Name2 name2M29897j = Name2.m29897j(kotlinTarget.name());
            Intrinsics3.m34266f(name2M29897j, "identifier(...)");
            arrayList3.add(new C9877j(classIdM29853m, name2M29897j));
        }
        return new C9869b(arrayList3, a.f10138e);
    }
}
