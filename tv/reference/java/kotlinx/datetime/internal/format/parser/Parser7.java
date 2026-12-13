package kotlinx.datetime.internal.format.parser;

import ch.qos.logback.core.CoreConstants;
import java.util.List;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlinx.datetime.internal.format.parser.ParserStructure, reason: use source file name */
/* JADX INFO: compiled from: Parser.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u0002B-\u0012\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00000\u0004¢\u0006\u0002\u0010\u0007J\b\u0010\u000b\u001a\u00020\fH\u0016R\u001d\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00000\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001d\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\r"}, m19802d2 = {"Lkotlinx/datetime/internal/format/parser/ParserStructure;", "Output", "", "operations", "", "Lkotlinx/datetime/internal/format/parser/ParserOperation;", "followedBy", "(Ljava/util/List;Ljava/util/List;)V", "getFollowedBy", "()Ljava/util/List;", "getOperations", "toString", "", "kotlinx-datetime"}, m19803k = 1, m19804mv = {1, 9, 0}, m19806xi = 48)
public final class Parser7<Output> {
    private final List<Parser7<Output>> followedBy;
    private final List<ParserOperation<Output>> operations;

    /* JADX WARN: Multi-variable type inference failed */
    public Parser7(List<? extends ParserOperation<? super Output>> operations, List<? extends Parser7<? super Output>> followedBy) {
        Intrinsics.m19859f(operations, "operations");
        Intrinsics.m19859f(followedBy, "followedBy");
        this.operations = operations;
        this.followedBy = followedBy;
    }

    public final List<Parser7<Output>> getFollowedBy() {
        return this.followedBy;
    }

    public final List<ParserOperation<Output>> getOperations() {
        return this.operations;
    }

    public String toString() {
        return _Collections.m21932v0(this.operations, ", ", null, null, 0, null, null, 62, null) + CoreConstants.LEFT_PARENTHESIS_CHAR + _Collections.m21932v0(this.followedBy, ";", null, null, 0, null, null, 62, null) + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
