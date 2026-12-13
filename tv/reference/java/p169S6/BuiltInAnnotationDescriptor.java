package p169S6;

import java.util.Map;
import p016B6.InterfaceC0107a;
import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p133O6.KotlinBuiltIns;
import p160R6.SourceElement;
import p376m6.Lazy5;
import p376m6.Lazy7;
import p376m6.LazyJVM;
import p417q7.FqName;
import p417q7.Name2;
import p477w7.AbstractC7384g;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: S6.j, reason: use source file name */
/* JADX INFO: compiled from: BuiltInAnnotationDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class BuiltInAnnotationDescriptor implements AnnotationDescriptor {

    /* JADX INFO: renamed from: a */
    public final KotlinBuiltIns f5345a;

    /* JADX INFO: renamed from: b */
    public final FqName f5346b;

    /* JADX INFO: renamed from: c */
    public final Map<Name2, AbstractC7384g<?>> f5347c;

    /* JADX INFO: renamed from: d */
    public final boolean f5348d;

    /* JADX INFO: renamed from: e */
    public final Lazy5 f5349e;

    /* JADX INFO: renamed from: S6.j$a */
    /* JADX INFO: compiled from: BuiltInAnnotationDescriptor.kt */
    public static final class a extends Lambda implements InterfaceC0107a<KotlinType4> {
        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType4 invoke() {
            return BuiltInAnnotationDescriptor.this.f5345a.m4932o(BuiltInAnnotationDescriptor.this.mo6137d()).mo1936r();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BuiltInAnnotationDescriptor(KotlinBuiltIns builtIns, FqName fqName, Map<Name2, ? extends AbstractC7384g<?>> allValueArguments, boolean z9) {
        Intrinsics.m19859f(builtIns, "builtIns");
        Intrinsics.m19859f(fqName, "fqName");
        Intrinsics.m19859f(allValueArguments, "allValueArguments");
        this.f5345a = builtIns;
        this.f5346b = fqName;
        this.f5347c = allValueArguments;
        this.f5348d = z9;
        this.f5349e = LazyJVM.m21606b(Lazy7.PUBLICATION, new a());
    }

    @Override // p169S6.AnnotationDescriptor
    /* JADX INFO: renamed from: a */
    public Map<Name2, AbstractC7384g<?>> mo6136a() {
        return this.f5347c;
    }

    @Override // p169S6.AnnotationDescriptor
    /* JADX INFO: renamed from: d */
    public FqName mo6137d() {
        return this.f5346b;
    }

    @Override // p169S6.AnnotationDescriptor
    public SourceElement getSource() {
        SourceElement NO_SOURCE = SourceElement.f5097a;
        Intrinsics.m19858e(NO_SOURCE, "NO_SOURCE");
        return NO_SOURCE;
    }

    @Override // p169S6.AnnotationDescriptor
    public KotlinType2 getType() {
        Object value = this.f5349e.getValue();
        Intrinsics.m19858e(value, "getValue(...)");
        return (KotlinType2) value;
    }

    public /* synthetic */ BuiltInAnnotationDescriptor(KotlinBuiltIns kotlinBuiltIns, FqName fqName, Map map, boolean z9, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(kotlinBuiltIns, fqName, map, (i9 & 8) != 0 ? false : z9);
    }
}
