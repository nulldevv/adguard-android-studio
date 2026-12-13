package p187U6;

import androidx.constraintlayout.widget.ConstraintLayout;
import ch.qos.logback.core.joran.action.Action;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p016B6.InterfaceC0107a;
import p026C7.ExtensionReceiver;
import p026C7.ImplicitReceiver;
import p080I7.DescriptorSubstitutor;
import p080I7.KotlinType2;
import p080I7.TypeSubstitution3;
import p080I7.TypeSubstitutor;
import p080I7.Variance;
import p160R6.CallableDescriptor;
import p160R6.CallableMemberDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.DeclarationDescriptorVisitor;
import p160R6.DescriptorVisibilities;
import p160R6.DescriptorVisibility2;
import p160R6.FunctionDescriptor;
import p160R6.Modality;
import p160R6.ReceiverParameterDescriptor;
import p160R6.SourceElement;
import p160R6.TypeParameterDescriptor;
import p160R6.ValueParameterDescriptor;
import p160R6.VariableDescriptor;
import p169S6.Annotations3;
import p169S6.Annotations4;
import p170S7.SmartList;
import p386n6._Collections;
import p417q7.Name2;
import p457u7.DescriptorFactory;

/* JADX INFO: renamed from: U6.p, reason: use source file name */
/* JADX INFO: compiled from: FunctionDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class FunctionDescriptorImpl extends DeclarationDescriptorNonRootImpl implements FunctionDescriptor {

    /* JADX INFO: renamed from: A */
    public boolean f5763A;

    /* JADX INFO: renamed from: B */
    public boolean f5764B;

    /* JADX INFO: renamed from: C */
    public boolean f5765C;

    /* JADX INFO: renamed from: D */
    public boolean f5766D;

    /* JADX INFO: renamed from: E */
    public boolean f5767E;

    /* JADX INFO: renamed from: F */
    public Collection<? extends FunctionDescriptor> f5768F;

    /* JADX INFO: renamed from: G */
    public volatile InterfaceC0107a<Collection<FunctionDescriptor>> f5769G;

    /* JADX INFO: renamed from: H */
    public final FunctionDescriptor f5770H;

    /* JADX INFO: renamed from: I */
    public final CallableMemberDescriptor.a f5771I;

    /* JADX INFO: renamed from: J */
    public FunctionDescriptor f5772J;

    /* JADX INFO: renamed from: K */
    public Map<CallableDescriptor.a<?>, Object> f5773K;

    /* JADX INFO: renamed from: l */
    public List<TypeParameterDescriptor> f5774l;

    /* JADX INFO: renamed from: m */
    public List<ValueParameterDescriptor> f5775m;

    /* JADX INFO: renamed from: n */
    public KotlinType2 f5776n;

    /* JADX INFO: renamed from: o */
    public List<ReceiverParameterDescriptor> f5777o;

    /* JADX INFO: renamed from: p */
    public ReceiverParameterDescriptor f5778p;

    /* JADX INFO: renamed from: q */
    public ReceiverParameterDescriptor f5779q;

    /* JADX INFO: renamed from: r */
    public Modality f5780r;

    /* JADX INFO: renamed from: s */
    public DescriptorVisibility2 f5781s;

    /* JADX INFO: renamed from: t */
    public boolean f5782t;

    /* JADX INFO: renamed from: u */
    public boolean f5783u;

    /* JADX INFO: renamed from: v */
    public boolean f5784v;

    /* JADX INFO: renamed from: w */
    public boolean f5785w;

    /* JADX INFO: renamed from: x */
    public boolean f5786x;

    /* JADX INFO: renamed from: y */
    public boolean f5787y;

    /* JADX INFO: renamed from: z */
    public boolean f5788z;

    /* JADX INFO: renamed from: U6.p$a */
    /* JADX INFO: compiled from: FunctionDescriptorImpl.java */
    public class a implements InterfaceC0107a<Collection<FunctionDescriptor>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ TypeSubstitutor f5789e;

        public a(TypeSubstitutor typeSubstitutor) {
            this.f5789e = typeSubstitutor;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Collection<FunctionDescriptor> invoke() {
            SmartList smartList = new SmartList();
            Iterator<? extends FunctionDescriptor> it = FunctionDescriptorImpl.this.mo3434e().iterator();
            while (it.hasNext()) {
                smartList.add(it.next().mo1933c(this.f5789e));
            }
            return smartList;
        }
    }

    /* JADX INFO: renamed from: U6.p$b */
    /* JADX INFO: compiled from: FunctionDescriptorImpl.java */
    public static class b implements InterfaceC0107a<List<VariableDescriptor>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List f5791e;

        public b(List list) {
            this.f5791e = list;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<VariableDescriptor> invoke() {
            return this.f5791e;
        }
    }

    /* JADX INFO: renamed from: U6.p$c */
    /* JADX INFO: compiled from: FunctionDescriptorImpl.java */
    public class c implements FunctionDescriptor.a<FunctionDescriptor> {

        /* JADX INFO: renamed from: a */
        public TypeSubstitution3 f5792a;

        /* JADX INFO: renamed from: b */
        public DeclarationDescriptor f5793b;

        /* JADX INFO: renamed from: c */
        public Modality f5794c;

        /* JADX INFO: renamed from: d */
        public DescriptorVisibility2 f5795d;

        /* JADX INFO: renamed from: e */
        public FunctionDescriptor f5796e;

        /* JADX INFO: renamed from: f */
        public CallableMemberDescriptor.a f5797f;

        /* JADX INFO: renamed from: g */
        public List<ValueParameterDescriptor> f5798g;

        /* JADX INFO: renamed from: h */
        public List<ReceiverParameterDescriptor> f5799h;

        /* JADX INFO: renamed from: i */
        public ReceiverParameterDescriptor f5800i;

        /* JADX INFO: renamed from: j */
        public ReceiverParameterDescriptor f5801j;

        /* JADX INFO: renamed from: k */
        public KotlinType2 f5802k;

        /* JADX INFO: renamed from: l */
        public Name2 f5803l;

        /* JADX INFO: renamed from: m */
        public boolean f5804m;

        /* JADX INFO: renamed from: n */
        public boolean f5805n;

        /* JADX INFO: renamed from: o */
        public boolean f5806o;

        /* JADX INFO: renamed from: p */
        public boolean f5807p;

        /* JADX INFO: renamed from: q */
        public boolean f5808q;

        /* JADX INFO: renamed from: r */
        public List<TypeParameterDescriptor> f5809r;

        /* JADX INFO: renamed from: s */
        public Annotations3 f5810s;

        /* JADX INFO: renamed from: t */
        public boolean f5811t;

        /* JADX INFO: renamed from: u */
        public Map<CallableDescriptor.a<?>, Object> f5812u;

        /* JADX INFO: renamed from: v */
        public Boolean f5813v;

        /* JADX INFO: renamed from: w */
        public boolean f5814w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ FunctionDescriptorImpl f5815x;

        public c(FunctionDescriptorImpl functionDescriptorImpl, TypeSubstitution3 typeSubstitution3, DeclarationDescriptor declarationDescriptor, Modality modality, DescriptorVisibility2 descriptorVisibility2, CallableMemberDescriptor.a aVar, List<ValueParameterDescriptor> list, List<ReceiverParameterDescriptor> list2, ReceiverParameterDescriptor receiverParameterDescriptor, KotlinType2 kotlinType2, Name2 name2) {
            if (typeSubstitution3 == null) {
                m6776u(0);
            }
            if (declarationDescriptor == null) {
                m6776u(1);
            }
            if (modality == null) {
                m6776u(2);
            }
            if (descriptorVisibility2 == null) {
                m6776u(3);
            }
            if (aVar == null) {
                m6776u(4);
            }
            if (list == null) {
                m6776u(5);
            }
            if (list2 == null) {
                m6776u(6);
            }
            if (kotlinType2 == null) {
                m6776u(7);
            }
            this.f5815x = functionDescriptorImpl;
            this.f5796e = null;
            this.f5801j = functionDescriptorImpl.f5779q;
            this.f5804m = true;
            this.f5805n = false;
            this.f5806o = false;
            this.f5807p = false;
            this.f5808q = functionDescriptorImpl.mo5874u0();
            this.f5809r = null;
            this.f5810s = null;
            this.f5811t = functionDescriptorImpl.mo5872A0();
            this.f5812u = new LinkedHashMap();
            this.f5813v = null;
            this.f5814w = false;
            this.f5792a = typeSubstitution3;
            this.f5793b = declarationDescriptor;
            this.f5794c = modality;
            this.f5795d = descriptorVisibility2;
            this.f5797f = aVar;
            this.f5798g = list;
            this.f5799h = list2;
            this.f5800i = receiverParameterDescriptor;
            this.f5802k = kotlinType2;
            this.f5803l = name2;
        }

        /* JADX INFO: renamed from: u */
        public static /* synthetic */ void m6776u(int i9) {
            String str;
            int i10;
            switch (i9) {
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                case 30:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case 42:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                case 10:
                case 12:
                case 14:
                case 17:
                case 19:
                case 21:
                case 23:
                case 25:
                case 35:
                case 37:
                case 39:
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
            switch (i9) {
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                case 30:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case 42:
                    i10 = 2;
                    break;
                case 10:
                case 12:
                case 14:
                case 17:
                case 19:
                case 21:
                case 23:
                case 25:
                case 35:
                case 37:
                case 39:
                default:
                    i10 = 3;
                    break;
            }
            Object[] objArr = new Object[i10];
            switch (i9) {
                case 1:
                    objArr[0] = "newOwner";
                    break;
                case 2:
                    objArr[0] = "newModality";
                    break;
                case 3:
                    objArr[0] = "newVisibility";
                    break;
                case 4:
                case 14:
                    objArr[0] = "kind";
                    break;
                case 5:
                    objArr[0] = "newValueParameterDescriptors";
                    break;
                case 6:
                    objArr[0] = "newContextReceiverParameters";
                    break;
                case 7:
                    objArr[0] = "newReturnType";
                    break;
                case 8:
                    objArr[0] = "owner";
                    break;
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                case 30:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case 42:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                    break;
                case 10:
                    objArr[0] = "modality";
                    break;
                case 12:
                    objArr[0] = "visibility";
                    break;
                case 17:
                    objArr[0] = Action.NAME_ATTRIBUTE;
                    break;
                case 19:
                case 21:
                    objArr[0] = "parameters";
                    break;
                case 23:
                    objArr[0] = "type";
                    break;
                case 25:
                    objArr[0] = "contextReceiverParameters";
                    break;
                case 35:
                    objArr[0] = "additionalAnnotations";
                    break;
                case 37:
                default:
                    objArr[0] = "substitution";
                    break;
                case 39:
                    objArr[0] = "userDataKey";
                    break;
            }
            switch (i9) {
                case 9:
                    objArr[1] = "setOwner";
                    break;
                case 10:
                case 12:
                case 14:
                case 17:
                case 19:
                case 21:
                case 23:
                case 25:
                case 35:
                case 37:
                case 39:
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                    break;
                case 11:
                    objArr[1] = "setModality";
                    break;
                case 13:
                    objArr[1] = "setVisibility";
                    break;
                case 15:
                    objArr[1] = "setKind";
                    break;
                case 16:
                    objArr[1] = "setCopyOverrides";
                    break;
                case 18:
                    objArr[1] = "setName";
                    break;
                case 20:
                    objArr[1] = "setValueParameters";
                    break;
                case 22:
                    objArr[1] = "setTypeParameters";
                    break;
                case 24:
                    objArr[1] = "setReturnType";
                    break;
                case 26:
                    objArr[1] = "setContextReceiverParameters";
                    break;
                case 27:
                    objArr[1] = "setExtensionReceiverParameter";
                    break;
                case 28:
                    objArr[1] = "setDispatchReceiverParameter";
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                    objArr[1] = "setOriginal";
                    break;
                case 30:
                    objArr[1] = "setSignatureChange";
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                    objArr[1] = "setPreserveSourceElement";
                    break;
                case 32:
                    objArr[1] = "setDropOriginalInContainingParts";
                    break;
                case 33:
                    objArr[1] = "setHiddenToOvercomeSignatureClash";
                    break;
                case 34:
                    objArr[1] = "setHiddenForResolutionEverywhereBesideSupercalls";
                    break;
                case 36:
                    objArr[1] = "setAdditionalAnnotations";
                    break;
                case 38:
                    objArr[1] = "setSubstitution";
                    break;
                case 40:
                    objArr[1] = "putUserData";
                    break;
                case 41:
                    objArr[1] = "getSubstitution";
                    break;
                case 42:
                    objArr[1] = "setJustForTypeSubstitution";
                    break;
            }
            switch (i9) {
                case 8:
                    objArr[2] = "setOwner";
                    break;
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                case 30:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case 42:
                    break;
                case 10:
                    objArr[2] = "setModality";
                    break;
                case 12:
                    objArr[2] = "setVisibility";
                    break;
                case 14:
                    objArr[2] = "setKind";
                    break;
                case 17:
                    objArr[2] = "setName";
                    break;
                case 19:
                    objArr[2] = "setValueParameters";
                    break;
                case 21:
                    objArr[2] = "setTypeParameters";
                    break;
                case 23:
                    objArr[2] = "setReturnType";
                    break;
                case 25:
                    objArr[2] = "setContextReceiverParameters";
                    break;
                case 35:
                    objArr[2] = "setAdditionalAnnotations";
                    break;
                case 37:
                    objArr[2] = "setSubstitution";
                    break;
                case 39:
                    objArr[2] = "putUserData";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            String str2 = String.format(str, objArr);
            switch (i9) {
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                case 30:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                case 32:
                case 33:
                case 34:
                case 36:
                case 38:
                case 40:
                case 41:
                case 42:
                    throw new IllegalStateException(str2);
                case 10:
                case 12:
                case 14:
                case 17:
                case 19:
                case 21:
                case 23:
                case 25:
                case 35:
                case 37:
                case 39:
                default:
                    throw new IllegalArgumentException(str2);
            }
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public c mo3408j(Annotations3 annotations3) {
            if (annotations3 == null) {
                m6776u(35);
            }
            this.f5810s = annotations3;
            return this;
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public c mo3410l(boolean z9) {
            this.f5804m = z9;
            return this;
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public c mo3412n(ReceiverParameterDescriptor receiverParameterDescriptor) {
            this.f5801j = receiverParameterDescriptor;
            return this;
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public c mo3399a() {
            this.f5807p = true;
            return this;
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public c mo3417s(ReceiverParameterDescriptor receiverParameterDescriptor) {
            this.f5800i = receiverParameterDescriptor;
            return this;
        }

        /* JADX INFO: renamed from: G */
        public c m6787G(boolean z9) {
            this.f5813v = Boolean.valueOf(z9);
            return this;
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public c mo3409k() {
            this.f5811t = true;
            return this;
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public c mo3414p() {
            this.f5808q = true;
            return this;
        }

        /* JADX INFO: renamed from: J */
        public c m6790J(boolean z9) {
            this.f5814w = z9;
            return this;
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public c mo3416r(CallableMemberDescriptor.a aVar) {
            if (aVar == null) {
                m6776u(14);
            }
            this.f5797f = aVar;
            return this;
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public c mo3403e(Modality modality) {
            if (modality == null) {
                m6776u(10);
            }
            this.f5794c = modality;
            return this;
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public c mo3415q(Name2 name2) {
            if (name2 == null) {
                m6776u(17);
            }
            this.f5803l = name2;
            return this;
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public c mo3405g(CallableMemberDescriptor callableMemberDescriptor) {
            this.f5796e = (FunctionDescriptor) callableMemberDescriptor;
            return this;
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public c mo3411m(DeclarationDescriptor declarationDescriptor) {
            if (declarationDescriptor == null) {
                m6776u(8);
            }
            this.f5793b = declarationDescriptor;
            return this;
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
        public c mo3406h() {
            this.f5806o = true;
            return this;
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
        public c mo3407i(KotlinType2 kotlinType2) {
            if (kotlinType2 == null) {
                m6776u(23);
            }
            this.f5802k = kotlinType2;
            return this;
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
        public c mo3418t() {
            this.f5805n = true;
            return this;
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
        public c mo3404f(TypeSubstitution3 typeSubstitution3) {
            if (typeSubstitution3 == null) {
                m6776u(37);
            }
            this.f5792a = typeSubstitution3;
            return this;
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
        public c mo3413o(List<TypeParameterDescriptor> list) {
            if (list == null) {
                m6776u(21);
            }
            this.f5809r = list;
            return this;
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
        public c mo3402d(List<ValueParameterDescriptor> list) {
            if (list == null) {
                m6776u(19);
            }
            this.f5798g = list;
            return this;
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
        public c mo3401c(DescriptorVisibility2 descriptorVisibility2) {
            if (descriptorVisibility2 == null) {
                m6776u(12);
            }
            this.f5795d = descriptorVisibility2;
            return this;
        }

        @Override // p160R6.FunctionDescriptor.a
        /* JADX INFO: renamed from: b */
        public <V> FunctionDescriptor.a<FunctionDescriptor> mo3400b(CallableDescriptor.a<V> aVar, V v9) {
            if (aVar == null) {
                m6776u(39);
            }
            this.f5812u.put(aVar, v9);
            return this;
        }

        @Override // p160R6.FunctionDescriptor.a
        public FunctionDescriptor build() {
            return this.f5815x.mo5244J0(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FunctionDescriptorImpl(DeclarationDescriptor declarationDescriptor, FunctionDescriptor functionDescriptor, Annotations3 annotations3, Name2 name2, CallableMemberDescriptor.a aVar, SourceElement sourceElement) {
        super(declarationDescriptor, annotations3, name2, sourceElement);
        if (declarationDescriptor == null) {
            m6749E(0);
        }
        if (annotations3 == null) {
            m6749E(1);
        }
        if (name2 == null) {
            m6749E(2);
        }
        if (aVar == null) {
            m6749E(3);
        }
        if (sourceElement == null) {
            m6749E(4);
        }
        this.f5781s = DescriptorVisibilities.f5130i;
        this.f5782t = false;
        this.f5783u = false;
        this.f5784v = false;
        this.f5785w = false;
        this.f5786x = false;
        this.f5787y = false;
        this.f5788z = false;
        this.f5763A = false;
        this.f5764B = false;
        this.f5765C = false;
        this.f5766D = true;
        this.f5767E = false;
        this.f5768F = null;
        this.f5769G = null;
        this.f5772J = null;
        this.f5773K = null;
        this.f5770H = functionDescriptor == null ? this : functionDescriptor;
        this.f5771I = aVar;
    }

    /* JADX INFO: renamed from: E */
    private static /* synthetic */ void m6749E(int i9) {
        String str;
        int i10;
        switch (i9) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i9) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                i10 = 2;
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                i10 = 3;
                break;
        }
        Object[] objArr = new Object[i10];
        switch (i9) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = Action.NAME_ATTRIBUTE;
                break;
            case 3:
                objArr[0] = "kind";
                break;
            case 4:
                objArr[0] = "source";
                break;
            case 5:
                objArr[0] = "contextReceiverParameters";
                break;
            case 6:
                objArr[0] = "typeParameters";
                break;
            case 7:
            case 28:
            case 30:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 8:
            case 10:
                objArr[0] = "visibility";
                break;
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case 11:
                objArr[0] = "unsubstitutedReturnType";
                break;
            case 12:
                objArr[0] = "extensionReceiverParameter";
                break;
            case 17:
                objArr[0] = "overriddenDescriptors";
                break;
            case 22:
                objArr[0] = "originalSubstitutor";
                break;
            case 24:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                objArr[0] = "substitutor";
                break;
            case 25:
                objArr[0] = "configuration";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i9) {
            case 9:
                objArr[1] = "initialize";
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case 13:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 14:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 15:
                objArr[1] = "getModality";
                break;
            case 16:
                objArr[1] = "getVisibility";
                break;
            case 18:
                objArr[1] = "getTypeParameters";
                break;
            case 19:
                objArr[1] = "getValueParameters";
                break;
            case 20:
                objArr[1] = "getOriginal";
                break;
            case 21:
                objArr[1] = "getKind";
                break;
            case 23:
                objArr[1] = "newCopyBuilder";
                break;
            case 26:
                objArr[1] = "copy";
                break;
            case 27:
                objArr[1] = "getSourceToUseForCopy";
                break;
        }
        switch (i9) {
            case 5:
            case 6:
            case 7:
            case 8:
                objArr[2] = "initialize";
                break;
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                break;
            case 10:
                objArr[2] = "setVisibility";
                break;
            case 11:
                objArr[2] = "setReturnType";
                break;
            case 12:
                objArr[2] = "setExtensionReceiverParameter";
                break;
            case 17:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case 22:
                objArr[2] = "substitute";
                break;
            case 24:
                objArr[2] = "newCopyBuilder";
                break;
            case 25:
                objArr[2] = "doSubstitute";
                break;
            case 28:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
            case 30:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                objArr[2] = "getSubstitutedValueParameters";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i9) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                throw new IllegalStateException(str2);
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    /* JADX INFO: renamed from: L0 */
    public static List<ValueParameterDescriptor> m6751L0(FunctionDescriptor functionDescriptor, List<ValueParameterDescriptor> list, TypeSubstitutor typeSubstitutor) {
        if (list == null) {
            m6749E(28);
        }
        if (typeSubstitutor == null) {
            m6749E(29);
        }
        return m6752M0(functionDescriptor, list, typeSubstitutor, false, false, null);
    }

    /* JADX INFO: renamed from: M0 */
    public static List<ValueParameterDescriptor> m6752M0(FunctionDescriptor functionDescriptor, List<ValueParameterDescriptor> list, TypeSubstitutor typeSubstitutor, boolean z9, boolean z10, boolean[] zArr) {
        if (list == null) {
            m6749E(30);
        }
        if (typeSubstitutor == null) {
            m6749E(31);
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (ValueParameterDescriptor valueParameterDescriptor : list) {
            KotlinType2 type = valueParameterDescriptor.getType();
            Variance variance = Variance.IN_VARIANCE;
            KotlinType2 kotlinType2M2776p = typeSubstitutor.m2776p(type, variance);
            KotlinType2 kotlinType2Mo5815g0 = valueParameterDescriptor.mo5815g0();
            KotlinType2 kotlinType2M2776p2 = kotlinType2Mo5815g0 == null ? null : typeSubstitutor.m2776p(kotlinType2Mo5815g0, variance);
            if (kotlinType2M2776p == null) {
                return null;
            }
            if ((kotlinType2M2776p != valueParameterDescriptor.getType() || kotlinType2Mo5815g0 != kotlinType2M2776p2) && zArr != null) {
                zArr[0] = true;
            }
            arrayList.add(ValueParameterDescriptorImpl.m6683H0(functionDescriptor, z9 ? null : valueParameterDescriptor, valueParameterDescriptor.mo5814f(), valueParameterDescriptor.getAnnotations(), valueParameterDescriptor.getName(), kotlinType2M2776p, valueParameterDescriptor.mo5816q0(), valueParameterDescriptor.mo5812Y(), valueParameterDescriptor.mo5811V(), kotlinType2M2776p2, z10 ? valueParameterDescriptor.getSource() : SourceElement.f5097a, valueParameterDescriptor instanceof ValueParameterDescriptorImpl.b ? new b(((ValueParameterDescriptorImpl.b) valueParameterDescriptor).m6687K0()) : null));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a1 */
    private void m6753a1(FunctionDescriptor functionDescriptor) {
        this.f5772J = functionDescriptor;
    }

    @Override // p160R6.FunctionDescriptor
    /* JADX INFO: renamed from: A0 */
    public boolean mo5872A0() {
        return this.f5764B;
    }

    @Override // p160R6.CallableDescriptor
    /* JADX INFO: renamed from: C */
    public boolean mo3430C() {
        return this.f5767E;
    }

    @Override // p160R6.MemberDescriptor
    /* JADX INFO: renamed from: C0 */
    public boolean mo1786C0() {
        return this.f5788z;
    }

    @Override // p160R6.CallableMemberDescriptor
    /* JADX INFO: renamed from: H0 */
    public FunctionDescriptor mo3397t0(DeclarationDescriptor declarationDescriptor, Modality modality, DescriptorVisibility2 descriptorVisibility2, CallableMemberDescriptor.a aVar, boolean z9) {
        FunctionDescriptor functionDescriptorBuild = mo3396s().mo3411m(declarationDescriptor).mo3403e(modality).mo3401c(descriptorVisibility2).mo3416r(aVar).mo3410l(z9).build();
        if (functionDescriptorBuild == null) {
            m6749E(26);
        }
        return functionDescriptorBuild;
    }

    @Override // p160R6.MemberDescriptor
    /* JADX INFO: renamed from: I */
    public boolean mo1790I() {
        return this.f5787y;
    }

    /* JADX INFO: renamed from: I0 */
    public abstract FunctionDescriptorImpl mo1768I0(DeclarationDescriptor declarationDescriptor, FunctionDescriptor functionDescriptor, CallableMemberDescriptor.a aVar, Name2 name2, Annotations3 annotations3, SourceElement sourceElement);

    /* JADX INFO: renamed from: J0 */
    public FunctionDescriptor mo5244J0(c cVar) {
        ReceiverParameterDescriptorImpl receiverParameterDescriptorImpl;
        ReceiverParameterDescriptor receiverParameterDescriptor;
        KotlinType2 kotlinType2M2776p;
        if (cVar == null) {
            m6749E(25);
        }
        boolean[] zArr = new boolean[1];
        Annotations3 annotations3M6148a = cVar.f5810s != null ? Annotations4.m6148a(getAnnotations(), cVar.f5810s) : getAnnotations();
        DeclarationDescriptor declarationDescriptor = cVar.f5793b;
        FunctionDescriptor functionDescriptor = cVar.f5796e;
        FunctionDescriptorImpl functionDescriptorImplMo1768I0 = mo1768I0(declarationDescriptor, functionDescriptor, cVar.f5797f, cVar.f5803l, annotations3M6148a, m6754K0(cVar.f5806o, functionDescriptor));
        List<TypeParameterDescriptor> typeParameters = cVar.f5809r == null ? getTypeParameters() : cVar.f5809r;
        zArr[0] = zArr[0] | (!typeParameters.isEmpty());
        ArrayList arrayList = new ArrayList(typeParameters.size());
        TypeSubstitutor typeSubstitutorM2795c = DescriptorSubstitutor.m2795c(typeParameters, cVar.f5792a, functionDescriptorImplMo1768I0, arrayList, zArr);
        if (typeSubstitutorM2795c == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        if (!cVar.f5799h.isEmpty()) {
            int i9 = 0;
            for (ReceiverParameterDescriptor receiverParameterDescriptor2 : cVar.f5799h) {
                KotlinType2 kotlinType2M2776p2 = typeSubstitutorM2795c.m2776p(receiverParameterDescriptor2.getType(), Variance.IN_VARIANCE);
                if (kotlinType2M2776p2 == null) {
                    return null;
                }
                int i10 = i9 + 1;
                arrayList2.add(DescriptorFactory.m25276b(functionDescriptorImplMo1768I0, kotlinType2M2776p2, ((ImplicitReceiver) receiverParameterDescriptor2.getValue()).mo673a(), receiverParameterDescriptor2.getAnnotations(), i9));
                zArr[0] = zArr[0] | (kotlinType2M2776p2 != receiverParameterDescriptor2.getType());
                i9 = i10;
            }
        }
        ReceiverParameterDescriptor receiverParameterDescriptor3 = cVar.f5800i;
        if (receiverParameterDescriptor3 != null) {
            KotlinType2 kotlinType2M2776p3 = typeSubstitutorM2795c.m2776p(receiverParameterDescriptor3.getType(), Variance.IN_VARIANCE);
            if (kotlinType2M2776p3 == null) {
                return null;
            }
            ReceiverParameterDescriptorImpl receiverParameterDescriptorImpl2 = new ReceiverParameterDescriptorImpl(functionDescriptorImplMo1768I0, new ExtensionReceiver(functionDescriptorImplMo1768I0, kotlinType2M2776p3, cVar.f5800i.getValue()), cVar.f5800i.getAnnotations());
            zArr[0] = (kotlinType2M2776p3 != cVar.f5800i.getType()) | zArr[0];
            receiverParameterDescriptorImpl = receiverParameterDescriptorImpl2;
        } else {
            receiverParameterDescriptorImpl = null;
        }
        ReceiverParameterDescriptor receiverParameterDescriptor4 = cVar.f5801j;
        if (receiverParameterDescriptor4 != null) {
            ReceiverParameterDescriptor receiverParameterDescriptorMo1933c = receiverParameterDescriptor4.mo1933c(typeSubstitutorM2795c);
            if (receiverParameterDescriptorMo1933c == null) {
                return null;
            }
            zArr[0] = zArr[0] | (receiverParameterDescriptorMo1933c != cVar.f5801j);
            receiverParameterDescriptor = receiverParameterDescriptorMo1933c;
        } else {
            receiverParameterDescriptor = null;
        }
        List<ValueParameterDescriptor> listM6752M0 = m6752M0(functionDescriptorImplMo1768I0, cVar.f5798g, typeSubstitutorM2795c, cVar.f5807p, cVar.f5806o, zArr);
        if (listM6752M0 == null || (kotlinType2M2776p = typeSubstitutorM2795c.m2776p(cVar.f5802k, Variance.OUT_VARIANCE)) == null) {
            return null;
        }
        boolean z9 = zArr[0] | (kotlinType2M2776p != cVar.f5802k);
        zArr[0] = z9;
        if (!z9 && cVar.f5814w) {
            return this;
        }
        functionDescriptorImplMo1768I0.mo6655O0(receiverParameterDescriptorImpl, receiverParameterDescriptor, arrayList2, arrayList, listM6752M0, kotlinType2M2776p, cVar.f5794c, cVar.f5795d);
        functionDescriptorImplMo1768I0.m6768c1(this.f5782t);
        functionDescriptorImplMo1768I0.m6766Z0(this.f5783u);
        functionDescriptorImplMo1768I0.m6761U0(this.f5784v);
        functionDescriptorImplMo1768I0.m6767b1(this.f5785w);
        functionDescriptorImplMo1768I0.m6771f1(this.f5786x);
        functionDescriptorImplMo1768I0.m6770e1(this.f5765C);
        functionDescriptorImplMo1768I0.m6760T0(this.f5787y);
        functionDescriptorImplMo1768I0.m6759S0(this.f5788z);
        functionDescriptorImplMo1768I0.mo6762V0(this.f5766D);
        functionDescriptorImplMo1768I0.m6765Y0(cVar.f5808q);
        functionDescriptorImplMo1768I0.m6764X0(cVar.f5811t);
        functionDescriptorImplMo1768I0.mo6763W0(cVar.f5813v != null ? cVar.f5813v.booleanValue() : this.f5767E);
        if (!cVar.f5812u.isEmpty() || this.f5773K != null) {
            Map<CallableDescriptor.a<?>, Object> map = cVar.f5812u;
            Map<CallableDescriptor.a<?>, Object> map2 = this.f5773K;
            if (map2 != null) {
                for (Map.Entry<CallableDescriptor.a<?>, Object> entry : map2.entrySet()) {
                    if (!map.containsKey(entry.getKey())) {
                        map.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            if (map.size() == 1) {
                functionDescriptorImplMo1768I0.f5773K = Collections.singletonMap(map.keySet().iterator().next(), map.values().iterator().next());
            } else {
                functionDescriptorImplMo1768I0.f5773K = map;
            }
        }
        if (cVar.f5805n || mo5873a0() != null) {
            functionDescriptorImplMo1768I0.m6753a1((mo5873a0() != null ? mo5873a0() : this).mo1933c(typeSubstitutorM2795c));
        }
        if (cVar.f5804m && !mo3423a().mo3434e().isEmpty()) {
            if (cVar.f5792a.mo2509f()) {
                InterfaceC0107a<Collection<FunctionDescriptor>> interfaceC0107a = this.f5769G;
                if (interfaceC0107a != null) {
                    functionDescriptorImplMo1768I0.f5769G = interfaceC0107a;
                } else {
                    functionDescriptorImplMo1768I0.mo3398v0(mo3434e());
                }
            } else {
                functionDescriptorImplMo1768I0.f5769G = new a(typeSubstitutorM2795c);
            }
        }
        return functionDescriptorImplMo1768I0;
    }

    /* JADX INFO: renamed from: K0 */
    public final SourceElement m6754K0(boolean z9, FunctionDescriptor functionDescriptor) {
        SourceElement source;
        if (z9) {
            if (functionDescriptor == null) {
                functionDescriptor = mo3423a();
            }
            source = functionDescriptor.getSource();
        } else {
            source = SourceElement.f5097a;
        }
        if (source == null) {
            m6749E(27);
        }
        return source;
    }

    /* JADX INFO: renamed from: M */
    public boolean mo1769M() {
        return this.f5786x;
    }

    /* JADX INFO: renamed from: N */
    public <R, D> R mo3422N(DeclarationDescriptorVisitor<R, D> declarationDescriptorVisitor, D d9) {
        return declarationDescriptorVisitor.mo3795a(this, d9);
    }

    /* JADX INFO: renamed from: N0 */
    public boolean mo6755N0() {
        return this.f5766D;
    }

    /* JADX INFO: renamed from: O0 */
    public FunctionDescriptorImpl mo6655O0(ReceiverParameterDescriptor receiverParameterDescriptor, ReceiverParameterDescriptor receiverParameterDescriptor2, List<ReceiverParameterDescriptor> list, List<? extends TypeParameterDescriptor> list2, List<ValueParameterDescriptor> list3, KotlinType2 kotlinType2, Modality modality, DescriptorVisibility2 descriptorVisibility2) {
        if (list == null) {
            m6749E(5);
        }
        if (list2 == null) {
            m6749E(6);
        }
        if (list3 == null) {
            m6749E(7);
        }
        if (descriptorVisibility2 == null) {
            m6749E(8);
        }
        this.f5774l = _Collections.m21902Z0(list2);
        this.f5775m = _Collections.m21902Z0(list3);
        this.f5776n = kotlinType2;
        this.f5780r = modality;
        this.f5781s = descriptorVisibility2;
        this.f5778p = receiverParameterDescriptor;
        this.f5779q = receiverParameterDescriptor2;
        this.f5777o = list;
        for (int i9 = 0; i9 < list2.size(); i9++) {
            TypeParameterDescriptor typeParameterDescriptor = list2.get(i9);
            if (typeParameterDescriptor.mo5793f() != i9) {
                throw new IllegalStateException(typeParameterDescriptor + " index is " + typeParameterDescriptor.mo5793f() + " but position is " + i9);
            }
        }
        for (int i10 = 0; i10 < list3.size(); i10++) {
            ValueParameterDescriptor valueParameterDescriptor = list3.get(i10);
            if (valueParameterDescriptor.mo5814f() != i10) {
                throw new IllegalStateException(valueParameterDescriptor + "index is " + valueParameterDescriptor.mo5814f() + " but position is " + i10);
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: P0 */
    public c m6756P0(TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            m6749E(24);
        }
        return new c(this, typeSubstitutor.m2772j(), mo1806b(), mo1813k(), getVisibility(), mo3439j(), mo3437i(), mo3441m0(), mo3436h0(), getReturnType(), null);
    }

    /* JADX INFO: renamed from: Q0 */
    public final void m6757Q0() {
        InterfaceC0107a<Collection<FunctionDescriptor>> interfaceC0107a = this.f5769G;
        if (interfaceC0107a != null) {
            this.f5768F = interfaceC0107a.invoke();
            this.f5769G = null;
        }
    }

    /* JADX INFO: renamed from: R0 */
    public <V> void m6758R0(CallableDescriptor.a<V> aVar, Object obj) {
        if (this.f5773K == null) {
            this.f5773K = new LinkedHashMap();
        }
        this.f5773K.put(aVar, obj);
    }

    /* JADX INFO: renamed from: S0 */
    public void m6759S0(boolean z9) {
        this.f5788z = z9;
    }

    /* JADX INFO: renamed from: T0 */
    public void m6760T0(boolean z9) {
        this.f5787y = z9;
    }

    /* JADX INFO: renamed from: U0 */
    public void m6761U0(boolean z9) {
        this.f5784v = z9;
    }

    /* JADX INFO: renamed from: V0 */
    public void mo6762V0(boolean z9) {
        this.f5766D = z9;
    }

    /* JADX INFO: renamed from: W */
    public <V> V mo3394W(CallableDescriptor.a<V> aVar) {
        Map<CallableDescriptor.a<?>, Object> map = this.f5773K;
        if (map == null) {
            return null;
        }
        return (V) map.get(aVar);
    }

    /* JADX INFO: renamed from: W0 */
    public void mo6763W0(boolean z9) {
        this.f5767E = z9;
    }

    /* JADX INFO: renamed from: X0 */
    public final void m6764X0(boolean z9) {
        this.f5764B = z9;
    }

    /* JADX INFO: renamed from: Y0 */
    public final void m6765Y0(boolean z9) {
        this.f5763A = z9;
    }

    /* JADX INFO: renamed from: Z0 */
    public void m6766Z0(boolean z9) {
        this.f5783u = z9;
    }

    @Override // p160R6.FunctionDescriptor
    /* JADX INFO: renamed from: a0 */
    public FunctionDescriptor mo5873a0() {
        return this.f5772J;
    }

    @Override // p160R6.CallableDescriptor
    /* JADX INFO: renamed from: b0 */
    public ReceiverParameterDescriptor mo3433b0() {
        return this.f5779q;
    }

    /* JADX INFO: renamed from: b1 */
    public void m6767b1(boolean z9) {
        this.f5785w = z9;
    }

    /* JADX INFO: renamed from: c1 */
    public void m6768c1(boolean z9) {
        this.f5782t = z9;
    }

    /* JADX INFO: renamed from: d1 */
    public void m6769d1(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m6749E(11);
        }
        this.f5776n = kotlinType2;
    }

    /* JADX INFO: renamed from: e */
    public Collection<? extends FunctionDescriptor> mo3434e() {
        m6757Q0();
        Collection<? extends FunctionDescriptor> collectionEmptyList = this.f5768F;
        if (collectionEmptyList == null) {
            collectionEmptyList = Collections.emptyList();
        }
        if (collectionEmptyList == null) {
            m6749E(14);
        }
        return collectionEmptyList;
    }

    /* JADX INFO: renamed from: e1 */
    public void m6770e1(boolean z9) {
        this.f5765C = z9;
    }

    /* JADX INFO: renamed from: f1 */
    public void m6771f1(boolean z9) {
        this.f5786x = z9;
    }

    /* JADX INFO: renamed from: g1 */
    public void m6772g1(DescriptorVisibility2 descriptorVisibility2) {
        if (descriptorVisibility2 == null) {
            m6749E(10);
        }
        this.f5781s = descriptorVisibility2;
    }

    public KotlinType2 getReturnType() {
        return this.f5776n;
    }

    @Override // p160R6.CallableDescriptor
    public List<TypeParameterDescriptor> getTypeParameters() {
        List<TypeParameterDescriptor> list = this.f5774l;
        if (list != null) {
            return list;
        }
        throw new IllegalStateException("typeParameters == null for " + this);
    }

    @Override // p160R6.DeclarationDescriptorWithVisibility, p160R6.MemberDescriptor
    public DescriptorVisibility2 getVisibility() {
        DescriptorVisibility2 descriptorVisibility2 = this.f5781s;
        if (descriptorVisibility2 == null) {
            m6749E(16);
        }
        return descriptorVisibility2;
    }

    @Override // p160R6.CallableDescriptor
    /* JADX INFO: renamed from: h0 */
    public ReceiverParameterDescriptor mo3436h0() {
        return this.f5778p;
    }

    @Override // p160R6.CallableDescriptor
    /* JADX INFO: renamed from: i */
    public List<ValueParameterDescriptor> mo3437i() {
        List<ValueParameterDescriptor> list = this.f5775m;
        if (list == null) {
            m6749E(19);
        }
        return list;
    }

    public boolean isExternal() {
        return this.f5784v;
    }

    @Override // p160R6.FunctionDescriptor
    public boolean isInfix() {
        if (this.f5783u) {
            return true;
        }
        Iterator<? extends FunctionDescriptor> it = mo3423a().mo3434e().iterator();
        while (it.hasNext()) {
            if (it.next().isInfix()) {
                return true;
            }
        }
        return false;
    }

    public boolean isInline() {
        return this.f5785w;
    }

    @Override // p160R6.FunctionDescriptor
    public boolean isOperator() {
        if (this.f5782t) {
            return true;
        }
        Iterator<? extends FunctionDescriptor> it = mo3423a().mo3434e().iterator();
        while (it.hasNext()) {
            if (it.next().isOperator()) {
                return true;
            }
        }
        return false;
    }

    public boolean isSuspend() {
        return this.f5765C;
    }

    @Override // p160R6.CallableMemberDescriptor
    /* JADX INFO: renamed from: j */
    public CallableMemberDescriptor.a mo3439j() {
        CallableMemberDescriptor.a aVar = this.f5771I;
        if (aVar == null) {
            m6749E(21);
        }
        return aVar;
    }

    @Override // p160R6.MemberDescriptor
    /* JADX INFO: renamed from: k */
    public Modality mo1813k() {
        Modality modality = this.f5780r;
        if (modality == null) {
            m6749E(15);
        }
        return modality;
    }

    @Override // p160R6.CallableDescriptor
    /* JADX INFO: renamed from: m0 */
    public List<ReceiverParameterDescriptor> mo3441m0() {
        List<ReceiverParameterDescriptor> list = this.f5777o;
        if (list == null) {
            m6749E(13);
        }
        return list;
    }

    /* JADX INFO: renamed from: s */
    public FunctionDescriptor.a<? extends FunctionDescriptor> mo3396s() {
        c cVarM6756P0 = m6756P0(TypeSubstitutor.f2332b);
        if (cVarM6756P0 == null) {
            m6749E(23);
        }
        return cVarM6756P0;
    }

    @Override // p160R6.FunctionDescriptor
    /* JADX INFO: renamed from: u0 */
    public boolean mo5874u0() {
        return this.f5763A;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: v0 */
    public void mo3398v0(Collection<? extends CallableMemberDescriptor> collection) {
        if (collection == 0) {
            m6749E(17);
        }
        this.f5768F = collection;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (((FunctionDescriptor) it.next()).mo5872A0()) {
                this.f5764B = true;
                return;
            }
        }
    }

    @Override // p160R6.FunctionDescriptor, p160R6.Substitutable
    /* JADX INFO: renamed from: c */
    public FunctionDescriptor mo1933c(TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            m6749E(22);
        }
        return typeSubstitutor.m2773k() ? this : m6756P0(typeSubstitutor).mo3405g(mo3423a()).mo3406h().m6790J(true).build();
    }

    @Override // p187U6.DeclarationDescriptorNonRootImpl
    /* JADX INFO: renamed from: a */
    public FunctionDescriptor mo3423a() {
        FunctionDescriptor functionDescriptor = this.f5770H;
        FunctionDescriptor functionDescriptorMo3423a = functionDescriptor == this ? this : functionDescriptor.mo3423a();
        if (functionDescriptorMo3423a == null) {
            m6749E(20);
        }
        return functionDescriptorMo3423a;
    }
}
