package p142P6;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p017B7.MemberScope3;
import p070H6.PrimitiveRanges2;
import p071H7.StorageManager;
import p080I7.AbstractClassTypeConstructor;
import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p080I7.KotlinTypeFactory;
import p080I7.TypeAttributes2;
import p080I7.TypeConstructor;
import p080I7.TypeProjectionImpl;
import p080I7.Variance;
import p089J7.KotlinTypeRefiner;
import p133O6.StandardNames;
import p160R6.ClassConstructorDescriptor;
import p160R6.ClassDescriptor;
import p160R6.ClassKind;
import p160R6.DescriptorVisibilities;
import p160R6.DescriptorVisibility2;
import p160R6.Modality;
import p160R6.ModuleDescriptor;
import p160R6.PackageFragmentDescriptor;
import p160R6.SourceElement;
import p160R6.SupertypeLoopChecker;
import p160R6.TypeParameterDescriptor;
import p160R6.ValueClassRepresentation;
import p160R6.findClassInModule;
import p169S6.Annotations3;
import p179T7.addToStdlib;
import p187U6.AbstractClassDescriptor;
import p187U6.TypeParameterDescriptorImpl;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p386n6.Iterables2;
import p386n6.PrimitiveIterators;
import p386n6._Collections;
import p417q7.ClassId;
import p417q7.Name2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: P6.b, reason: use source file name */
/* JADX INFO: compiled from: FunctionClassDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class FunctionClassDescriptor extends AbstractClassDescriptor {

    /* JADX INFO: renamed from: u */
    public static final a f4450u = new a(null);

    /* JADX INFO: renamed from: v */
    public static final ClassId f4451v = new ClassId(StandardNames.f4086y, Name2.m23594j("Function"));

    /* JADX INFO: renamed from: w */
    public static final ClassId f4452w = new ClassId(StandardNames.f4083v, Name2.m23594j("KFunction"));

    /* JADX INFO: renamed from: m */
    public final StorageManager f4453m;

    /* JADX INFO: renamed from: n */
    public final PackageFragmentDescriptor f4454n;

    /* JADX INFO: renamed from: o */
    public final FunctionTypeKind f4455o;

    /* JADX INFO: renamed from: p */
    public final int f4456p;

    /* JADX INFO: renamed from: q */
    public final b f4457q;

    /* JADX INFO: renamed from: r */
    public final FunctionClassScope f4458r;

    /* JADX INFO: renamed from: s */
    public final List<TypeParameterDescriptor> f4459s;

    /* JADX INFO: renamed from: t */
    public final FunctionClassKind f4460t;

    /* JADX INFO: renamed from: P6.b$a */
    /* JADX INFO: compiled from: FunctionClassDescriptor.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: P6.b$b */
    /* JADX INFO: compiled from: FunctionClassDescriptor.kt */
    public final class b extends AbstractClassTypeConstructor {
        public b() {
            super(FunctionClassDescriptor.this.f4453m);
        }

        @Override // p080I7.TypeConstructor
        public List<TypeParameterDescriptor> getParameters() {
            return FunctionClassDescriptor.this.f4459s;
        }

        @Override // p080I7.AbstractTypeConstructor
        /* JADX INFO: renamed from: h */
        public Collection<KotlinType2> mo1835h() {
            List<ClassId> listM22328p;
            FunctionTypeKind functionTypeKindM5237R0 = FunctionClassDescriptor.this.m5237R0();
            FunctionTypeKind.a aVar = FunctionTypeKind.a.f4467e;
            if (Intrinsics.m19854a(functionTypeKindM5237R0, aVar)) {
                listM22328p = CollectionsJVM.m22317e(FunctionClassDescriptor.f4451v);
            } else if (Intrinsics.m19854a(functionTypeKindM5237R0, FunctionTypeKind.b.f4468e)) {
                listM22328p = Collections5.m22328p(FunctionClassDescriptor.f4452w, new ClassId(StandardNames.f4086y, aVar.m5250c(FunctionClassDescriptor.this.m5233N0())));
            } else {
                FunctionTypeKind.d dVar = FunctionTypeKind.d.f4470e;
                if (Intrinsics.m19854a(functionTypeKindM5237R0, dVar)) {
                    listM22328p = CollectionsJVM.m22317e(FunctionClassDescriptor.f4451v);
                } else {
                    if (!Intrinsics.m19854a(functionTypeKindM5237R0, FunctionTypeKind.c.f4469e)) {
                        addToStdlib.m6385b(null, 1, null);
                        throw null;
                    }
                    listM22328p = Collections5.m22328p(FunctionClassDescriptor.f4452w, new ClassId(StandardNames.f4078q, dVar.m5250c(FunctionClassDescriptor.this.m5233N0())));
                }
            }
            ModuleDescriptor moduleDescriptorMo1806b = FunctionClassDescriptor.this.f4454n.mo1806b();
            ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM22328p, 10));
            for (ClassId classId : listM22328p) {
                ClassDescriptor classDescriptorM5866a = findClassInModule.m5866a(moduleDescriptorMo1806b, classId);
                if (classDescriptorM5866a == null) {
                    throw new IllegalStateException(("Built-in class " + classId + " not found").toString());
                }
                List listM21896V0 = _Collections.m21896V0(getParameters(), classDescriptorM5866a.mo1811h().getParameters().size());
                ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(listM21896V0, 10));
                Iterator it = listM21896V0.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new TypeProjectionImpl(((TypeParameterDescriptor) it.next()).mo1936r()));
                }
                arrayList.add(KotlinTypeFactory.m2531g(TypeAttributes2.f2252i.m2640i(), classDescriptorM5866a, arrayList2));
            }
            return _Collections.m21902Z0(arrayList);
        }

        @Override // p080I7.AbstractTypeConstructor
        /* JADX INFO: renamed from: l */
        public SupertypeLoopChecker mo1836l() {
            return SupertypeLoopChecker.a.f5102a;
        }

        @Override // p080I7.TypeConstructor
        /* JADX INFO: renamed from: r */
        public boolean mo1838r() {
            return true;
        }

        public String toString() {
            return mo1839w().toString();
        }

        @Override // p080I7.AbstractClassTypeConstructor
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public FunctionClassDescriptor mo1839w() {
            return FunctionClassDescriptor.this;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FunctionClassDescriptor(StorageManager storageManager, PackageFragmentDescriptor containingDeclaration, FunctionTypeKind functionTypeKind, int i9) {
        super(storageManager, functionTypeKind.m5250c(i9));
        Intrinsics.m19859f(storageManager, "storageManager");
        Intrinsics.m19859f(containingDeclaration, "containingDeclaration");
        Intrinsics.m19859f(functionTypeKind, "functionTypeKind");
        this.f4453m = storageManager;
        this.f4454n = containingDeclaration;
        this.f4455o = functionTypeKind;
        this.f4456p = i9;
        this.f4457q = new b();
        this.f4458r = new FunctionClassScope(storageManager, this);
        ArrayList arrayList = new ArrayList();
        PrimitiveRanges2 primitiveRanges2 = new PrimitiveRanges2(1, i9);
        ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(primitiveRanges2, 10));
        Iterator<Integer> it = primitiveRanges2.iterator();
        while (it.hasNext()) {
            int iNextInt = ((PrimitiveIterators) it).nextInt();
            Variance variance = Variance.IN_VARIANCE;
            StringBuilder sb = new StringBuilder();
            sb.append('P');
            sb.append(iNextInt);
            m5227H0(arrayList, this, variance, sb.toString());
            arrayList2.add(Unit.f18551a);
        }
        m5227H0(arrayList, this, Variance.OUT_VARIANCE, "R");
        this.f4459s = _Collections.m21902Z0(arrayList);
        this.f4460t = FunctionClassKind.Companion.m5243a(this.f4455o);
    }

    /* JADX INFO: renamed from: H0 */
    public static final void m5227H0(ArrayList<TypeParameterDescriptor> arrayList, FunctionClassDescriptor functionClassDescriptor, Variance variance, String str) {
        arrayList.add(TypeParameterDescriptorImpl.m6675O0(functionClassDescriptor, Annotations3.f5341b.m6144b(), false, variance, Name2.m23594j(str), arrayList.size(), functionClassDescriptor.f4453m));
    }

    @Override // p160R6.MemberDescriptor
    /* JADX INFO: renamed from: C0 */
    public boolean mo1786C0() {
        return false;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: E0 */
    public boolean mo1788E0() {
        return false;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: G */
    public boolean mo1789G() {
        return false;
    }

    @Override // p160R6.MemberDescriptor
    /* JADX INFO: renamed from: I */
    public boolean mo1790I() {
        return false;
    }

    @Override // p160R6.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: J */
    public boolean mo1791J() {
        return false;
    }

    /* JADX INFO: renamed from: N0 */
    public final int m5233N0() {
        return this.f4456p;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: O */
    public /* bridge */ /* synthetic */ ClassConstructorDescriptor mo1792O() {
        return (ClassConstructorDescriptor) m5241V0();
    }

    /* JADX INFO: renamed from: O0 */
    public Void m5234O0() {
        return null;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: P0, reason: merged with bridge method [inline-methods] */
    public List<ClassConstructorDescriptor> mo1810g() {
        return Collections5.m22325m();
    }

    @Override // p160R6.ClassDescriptor, p160R6.DeclarationDescriptorNonRoot, p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: Q0, reason: merged with bridge method [inline-methods] */
    public PackageFragmentDescriptor mo1806b() {
        return this.f4454n;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: R */
    public /* bridge */ /* synthetic */ ClassDescriptor mo1795R() {
        return (ClassDescriptor) m5234O0();
    }

    /* JADX INFO: renamed from: R0 */
    public final FunctionTypeKind m5237R0() {
        return this.f4455o;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: S0, reason: merged with bridge method [inline-methods] */
    public List<ClassDescriptor> mo1814l() {
        return Collections5.m22325m();
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
    public MemberScope3.b mo1793P() {
        return MemberScope3.b.f336b;
    }

    @Override // p187U6.ModuleAwareClassDescriptor
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public FunctionClassScope mo1815n0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this.f4458r;
    }

    /* JADX INFO: renamed from: V0 */
    public Void m5241V0() {
        return null;
    }

    @Override // p169S6.Annotations2
    public Annotations3 getAnnotations() {
        return Annotations3.f5341b.m6144b();
    }

    @Override // p160R6.DeclarationDescriptorWithSource
    public SourceElement getSource() {
        SourceElement NO_SOURCE = SourceElement.f5097a;
        Intrinsics.m19858e(NO_SOURCE, "NO_SOURCE");
        return NO_SOURCE;
    }

    @Override // p160R6.ClassDescriptor, p160R6.DeclarationDescriptorWithVisibility, p160R6.MemberDescriptor
    public DescriptorVisibility2 getVisibility() {
        DescriptorVisibility2 PUBLIC = DescriptorVisibilities.f5126e;
        Intrinsics.m19858e(PUBLIC, "PUBLIC");
        return PUBLIC;
    }

    @Override // p160R6.ClassifierDescriptor
    /* JADX INFO: renamed from: h */
    public TypeConstructor mo1811h() {
        return this.f4457q;
    }

    @Override // p160R6.MemberDescriptor
    public boolean isExternal() {
        return false;
    }

    @Override // p160R6.ClassDescriptor
    public boolean isInline() {
        return false;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: j */
    public ClassKind mo1812j() {
        return ClassKind.INTERFACE;
    }

    @Override // p160R6.ClassDescriptor, p160R6.MemberDescriptor
    /* JADX INFO: renamed from: k */
    public Modality mo1813k() {
        return Modality.ABSTRACT;
    }

    @Override // p160R6.ClassDescriptor, p160R6.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: t */
    public List<TypeParameterDescriptor> mo1816t() {
        return this.f4459s;
    }

    public String toString() {
        String strM23597e = getName().m23597e();
        Intrinsics.m19858e(strM23597e, "asString(...)");
        return strM23597e;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: v */
    public boolean mo1817v() {
        return false;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: x0 */
    public ValueClassRepresentation<KotlinType4> mo1818x0() {
        return null;
    }

    @Override // p160R6.ClassDescriptor
    /* JADX INFO: renamed from: z */
    public boolean mo1819z() {
        return false;
    }
}
