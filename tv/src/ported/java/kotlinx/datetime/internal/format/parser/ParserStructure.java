package kotlinx.datetime.internal.format.parser;

/** Parser.kt */
public final class ParserStructure {
    private final java.util.List followedBy;
    private final java.util.List operations;

    public ParserStructure(java.util.List operations, java.util.List followedBy) {
        kotlin.jvm.internal.p.f((Object) operations, "operations");
        kotlin.jvm.internal.p.f((Object) followedBy, "followedBy");
        this.operations = operations;
        this.followedBy = followedBy;
    }

    public final java.util.List getFollowedBy() {
        return this.followedBy;
    }

    public final java.util.List getOperations() {
        return this.operations;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        java.util.List list = this.operations;
        String text = n6.q.v0((Iterable) list, (CharSequence) ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (Object) null);
        stringBuilder.append(text);
        stringBuilder.append((char) 40);
        java.util.List list2 = this.followedBy;
        String text2 = n6.q.v0((Iterable) list2, (CharSequence) ";", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (Object) null);
        stringBuilder.append(text2);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
