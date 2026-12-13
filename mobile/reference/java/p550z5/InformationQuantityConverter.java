package p550z5;

import java.util.List;
import p334f7.Collections4;
import p540y5.ConvertSchema;
import p540y5.DataConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: z5.a, reason: use source file name */
/* JADX INFO: compiled from: InformationQuantityConverter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B#\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bB\t\b\u0016¢\u0006\u0004\b\u0007\u0010\t¨\u0006\n"}, m34209d2 = {"Lz5/a;", "Ly5/b;", "Lz5/c;", "", "Ly5/a;", "convertSchemas", "defaultDataUnit", "<init>", "(Ljava/util/List;Lz5/c;)V", "()V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class InformationQuantityConverter extends DataConverter<InformationQuantityUnit> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InformationQuantityConverter(List<? extends ConvertSchema<InformationQuantityUnit>> convertSchemas, InformationQuantityUnit defaultDataUnit) {
        super(convertSchemas, defaultDataUnit);
        Intrinsics3.m34267g(convertSchemas, "convertSchemas");
        Intrinsics3.m34267g(defaultDataUnit, "defaultDataUnit");
    }

    public InformationQuantityConverter() {
        this(Collections4.m28627p(InformationQuantitySchema.g.f42371b, InformationQuantitySchema.c.f42367b, InformationQuantitySchema.d.f42368b, InformationQuantitySchema.b.f42366b, InformationQuantitySchema.f.f42370b, InformationQuantitySchema.e.f42369b, InformationQuantitySchema.a.f42365b), InformationQuantityUnit.Bytes);
    }
}
