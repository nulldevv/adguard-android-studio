package p006A5;

import java.util.List;
import p334f7.Collections4;
import p540y5.ConvertSchema;
import p540y5.DataConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A5.b, reason: use source file name */
/* JADX INFO: compiled from: HindiNumberDegreeConverter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B#\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bB\t\b\u0016¢\u0006\u0004\b\u0007\u0010\t¨\u0006\n"}, m34209d2 = {"LA5/b;", "Ly5/b;", "LA5/e;", "", "Ly5/a;", "convertSchemas", "defaultDataUnit", "<init>", "(Ljava/util/List;LA5/e;)V", "()V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class HindiNumberDegreeConverter extends DataConverter<NumberDegreeUnit> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HindiNumberDegreeConverter(List<? extends ConvertSchema<NumberDegreeUnit>> convertSchemas, NumberDegreeUnit defaultDataUnit) {
        super(convertSchemas, defaultDataUnit);
        Intrinsics3.m34267g(convertSchemas, "convertSchemas");
        Intrinsics3.m34267g(defaultDataUnit, "defaultDataUnit");
    }

    public HindiNumberDegreeConverter() {
        this(Collections4.m28627p(NumberDegreeSchema.l.f241b, NumberDegreeSchema.k.f240b, NumberDegreeSchema.e.f234b, NumberDegreeSchema.i.f238b, NumberDegreeSchema.h.f237b, NumberDegreeSchema.b.f231b), NumberDegreeUnit.Units);
    }
}
