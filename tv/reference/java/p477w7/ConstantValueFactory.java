package p477w7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p133O6.PrimitiveType;
import p160R6.ModuleDescriptor;
import p386n6._Arrays;
import p386n6._Collections;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: w7.h, reason: use source file name */
/* JADX INFO: compiled from: ConstantValueFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ConstantValueFactory {

    /* JADX INFO: renamed from: a */
    public static final ConstantValueFactory f21294a = new ConstantValueFactory();

    /* JADX INFO: renamed from: w7.h$a */
    /* JADX INFO: compiled from: ConstantValueFactory.kt */
    public static final class a extends Lambda implements Function1<ModuleDescriptor, KotlinType2> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ PrimitiveType f21295e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(PrimitiveType primitiveType) {
            super(1);
            this.f21295e = primitiveType;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType2 invoke(ModuleDescriptor it) {
            Intrinsics.m19859f(it, "it");
            KotlinType4 kotlinType4M4913O = it.mo3424n().m4913O(this.f21295e);
            Intrinsics.m19858e(kotlinType4M4913O, "getPrimitiveArrayKotlinType(...)");
            return kotlinType4M4913O;
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ AbstractC7384g m25657d(ConstantValueFactory constantValueFactory, Object obj, ModuleDescriptor moduleDescriptor, int i9, Object obj2) {
        if ((i9 & 2) != 0) {
            moduleDescriptor = null;
        }
        return constantValueFactory.m25660c(obj, moduleDescriptor);
    }

    /* JADX INFO: renamed from: a */
    public final C7379b m25658a(List<? extends AbstractC7384g<?>> value, KotlinType2 type) {
        Intrinsics.m19859f(value, "value");
        Intrinsics.m19859f(type, "type");
        return new C7400w(value, type);
    }

    /* JADX INFO: renamed from: b */
    public final C7379b m25659b(List<?> list, ModuleDescriptor moduleDescriptor, PrimitiveType primitiveType) {
        List listM21902Z0 = _Collections.m21902Z0(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = listM21902Z0.iterator();
        while (it.hasNext()) {
            AbstractC7384g abstractC7384gM25657d = m25657d(this, it.next(), null, 2, null);
            if (abstractC7384gM25657d != null) {
                arrayList.add(abstractC7384gM25657d);
            }
        }
        if (moduleDescriptor == null) {
            return new C7379b(arrayList, new a(primitiveType));
        }
        KotlinType4 kotlinType4M4913O = moduleDescriptor.mo3424n().m4913O(primitiveType);
        Intrinsics.m19858e(kotlinType4M4913O, "getPrimitiveArrayKotlinType(...)");
        return new C7400w(arrayList, kotlinType4M4913O);
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC7384g<?> m25660c(Object obj, ModuleDescriptor moduleDescriptor) {
        if (obj instanceof Byte) {
            return new C7381d(((Number) obj).byteValue());
        }
        if (obj instanceof Short) {
            return new C7398u(((Number) obj).shortValue());
        }
        if (obj instanceof Integer) {
            return new C7390m(((Number) obj).intValue());
        }
        if (obj instanceof Long) {
            return new C7395r(((Number) obj).longValue());
        }
        if (obj instanceof Character) {
            return new C7382e(((Character) obj).charValue());
        }
        if (obj instanceof Float) {
            return new C7389l(((Number) obj).floatValue());
        }
        if (obj instanceof Double) {
            return new C7386i(((Number) obj).doubleValue());
        }
        if (obj instanceof Boolean) {
            return new C7380c(((Boolean) obj).booleanValue());
        }
        if (obj instanceof String) {
            return new C7399v((String) obj);
        }
        if (obj instanceof byte[]) {
            return m25659b(_Arrays.m22208o0((byte[]) obj), moduleDescriptor, PrimitiveType.BYTE);
        }
        if (obj instanceof short[]) {
            return m25659b(_Arrays.m22215v0((short[]) obj), moduleDescriptor, PrimitiveType.SHORT);
        }
        if (obj instanceof int[]) {
            return m25659b(_Arrays.m22212s0((int[]) obj), moduleDescriptor, PrimitiveType.INT);
        }
        if (obj instanceof long[]) {
            return m25659b(_Arrays.m22213t0((long[]) obj), moduleDescriptor, PrimitiveType.LONG);
        }
        if (obj instanceof char[]) {
            return m25659b(_Arrays.m22209p0((char[]) obj), moduleDescriptor, PrimitiveType.CHAR);
        }
        if (obj instanceof float[]) {
            return m25659b(_Arrays.m22211r0((float[]) obj), moduleDescriptor, PrimitiveType.FLOAT);
        }
        if (obj instanceof double[]) {
            return m25659b(_Arrays.m22210q0((double[]) obj), moduleDescriptor, PrimitiveType.DOUBLE);
        }
        if (obj instanceof boolean[]) {
            return m25659b(_Arrays.m22216w0((boolean[]) obj), moduleDescriptor, PrimitiveType.BOOLEAN);
        }
        if (obj == null) {
            return new C7396s();
        }
        return null;
    }
}
