package p142P6;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p080I7.TypeSubstitutor;
import p080I7.Variance;
import p133O6.functionTypes;
import p143P7.OperatorNameConventions;
import p160R6.CallableMemberDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.DescriptorVisibilities;
import p160R6.FunctionDescriptor;
import p160R6.Modality;
import p160R6.ReceiverParameterDescriptor;
import p160R6.SourceElement;
import p160R6.TypeParameterDescriptor;
import p160R6.ValueParameterDescriptor;
import p169S6.Annotations3;
import p187U6.FunctionDescriptorImpl;
import p187U6.SimpleFunctionDescriptorImpl;
import p187U6.ValueParameterDescriptorImpl;
import p376m6.Tuples;
import p386n6.Collections5;
import p386n6.IndexedValue;
import p386n6.Iterables2;
import p386n6._Collections;
import p417q7.Name2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: P6.e, reason: use source file name */
/* JADX INFO: compiled from: FunctionInvokeDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class FunctionInvokeDescriptor extends SimpleFunctionDescriptorImpl {

    /* JADX INFO: renamed from: L */
    public static final a f4462L = new a(null);

    /* JADX INFO: renamed from: P6.e$a */
    /* JADX INFO: compiled from: FunctionInvokeDescriptor.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final FunctionInvokeDescriptor m5246a(FunctionClassDescriptor functionClass, boolean z9) {
            Intrinsics.m19859f(functionClass, "functionClass");
            List<TypeParameterDescriptor> listMo1816t = functionClass.mo1816t();
            FunctionInvokeDescriptor functionInvokeDescriptor = new FunctionInvokeDescriptor(functionClass, null, CallableMemberDescriptor.a.DECLARATION, z9, null);
            ReceiverParameterDescriptor receiverParameterDescriptorMo5798F0 = functionClass.mo5798F0();
            List<ReceiverParameterDescriptor> listM22325m = Collections5.m22325m();
            List<? extends TypeParameterDescriptor> listM22325m2 = Collections5.m22325m();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listMo1816t) {
                if (((TypeParameterDescriptor) obj).mo5795m() != Variance.IN_VARIANCE) {
                    break;
                }
                arrayList.add(obj);
            }
            Iterable<IndexedValue> iterableM21916g1 = _Collections.m21916g1(arrayList);
            ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(iterableM21916g1, 10));
            for (IndexedValue indexedValue : iterableM21916g1) {
                arrayList2.add(FunctionInvokeDescriptor.f4462L.m5247b(functionInvokeDescriptor, indexedValue.m21957c(), (TypeParameterDescriptor) indexedValue.m21958d()));
            }
            functionInvokeDescriptor.mo6655O0(null, receiverParameterDescriptorMo5798F0, listM22325m, listM22325m2, arrayList2, ((TypeParameterDescriptor) _Collections.m21934x0(listMo1816t)).mo1936r(), Modality.ABSTRACT, DescriptorVisibilities.f5126e);
            functionInvokeDescriptor.mo6763W0(true);
            return functionInvokeDescriptor;
        }

        /* JADX INFO: renamed from: b */
        public final ValueParameterDescriptor m5247b(FunctionInvokeDescriptor functionInvokeDescriptor, int i9, TypeParameterDescriptor typeParameterDescriptor) {
            String lowerCase;
            String strM23597e = typeParameterDescriptor.getName().m23597e();
            Intrinsics.m19858e(strM23597e, "asString(...)");
            if (Intrinsics.m19854a(strM23597e, "T")) {
                lowerCase = "instance";
            } else if (Intrinsics.m19854a(strM23597e, "E")) {
                lowerCase = "receiver";
            } else {
                lowerCase = strM23597e.toLowerCase(Locale.ROOT);
                Intrinsics.m19858e(lowerCase, "toLowerCase(...)");
            }
            Annotations3 annotations3M6144b = Annotations3.f5341b.m6144b();
            Name2 name2M23594j = Name2.m23594j(lowerCase);
            Intrinsics.m19858e(name2M23594j, "identifier(...)");
            KotlinType4 kotlinType4Mo1936r = typeParameterDescriptor.mo1936r();
            Intrinsics.m19858e(kotlinType4Mo1936r, "getDefaultType(...)");
            SourceElement NO_SOURCE = SourceElement.f5097a;
            Intrinsics.m19858e(NO_SOURCE, "NO_SOURCE");
            return new ValueParameterDescriptorImpl(functionInvokeDescriptor, null, i9, annotations3M6144b, name2M23594j, kotlinType4Mo1936r, false, false, false, null, NO_SOURCE);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ FunctionInvokeDescriptor(DeclarationDescriptor declarationDescriptor, FunctionInvokeDescriptor functionInvokeDescriptor, CallableMemberDescriptor.a aVar, boolean z9, DefaultConstructorMarker defaultConstructorMarker) {
        this(declarationDescriptor, functionInvokeDescriptor, aVar, z9);
    }

    @Override // p187U6.SimpleFunctionDescriptorImpl, p187U6.FunctionDescriptorImpl
    /* JADX INFO: renamed from: I0 */
    public FunctionDescriptorImpl mo1768I0(DeclarationDescriptor newOwner, FunctionDescriptor functionDescriptor, CallableMemberDescriptor.a kind, Name2 name2, Annotations3 annotations, SourceElement source) {
        Intrinsics.m19859f(newOwner, "newOwner");
        Intrinsics.m19859f(kind, "kind");
        Intrinsics.m19859f(annotations, "annotations");
        Intrinsics.m19859f(source, "source");
        return new FunctionInvokeDescriptor(newOwner, (FunctionInvokeDescriptor) functionDescriptor, kind, isSuspend());
    }

    @Override // p187U6.FunctionDescriptorImpl
    /* JADX INFO: renamed from: J0 */
    public FunctionDescriptor mo5244J0(FunctionDescriptorImpl.c configuration) {
        Intrinsics.m19859f(configuration, "configuration");
        FunctionInvokeDescriptor functionInvokeDescriptor = (FunctionInvokeDescriptor) super.mo5244J0(configuration);
        if (functionInvokeDescriptor == null) {
            return null;
        }
        List<ValueParameterDescriptor> listMo3437i = functionInvokeDescriptor.mo3437i();
        Intrinsics.m19858e(listMo3437i, "getValueParameters(...)");
        if ((listMo3437i instanceof Collection) && listMo3437i.isEmpty()) {
            return functionInvokeDescriptor;
        }
        Iterator<T> it = listMo3437i.iterator();
        while (it.hasNext()) {
            KotlinType2 type = ((ValueParameterDescriptor) it.next()).getType();
            Intrinsics.m19858e(type, "getType(...)");
            if (functionTypes.m4843d(type) != null) {
                List<ValueParameterDescriptor> listMo3437i2 = functionInvokeDescriptor.mo3437i();
                Intrinsics.m19858e(listMo3437i2, "getValueParameters(...)");
                ArrayList arrayList = new ArrayList(Iterables2.m22336x(listMo3437i2, 10));
                Iterator<T> it2 = listMo3437i2.iterator();
                while (it2.hasNext()) {
                    KotlinType2 type2 = ((ValueParameterDescriptor) it2.next()).getType();
                    Intrinsics.m19858e(type2, "getType(...)");
                    arrayList.add(functionTypes.m4843d(type2));
                }
                return functionInvokeDescriptor.m5245m1(arrayList);
            }
        }
        return functionInvokeDescriptor;
    }

    @Override // p187U6.FunctionDescriptorImpl, p160R6.FunctionDescriptor
    /* JADX INFO: renamed from: M */
    public boolean mo1769M() {
        return false;
    }

    @Override // p187U6.FunctionDescriptorImpl, p160R6.MemberDescriptor
    public boolean isExternal() {
        return false;
    }

    @Override // p187U6.FunctionDescriptorImpl, p160R6.FunctionDescriptor
    public boolean isInline() {
        return false;
    }

    /* JADX INFO: renamed from: m1 */
    public final FunctionDescriptor m5245m1(List<Name2> list) {
        Name2 name2;
        int size = mo3437i().size() - list.size();
        boolean z9 = true;
        if (size == 0) {
            List<ValueParameterDescriptor> listMo3437i = mo3437i();
            Intrinsics.m19858e(listMo3437i, "getValueParameters(...)");
            List<Tuples> listM21918h1 = _Collections.m21918h1(list, listMo3437i);
            if (!(listM21918h1 instanceof Collection) || !listM21918h1.isEmpty()) {
                for (Tuples tuples : listM21918h1) {
                    if (!Intrinsics.m19854a((Name2) tuples.m21608a(), ((ValueParameterDescriptor) tuples.m21609b()).getName())) {
                    }
                }
            }
            return this;
        }
        List<ValueParameterDescriptor> listMo3437i2 = mo3437i();
        Intrinsics.m19858e(listMo3437i2, "getValueParameters(...)");
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listMo3437i2, 10));
        for (ValueParameterDescriptor valueParameterDescriptor : listMo3437i2) {
            Name2 name = valueParameterDescriptor.getName();
            Intrinsics.m19858e(name, "getName(...)");
            int iMo5814f = valueParameterDescriptor.mo5814f();
            int i9 = iMo5814f - size;
            if (i9 >= 0 && (name2 = list.get(i9)) != null) {
                name = name2;
            }
            arrayList.add(valueParameterDescriptor.mo5813c0(this, name, iMo5814f));
        }
        FunctionDescriptorImpl.c cVarM6756P0 = m6756P0(TypeSubstitutor.f2332b);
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
        FunctionDescriptorImpl.c cVarMo3405g = cVarM6756P0.m6787G(z9).mo3402d(arrayList).mo3405g(mo3423a());
        Intrinsics.m19858e(cVarMo3405g, "setOriginal(...)");
        FunctionDescriptor functionDescriptorMo5244J0 = super.mo5244J0(cVarMo3405g);
        Intrinsics.m19856c(functionDescriptorMo5244J0);
        return functionDescriptorMo5244J0;
    }

    public FunctionInvokeDescriptor(DeclarationDescriptor declarationDescriptor, FunctionInvokeDescriptor functionInvokeDescriptor, CallableMemberDescriptor.a aVar, boolean z9) {
        super(declarationDescriptor, functionInvokeDescriptor, Annotations3.f5341b.m6144b(), OperatorNameConventions.f4547i, aVar, SourceElement.f5097a);
        m6768c1(true);
        m6770e1(z9);
        mo6762V0(false);
    }
}
