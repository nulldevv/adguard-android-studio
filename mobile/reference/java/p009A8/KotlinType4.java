package p009A8;

import ch.qos.logback.classic.spi.CallerData;
import java.io.IOException;
import java.util.Iterator;
import p049E8.InterfaceC0512j;
import p049E8.InterfaceC0513k;
import p108K7.AnnotationDescriptor;
import p139N8.StringBuilder2;
import p334f7._Collections;
import p401l8.DescriptorRenderer2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.O, reason: use source file name */
/* JADX INFO: compiled from: KotlinType.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class KotlinType4 extends KotlinType5 implements InterfaceC0512j, InterfaceC0513k {
    public KotlinType4() {
        super(null);
    }

    /* JADX INFO: renamed from: Q0 */
    public abstract KotlinType4 mo324Q0(boolean z9);

    /* JADX INFO: renamed from: R0 */
    public abstract KotlinType4 mo325R0(TypeAttributes2 typeAttributes2);

    public String toString() throws IOException {
        StringBuilder sb = new StringBuilder();
        Iterator<AnnotationDescriptor> it = getAnnotations().iterator();
        while (it.hasNext()) {
            StringBuilder2.m8970i(sb, "[", DescriptorRenderer2.m34402s(DescriptorRenderer2.f37029j, it.next(), null, 2, null), "] ");
        }
        sb.append(mo253J0());
        if (!mo251H0().isEmpty()) {
            _Collections.m28220r0(mo251H0(), sb, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : "<", (124 & 8) == 0 ? ">" : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null);
        }
        if (mo254K0()) {
            sb.append(CallerData.f14938NA);
        }
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }
}
