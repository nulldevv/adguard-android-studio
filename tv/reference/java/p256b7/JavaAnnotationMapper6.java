package p256b7;

import java.util.Map;
import p016B6.InterfaceC0107a;
import p071H7.storage5;
import p071H7.storage7;
import p079I6.KProperty4;
import p133O6.StandardNames;
import p287d7.context6;
import p327h7.InterfaceC5524a;
import p327h7.annotationArguments;
import p327h7.annotationArguments3;
import p327h7.annotationArguments5;
import p376m6.Tuples3;
import p386n6.CollectionsJVM;
import p386n6.Maps2;
import p386n6.MapsJVM;
import p417q7.Name2;
import p477w7.AbstractC7384g;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.PropertyReference1Impl;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: b7.i, reason: use source file name */
/* JADX INFO: compiled from: JavaAnnotationMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaAnnotationMapper6 extends JavaAnnotationMapper {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ KProperty4<Object>[] f8336h = {Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(JavaAnnotationMapper6.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};

    /* JADX INFO: renamed from: g */
    public final storage5 f8337g;

    /* JADX INFO: renamed from: b7.i$a */
    /* JADX INFO: compiled from: JavaAnnotationMapper.kt */
    public static final class a extends Lambda implements InterfaceC0107a<Map<Name2, ? extends AbstractC7384g<? extends Object>>> {
        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final Map<Name2, ? extends AbstractC7384g<? extends Object>> invoke() {
            AbstractC7384g<?> abstractC7384gM10049c;
            annotationArguments annotationargumentsM10037b = JavaAnnotationMapper6.this.m10037b();
            if (annotationargumentsM10037b instanceof annotationArguments3) {
                abstractC7384gM10049c = JavaAnnotationMapper3.f8324a.m10049c(((annotationArguments3) JavaAnnotationMapper6.this.m10037b()).mo7738e());
            } else {
                abstractC7384gM10049c = annotationargumentsM10037b instanceof annotationArguments5 ? JavaAnnotationMapper3.f8324a.m10049c(CollectionsJVM.m22317e(JavaAnnotationMapper6.this.m10037b())) : null;
            }
            Map<Name2, ? extends AbstractC7384g<? extends Object>> mapM21983e = abstractC7384gM10049c != null ? MapsJVM.m21983e(Tuples3.m21624a(JavaAnnotationMapper2.f8319a.m10045d(), abstractC7384gM10049c)) : null;
            return mapM21983e == null ? Maps2.m21986h() : mapM21983e;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaAnnotationMapper6(InterfaceC5524a annotation, context6 c9) {
        super(c9, annotation, StandardNames.a.f4102H);
        Intrinsics.m19859f(annotation, "annotation");
        Intrinsics.m19859f(c9, "c");
        this.f8337g = c9.m14416e().mo2302a(new a());
    }

    @Override // p256b7.JavaAnnotationMapper, p169S6.AnnotationDescriptor
    /* JADX INFO: renamed from: a */
    public Map<Name2, AbstractC7384g<Object>> mo6136a() {
        return (Map) storage7.m2346a(this.f8337g, this, f8336h[0]);
    }
}
