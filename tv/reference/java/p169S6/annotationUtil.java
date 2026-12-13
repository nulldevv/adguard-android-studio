package p169S6;

import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p080I7.Variance;
import p133O6.KotlinBuiltIns;
import p133O6.StandardNames;
import p160R6.ModuleDescriptor;
import p376m6.Tuples;
import p376m6.Tuples3;
import p386n6.Collections5;
import p386n6.Maps2;
import p417q7.ClassId;
import p417q7.FqName;
import p417q7.Name2;
import p477w7.C7378a;
import p477w7.C7379b;
import p477w7.C7387j;
import p477w7.C7399v;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: S6.f, reason: use source file name */
/* JADX INFO: compiled from: annotationUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class annotationUtil {

    /* JADX INFO: renamed from: a */
    public static final Name2 f5335a;

    /* JADX INFO: renamed from: b */
    public static final Name2 f5336b;

    /* JADX INFO: renamed from: c */
    public static final Name2 f5337c;

    /* JADX INFO: renamed from: d */
    public static final Name2 f5338d;

    /* JADX INFO: renamed from: e */
    public static final Name2 f5339e;

    /* JADX INFO: renamed from: S6.f$a */
    /* JADX INFO: compiled from: annotationUtil.kt */
    public static final class a extends Lambda implements Function1<ModuleDescriptor, KotlinType2> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KotlinBuiltIns f5340e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(KotlinBuiltIns kotlinBuiltIns) {
            super(1);
            this.f5340e = kotlinBuiltIns;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType2 invoke(ModuleDescriptor module) {
            Intrinsics.m19859f(module, "module");
            KotlinType4 kotlinType4M4929l = module.mo3424n().m4929l(Variance.INVARIANT, this.f5340e.m4919W());
            Intrinsics.m19858e(kotlinType4M4929l, "getArrayType(...)");
            return kotlinType4M4929l;
        }
    }

    static {
        Name2 name2M23594j = Name2.m23594j("message");
        Intrinsics.m19858e(name2M23594j, "identifier(...)");
        f5335a = name2M23594j;
        Name2 name2M23594j2 = Name2.m23594j("replaceWith");
        Intrinsics.m19858e(name2M23594j2, "identifier(...)");
        f5336b = name2M23594j2;
        Name2 name2M23594j3 = Name2.m23594j("level");
        Intrinsics.m19858e(name2M23594j3, "identifier(...)");
        f5337c = name2M23594j3;
        Name2 name2M23594j4 = Name2.m23594j("expression");
        Intrinsics.m19858e(name2M23594j4, "identifier(...)");
        f5338d = name2M23594j4;
        Name2 name2M23594j5 = Name2.m23594j("imports");
        Intrinsics.m19858e(name2M23594j5, "identifier(...)");
        f5339e = name2M23594j5;
    }

    /* JADX INFO: renamed from: a */
    public static final AnnotationDescriptor m6140a(KotlinBuiltIns kotlinBuiltIns, String message, String replaceWith, String level, boolean z9) {
        Intrinsics.m19859f(kotlinBuiltIns, "<this>");
        Intrinsics.m19859f(message, "message");
        Intrinsics.m19859f(replaceWith, "replaceWith");
        Intrinsics.m19859f(level, "level");
        BuiltInAnnotationDescriptor builtInAnnotationDescriptor = new BuiltInAnnotationDescriptor(kotlinBuiltIns, StandardNames.a.f4090B, Maps2.m21989k(Tuples3.m21624a(f5338d, new C7399v(replaceWith)), Tuples3.m21624a(f5339e, new C7379b(Collections5.m22325m(), new a(kotlinBuiltIns)))), false, 8, null);
        FqName fqName = StandardNames.a.f4174y;
        Tuples tuplesM21624a = Tuples3.m21624a(f5335a, new C7399v(message));
        Tuples tuplesM21624a2 = Tuples3.m21624a(f5336b, new C7378a(builtInAnnotationDescriptor));
        Name2 name2 = f5337c;
        ClassId classIdM23550m = ClassId.m23550m(StandardNames.a.f4088A);
        Intrinsics.m19858e(classIdM23550m, "topLevel(...)");
        Name2 name2M23594j = Name2.m23594j(level);
        Intrinsics.m19858e(name2M23594j, "identifier(...)");
        return new BuiltInAnnotationDescriptor(kotlinBuiltIns, fqName, Maps2.m21989k(tuplesM21624a, tuplesM21624a2, Tuples3.m21624a(name2, new C7387j(classIdM23550m, name2M23594j))), z9);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ AnnotationDescriptor m6141b(KotlinBuiltIns kotlinBuiltIns, String str, String str2, String str3, boolean z9, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            str2 = "";
        }
        if ((i9 & 4) != 0) {
            str3 = "WARNING";
        }
        if ((i9 & 8) != 0) {
            z9 = false;
        }
        return m6140a(kotlinBuiltIns, str, str2, str3, z9);
    }
}
