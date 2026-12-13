package p108K7;

import java.util.Map;
import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p068G7.KotlinBuiltIns;
import p098J7.SourceElement;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p368i8.FqName;
import p368i8.Name2;
import p434o8.AbstractC9874g;
import p488t7.InterfaceC10177a;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: K7.j, reason: use source file name */
/* JADX INFO: compiled from: BuiltInAnnotationDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class BuiltInAnnotationDescriptor implements AnnotationDescriptor {

    /* JADX INFO: renamed from: a */
    public final KotlinBuiltIns f6136a;

    /* JADX INFO: renamed from: b */
    public final FqName f6137b;

    /* JADX INFO: renamed from: c */
    public final Map<Name2, AbstractC9874g<?>> f6138c;

    /* JADX INFO: renamed from: d */
    public final boolean f6139d;

    /* JADX INFO: renamed from: e */
    public final Lazy5 f6140e;

    /* JADX INFO: renamed from: K7.j$a */
    /* JADX INFO: compiled from: BuiltInAnnotationDescriptor.kt */
    public static final class a extends Lambda implements InterfaceC10177a<KotlinType4> {
        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType4 invoke() {
            return BuiltInAnnotationDescriptor.this.f6136a.m3991o(BuiltInAnnotationDescriptor.this.mo7209d()).mo6912r();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BuiltInAnnotationDescriptor(KotlinBuiltIns builtIns, FqName fqName, Map<Name2, ? extends AbstractC9874g<?>> allValueArguments, boolean z9) {
        Intrinsics3.m34267g(builtIns, "builtIns");
        Intrinsics3.m34267g(fqName, "fqName");
        Intrinsics3.m34267g(allValueArguments, "allValueArguments");
        this.f6136a = builtIns;
        this.f6137b = fqName;
        this.f6138c = allValueArguments;
        this.f6139d = z9;
        this.f6140e = LazyJVM.m27661a(Lazy7.PUBLICATION, new a());
    }

    @Override // p108K7.AnnotationDescriptor
    /* JADX INFO: renamed from: a */
    public Map<Name2, AbstractC9874g<?>> mo7208a() {
        return this.f6138c;
    }

    @Override // p108K7.AnnotationDescriptor
    /* JADX INFO: renamed from: d */
    public FqName mo7209d() {
        return this.f6137b;
    }

    @Override // p108K7.AnnotationDescriptor
    public SourceElement getSource() {
        SourceElement NO_SOURCE = SourceElement.f5860a;
        Intrinsics3.m34266f(NO_SOURCE, "NO_SOURCE");
        return NO_SOURCE;
    }

    @Override // p108K7.AnnotationDescriptor
    public KotlinType2 getType() {
        Object value = this.f6140e.getValue();
        Intrinsics3.m34266f(value, "getValue(...)");
        return (KotlinType2) value;
    }

    public /* synthetic */ BuiltInAnnotationDescriptor(KotlinBuiltIns kotlinBuiltIns, FqName fqName, Map map, boolean z9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(kotlinBuiltIns, fqName, map, (i10 & 8) != 0 ? false : z9);
    }
}
