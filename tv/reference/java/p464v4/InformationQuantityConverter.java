package p464v4;

import java.util.List;
import p386n6.Collections5;
import p454u4.ConvertSchema;
import p454u4.DataConverter;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: v4.a, reason: use source file name */
/* JADX INFO: compiled from: InformationQuantityConverter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B#\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bB\t\b\u0016¢\u0006\u0004\b\u0007\u0010\t¨\u0006\n"}, m19802d2 = {"Lv4/a;", "Lu4/b;", "Lv4/c;", "", "Lu4/a;", "convertSchemas", "defaultDataUnit", "<init>", "(Ljava/util/List;Lv4/c;)V", "()V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class InformationQuantityConverter extends DataConverter<InformationQuantityUnit> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InformationQuantityConverter(List<? extends ConvertSchema<InformationQuantityUnit>> convertSchemas, InformationQuantityUnit defaultDataUnit) {
        super(convertSchemas, defaultDataUnit);
        Intrinsics.m19859f(convertSchemas, "convertSchemas");
        Intrinsics.m19859f(defaultDataUnit, "defaultDataUnit");
    }

    public InformationQuantityConverter() {
        this(Collections5.m22328p(InformationQuantitySchema.g.f21094b, InformationQuantitySchema.c.f21090b, InformationQuantitySchema.d.f21091b, InformationQuantitySchema.b.f21089b, InformationQuantitySchema.f.f21093b, InformationQuantitySchema.e.f21092b, InformationQuantitySchema.a.f21088b), InformationQuantityUnit.Bytes);
    }
}
