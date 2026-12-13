package p080I7;

import ch.qos.logback.classic.spi.CallerData;
import java.io.IOException;
import java.util.Iterator;
import p116M7.InterfaceC1001j;
import p116M7.InterfaceC1002k;
import p169S6.AnnotationDescriptor;
import p197V7.StringBuilder2;
import p386n6._Collections;
import p447t7.DescriptorRenderer2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.O, reason: use source file name */
/* JADX INFO: compiled from: KotlinType.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class KotlinType4 extends KotlinType5 implements InterfaceC1001j, InterfaceC1002k {
    public KotlinType4() {
        super(null);
    }

    /* JADX INFO: renamed from: Q0 */
    public abstract KotlinType4 mo2554Q0(boolean z9);

    /* JADX INFO: renamed from: R0 */
    public abstract KotlinType4 mo2555R0(TypeAttributes2 typeAttributes2);

    public String toString() throws IOException {
        StringBuilder sb = new StringBuilder();
        Iterator<AnnotationDescriptor> it = getAnnotations().iterator();
        while (it.hasNext()) {
            StringBuilder2.m7116i(sb, "[", DescriptorRenderer2.m24801s(DescriptorRenderer2.f20823j, it.next(), null, 2, null), "] ");
        }
        sb.append(mo2485J0());
        if (!mo2483H0().isEmpty()) {
            _Collections.m21929s0(mo2483H0(), sb, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : "<", (124 & 8) == 0 ? ">" : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null);
        }
        if (mo2486K0()) {
            sb.append(CallerData.f8635NA);
        }
        String string = sb.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }
}
