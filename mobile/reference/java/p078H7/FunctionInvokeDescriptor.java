package p078H7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p009A8.TypeSubstitutor;
import p009A8.Variance;
import p068G7.functionTypes;
import p079H8.OperatorNameConventions;
import p098J7.CallableMemberDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.DescriptorVisibilities;
import p098J7.FunctionDescriptor;
import p098J7.Modality;
import p098J7.ReceiverParameterDescriptor;
import p098J7.SourceElement;
import p098J7.TypeParameterDescriptor;
import p098J7.ValueParameterDescriptor;
import p108K7.Annotations3;
import p128M7.FunctionDescriptorImpl;
import p128M7.SimpleFunctionDescriptorImpl;
import p128M7.ValueParameterDescriptorImpl;
import p323e7.Tuples;
import p334f7.Collections4;
import p334f7.IndexedValue;
import p334f7.Iterables2;
import p334f7._Collections;
import p368i8.Name2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: H7.e, reason: use source file name */
/* JADX INFO: compiled from: FunctionInvokeDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class FunctionInvokeDescriptor extends SimpleFunctionDescriptorImpl {

    /* JADX INFO: renamed from: L */
    public static final a f3264L = new a(null);

    /* JADX INFO: renamed from: H7.e$a */
    /* JADX INFO: compiled from: FunctionInvokeDescriptor.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final FunctionInvokeDescriptor m4449a(FunctionClassDescriptor functionClass, boolean z9) {
            Intrinsics3.m34267g(functionClass, "functionClass");
            List<TypeParameterDescriptor> listMo4440t = functionClass.mo4440t();
            FunctionInvokeDescriptor functionInvokeDescriptor = new FunctionInvokeDescriptor(functionClass, null, CallableMemberDescriptor.a.DECLARATION, z9, null);
            ReceiverParameterDescriptor receiverParameterDescriptorMo6914F0 = functionClass.mo6914F0();
            List<ReceiverParameterDescriptor> listM28624m = Collections4.m28624m();
            List<? extends TypeParameterDescriptor> listM28624m2 = Collections4.m28624m();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listMo4440t) {
                if (((TypeParameterDescriptor) obj).mo6911n() != Variance.IN_VARIANCE) {
                    break;
                }
                arrayList.add(obj);
            }
            Iterable<IndexedValue> iterableM28208g1 = _Collections.m28208g1(arrayList);
            ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(iterableM28208g1, 10));
            for (IndexedValue indexedValue : iterableM28208g1) {
                arrayList2.add(FunctionInvokeDescriptor.f3264L.m4450b(functionInvokeDescriptor, indexedValue.m28249c(), (TypeParameterDescriptor) indexedValue.m28250d()));
            }
            functionInvokeDescriptor.mo7957O0(null, receiverParameterDescriptorMo6914F0, listM28624m, listM28624m2, arrayList2, ((TypeParameterDescriptor) _Collections.m28225w0(listMo4440t)).mo6912r(), Modality.ABSTRACT, DescriptorVisibilities.f5889e);
            functionInvokeDescriptor.mo8071W0(true);
            return functionInvokeDescriptor;
        }

        /* JADX INFO: renamed from: b */
        public final ValueParameterDescriptor m4450b(FunctionInvokeDescriptor functionInvokeDescriptor, int i10, TypeParameterDescriptor typeParameterDescriptor) {
            String lowerCase;
            String strM29900d = typeParameterDescriptor.getName().m29900d();
            Intrinsics3.m34266f(strM29900d, "asString(...)");
            if (Intrinsics3.m34262b(strM29900d, "T")) {
                lowerCase = "instance";
            } else if (Intrinsics3.m34262b(strM29900d, "E")) {
                lowerCase = "receiver";
            } else {
                lowerCase = strM29900d.toLowerCase(Locale.ROOT);
                Intrinsics3.m34266f(lowerCase, "toLowerCase(...)");
            }
            Annotations3 annotations3M7218b = Annotations3.f6132a.m7218b();
            Name2 name2M29897j = Name2.m29897j(lowerCase);
            Intrinsics3.m34266f(name2M29897j, "identifier(...)");
            KotlinType4 kotlinType4Mo6912r = typeParameterDescriptor.mo6912r();
            Intrinsics3.m34266f(kotlinType4Mo6912r, "getDefaultType(...)");
            SourceElement NO_SOURCE = SourceElement.f5860a;
            Intrinsics3.m34266f(NO_SOURCE, "NO_SOURCE");
            return new ValueParameterDescriptorImpl(functionInvokeDescriptor, null, i10, annotations3M7218b, name2M29897j, kotlinType4Mo6912r, false, false, false, null, NO_SOURCE);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ FunctionInvokeDescriptor(DeclarationDescriptor declarationDescriptor, FunctionInvokeDescriptor functionInvokeDescriptor, CallableMemberDescriptor.a aVar, boolean z9, DefaultConstructorMarker defaultConstructorMarker) {
        this(declarationDescriptor, functionInvokeDescriptor, aVar, z9);
    }

    @Override // p128M7.SimpleFunctionDescriptorImpl, p128M7.FunctionDescriptorImpl
    /* JADX INFO: renamed from: I0 */
    public FunctionDescriptorImpl mo1398I0(DeclarationDescriptor newOwner, FunctionDescriptor functionDescriptor, CallableMemberDescriptor.a kind, Name2 name2, Annotations3 annotations, SourceElement source) {
        Intrinsics3.m34267g(newOwner, "newOwner");
        Intrinsics3.m34267g(kind, "kind");
        Intrinsics3.m34267g(annotations, "annotations");
        Intrinsics3.m34267g(source, "source");
        return new FunctionInvokeDescriptor(newOwner, (FunctionInvokeDescriptor) functionDescriptor, kind, isSuspend());
    }

    @Override // p128M7.FunctionDescriptorImpl
    /* JADX INFO: renamed from: J0 */
    public FunctionDescriptor mo4446J0(FunctionDescriptorImpl.c configuration) {
        Intrinsics3.m34267g(configuration, "configuration");
        FunctionInvokeDescriptor functionInvokeDescriptor = (FunctionInvokeDescriptor) super.mo4446J0(configuration);
        if (functionInvokeDescriptor == null) {
            return null;
        }
        List<ValueParameterDescriptor> listMo1444i = functionInvokeDescriptor.mo1444i();
        Intrinsics3.m34266f(listMo1444i, "getValueParameters(...)");
        if ((listMo1444i instanceof Collection) && listMo1444i.isEmpty()) {
            return functionInvokeDescriptor;
        }
        Iterator<T> it = listMo1444i.iterator();
        while (it.hasNext()) {
            KotlinType2 type = ((ValueParameterDescriptor) it.next()).getType();
            Intrinsics3.m34266f(type, "getType(...)");
            if (functionTypes.m3902d(type) != null) {
                List<ValueParameterDescriptor> listMo1444i2 = functionInvokeDescriptor.mo1444i();
                Intrinsics3.m34266f(listMo1444i2, "getValueParameters(...)");
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(listMo1444i2, 10));
                Iterator<T> it2 = listMo1444i2.iterator();
                while (it2.hasNext()) {
                    KotlinType2 type2 = ((ValueParameterDescriptor) it2.next()).getType();
                    Intrinsics3.m34266f(type2, "getType(...)");
                    arrayList.add(functionTypes.m3902d(type2));
                }
                return functionInvokeDescriptor.m4448m1(arrayList);
            }
        }
        return functionInvokeDescriptor;
    }

    @Override // p128M7.FunctionDescriptorImpl, p098J7.FunctionDescriptor
    /* JADX INFO: renamed from: M */
    public boolean mo4447M() {
        return false;
    }

    @Override // p128M7.FunctionDescriptorImpl, p098J7.MemberDescriptor
    public boolean isExternal() {
        return false;
    }

    @Override // p128M7.FunctionDescriptorImpl, p098J7.FunctionDescriptor
    public boolean isInline() {
        return false;
    }

    /* JADX INFO: renamed from: m1 */
    public final FunctionDescriptor m4448m1(List<Name2> list) {
        Name2 name2;
        int size = mo1444i().size() - list.size();
        boolean z9 = true;
        if (size == 0) {
            List<ValueParameterDescriptor> listMo1444i = mo1444i();
            Intrinsics3.m34266f(listMo1444i, "getValueParameters(...)");
            List<Tuples> listM28210h1 = _Collections.m28210h1(list, listMo1444i);
            if (!(listM28210h1 instanceof Collection) || !listM28210h1.isEmpty()) {
                for (Tuples tuples : listM28210h1) {
                    if (!Intrinsics3.m34262b((Name2) tuples.m27664a(), ((ValueParameterDescriptor) tuples.m27665b()).getName())) {
                    }
                }
            }
            return this;
        }
        List<ValueParameterDescriptor> listMo1444i2 = mo1444i();
        Intrinsics3.m34266f(listMo1444i2, "getValueParameters(...)");
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listMo1444i2, 10));
        for (ValueParameterDescriptor valueParameterDescriptor : listMo1444i2) {
            Name2 name = valueParameterDescriptor.getName();
            Intrinsics3.m34266f(name, "getName(...)");
            int iMo6936f = valueParameterDescriptor.mo6936f();
            int i10 = iMo6936f - size;
            if (i10 >= 0 && (name2 = list.get(i10)) != null) {
                name = name2;
            }
            arrayList.add(valueParameterDescriptor.mo6932B0(this, name, iMo6936f));
        }
        FunctionDescriptorImpl.c cVarM8064P0 = m8064P0(TypeSubstitutor.f415b);
        if (list.isEmpty()) {
            z9 = false;
        } else {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((Name2) it.next()) == null) {
                }
            }
            z9 = false;
        }
        FunctionDescriptorImpl.c cVarMo1420r = cVarM8064P0.m8095G(z9).mo1405c(arrayList).mo1420r(mo1426a());
        Intrinsics3.m34266f(cVarMo1420r, "setOriginal(...)");
        FunctionDescriptor functionDescriptorMo4446J0 = super.mo4446J0(cVarMo1420r);
        Intrinsics3.m34264d(functionDescriptorMo4446J0);
        return functionDescriptorMo4446J0;
    }

    public FunctionInvokeDescriptor(DeclarationDescriptor declarationDescriptor, FunctionInvokeDescriptor functionInvokeDescriptor, CallableMemberDescriptor.a aVar, boolean z9) {
        super(declarationDescriptor, functionInvokeDescriptor, Annotations3.f6132a.m7218b(), OperatorNameConventions.f3349i, aVar, SourceElement.f5860a);
        m8076c1(true);
        m8078e1(z9);
        mo8070V0(false);
    }
}
