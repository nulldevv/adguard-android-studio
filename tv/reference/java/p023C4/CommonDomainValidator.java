package p023C4;

import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: C4.a, reason: use source file name */
/* JADX INFO: compiled from: CommonDomainValidator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m19802d2 = {"LC4/a;", "LC4/c;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface CommonDomainValidator extends DomainValidator {

    /* JADX INFO: renamed from: C4.a$a */
    /* JADX INFO: compiled from: CommonDomainValidator.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static String m634a(CommonDomainValidator commonDomainValidator, DomainValidator receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            return "^(?:\\*\\.|[\\p{L}\\p{N}](?:[\\p{L}\\p{N}-]{0,61}[\\p{L}\\p{N}])?\\.)*(?:xn--[\\p{L}\\p{N}-]{0,58}[\\p{L}\\p{N}]|[\\p{L}]{2,})$";
        }
    }
}
