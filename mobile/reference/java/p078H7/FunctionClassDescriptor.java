package p078H7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p009A8.AbstractClassTypeConstructor;
import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p009A8.KotlinTypeFactory;
import p009A8.TypeAttributes2;
import p009A8.TypeConstructor;
import p009A8.TypeProjectionImpl;
import p009A8.Variance;
import p019B8.KotlinTypeRefiner;
import p068G7.StandardNames;
import p098J7.ClassConstructorDescriptor;
import p098J7.ClassDescriptor;
import p098J7.ClassKind;
import p098J7.DescriptorVisibilities;
import p098J7.DescriptorVisibility2;
import p098J7.Modality;
import p098J7.ModuleDescriptor;
import p098J7.PackageFragmentDescriptor;
import p098J7.SourceElement;
import p098J7.SupertypeLoopChecker;
import p098J7.TypeParameterDescriptor;
import p098J7.ValueClassRepresentation;
import p098J7.findClassInModule;
import p108K7.Annotations3;
import p119L8.addToStdlib;
import p128M7.AbstractClassDescriptor;
import p128M7.TypeParameterDescriptorImpl;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.PrimitiveIterators;
import p334f7._Collections;
import p368i8.ClassId;
import p368i8.Name2;
import p489t8.MemberScope3;
import p552z7.PrimitiveRanges2;
import p553z8.StorageManager;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: H7.b, reason: use source file name */
/* JADX INFO: compiled from: FunctionClassDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class FunctionClassDescriptor extends AbstractClassDescriptor {

    /* JADX INFO: renamed from: u */
    public static final a f3252u = new a(null);

    /* JADX INFO: renamed from: v */
    public static final ClassId f3253v = new ClassId(StandardNames.f2752y, Name2.m29897j("Function"));

    /* JADX INFO: renamed from: w */
    public static final ClassId f3254w = new ClassId(StandardNames.f2749v, Name2.m29897j("KFunction"));

    /* JADX INFO: renamed from: m */
    public final StorageManager f3255m;

    /* JADX INFO: renamed from: n */
    public final PackageFragmentDescriptor f3256n;

    /* JADX INFO: renamed from: o */
    public final FunctionTypeKind f3257o;

    /* JADX INFO: renamed from: p */
    public final int f3258p;

    /* JADX INFO: renamed from: q */
    public final b f3259q;

    /* JADX INFO: renamed from: r */
    public final FunctionClassScope f3260r;

    /* JADX INFO: renamed from: s */
    public final List<TypeParameterDescriptor> f3261s;

    /* JADX INFO: renamed from: t */
    public final FunctionClassKind f3262t;

    /* JADX INFO: renamed from: H7.b$a */
    /* JADX INFO: compiled from: FunctionClassDescriptor.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: H7.b$b */
    /* JADX INFO: compiled from: FunctionClassDescriptor.kt */
    public final class b extends AbstractClassTypeConstructor {
        public b() {
            super(FunctionClassDescriptor.this.f3255m);
        }

        @Override // p009A8.TypeConstructor
        public List<TypeParameterDescriptor> getParameters() {
            return FunctionClassDescriptor.this.f3261s;
        }

        @Override // p009A8.AbstractTypeConstructor
        /* JADX INFO: renamed from: h */
        public Collection<KotlinType2> mo444h() {
            List<ClassId> listM28627p;
            FunctionTypeKind functionTypeKindM4431R0 = FunctionClassDescriptor.this.m4431R0();
            FunctionTypeKind.a aVar = FunctionTypeKind.a.f3269e;
            if (Intrinsics3.m34262b(functionTypeKindM4431R0, aVar)) {
                listM28627p = CollectionsJVM.m28616e(FunctionClassDescriptor.f3253v);
            } else if (Intrinsics3.m34262b(functionTypeKindM4431R0, FunctionTypeKind.b.f3270e)) {
                listM28627p = Collections4.m28627p(FunctionClassDescriptor.f3254w, new ClassId(StandardNames.f2752y, aVar.m4453c(FunctionClassDescriptor.this.m4425N0())));
            } else {
                FunctionTypeKind.d dVar = FunctionTypeKind.d.f3272e;
                if (Intrinsics3.m34262b(functionTypeKindM4431R0, dVar)) {
                    listM28627p = CollectionsJVM.m28616e(FunctionClassDescriptor.f3253v);
                } else {
                    if (!Intrinsics3.m34262b(functionTypeKindM4431R0, FunctionTypeKind.c.f3271e)) {
                        addToStdlib.m7728b(null, 1, null);
                        throw null;
                    }
                    listM28627p = Collections4.m28627p(FunctionClassDescriptor.f3254w, new ClassId(StandardNames.f2744q, dVar.m4453c(FunctionClassDescriptor.this.m4425N0())));
                }
            }
            ModuleDescriptor moduleDescriptorMo1427b = FunctionClassDescriptor.this.f3256n.mo1427b();
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM28627p, 10));
            for (ClassId classId : listM28627p) {
                ClassDescriptor classDescriptorM6987a = findClassInModule.m6987a(moduleDescriptorMo1427b, classId);
                if (classDescriptorM6987a == null) {
                    throw new IllegalStateException(("Built-in class " + classId + " not found").toString());
                }
                List listM28188V0 = _Collections.m28188V0(getParameters(), classDescriptorM6987a.mo4437h().getParameters().size());
                ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(listM28188V0, 10));
                Iterator it = listM28188V0.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new TypeProjectionImpl(((TypeParameterDescriptor) it.next()).mo6912r()));
                }
                arrayList.add(KotlinTypeFactory.m301g(TypeAttributes2.f335i.m411i(), classDescriptorM6987a, arrayList2));
            }
            return _Collections.m28194Z0(arrayList);
        }

        @Override // p009A8.AbstractTypeConstructor
        /* JADX INFO: renamed from: l */
        public SupertypeLoopChecker mo446l() {
            return SupertypeLoopChecker.a.f5865a;
        }

        @Override // p009A8.TypeConstructor
        /* JADX INFO: renamed from: s */
        public boolean mo291s() {
            return true;
        }

        public String toString() {
            return mo290r().toString();
        }

        @Override // p009A8.AbstractClassTypeConstructor
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public FunctionClassDescriptor mo290r() {
            return FunctionClassDescriptor.this;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FunctionClassDescriptor(StorageManager storageManager, PackageFragmentDescriptor containingDeclaration, FunctionTypeKind functionTypeKind, int i10) {
        super(storageManager, functionTypeKind.m4453c(i10));
        Intrinsics3.m34267g(storageManager, "storageManager");
        Intrinsics3.m34267g(containingDeclaration, "containingDeclaration");
        Intrinsics3.m34267g(functionTypeKind, "functionTypeKind");
        this.f3255m = storageManager;
        this.f3256n = containingDeclaration;
        this.f3257o = functionTypeKind;
        this.f3258p = i10;
        this.f3259q = new b();
        this.f3260r = new FunctionClassScope(storageManager, this);
        ArrayList arrayList = new ArrayList();
        PrimitiveRanges2 primitiveRanges2 = new PrimitiveRanges2(1, i10);
        ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(primitiveRanges2, 10));
        Iterator<Integer> it = primitiveRanges2.iterator();
        while (it.hasNext()) {
            int iNextInt = ((PrimitiveIterators) it).nextInt();
            Variance variance = Variance.IN_VARIANCE;
            StringBuilder sb = new StringBuilder();
            sb.append('P');
            sb.append(iNextInt);
            m4414H0(arrayList, this, variance, sb.toString());
            arrayList2.add(Unit.f31232a);
        }
        m4414H0(arrayList, this, Variance.OUT_VARIANCE, "R");
        this.f3261s = _Collections.m28194Z0(arrayList);
        this.f3262t = FunctionClassKind.Companion.m4445a(this.f3257o);
    }

    /* JADX INFO: renamed from: H0 */
    public static final void m4414H0(ArrayList<TypeParameterDescriptor> arrayList, FunctionClassDescriptor functionClassDescriptor, Variance variance, String str) {
        arrayList.add(TypeParameterDescriptorImpl.m7977O0(functionClassDescriptor, Annotations3.f6132a.m7218b(), false, variance, Name2.m29897j(str), arrayList.size(), functionClassDescriptor.f3255m));
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: B */
    public boolean mo4420B() {
        return false;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: E0 */
    public boolean mo4421E0() {
        return false;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: I */
    public boolean mo4422I() {
        return false;
    }

    @Override // p098J7.MemberDescriptor
    /* JADX INFO: renamed from: J */
    public boolean mo1436J() {
        return false;
    }

    @Override // p098J7.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: K */
    public boolean mo4423K() {
        return false;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: N */
    public /* bridge */ /* synthetic */ ClassConstructorDescriptor mo4424N() {
        return (ClassConstructorDescriptor) m4435V0();
    }

    /* JADX INFO: renamed from: N0 */
    public final int m4425N0() {
        return this.f3258p;
    }

    /* JADX INFO: renamed from: O0 */
    public Void m4427O0() {
        return null;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: P0, reason: merged with bridge method [inline-methods] */
    public List<ClassConstructorDescriptor> mo4436g() {
        return Collections4.m28624m();
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: Q */
    public /* bridge */ /* synthetic */ ClassDescriptor mo4429Q() {
        return (ClassDescriptor) m4427O0();
    }

    @Override // p098J7.ClassDescriptor, p098J7.DeclarationDescriptorNonRoot, p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: Q0, reason: merged with bridge method [inline-methods] */
    public PackageFragmentDescriptor mo1427b() {
        return this.f3256n;
    }

    /* JADX INFO: renamed from: R0 */
    public final FunctionTypeKind m4431R0() {
        return this.f3257o;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: S0, reason: merged with bridge method [inline-methods] */
    public List<ClassDescriptor> mo4439m() {
        return Collections4.m28624m();
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
    public MemberScope3.b mo4426O() {
        return MemberScope3.b.f40053b;
    }

    @Override // p128M7.ModuleAwareClassDescriptor
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public FunctionClassScope mo4442u0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this.f3260r;
    }

    /* JADX INFO: renamed from: V0 */
    public Void m4435V0() {
        return null;
    }

    @Override // p108K7.Annotations2
    public Annotations3 getAnnotations() {
        return Annotations3.f6132a.m7218b();
    }

    @Override // p098J7.DeclarationDescriptorWithSource
    public SourceElement getSource() {
        SourceElement NO_SOURCE = SourceElement.f5860a;
        Intrinsics3.m34266f(NO_SOURCE, "NO_SOURCE");
        return NO_SOURCE;
    }

    @Override // p098J7.ClassDescriptor, p098J7.DeclarationDescriptorWithVisibility, p098J7.MemberDescriptor
    public DescriptorVisibility2 getVisibility() {
        DescriptorVisibility2 PUBLIC = DescriptorVisibilities.f5889e;
        Intrinsics3.m34266f(PUBLIC, "PUBLIC");
        return PUBLIC;
    }

    @Override // p098J7.ClassifierDescriptor
    /* JADX INFO: renamed from: h */
    public TypeConstructor mo4437h() {
        return this.f3259q;
    }

    @Override // p098J7.MemberDescriptor
    public boolean isExternal() {
        return false;
    }

    @Override // p098J7.ClassDescriptor
    public boolean isInline() {
        return false;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: j */
    public ClassKind mo4438j() {
        return ClassKind.INTERFACE;
    }

    @Override // p098J7.ClassDescriptor, p098J7.MemberDescriptor
    /* JADX INFO: renamed from: k */
    public Modality mo1448k() {
        return Modality.ABSTRACT;
    }

    @Override // p098J7.ClassDescriptor, p098J7.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: t */
    public List<TypeParameterDescriptor> mo4440t() {
        return this.f3261s;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: t0 */
    public ValueClassRepresentation<KotlinType4> mo4441t0() {
        return null;
    }

    public String toString() {
        String strM29900d = getName().m29900d();
        Intrinsics3.m34266f(strM29900d, "asString(...)");
        return strM29900d;
    }

    @Override // p098J7.ClassDescriptor
    /* JADX INFO: renamed from: w */
    public boolean mo4443w() {
        return false;
    }

    @Override // p098J7.MemberDescriptor
    /* JADX INFO: renamed from: y0 */
    public boolean mo1451y0() {
        return false;
    }
}
