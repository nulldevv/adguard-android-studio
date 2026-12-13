package p434o8;

import ch.qos.logback.classic.spi.CallerData;
import java.util.Arrays;
import p009A8.KotlinType4;
import p098J7.ModuleDescriptor;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o8.e */
/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C9872e extends AbstractC9882o<Character> {
    public C9872e(char c10) {
        super(Character.valueOf(c10));
    }

    /* JADX INFO: renamed from: c */
    public final String m36792c(char c10) {
        if (c10 == '\b') {
            return "\\b";
        }
        if (c10 == '\t') {
            return "\\t";
        }
        if (c10 == '\n') {
            return "\\n";
        }
        if (c10 == '\f') {
            return "\\f";
        }
        if (c10 == '\r') {
            return "\\r";
        }
        return m36794e(c10) ? String.valueOf(c10) : CallerData.f14938NA;
    }

    @Override // p434o8.AbstractC9874g
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public KotlinType4 mo36789a(ModuleDescriptor module) {
        Intrinsics3.m34267g(module, "module");
        KotlinType4 kotlinType4M3997u = module.mo1431o().m3997u();
        Intrinsics3.m34266f(kotlinType4M3997u, "getCharType(...)");
        return kotlinType4M3997u;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m36794e(char c10) {
        byte type = (byte) Character.getType(c10);
        return (type == 0 || type == 13 || type == 14 || type == 15 || type == 16 || type == 18 || type == 19) ? false : true;
    }

    @Override // p434o8.AbstractC9874g
    public String toString() {
        String str = String.format("\\u%04X ('%s')", Arrays.copyOf(new Object[]{Integer.valueOf(mo36799b().charValue()), m36792c(mo36799b().charValue())}, 2));
        Intrinsics3.m34266f(str, "format(...)");
        return str;
    }
}
