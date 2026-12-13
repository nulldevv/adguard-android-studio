package p256b7;

import java.util.Map;
import p016B6.InterfaceC0107a;
import p071H7.storage5;
import p071H7.storage7;
import p079I6.KProperty4;
import p133O6.StandardNames;
import p287d7.context6;
import p327h7.InterfaceC5524a;
import p376m6.Tuples3;
import p386n6.Maps2;
import p386n6.MapsJVM;
import p417q7.Name2;
import p477w7.AbstractC7384g;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.PropertyReference1Impl;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: b7.h, reason: use source file name */
/* JADX INFO: compiled from: JavaAnnotationMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaAnnotationMapper5 extends JavaAnnotationMapper {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ KProperty4<Object>[] f8333h = {Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(JavaAnnotationMapper5.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};

    /* JADX INFO: renamed from: g */
    public final storage5 f8334g;

    /* JADX INFO: renamed from: b7.h$a */
    /* JADX INFO: compiled from: JavaAnnotationMapper.kt */
    public static final class a extends Lambda implements InterfaceC0107a<Map<Name2, ? extends AbstractC7384g<?>>> {
        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final Map<Name2, ? extends AbstractC7384g<?>> invoke() {
            AbstractC7384g<?> abstractC7384gM10047a = JavaAnnotationMapper3.f8324a.m10047a(JavaAnnotationMapper5.this.m10037b());
            Map<Name2, ? extends AbstractC7384g<?>> mapM21983e = abstractC7384gM10047a != null ? MapsJVM.m21983e(Tuples3.m21624a(JavaAnnotationMapper2.f8319a.m10044c(), abstractC7384gM10047a)) : null;
            return mapM21983e == null ? Maps2.m21986h() : mapM21983e;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaAnnotationMapper5(InterfaceC5524a annotation, context6 c9) {
        super(c9, annotation, StandardNames.a.f4110L);
        Intrinsics.m19859f(annotation, "annotation");
        Intrinsics.m19859f(c9, "c");
        this.f8334g = c9.m14416e().mo2302a(new a());
    }

    @Override // p256b7.JavaAnnotationMapper, p169S6.AnnotationDescriptor
    /* JADX INFO: renamed from: a */
    public Map<Name2, AbstractC7384g<?>> mo6136a() {
        return (Map) storage7.m2346a(this.f8334g, this, f8333h[0]);
    }
}
