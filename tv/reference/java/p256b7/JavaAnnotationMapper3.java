package p256b7;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p080I7.KotlinType2;
import p098K7.ErrorTypeKind;
import p098K7.ErrorUtils;
import p133O6.StandardNames;
import p160R6.ModuleDescriptor;
import p160R6.ValueParameterDescriptor;
import p169S6.KotlinRetention;
import p169S6.KotlinTarget;
import p327h7.annotationArguments;
import p327h7.annotationArguments5;
import p376m6.Tuples3;
import p386n6.Iterables2;
import p386n6.Maps2;
import p386n6.MutableCollections;
import p386n6.Sets2;
import p417q7.ClassId;
import p417q7.Name2;
import p477w7.AbstractC7384g;
import p477w7.C7379b;
import p477w7.C7387j;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: b7.d, reason: use source file name */
/* JADX INFO: compiled from: JavaAnnotationMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaAnnotationMapper3 {

    /* JADX INFO: renamed from: a */
    public static final JavaAnnotationMapper3 f8324a = new JavaAnnotationMapper3();

    /* JADX INFO: renamed from: b */
    public static final Map<String, EnumSet<KotlinTarget>> f8325b = Maps2.m21989k(Tuples3.m21624a("PACKAGE", EnumSet.noneOf(KotlinTarget.class)), Tuples3.m21624a("TYPE", EnumSet.of(KotlinTarget.CLASS, KotlinTarget.FILE)), Tuples3.m21624a("ANNOTATION_TYPE", EnumSet.of(KotlinTarget.ANNOTATION_CLASS)), Tuples3.m21624a("TYPE_PARAMETER", EnumSet.of(KotlinTarget.TYPE_PARAMETER)), Tuples3.m21624a("FIELD", EnumSet.of(KotlinTarget.FIELD)), Tuples3.m21624a("LOCAL_VARIABLE", EnumSet.of(KotlinTarget.LOCAL_VARIABLE)), Tuples3.m21624a("PARAMETER", EnumSet.of(KotlinTarget.VALUE_PARAMETER)), Tuples3.m21624a("CONSTRUCTOR", EnumSet.of(KotlinTarget.CONSTRUCTOR)), Tuples3.m21624a("METHOD", EnumSet.of(KotlinTarget.FUNCTION, KotlinTarget.PROPERTY_GETTER, KotlinTarget.PROPERTY_SETTER)), Tuples3.m21624a("TYPE_USE", EnumSet.of(KotlinTarget.TYPE)));

    /* JADX INFO: renamed from: c */
    public static final Map<String, KotlinRetention> f8326c = Maps2.m21989k(Tuples3.m21624a("RUNTIME", KotlinRetention.RUNTIME), Tuples3.m21624a("CLASS", KotlinRetention.BINARY), Tuples3.m21624a("SOURCE", KotlinRetention.SOURCE));

    /* JADX INFO: renamed from: b7.d$a */
    /* JADX INFO: compiled from: JavaAnnotationMapper.kt */
    public static final class a extends Lambda implements Function1<ModuleDescriptor, KotlinType2> {

        /* JADX INFO: renamed from: e */
        public static final a f8327e = new a();

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType2 invoke(ModuleDescriptor module) {
            Intrinsics.m19859f(module, "module");
            ValueParameterDescriptor valueParameterDescriptorM10029b = DescriptorResolverUtils.m10029b(JavaAnnotationMapper2.f8319a.m10045d(), module.mo3424n().m4932o(StandardNames.a.f4102H));
            KotlinType2 type = valueParameterDescriptorM10029b != null ? valueParameterDescriptorM10029b.getType() : null;
            return type == null ? ErrorUtils.m3455d(ErrorTypeKind.UNMAPPED_ANNOTATION_TARGET_TYPE, new String[0]) : type;
        }
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC7384g<?> m10047a(annotationArguments annotationarguments) {
        annotationArguments5 annotationarguments5 = annotationarguments instanceof annotationArguments5 ? (annotationArguments5) annotationarguments : null;
        if (annotationarguments5 == null) {
            return null;
        }
        Map<String, KotlinRetention> map = f8326c;
        Name2 name2Mo7785d = annotationarguments5.mo7785d();
        KotlinRetention kotlinRetention = map.get(name2Mo7785d != null ? name2Mo7785d.m23597e() : null);
        if (kotlinRetention == null) {
            return null;
        }
        ClassId classIdM23550m = ClassId.m23550m(StandardNames.a.f4108K);
        Intrinsics.m19858e(classIdM23550m, "topLevel(...)");
        Name2 name2M23594j = Name2.m23594j(kotlinRetention.name());
        Intrinsics.m19858e(name2M23594j, "identifier(...)");
        return new C7387j(classIdM23550m, name2M23594j);
    }

    /* JADX INFO: renamed from: b */
    public final Set<KotlinTarget> m10048b(String str) {
        EnumSet<KotlinTarget> enumSet = f8325b.get(str);
        return enumSet != null ? enumSet : Sets2.m22029d();
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC7384g<?> m10049c(List<? extends annotationArguments> arguments) {
        Intrinsics.m19859f(arguments, "arguments");
        ArrayList<annotationArguments5> arrayList = new ArrayList();
        for (Object obj : arguments) {
            if (obj instanceof annotationArguments5) {
                arrayList.add(obj);
            }
        }
        ArrayList<KotlinTarget> arrayList2 = new ArrayList();
        for (annotationArguments5 annotationarguments5 : arrayList) {
            JavaAnnotationMapper3 javaAnnotationMapper3 = f8324a;
            Name2 name2Mo7785d = annotationarguments5.mo7785d();
            MutableCollections.m22341C(arrayList2, javaAnnotationMapper3.m10048b(name2Mo7785d != null ? name2Mo7785d.m23597e() : null));
        }
        ArrayList arrayList3 = new ArrayList(Iterables2.m22336x(arrayList2, 10));
        for (KotlinTarget kotlinTarget : arrayList2) {
            ClassId classIdM23550m = ClassId.m23550m(StandardNames.a.f4106J);
            Intrinsics.m19858e(classIdM23550m, "topLevel(...)");
            Name2 name2M23594j = Name2.m23594j(kotlinTarget.name());
            Intrinsics.m19858e(name2M23594j, "identifier(...)");
            arrayList3.add(new C7387j(classIdM23550m, name2M23594j));
        }
        return new C7379b(arrayList3, a.f8327e);
    }
}
