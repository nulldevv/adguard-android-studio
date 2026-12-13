package p106K5;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: K5.c, reason: use source file name */
/* JADX INFO: compiled from: StringBuilderBase.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0007J\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0015\u001a\u00060\u0012j\u0002`\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014¨\u0006\u0016"}, m34209d2 = {"LK5/c;", "", "", "initialString", "<init>", "(Ljava/lang/String;)V", "c", "()Ljava/lang/String;", "toString", "", DateTokenConverter.CONVERTER_KEY, "()Z", "value", "Le7/E;", "a", "(Ljava/lang/Object;)V", "b", "()V", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "Ljava/lang/StringBuilder;", "builder", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class StringBuilderBase {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final StringBuilder builder;

    /* JADX WARN: Multi-variable type inference failed */
    public StringBuilderBase() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: a */
    public final void m7201a(Object value) {
        Intrinsics3.m34267g(value, "value");
        this.builder.append(value.toString());
    }

    /* JADX INFO: renamed from: b */
    public final void m7202b() {
        StringBuilder sb = this.builder;
        sb.append('\n');
        Intrinsics3.m34266f(sb, "append(...)");
    }

    /* JADX INFO: renamed from: c */
    public String m7203c() {
        String string = this.builder.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m7204d() {
        return this.builder.length() > 0;
    }

    public String toString() {
        String string = this.builder.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    public StringBuilderBase(String initialString) {
        Intrinsics3.m34267g(initialString, "initialString");
        StringBuilder sb = new StringBuilder();
        this.builder = sb;
        if (initialString.length() > 0) {
            sb.append(initialString);
        }
    }

    public /* synthetic */ StringBuilderBase(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str);
    }
}
