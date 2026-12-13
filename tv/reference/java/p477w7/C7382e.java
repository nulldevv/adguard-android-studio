package p477w7;

import ch.qos.logback.classic.spi.CallerData;
import java.util.Arrays;
import p080I7.KotlinType4;
import p160R6.ModuleDescriptor;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: w7.e */
/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C7382e extends AbstractC7392o<Character> {
    public C7382e(char c9) {
        super(Character.valueOf(c9));
    }

    /* JADX INFO: renamed from: c */
    public final String m25649c(char c9) {
        if (c9 == '\b') {
            return "\\b";
        }
        if (c9 == '\t') {
            return "\\t";
        }
        if (c9 == '\n') {
            return "\\n";
        }
        if (c9 == '\f') {
            return "\\f";
        }
        if (c9 == '\r') {
            return "\\r";
        }
        return m25651e(c9) ? String.valueOf(c9) : CallerData.f8635NA;
    }

    @Override // p477w7.AbstractC7384g
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public KotlinType4 mo25646a(ModuleDescriptor module) {
        Intrinsics.m19859f(module, "module");
        KotlinType4 kotlinType4M4938u = module.mo3424n().m4938u();
        Intrinsics.m19858e(kotlinType4M4938u, "getCharType(...)");
        return kotlinType4M4938u;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m25651e(char c9) {
        byte type = (byte) Character.getType(c9);
        return (type == 0 || type == 13 || type == 14 || type == 15 || type == 16 || type == 18 || type == 19) ? false : true;
    }

    @Override // p477w7.AbstractC7384g
    public String toString() {
        String str = String.format("\\u%04X ('%s')", Arrays.copyOf(new Object[]{Integer.valueOf(mo25656b().charValue()), m25649c(mo25656b().charValue())}, 2));
        Intrinsics.m19858e(str, "format(...)");
        return str;
    }
}
