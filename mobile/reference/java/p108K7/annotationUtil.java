package p108K7;

import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p009A8.Variance;
import p068G7.KotlinBuiltIns;
import p068G7.StandardNames;
import p098J7.ModuleDescriptor;
import p323e7.Tuples;
import p323e7.Tuples3;
import p334f7.Collections4;
import p334f7.Maps2;
import p368i8.ClassId;
import p368i8.FqName;
import p368i8.Name2;
import p434o8.C9868a;
import p434o8.C9869b;
import p434o8.C9877j;
import p434o8.C9889v;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: K7.f, reason: use source file name */
/* JADX INFO: compiled from: annotationUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class annotationUtil {

    /* JADX INFO: renamed from: a */
    public static final Name2 f6126a;

    /* JADX INFO: renamed from: b */
    public static final Name2 f6127b;

    /* JADX INFO: renamed from: c */
    public static final Name2 f6128c;

    /* JADX INFO: renamed from: d */
    public static final Name2 f6129d;

    /* JADX INFO: renamed from: e */
    public static final Name2 f6130e;

    /* JADX INFO: renamed from: K7.f$a */
    /* JADX INFO: compiled from: annotationUtil.kt */
    public static final class a extends Lambda implements Function1<ModuleDescriptor, KotlinType2> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KotlinBuiltIns f6131e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(KotlinBuiltIns kotlinBuiltIns) {
            super(1);
            this.f6131e = kotlinBuiltIns;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType2 invoke(ModuleDescriptor module) {
            Intrinsics3.m34267g(module, "module");
            KotlinType4 kotlinType4M3988l = module.mo1431o().m3988l(Variance.INVARIANT, this.f6131e.m3978W());
            Intrinsics3.m34266f(kotlinType4M3988l, "getArrayType(...)");
            return kotlinType4M3988l;
        }
    }

    static {
        Name2 name2M29897j = Name2.m29897j("message");
        Intrinsics3.m34266f(name2M29897j, "identifier(...)");
        f6126a = name2M29897j;
        Name2 name2M29897j2 = Name2.m29897j("replaceWith");
        Intrinsics3.m34266f(name2M29897j2, "identifier(...)");
        f6127b = name2M29897j2;
        Name2 name2M29897j3 = Name2.m29897j("level");
        Intrinsics3.m34266f(name2M29897j3, "identifier(...)");
        f6128c = name2M29897j3;
        Name2 name2M29897j4 = Name2.m29897j("expression");
        Intrinsics3.m34266f(name2M29897j4, "identifier(...)");
        f6129d = name2M29897j4;
        Name2 name2M29897j5 = Name2.m29897j("imports");
        Intrinsics3.m34266f(name2M29897j5, "identifier(...)");
        f6130e = name2M29897j5;
    }

    /* JADX INFO: renamed from: a */
    public static final AnnotationDescriptor m7212a(KotlinBuiltIns kotlinBuiltIns, String message, String replaceWith, String level, boolean z9) {
        Intrinsics3.m34267g(kotlinBuiltIns, "<this>");
        Intrinsics3.m34267g(message, "message");
        Intrinsics3.m34267g(replaceWith, "replaceWith");
        Intrinsics3.m34267g(level, "level");
        BuiltInAnnotationDescriptor builtInAnnotationDescriptor = new BuiltInAnnotationDescriptor(kotlinBuiltIns, StandardNames.a.f2756B, Maps2.m28281k(Tuples3.m27680a(f6129d, new C9889v(replaceWith)), Tuples3.m27680a(f6130e, new C9869b(Collections4.m28624m(), new a(kotlinBuiltIns)))), false, 8, null);
        FqName fqName = StandardNames.a.f2840y;
        Tuples tuplesM27680a = Tuples3.m27680a(f6126a, new C9889v(message));
        Tuples tuplesM27680a2 = Tuples3.m27680a(f6127b, new C9868a(builtInAnnotationDescriptor));
        Name2 name2 = f6128c;
        ClassId classIdM29853m = ClassId.m29853m(StandardNames.a.f2754A);
        Intrinsics3.m34266f(classIdM29853m, "topLevel(...)");
        Name2 name2M29897j = Name2.m29897j(level);
        Intrinsics3.m34266f(name2M29897j, "identifier(...)");
        return new BuiltInAnnotationDescriptor(kotlinBuiltIns, fqName, Maps2.m28281k(tuplesM27680a, tuplesM27680a2, Tuples3.m27680a(name2, new C9877j(classIdM29853m, name2M29897j))), z9);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ AnnotationDescriptor m7213b(KotlinBuiltIns kotlinBuiltIns, String str, String str2, String str3, boolean z9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        if ((i10 & 4) != 0) {
            str3 = "WARNING";
        }
        if ((i10 & 8) != 0) {
            z9 = false;
        }
        return m7212a(kotlinBuiltIns, str, str2, str3, z9);
    }
}
