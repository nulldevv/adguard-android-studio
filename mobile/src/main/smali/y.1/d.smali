.class public final Ly/d;
.super Ljava/lang/Object;
.source "DnsFilteringManagerImpl.kt"

# interfaces
.implements Ly/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ly/d$b;,
        Ly/d$c;,
        Ly/d$d;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00ae\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008$\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0012\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0019\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u001b\n\u0002\u0018\u0002\n\u0002\u0008\u001b\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0013\n\u0002\u0018\u0002\n\u0002\u00082\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0018\u0000 \u00df\u00022\u00020\u0001:\u0006\u00e0\u0002\u00d1\u0001\u00d3\u0001Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002\u00a2\u0006\u0004\u0008!\u0010\"J%\u0010(\u001a\u00020 2\u000c\u0010%\u001a\u0008\u0012\u0004\u0012\u00020$0#2\u0006\u0010\'\u001a\u00020&H\u0002\u00a2\u0006\u0004\u0008(\u0010)J\u001f\u0010,\u001a\u00020+2\u0006\u0010*\u001a\u00020$2\u0006\u0010\'\u001a\u00020&H\u0002\u00a2\u0006\u0004\u0008,\u0010-J\u0015\u0010/\u001a\u0008\u0012\u0004\u0012\u00020.0#H\u0002\u00a2\u0006\u0004\u0008/\u00100J\u000f\u00101\u001a\u00020$H\u0002\u00a2\u0006\u0004\u00081\u00102J\u0017\u00104\u001a\u00020+2\u0006\u00103\u001a\u00020+H\u0002\u00a2\u0006\u0004\u00084\u00105J\u000f\u00107\u001a\u000206H\u0002\u00a2\u0006\u0004\u00087\u00108J\u000f\u00109\u001a\u000206H\u0002\u00a2\u0006\u0004\u00089\u00108J\u0015\u0010;\u001a\u0008\u0012\u0004\u0012\u00020:0#H\u0002\u00a2\u0006\u0004\u0008;\u00100J\u001f\u0010?\u001a\u00020+2\u0006\u0010<\u001a\u00020$2\u0006\u0010>\u001a\u00020=H\u0002\u00a2\u0006\u0004\u0008?\u0010@J/\u0010D\u001a\u00020+2\u0008\u0010A\u001a\u0004\u0018\u00010&2\u0014\u0010C\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010&\u0012\u0004\u0012\u0002060BH\u0002\u00a2\u0006\u0004\u0008D\u0010EJK\u0010G\u001a\u00020+2\u000c\u0010A\u001a\u0008\u0012\u0004\u0012\u00020$0#2\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020+0B2\u0018\u0010C\u001a\u0014\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020$0#\u0012\u0004\u0012\u0002060BH\u0002\u00a2\u0006\u0004\u0008G\u0010HJ?\u0010I\u001a\u00020+2\u0006\u0010A\u001a\u00020$2\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020+0B2\u0012\u0010C\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u0002060BH\u0002\u00a2\u0006\u0004\u0008I\u0010JJ\u0017\u0010L\u001a\u0002062\u0006\u0010K\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008L\u0010MJ\u0017\u0010N\u001a\u0002062\u0006\u0010K\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008N\u0010MJ\u0017\u0010O\u001a\u0002062\u0006\u0010K\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008O\u0010MJ\u0017\u0010P\u001a\u0002062\u0006\u0010K\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008P\u0010MJ\u000f\u0010Q\u001a\u00020+H\u0016\u00a2\u0006\u0004\u0008Q\u0010RJ\u000f\u0010S\u001a\u00020+H\u0016\u00a2\u0006\u0004\u0008S\u0010RJ\u000f\u0010T\u001a\u00020+H\u0016\u00a2\u0006\u0004\u0008T\u0010RJ+\u0010W\u001a\u0002062\u000c\u0010U\u001a\u0008\u0012\u0004\u0012\u00020$0#2\u000c\u0010V\u001a\u0008\u0012\u0004\u0012\u00020$0#H\u0016\u00a2\u0006\u0004\u0008W\u0010XJ\u0019\u0010Y\u001a\u0002062\u0008\u0010A\u001a\u0004\u0018\u00010&H\u0016\u00a2\u0006\u0004\u0008Y\u0010ZJ\u0019\u0010[\u001a\u0002062\u0008\u0010A\u001a\u0004\u0018\u00010&H\u0016\u00a2\u0006\u0004\u0008[\u0010ZJ\u0019\u0010\\\u001a\u0002062\u0008\u0010A\u001a\u0004\u0018\u00010&H\u0016\u00a2\u0006\u0004\u0008\\\u0010ZJ\u0019\u0010]\u001a\u00020+2\u0008\u0010A\u001a\u0004\u0018\u00010&H\u0016\u00a2\u0006\u0004\u0008]\u0010^J\u0019\u0010_\u001a\u00020+2\u0008\u0010A\u001a\u0004\u0018\u00010&H\u0016\u00a2\u0006\u0004\u0008_\u0010^J\u0019\u0010`\u001a\u00020+2\u0008\u0010A\u001a\u0004\u0018\u00010&H\u0016\u00a2\u0006\u0004\u0008`\u0010^J\u001d\u0010a\u001a\u00020+2\u000c\u0010A\u001a\u0008\u0012\u0004\u0012\u00020$0#H\u0016\u00a2\u0006\u0004\u0008a\u0010bJ\u001d\u0010c\u001a\u00020+2\u000c\u0010A\u001a\u0008\u0012\u0004\u0012\u00020$0#H\u0016\u00a2\u0006\u0004\u0008c\u0010bJ\u0017\u0010d\u001a\u00020+2\u0006\u0010A\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008d\u0010eJ\u0017\u0010f\u001a\u00020+2\u0006\u0010A\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008f\u0010eJ\u001f\u0010k\u001a\u0002062\u0006\u0010h\u001a\u00020g2\u0006\u0010j\u001a\u00020iH\u0016\u00a2\u0006\u0004\u0008k\u0010lJ\u001f\u0010o\u001a\u0002062\u0006\u0010m\u001a\u00020:2\u0006\u0010n\u001a\u00020+H\u0016\u00a2\u0006\u0004\u0008o\u0010pJ\u0019\u0010q\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016\u00a2\u0006\u0004\u0008q\u0010rJ\u0017\u0010t\u001a\u0002062\u0006\u0010s\u001a\u00020gH\u0016\u00a2\u0006\u0004\u0008t\u0010uJ\u001f\u0010w\u001a\u0002062\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010v\u001a\u00020gH\u0016\u00a2\u0006\u0004\u0008w\u0010xJ\u0017\u0010z\u001a\u00020y2\u0006\u0010m\u001a\u00020:H\u0016\u00a2\u0006\u0004\u0008z\u0010{J\u0019\u0010~\u001a\u0004\u0018\u00010:2\u0006\u0010}\u001a\u00020|H\u0016\u00a2\u0006\u0004\u0008~\u0010\u007fJ-\u0010\u0081\u0001\u001a\u0004\u0018\u00010:2\u0006\u0010m\u001a\u00020:2\u0006\u0010v\u001a\u00020g2\u0007\u0010\u0080\u0001\u001a\u00020$H\u0016\u00a2\u0006\u0006\u0008\u0081\u0001\u0010\u0082\u0001J\u0011\u0010\u0083\u0001\u001a\u000206H\u0016\u00a2\u0006\u0005\u0008\u0083\u0001\u00108J\u0011\u0010\u0084\u0001\u001a\u000206H\u0016\u00a2\u0006\u0005\u0008\u0084\u0001\u00108J\u0011\u0010\u0085\u0001\u001a\u000206H\u0016\u00a2\u0006\u0005\u0008\u0085\u0001\u00108J\u0011\u0010\u0086\u0001\u001a\u000206H\u0016\u00a2\u0006\u0005\u0008\u0086\u0001\u00108J\u001c\u0010\u0089\u0001\u001a\u00020+2\u0008\u0010\u0088\u0001\u001a\u00030\u0087\u0001H\u0016\u00a2\u0006\u0006\u0008\u0089\u0001\u0010\u008a\u0001J\u001a\u0010\u008b\u0001\u001a\u00020+2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016\u00a2\u0006\u0006\u0008\u008b\u0001\u0010\u008c\u0001J\u001a\u0010\u008e\u0001\u001a\u0002062\u0007\u0010\u008d\u0001\u001a\u00020$H\u0016\u00a2\u0006\u0005\u0008\u008e\u0001\u0010MJ\u001d\u0010\u008f\u0001\u001a\u0004\u0018\u00010|2\u0007\u0010\u008d\u0001\u001a\u00020$H\u0016\u00a2\u0006\u0006\u0008\u008f\u0001\u0010\u0090\u0001J\u001c\u0010\u0091\u0001\u001a\u0004\u0018\u00010g2\u0006\u0010s\u001a\u00020gH\u0016\u00a2\u0006\u0006\u0008\u0091\u0001\u0010\u0092\u0001J*\u0010\u0095\u0001\u001a\u0008\u0012\u0004\u0012\u00020$0#2\u0007\u0010\u0093\u0001\u001a\u00020+2\u0007\u0010\u0094\u0001\u001a\u00020+H\u0016\u00a2\u0006\u0006\u0008\u0095\u0001\u0010\u0096\u0001J0\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u009a\u00012\u0007\u0010\u0097\u0001\u001a\u00020+2\u0007\u0010\u0098\u0001\u001a\u00020+2\u0007\u0010\u0099\u0001\u001a\u00020+H\u0016\u00a2\u0006\u0006\u0008\u009b\u0001\u0010\u009c\u0001J\u001c\u0010\u009d\u0001\u001a\u0004\u0018\u00010:2\u0006\u0010s\u001a\u00020gH\u0016\u00a2\u0006\u0006\u0008\u009d\u0001\u0010\u009e\u0001J\u001d\u0010\u00a0\u0001\u001a\u0005\u0018\u00010\u009f\u00012\u0006\u0010s\u001a\u00020gH\u0016\u00a2\u0006\u0006\u0008\u00a0\u0001\u0010\u00a1\u0001J\u001d\u0010\u00a2\u0001\u001a\u0005\u0018\u00010\u009f\u00012\u0006\u0010\u001f\u001a\u00020\u001eH\u0016\u00a2\u0006\u0006\u0008\u00a2\u0001\u0010\u00a3\u0001J\u001c\u0010\u00a4\u0001\u001a\u0004\u0018\u00010\u001e2\u0006\u0010s\u001a\u00020gH\u0016\u00a2\u0006\u0006\u0008\u00a4\u0001\u0010\u00a5\u0001J\"\u0010\u00a8\u0001\u001a\t\u0012\u0005\u0012\u00030\u00a7\u00010#2\u0007\u0010\u00a6\u0001\u001a\u00020gH\u0016\u00a2\u0006\u0006\u0008\u00a8\u0001\u0010\u00a9\u0001J\u0011\u0010\u00aa\u0001\u001a\u000206H\u0016\u00a2\u0006\u0005\u0008\u00aa\u0001\u00108J\u0011\u0010\u00ab\u0001\u001a\u000206H\u0016\u00a2\u0006\u0005\u0008\u00ab\u0001\u00108J\u0011\u0010\u00ac\u0001\u001a\u000206H\u0016\u00a2\u0006\u0005\u0008\u00ac\u0001\u00108J\u0011\u0010\u00ad\u0001\u001a\u000206H\u0016\u00a2\u0006\u0005\u0008\u00ad\u0001\u00108J\u0011\u0010\u00ae\u0001\u001a\u000206H\u0016\u00a2\u0006\u0005\u0008\u00ae\u0001\u00108J\u0011\u0010\u00af\u0001\u001a\u000206H\u0016\u00a2\u0006\u0005\u0008\u00af\u0001\u00108J\u0011\u0010\u00b0\u0001\u001a\u000206H\u0016\u00a2\u0006\u0005\u0008\u00b0\u0001\u00108J\u0011\u0010\u00b1\u0001\u001a\u000206H\u0016\u00a2\u0006\u0005\u0008\u00b1\u0001\u00108J\u0011\u0010\u00b2\u0001\u001a\u000206H\u0016\u00a2\u0006\u0005\u0008\u00b2\u0001\u00108J\u0011\u0010\u00b3\u0001\u001a\u000206H\u0016\u00a2\u0006\u0005\u0008\u00b3\u0001\u00108J\u0011\u0010\u00b4\u0001\u001a\u000206H\u0016\u00a2\u0006\u0005\u0008\u00b4\u0001\u00108J\u0011\u0010\u00b5\u0001\u001a\u000206H\u0016\u00a2\u0006\u0005\u0008\u00b5\u0001\u00108J\u0011\u0010\u00b6\u0001\u001a\u000206H\u0016\u00a2\u0006\u0005\u0008\u00b6\u0001\u00108J\u0011\u0010\u00b7\u0001\u001a\u000206H\u0016\u00a2\u0006\u0005\u0008\u00b7\u0001\u00108J\u0011\u0010\u00b8\u0001\u001a\u000206H\u0016\u00a2\u0006\u0005\u0008\u00b8\u0001\u00108J\u0011\u0010\u00b9\u0001\u001a\u000206H\u0016\u00a2\u0006\u0005\u0008\u00b9\u0001\u00108J\u0011\u0010\u00ba\u0001\u001a\u000206H\u0016\u00a2\u0006\u0005\u0008\u00ba\u0001\u00108J\u0011\u0010\u00bb\u0001\u001a\u000206H\u0016\u00a2\u0006\u0005\u0008\u00bb\u0001\u00108J\u0011\u0010\u00bc\u0001\u001a\u000206H\u0016\u00a2\u0006\u0005\u0008\u00bc\u0001\u00108J\u0011\u0010\u00bd\u0001\u001a\u000206H\u0016\u00a2\u0006\u0005\u0008\u00bd\u0001\u00108J\u0011\u0010\u00be\u0001\u001a\u000206H\u0016\u00a2\u0006\u0005\u0008\u00be\u0001\u00108J\u0011\u0010\u00bf\u0001\u001a\u000206H\u0016\u00a2\u0006\u0005\u0008\u00bf\u0001\u00108J\u0011\u0010\u00c0\u0001\u001a\u000206H\u0016\u00a2\u0006\u0005\u0008\u00c0\u0001\u00108J\u0013\u0010\u00c2\u0001\u001a\u00030\u00c1\u0001H\u0016\u00a2\u0006\u0006\u0008\u00c2\u0001\u0010\u00c3\u0001J\u001c\u0010\u00c5\u0001\u001a\u0002062\u0008\u0010\u00c4\u0001\u001a\u00030\u00c1\u0001H\u0016\u00a2\u0006\u0006\u0008\u00c5\u0001\u0010\u00c6\u0001J\u001c\u0010\u00c9\u0001\u001a\u0002062\u0008\u0010\u00c8\u0001\u001a\u00030\u00c7\u0001H\u0016\u00a2\u0006\u0006\u0008\u00c9\u0001\u0010\u00ca\u0001J\u001c\u0010\u00cc\u0001\u001a\u0002062\u0008\u0010\u00c8\u0001\u001a\u00030\u00cb\u0001H\u0016\u00a2\u0006\u0006\u0008\u00cc\u0001\u0010\u00cd\u0001J\u0013\u0010\u00cf\u0001\u001a\u00030\u00ce\u0001H\u0016\u00a2\u0006\u0006\u0008\u00cf\u0001\u0010\u00d0\u0001R\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00d1\u0001\u0010\u00d2\u0001R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00d3\u0001\u0010\u00d4\u0001R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00d5\u0001\u0010\u00d6\u0001R\u0016\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00d7\u0001\u0010\u00d8\u0001R\u0016\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00d9\u0001\u0010\u00da\u0001R\u0016\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00db\u0001\u0010\u00dc\u0001R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00dd\u0001\u0010\u00de\u0001R\u0016\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00df\u0001\u0010\u00e0\u0001R\u0016\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00e1\u0001\u0010\u00e2\u0001R\u0016\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00e3\u0001\u0010\u00e4\u0001R\u0015\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008S\u0010\u00e5\u0001R\u0016\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00e6\u0001\u0010\u00e7\u0001R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00e8\u0001\u0010\u00e9\u0001R\u001c\u0010\u00ed\u0001\u001a\u00070\u00ea\u0001R\u00020\u00008\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00eb\u0001\u0010\u00ec\u0001R4\u0010\u00f1\u0001\u001a\u0008\u0012\u0004\u0012\u00020$0#2\u000c\u0010A\u001a\u0008\u0012\u0004\u0012\u00020$0#8V@RX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00ee\u0001\u00100\"\u0006\u0008\u00ef\u0001\u0010\u00f0\u0001R4\u0010\u00f3\u0001\u001a\u0008\u0012\u0004\u0012\u00020$0#2\u000c\u0010A\u001a\u0008\u0012\u0004\u0012\u00020$0#8V@RX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00d1\u0001\u00100\"\u0006\u0008\u00f2\u0001\u0010\u00f0\u0001R\u001a\u0010\u00f6\u0001\u001a\u0005\u0018\u00010\u009f\u00018VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00f4\u0001\u0010\u00f5\u0001R(\u0010\u00fa\u0001\u001a\u00020+2\u0006\u0010A\u001a\u00020+8V@VX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00f7\u0001\u0010R\"\u0006\u0008\u00f8\u0001\u0010\u00f9\u0001R(\u0010\u00fd\u0001\u001a\u00020+2\u0006\u0010A\u001a\u00020+8V@VX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00fb\u0001\u0010R\"\u0006\u0008\u00fc\u0001\u0010\u00f9\u0001R-\u0010\u0082\u0002\u001a\u0004\u0018\u00010\u001e2\u0008\u0010A\u001a\u0004\u0018\u00010\u001e8V@VX\u0096\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00fe\u0001\u0010\u00ff\u0001\"\u0006\u0008\u0080\u0002\u0010\u0081\u0002R4\u0010\u0085\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u001e0#2\u000c\u0010A\u001a\u0008\u0012\u0004\u0012\u00020\u001e0#8V@VX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u0083\u0002\u00100\"\u0006\u0008\u0084\u0002\u0010\u00f0\u0001R+\u0010\u008b\u0002\u001a\u00030\u0086\u00022\u0007\u0010A\u001a\u00030\u0086\u00028V@VX\u0096\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u0087\u0002\u0010\u0088\u0002\"\u0006\u0008\u0089\u0002\u0010\u008a\u0002R4\u0010\u008e\u0002\u001a\u0008\u0012\u0004\u0012\u00020$0#2\u000c\u0010A\u001a\u0008\u0012\u0004\u0012\u00020$0#8V@VX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u008c\u0002\u00100\"\u0006\u0008\u008d\u0002\u0010\u00f0\u0001R+\u0010\u0094\u0002\u001a\u00030\u008f\u00022\u0007\u0010A\u001a\u00030\u008f\u00028V@VX\u0096\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u0090\u0002\u0010\u0091\u0002\"\u0006\u0008\u0092\u0002\u0010\u0093\u0002R4\u0010\u0097\u0002\u001a\u0008\u0012\u0004\u0012\u00020$0#2\u000c\u0010A\u001a\u0008\u0012\u0004\u0012\u00020$0#8V@VX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u0095\u0002\u00100\"\u0006\u0008\u0096\u0002\u0010\u00f0\u0001R4\u0010\u009a\u0002\u001a\u0008\u0012\u0004\u0012\u00020$0#2\u000c\u0010A\u001a\u0008\u0012\u0004\u0012\u00020$0#8V@VX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u0098\u0002\u00100\"\u0006\u0008\u0099\u0002\u0010\u00f0\u0001R(\u0010\u009d\u0002\u001a\u00020+2\u0006\u0010A\u001a\u00020+8V@VX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u009b\u0002\u0010R\"\u0006\u0008\u009c\u0002\u0010\u00f9\u0001R(\u0010\u00a0\u0002\u001a\u00020+2\u0006\u0010A\u001a\u00020+8V@VX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u009e\u0002\u0010R\"\u0006\u0008\u009f\u0002\u0010\u00f9\u0001R\u0016\u0010\u00a2\u0002\u001a\u00020+8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00a1\u0002\u0010RR+\u0010\u00a8\u0002\u001a\u00030\u00a3\u00022\u0007\u0010A\u001a\u00030\u00a3\u00028V@VX\u0096\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00a4\u0002\u0010\u00a5\u0002\"\u0006\u0008\u00a6\u0002\u0010\u00a7\u0002R+\u0010\u00ab\u0002\u001a\u00030\u00a3\u00022\u0007\u0010A\u001a\u00030\u00a3\u00028V@VX\u0096\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00a9\u0002\u0010\u00a5\u0002\"\u0006\u0008\u00aa\u0002\u0010\u00a7\u0002R\u0017\u0010\u00ae\u0002\u001a\u00020&8VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00ac\u0002\u0010\u00ad\u0002R\u001c\u0010\u00b0\u0002\u001a\u0008\u0012\u0004\u0012\u00020:0#8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00af\u0002\u00100R(\u0010\u00b2\u0002\u001a\u00020+2\u0006\u0010A\u001a\u00020+8V@VX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00d3\u0001\u0010R\"\u0006\u0008\u00b1\u0002\u0010\u00f9\u0001R\u001d\u0010\u00b4\u0002\u001a\t\u0012\u0005\u0012\u00030\u009f\u00010#8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00b3\u0002\u00100R\u0017\u0010\u00b6\u0002\u001a\u00020&8VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00b5\u0002\u0010\u00ad\u0002R\'\u0010\u00b9\u0002\u001a\u00020$2\u0006\u0010A\u001a\u00020$8V@VX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u00b7\u0002\u00102\"\u0005\u0008\u00b8\u0002\u0010MR\'\u0010\u00bc\u0002\u001a\u00020$2\u0006\u0010A\u001a\u00020$8V@VX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u00ba\u0002\u00102\"\u0005\u0008\u00bb\u0002\u0010MR(\u0010\u00bf\u0002\u001a\u00020+2\u0006\u0010A\u001a\u00020+8V@VX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00bd\u0002\u0010R\"\u0006\u0008\u00be\u0002\u0010\u00f9\u0001R(\u0010\u00c2\u0002\u001a\u00020+2\u0006\u0010A\u001a\u00020+8V@VX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00c0\u0002\u0010R\"\u0006\u0008\u00c1\u0002\u0010\u00f9\u0001R(\u0010\u00c5\u0002\u001a\u00020+2\u0006\u0010A\u001a\u00020+8V@VX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00c3\u0002\u0010R\"\u0006\u0008\u00c4\u0002\u0010\u00f9\u0001R(\u0010\u00c8\u0002\u001a\u00020+2\u0006\u0010A\u001a\u00020+8V@VX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00c6\u0002\u0010R\"\u0006\u0008\u00c7\u0002\u0010\u00f9\u0001R(\u0010\u00cb\u0002\u001a\u00020+2\u0006\u0010A\u001a\u00020+8V@VX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00c9\u0002\u0010R\"\u0006\u0008\u00ca\u0002\u0010\u00f9\u0001R\u0017\u0010\u00cd\u0002\u001a\u00020&8VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00cc\u0002\u0010\u00ad\u0002R4\u0010\u00d0\u0002\u001a\u0008\u0012\u0004\u0012\u00020$0#2\u000c\u0010A\u001a\u0008\u0012\u0004\u0012\u00020$0#8V@VX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00ce\u0002\u00100\"\u0006\u0008\u00cf\u0002\u0010\u00f0\u0001R\u001c\u0010\u00d2\u0002\u001a\u0008\u0012\u0004\u0012\u00020$0#8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00d1\u0002\u00100R(\u0010\u00d5\u0002\u001a\u00020+2\u0006\u0010A\u001a\u00020+8V@VX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00d3\u0002\u0010R\"\u0006\u0008\u00d4\u0002\u0010\u00f9\u0001R+\u0010\u00db\u0002\u001a\u00030\u00d6\u00022\u0007\u0010A\u001a\u00030\u00d6\u00028V@VX\u0096\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00d7\u0002\u0010\u00d8\u0002\"\u0006\u0008\u00d9\u0002\u0010\u00da\u0002R(\u0010\u00de\u0002\u001a\u00020+2\u0006\u0010A\u001a\u00020+8V@VX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00dc\u0002\u0010R\"\u0006\u0008\u00dd\u0002\u0010\u00f9\u0001\u00a8\u0006\u00e1\u0002"
    }
    d2 = {
        "Ly/d;",
        "Ly/c;",
        "Landroid/content/Context;",
        "context",
        "LE1/l;",
        "dnsSettingsStorage",
        "LE1/i;",
        "dnsFiltersStorage",
        "LH3/f;",
        "dnsServersStorage",
        "Lm/b;",
        "automationManager",
        "LF5/f;",
        "localization",
        "Lm3/e;",
        "bus",
        "LH3/d;",
        "dnsServersManager",
        "LE/d;",
        "flmCrud",
        "LE/f;",
        "flmUpdate",
        "Lw3/b;",
        "routingProvider",
        "LH3/g;",
        "dnsValidator",
        "Lm3/N;",
        "threading",
        "<init>",
        "(Landroid/content/Context;LE1/l;LE1/i;LH3/f;Lm/b;LF5/f;Lm3/e;LH3/d;LE/d;LE/f;Lw3/b;LH3/g;Lm3/N;)V",
        "LI3/b;",
        "server",
        "Ly/h;",
        "Pb",
        "(LI3/b;)Ly/h;",
        "",
        "",
        "upstreams",
        "",
        "timeout",
        "Qb",
        "(Ljava/util/List;J)Ly/h;",
        "upstream",
        "",
        "wb",
        "(Ljava/lang/String;J)Z",
        "Lcom/adguard/dnslibs/proxy/FilterParams;",
        "yb",
        "()Ljava/util/List;",
        "Ab",
        "()Ljava/lang/String;",
        "enable",
        "fa",
        "(Z)Z",
        "Le7/E;",
        "Db",
        "()V",
        "Bb",
        "Lo1/b;",
        "T9",
        "dnsServer",
        "Ly/c$c;",
        "strategy",
        "xb",
        "(Ljava/lang/String;Ly/c$c;)Z",
        "value",
        "Lkotlin/Function1;",
        "write",
        "Cb",
        "(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)Z",
        "isValid",
        "Ob",
        "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Z",
        "o7",
        "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Z",
        "rule",
        "h0",
        "(Ljava/lang/String;)V",
        "g3",
        "j1",
        "E1",
        "D0",
        "()Z",
        "m",
        "C0",
        "rules",
        "disabledRules",
        "b1",
        "(Ljava/util/List;Ljava/util/List;)V",
        "Nb",
        "(Ljava/lang/Long;)V",
        "Lb",
        "Fb",
        "H9",
        "(Ljava/lang/Long;)Z",
        "za",
        "R4",
        "r9",
        "(Ljava/util/List;)Z",
        "D4",
        "K7",
        "(Ljava/lang/String;)Z",
        "ia",
        "",
        "providerId",
        "LI3/c;",
        "serverType",
        "T8",
        "(ILI3/c;)V",
        "filterWithMeta",
        "enabled",
        "Q7",
        "(Lo1/b;Z)V",
        "r8",
        "(LI3/b;)LI3/b;",
        "id",
        "n8",
        "(I)V",
        "position",
        "J6",
        "(LI3/b;I)V",
        "LD/c;",
        "w5",
        "(Lo1/b;)LD/c;",
        "Ly/b;",
        "filterInfo",
        "o9",
        "(Ly/b;)Lo1/b;",
        "filterBody",
        "r6",
        "(Lo1/b;ILjava/lang/String;)Lo1/b;",
        "f7",
        "M3",
        "g5",
        "wa",
        "Lp1/a;",
        "filter",
        "S7",
        "(Lp1/a;)Z",
        "ob",
        "(LI3/b;)Z",
        "url",
        "o3",
        "ib",
        "(Ljava/lang/String;)Ly/b;",
        "t0",
        "(I)Ljava/lang/Integer;",
        "skipVpnInterfaces",
        "useFallbackDns",
        "ca",
        "(ZZ)Ljava/util/List;",
        "ipv6FilteringEnabled",
        "httpsFilteringEnabled",
        "http3FilteringEnabled",
        "Ly/c$e;",
        "mb",
        "(ZZZ)Ly/c$e;",
        "L3",
        "(I)Lo1/b;",
        "LI3/a;",
        "q4",
        "(I)LI3/a;",
        "P9",
        "(LI3/b;)LI3/a;",
        "R3",
        "(I)LI3/b;",
        "serverId",
        "LI3/d;",
        "P5",
        "(I)Ljava/util/List;",
        "s4",
        "o6",
        "L4",
        "o4",
        "C6",
        "a6",
        "Ca",
        "ka",
        "h8",
        "X3",
        "E5",
        "A7",
        "j4",
        "S3",
        "Q8",
        "C8",
        "ab",
        "n4",
        "d6",
        "g8",
        "I5",
        "K8",
        "z9",
        "LT/c;",
        "zb",
        "()LT/c;",
        "params",
        "C7",
        "(LT/c;)V",
        "Ly/f;",
        "dnsSettings",
        "J9",
        "(Ly/f;)V",
        "Ly/g;",
        "oa",
        "(Ly/g;)V",
        "Ly/c$d;",
        "G1",
        "()Ly/c$d;",
        "c",
        "Landroid/content/Context;",
        "d",
        "LE1/l;",
        "e",
        "LE1/i;",
        "f",
        "LH3/f;",
        "g",
        "Lm/b;",
        "h",
        "LF5/f;",
        "i",
        "Lm3/e;",
        "j",
        "LH3/d;",
        "k",
        "LE/d;",
        "l",
        "LE/f;",
        "Lw3/b;",
        "n",
        "LH3/g;",
        "o",
        "Lm3/N;",
        "Ly/d$d;",
        "p",
        "Ly/d$d;",
        "dnsFilteringAutomatableModuleAssistant",
        "a",
        "Eb",
        "(Ljava/util/List;)V",
        "allUserRules",
        "Kb",
        "disabledUserRules",
        "e4",
        "()LI3/a;",
        "systemProvider",
        "d2",
        "L6",
        "(Z)V",
        "dnsModuleEnabled",
        "i3",
        "m5",
        "dnsFilteringEnabled",
        "D7",
        "()LI3/b;",
        "Z9",
        "(LI3/b;)V",
        "selectedServer",
        "N1",
        "Jb",
        "customServers",
        "Lcom/adguard/android/storage/DnsFallbackUpstreamsType;",
        "X1",
        "()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;",
        "F3",
        "(Lcom/adguard/android/storage/DnsFallbackUpstreamsType;)V",
        "fallbackUpstreamsType",
        "J0",
        "Mb",
        "fallbackUpstreams",
        "Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;",
        "A0",
        "()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;",
        "i1",
        "(Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;)V",
        "bootstrapUpstreamsType",
        "L",
        "Gb",
        "bootstrapUpstreams",
        "P",
        "W0",
        "fallbackDomains",
        "x2",
        "b5",
        "detectSearchDomains",
        "R",
        "N3",
        "useSystemDnsResolverForAutomaticDns",
        "C5",
        "systemResolverUsedForAutomaticDns",
        "Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;",
        "J1",
        "()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;",
        "e1",
        "(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V",
        "adBlockRulesBlockingMode",
        "m3",
        "n0",
        "hostsRulesBlockingMode",
        "t",
        "()J",
        "requestTimeout",
        "V5",
        "filtersWithMeta",
        "j2",
        "userFiltersEnabled",
        "u3",
        "providers",
        "f1",
        "blockedResponseTtlSecs",
        "W",
        "Hb",
        "customBlockingIpv4",
        "B",
        "Ib",
        "customBlockingIpv6",
        "r0",
        "O9",
        "blockEch",
        "U",
        "Oa",
        "tryHttp3ForDoH",
        "r1",
        "g6",
        "enableServfailOnUpstreamsFailure",
        "G",
        "v5",
        "enableFallbackForNonFallbackDomains",
        "M2",
        "n5",
        "enableUpstreamsValidation",
        "W1",
        "dnsCacheSize",
        "i2",
        "U2",
        "outboundProxyUpstreams",
        "l4",
        "defaultOutboundProxyUpstreams",
        "L2",
        "tb",
        "filterSecureDnsEnabled",
        "Lcom/adguard/android/storage/FilterSecureDnsType;",
        "B1",
        "()Lcom/adguard/android/storage/FilterSecureDnsType;",
        "v",
        "(Lcom/adguard/android/storage/FilterSecureDnsType;)V",
        "filterSecureDnsType",
        "E3",
        "X7",
        "postQuantumCryptographyEnabled",
        "q",
        "b",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final q:Ly/d$b;

.field public static final r:LC3/n;


# instance fields
.field public final c:Landroid/content/Context;

.field public final d:LE1/l;

.field public final e:LE1/i;

.field public final f:LH3/f;

.field public final g:Lm/b;

.field public final h:LF5/f;

.field public final i:Lm3/e;

.field public final j:LH3/d;

.field public final k:LE/d;

.field public final l:LE/f;

.field public final m:Lw3/b;

.field public final n:LH3/g;

.field public final o:Lm3/N;

.field public final p:Ly/d$d;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ly/d$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Ly/d$b;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ly/d;->q:Ly/d$b;

    .line 8
    .line 9
    sget-object v0, LC3/q;->a:LC3/q;

    .line 10
    .line 11
    const-class v1, Ly/d;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Ly/d;->r:LC3/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LE1/l;LE1/i;LH3/f;Lm/b;LF5/f;Lm3/e;LH3/d;LE/d;LE/f;Lw3/b;LH3/g;Lm3/N;)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dnsSettingsStorage"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dnsFiltersStorage"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dnsServersStorage"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "automationManager"

    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "localization"

    invoke-static {p6, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bus"

    invoke-static {p7, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dnsServersManager"

    invoke-static {p8, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "flmCrud"

    invoke-static {p9, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "flmUpdate"

    invoke-static {p10, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "routingProvider"

    invoke-static {p11, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dnsValidator"

    invoke-static {p12, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "threading"

    invoke-static {p13, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Ly/d;->c:Landroid/content/Context;

    .line 3
    iput-object p2, p0, Ly/d;->d:LE1/l;

    .line 4
    iput-object p3, p0, Ly/d;->e:LE1/i;

    .line 5
    iput-object p4, p0, Ly/d;->f:LH3/f;

    .line 6
    iput-object p5, p0, Ly/d;->g:Lm/b;

    .line 7
    iput-object p6, p0, Ly/d;->h:LF5/f;

    .line 8
    iput-object p7, p0, Ly/d;->i:Lm3/e;

    .line 9
    iput-object p8, p0, Ly/d;->j:LH3/d;

    .line 10
    iput-object p9, p0, Ly/d;->k:LE/d;

    .line 11
    iput-object p10, p0, Ly/d;->l:LE/f;

    .line 12
    iput-object p11, p0, Ly/d;->m:Lw3/b;

    .line 13
    iput-object p12, p0, Ly/d;->n:LH3/g;

    .line 14
    iput-object p13, p0, Ly/d;->o:Lm3/N;

    .line 15
    new-instance p1, Ly/d$d;

    invoke-direct {p1, p0}, Ly/d$d;-><init>(Ly/d;)V

    iput-object p1, p0, Ly/d;->p:Ly/d$d;

    .line 16
    invoke-interface {p13}, Lm3/N;->getBackground()Lm3/P;

    move-result-object p1

    new-instance p2, Ly/d$a;

    invoke-direct {p2, p0}, Ly/d$a;-><init>(Ly/d;)V

    invoke-interface {p1, p2}, Lm3/P;->d(Lt7/a;)V

    return-void
.end method

.method public static final synthetic A5(Ly/d;)LE/f;
    .locals 0

    .line 1
    iget-object p0, p0, Ly/d;->l:LE/f;

    .line 2
    .line 3
    return-object p0
.end method

.method private final Ab()Ljava/lang/String;
    .locals 11

    .line 1
    invoke-virtual {p0}, Ly/d;->a()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Ly/d;->c()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v1}, Lf7/q;->d1(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {v0, v1}, Lf7/q;->D0(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    const/16 v9, 0x3e

    .line 18
    .line 19
    const/4 v10, 0x0

    .line 20
    const-string v3, "\n"

    .line 21
    .line 22
    const/4 v4, 0x0

    .line 23
    const/4 v5, 0x0

    .line 24
    const/4 v6, 0x0

    .line 25
    const/4 v7, 0x0

    .line 26
    const/4 v8, 0x0

    .line 27
    invoke-static/range {v2 .. v10}, Lf7/q;->u0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    return-object v0
.end method

.method public static final synthetic D(Ly/d;Ljava/lang/String;J)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Ly/d;->wb(Ljava/lang/String;J)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private Eb(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ly/d;->e:LE1/i;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LE1/i;->f(Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static final synthetic K1(Ly/d;)Lm3/e;
    .locals 0

    .line 1
    iget-object p0, p0, Ly/d;->i:Lm3/e;

    .line 2
    .line 3
    return-object p0
.end method

.method private Kb(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ly/d;->e:LE1/i;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LE1/i;->g(Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static final synthetic N6(Ly/d;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Ly/d;->Bb()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic O2(Ly/d;)Ly/d$d;
    .locals 0

    .line 1
    iget-object p0, p0, Ly/d;->p:Ly/d$d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic R0(Ly/d;Ljava/lang/String;Ly/c$c;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Ly/d;->xb(Ljava/lang/String;Ly/c$c;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic S2(Ly/d;)LH3/g;
    .locals 0

    .line 1
    iget-object p0, p0, Ly/d;->n:LH3/g;

    .line 2
    .line 3
    return-object p0
.end method

.method private final T9()Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lo1/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ly/d;->k:LE/d;

    .line 2
    .line 3
    invoke-virtual {v0}, LE/d;->j()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    move-object v3, v2

    .line 27
    check-cast v3, Lcom/adguard/flm/protobuf/StoredFilterMetadata;

    .line 28
    .line 29
    invoke-virtual {v3}, Lcom/adguard/flm/protobuf/StoredFilterMetadata;->getId()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    const/high16 v4, -0x80000000

    .line 34
    .line 35
    if-eq v3, v4, :cond_0

    .line 36
    .line 37
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    invoke-static {v1}, LE/e;->f(Ljava/util/List;)Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    return-object v0
.end method

.method public static final synthetic U0(Ly/d;)Lm/b;
    .locals 0

    .line 1
    iget-object p0, p0, Ly/d;->g:Lm/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic c2()Ly/d$b;
    .locals 1

    .line 1
    sget-object v0, Ly/d;->q:Ly/d$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic e2(Ly/d;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Ly/d;->c:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic s6()LC3/n;
    .locals 1

    .line 1
    sget-object v0, Ly/d;->r:LC3/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic z(Ly/d;Z)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ly/d;->fa(Z)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method


# virtual methods
.method public A0()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;
    .locals 1

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/l;->A0()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Ly/d$c;->a:Ly/d$c;

    .line 10
    .line 11
    invoke-virtual {v0}, Ly/d$c;->f()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public A7()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/l;->H3(Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public B()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/l;->B()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Ly/d$c;->a:Ly/d$c;

    .line 10
    .line 11
    invoke-virtual {v0}, Ly/d$c;->h()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "<get-CUSTOM_BLOCKING_IPV6>(...)"

    .line 16
    .line 17
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-object v0
.end method

.method public B1()Lcom/adguard/android/storage/FilterSecureDnsType;
    .locals 1

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/l;->B1()Lcom/adguard/android/storage/FilterSecureDnsType;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Ly/d$c;->a:Ly/d$c;

    .line 10
    .line 11
    invoke-virtual {v0}, Ly/d$c;->s()Lcom/adguard/android/storage/FilterSecureDnsType;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public final Bb()V
    .locals 3

    .line 1
    iget-object v0, p0, Ly/d;->i:Lm3/e;

    .line 2
    .line 3
    new-instance v1, Le4/b;

    .line 4
    .line 5
    sget-object v2, Lz1/p;->DnsFiltersMeta:Lz1/p;

    .line 6
    .line 7
    invoke-direct {v1, v2}, Le4/b;-><init>(Le4/c;)V

    .line 8
    .line 9
    .line 10
    const-class v2, Le4/b;

    .line 11
    .line 12
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-interface {v0, v2, v1}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public declared-synchronized C0()Z
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Ly/d;->c()Ljava/util/List;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-virtual {p0}, Ly/d;->a()Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    if-ne v0, v1, :cond_0

    .line 19
    .line 20
    monitor-exit p0

    .line 21
    const/4 v0, 0x0

    .line 22
    return v0

    .line 23
    :cond_0
    :try_start_1
    invoke-virtual {p0}, Ly/d;->a()Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-direct {p0, v0}, Ly/d;->Kb(Ljava/util/List;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
    .line 29
    .line 30
    monitor-exit p0

    .line 31
    const/4 v0, 0x1

    .line 32
    return v0

    .line 33
    :catchall_0
    move-exception v0

    .line 34
    monitor-exit p0

    .line 35
    throw v0
.end method

.method public C5()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Ly/d;->R()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Lk3/a;->a:Lk3/a;

    .line 8
    .line 9
    invoke-virtual {v0}, Lk3/a;->e()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Ly/d;->m:Lw3/b;

    .line 16
    .line 17
    invoke-interface {v0}, Lw3/b;->s0()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v0, 0x0

    .line 26
    :goto_0
    return v0
.end method

.method public C6()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/l;->W0(Ljava/util/List;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public C7(LT/c;)V
    .locals 12

    .line 1
    const-string v0, "params"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LT/c;->p()Ljava/lang/Boolean;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-virtual {p0}, Ly/d;->d2()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eq v1, v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0, v0}, Ly/d;->L6(Z)V

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-virtual {p1}, LT/c;->o()Ljava/lang/Boolean;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    invoke-virtual {p0}, Ly/d;->i3()Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eq v1, v0, :cond_1

    .line 40
    .line 41
    invoke-virtual {p0, v0}, Ly/d;->m5(Z)V

    .line 42
    .line 43
    .line 44
    :cond_1
    invoke-virtual {p1}, LT/c;->F()Ljava/lang/Integer;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    iget-object v1, p0, Ly/d;->f:LH3/f;

    .line 55
    .line 56
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-interface {v1, v0}, LH3/f;->v3(Ljava/lang/Integer;)V

    .line 61
    .line 62
    .line 63
    :cond_2
    invoke-virtual {p1}, LT/c;->F()Ljava/lang/Integer;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    if-nez v0, :cond_3

    .line 68
    .line 69
    invoke-virtual {p1}, LT/c;->E()LC5/b;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    if-eqz v0, :cond_3

    .line 74
    .line 75
    invoke-virtual {p0}, Ly/d;->D7()LI3/b;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-virtual {v0}, LC5/b;->a()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    if-nez v1, :cond_3

    .line 88
    .line 89
    invoke-virtual {v0}, LC5/b;->a()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    check-cast v0, LI3/b;

    .line 94
    .line 95
    invoke-virtual {p0, v0}, Ly/d;->Z9(LI3/b;)V

    .line 96
    .line 97
    .line 98
    :cond_3
    invoke-virtual {p1}, LT/c;->j()Ljava/util/List;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    if-eqz v0, :cond_4

    .line 103
    .line 104
    invoke-virtual {p0}, Ly/d;->N1()Ljava/util/List;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v1

    .line 112
    if-nez v1, :cond_4

    .line 113
    .line 114
    invoke-virtual {p0, v0}, Ly/d;->Jb(Ljava/util/List;)V

    .line 115
    .line 116
    .line 117
    :cond_4
    invoke-virtual {p1}, LT/c;->v()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    if-eqz v0, :cond_5

    .line 122
    .line 123
    invoke-virtual {p0}, Ly/d;->X1()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    if-eq v1, v0, :cond_5

    .line 128
    .line 129
    invoke-virtual {p0, v0}, Ly/d;->F3(Lcom/adguard/android/storage/DnsFallbackUpstreamsType;)V

    .line 130
    .line 131
    .line 132
    :cond_5
    invoke-virtual {p1}, LT/c;->u()Ljava/util/List;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    if-eqz v0, :cond_6

    .line 137
    .line 138
    invoke-virtual {p0}, Ly/d;->J0()Ljava/util/List;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-result v1

    .line 146
    if-nez v1, :cond_6

    .line 147
    .line 148
    invoke-virtual {p0, v0}, Ly/d;->Mb(Ljava/util/List;)V

    .line 149
    .line 150
    .line 151
    :cond_6
    invoke-virtual {p1}, LT/c;->g()Ljava/util/List;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    if-eqz v0, :cond_7

    .line 156
    .line 157
    invoke-virtual {p0}, Ly/d;->L()Ljava/util/List;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result v1

    .line 165
    if-nez v1, :cond_7

    .line 166
    .line 167
    invoke-virtual {p0, v0}, Ly/d;->Gb(Ljava/util/List;)V

    .line 168
    .line 169
    .line 170
    :cond_7
    invoke-virtual {p1}, LT/c;->m()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    if-eqz v0, :cond_8

    .line 175
    .line 176
    invoke-virtual {p0}, Ly/d;->A0()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    if-eq v1, v0, :cond_8

    .line 181
    .line 182
    invoke-virtual {p0, v0}, Ly/d;->i1(Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;)V

    .line 183
    .line 184
    .line 185
    :cond_8
    invoke-virtual {p1}, LT/c;->t()Ljava/util/List;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    if-eqz v0, :cond_9

    .line 190
    .line 191
    invoke-virtual {p0}, Ly/d;->P()Ljava/util/List;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    move-result v1

    .line 199
    if-nez v1, :cond_9

    .line 200
    .line 201
    invoke-virtual {p0, v0}, Ly/d;->W0(Ljava/util/List;)V

    .line 202
    .line 203
    .line 204
    :cond_9
    invoke-virtual {p1}, LT/c;->k()Ljava/lang/Boolean;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    if-eqz v0, :cond_a

    .line 209
    .line 210
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 211
    .line 212
    .line 213
    move-result v0

    .line 214
    invoke-virtual {p0}, Ly/d;->x2()Z

    .line 215
    .line 216
    .line 217
    move-result v1

    .line 218
    if-eq v1, v0, :cond_a

    .line 219
    .line 220
    invoke-virtual {p0, v0}, Ly/d;->b5(Z)V

    .line 221
    .line 222
    .line 223
    :cond_a
    invoke-virtual {p1}, LT/c;->c()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    if-eqz v0, :cond_b

    .line 228
    .line 229
    invoke-virtual {p0}, Ly/d;->J1()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 230
    .line 231
    .line 232
    move-result-object v1

    .line 233
    if-eq v1, v0, :cond_b

    .line 234
    .line 235
    invoke-virtual {p0, v0}, Ly/d;->e1(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V

    .line 236
    .line 237
    .line 238
    :cond_b
    invoke-virtual {p1}, LT/c;->z()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    if-eqz v0, :cond_c

    .line 243
    .line 244
    invoke-virtual {p0}, Ly/d;->m3()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 245
    .line 246
    .line 247
    move-result-object v1

    .line 248
    if-eq v1, v0, :cond_c

    .line 249
    .line 250
    invoke-virtual {p0, v0}, Ly/d;->n0(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V

    .line 251
    .line 252
    .line 253
    :cond_c
    invoke-virtual {p1}, LT/c;->D()Ljava/lang/Long;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    if-eqz v0, :cond_d

    .line 258
    .line 259
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 260
    .line 261
    .line 262
    move-result-wide v0

    .line 263
    invoke-virtual {p0}, Ly/d;->t()J

    .line 264
    .line 265
    .line 266
    move-result-wide v2

    .line 267
    cmp-long v2, v2, v0

    .line 268
    .line 269
    if-eqz v2, :cond_d

    .line 270
    .line 271
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 272
    .line 273
    .line 274
    move-result-object v0

    .line 275
    invoke-virtual {p0, v0}, Ly/d;->Nb(Ljava/lang/Long;)V

    .line 276
    .line 277
    .line 278
    :cond_d
    invoke-virtual {p1}, LT/c;->f()Ljava/lang/Long;

    .line 279
    .line 280
    .line 281
    move-result-object v0

    .line 282
    if-eqz v0, :cond_e

    .line 283
    .line 284
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 285
    .line 286
    .line 287
    move-result-wide v0

    .line 288
    invoke-virtual {p0}, Ly/d;->f1()J

    .line 289
    .line 290
    .line 291
    move-result-wide v2

    .line 292
    cmp-long v2, v2, v0

    .line 293
    .line 294
    if-eqz v2, :cond_e

    .line 295
    .line 296
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 297
    .line 298
    .line 299
    move-result-object v0

    .line 300
    invoke-virtual {p0, v0}, Ly/d;->Fb(Ljava/lang/Long;)V

    .line 301
    .line 302
    .line 303
    :cond_e
    invoke-virtual {p1}, LT/c;->h()Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object v0

    .line 307
    if-eqz v0, :cond_f

    .line 308
    .line 309
    invoke-virtual {p0}, Ly/d;->W()Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object v1

    .line 313
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 314
    .line 315
    .line 316
    move-result v1

    .line 317
    if-nez v1, :cond_f

    .line 318
    .line 319
    invoke-virtual {p0, v0}, Ly/d;->Hb(Ljava/lang/String;)V

    .line 320
    .line 321
    .line 322
    :cond_f
    invoke-virtual {p1}, LT/c;->i()Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object v0

    .line 326
    if-eqz v0, :cond_10

    .line 327
    .line 328
    invoke-virtual {p0}, Ly/d;->B()Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v1

    .line 332
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 333
    .line 334
    .line 335
    move-result v1

    .line 336
    if-nez v1, :cond_10

    .line 337
    .line 338
    invoke-virtual {p0, v0}, Ly/d;->Ib(Ljava/lang/String;)V

    .line 339
    .line 340
    .line 341
    :cond_10
    invoke-virtual {p1}, LT/c;->n()Ljava/lang/Long;

    .line 342
    .line 343
    .line 344
    move-result-object v0

    .line 345
    if-eqz v0, :cond_11

    .line 346
    .line 347
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 348
    .line 349
    .line 350
    move-result-wide v0

    .line 351
    invoke-virtual {p0}, Ly/d;->W1()J

    .line 352
    .line 353
    .line 354
    move-result-wide v2

    .line 355
    cmp-long v2, v2, v0

    .line 356
    .line 357
    if-eqz v2, :cond_11

    .line 358
    .line 359
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 360
    .line 361
    .line 362
    move-result-object v0

    .line 363
    invoke-virtual {p0, v0}, Ly/d;->Lb(Ljava/lang/Long;)V

    .line 364
    .line 365
    .line 366
    :cond_11
    invoke-virtual {p1}, LT/c;->I()Ljava/lang/Boolean;

    .line 367
    .line 368
    .line 369
    move-result-object v0

    .line 370
    if-eqz v0, :cond_12

    .line 371
    .line 372
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 373
    .line 374
    .line 375
    move-result v0

    .line 376
    invoke-virtual {p0}, Ly/d;->d()Z

    .line 377
    .line 378
    .line 379
    move-result v1

    .line 380
    if-eq v1, v0, :cond_12

    .line 381
    .line 382
    invoke-virtual {p0, v0}, Ly/d;->j2(Z)V

    .line 383
    .line 384
    .line 385
    :cond_12
    invoke-virtual {p1}, LT/c;->d()Ljava/util/List;

    .line 386
    .line 387
    .line 388
    move-result-object v0

    .line 389
    if-eqz v0, :cond_13

    .line 390
    .line 391
    invoke-virtual {p0}, Ly/d;->a()Ljava/util/List;

    .line 392
    .line 393
    .line 394
    move-result-object v1

    .line 395
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 396
    .line 397
    .line 398
    move-result v1

    .line 399
    if-nez v1, :cond_13

    .line 400
    .line 401
    invoke-direct {p0, v0}, Ly/d;->Eb(Ljava/util/List;)V

    .line 402
    .line 403
    .line 404
    :cond_13
    invoke-virtual {p1}, LT/c;->l()Ljava/util/List;

    .line 405
    .line 406
    .line 407
    move-result-object v0

    .line 408
    if-eqz v0, :cond_14

    .line 409
    .line 410
    invoke-virtual {p0}, Ly/d;->c()Ljava/util/List;

    .line 411
    .line 412
    .line 413
    move-result-object v1

    .line 414
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 415
    .line 416
    .line 417
    move-result v1

    .line 418
    if-nez v1, :cond_14

    .line 419
    .line 420
    invoke-direct {p0, v0}, Ly/d;->Kb(Ljava/util/List;)V

    .line 421
    .line 422
    .line 423
    :cond_14
    invoke-virtual {p1}, LT/c;->e()Ljava/lang/Boolean;

    .line 424
    .line 425
    .line 426
    move-result-object v0

    .line 427
    if-eqz v0, :cond_15

    .line 428
    .line 429
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 430
    .line 431
    .line 432
    move-result v0

    .line 433
    invoke-virtual {p0}, Ly/d;->r0()Z

    .line 434
    .line 435
    .line 436
    move-result v1

    .line 437
    if-eq v1, v0, :cond_15

    .line 438
    .line 439
    invoke-virtual {p0, v0}, Ly/d;->O9(Z)V

    .line 440
    .line 441
    .line 442
    :cond_15
    invoke-virtual {p1}, LT/c;->G()Ljava/lang/Boolean;

    .line 443
    .line 444
    .line 445
    move-result-object v0

    .line 446
    if-eqz v0, :cond_16

    .line 447
    .line 448
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 449
    .line 450
    .line 451
    move-result v0

    .line 452
    invoke-virtual {p0}, Ly/d;->U()Z

    .line 453
    .line 454
    .line 455
    move-result v1

    .line 456
    if-eq v1, v0, :cond_16

    .line 457
    .line 458
    invoke-virtual {p0, v0}, Ly/d;->Oa(Z)V

    .line 459
    .line 460
    .line 461
    :cond_16
    invoke-virtual {p1}, LT/c;->r()Ljava/lang/Boolean;

    .line 462
    .line 463
    .line 464
    move-result-object v0

    .line 465
    if-eqz v0, :cond_17

    .line 466
    .line 467
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 468
    .line 469
    .line 470
    move-result v0

    .line 471
    invoke-virtual {p0}, Ly/d;->r1()Z

    .line 472
    .line 473
    .line 474
    move-result v1

    .line 475
    if-eq v1, v0, :cond_17

    .line 476
    .line 477
    invoke-virtual {p0, v0}, Ly/d;->g6(Z)V

    .line 478
    .line 479
    .line 480
    :cond_17
    invoke-virtual {p1}, LT/c;->q()Ljava/lang/Boolean;

    .line 481
    .line 482
    .line 483
    move-result-object v0

    .line 484
    if-eqz v0, :cond_18

    .line 485
    .line 486
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 487
    .line 488
    .line 489
    move-result v0

    .line 490
    invoke-virtual {p0}, Ly/d;->G()Z

    .line 491
    .line 492
    .line 493
    move-result v1

    .line 494
    if-eq v1, v0, :cond_18

    .line 495
    .line 496
    invoke-virtual {p0, v0}, Ly/d;->v5(Z)V

    .line 497
    .line 498
    .line 499
    :cond_18
    invoke-virtual {p1}, LT/c;->s()Ljava/lang/Boolean;

    .line 500
    .line 501
    .line 502
    move-result-object v0

    .line 503
    if-eqz v0, :cond_19

    .line 504
    .line 505
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 506
    .line 507
    .line 508
    move-result v0

    .line 509
    invoke-virtual {p0}, Ly/d;->M2()Z

    .line 510
    .line 511
    .line 512
    move-result v1

    .line 513
    if-eq v1, v0, :cond_19

    .line 514
    .line 515
    invoke-virtual {p0, v0}, Ly/d;->n5(Z)V

    .line 516
    .line 517
    .line 518
    :cond_19
    invoke-virtual {p1}, LT/c;->A()Ljava/util/List;

    .line 519
    .line 520
    .line 521
    move-result-object v0

    .line 522
    if-eqz v0, :cond_1a

    .line 523
    .line 524
    invoke-virtual {p0}, Ly/d;->i2()Ljava/util/List;

    .line 525
    .line 526
    .line 527
    move-result-object v1

    .line 528
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 529
    .line 530
    .line 531
    move-result v1

    .line 532
    if-nez v1, :cond_1a

    .line 533
    .line 534
    invoke-virtual {p0, v0}, Ly/d;->U2(Ljava/util/List;)V

    .line 535
    .line 536
    .line 537
    :cond_1a
    invoke-virtual {p1}, LT/c;->x()Lcom/adguard/android/storage/FilterSecureDnsType;

    .line 538
    .line 539
    .line 540
    move-result-object v0

    .line 541
    if-eqz v0, :cond_1b

    .line 542
    .line 543
    invoke-virtual {p0}, Ly/d;->B1()Lcom/adguard/android/storage/FilterSecureDnsType;

    .line 544
    .line 545
    .line 546
    move-result-object v1

    .line 547
    if-eq v1, v0, :cond_1b

    .line 548
    .line 549
    invoke-virtual {p0, v0}, Ly/d;->v(Lcom/adguard/android/storage/FilterSecureDnsType;)V

    .line 550
    .line 551
    .line 552
    :cond_1b
    invoke-virtual {p1}, LT/c;->w()Ljava/lang/Boolean;

    .line 553
    .line 554
    .line 555
    move-result-object v0

    .line 556
    if-eqz v0, :cond_1c

    .line 557
    .line 558
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 559
    .line 560
    .line 561
    move-result v0

    .line 562
    invoke-virtual {p0}, Ly/d;->L2()Z

    .line 563
    .line 564
    .line 565
    move-result v1

    .line 566
    if-eq v1, v0, :cond_1c

    .line 567
    .line 568
    invoke-virtual {p0, v0}, Ly/d;->tb(Z)V

    .line 569
    .line 570
    .line 571
    :cond_1c
    invoke-virtual {p1}, LT/c;->B()Ljava/lang/Boolean;

    .line 572
    .line 573
    .line 574
    move-result-object v0

    .line 575
    if-eqz v0, :cond_1d

    .line 576
    .line 577
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 578
    .line 579
    .line 580
    move-result v0

    .line 581
    invoke-virtual {p0}, Ly/d;->E3()Z

    .line 582
    .line 583
    .line 584
    move-result v1

    .line 585
    if-eq v1, v0, :cond_1d

    .line 586
    .line 587
    invoke-virtual {p0, v0}, Ly/d;->X7(Z)V

    .line 588
    .line 589
    .line 590
    :cond_1d
    invoke-virtual {p1}, LT/c;->H()Ljava/lang/Boolean;

    .line 591
    .line 592
    .line 593
    move-result-object v0

    .line 594
    if-eqz v0, :cond_1e

    .line 595
    .line 596
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 597
    .line 598
    .line 599
    move-result v0

    .line 600
    invoke-virtual {p0}, Ly/d;->R()Z

    .line 601
    .line 602
    .line 603
    move-result v1

    .line 604
    if-eq v1, v0, :cond_1e

    .line 605
    .line 606
    invoke-virtual {p0, v0}, Ly/d;->N3(Z)V

    .line 607
    .line 608
    .line 609
    :cond_1e
    invoke-virtual {p1}, LT/c;->C()Ljava/util/Map;

    .line 610
    .line 611
    .line 612
    move-result-object v0

    .line 613
    if-eqz v0, :cond_1f

    .line 614
    .line 615
    iget-object v1, p0, Ly/d;->f:LH3/f;

    .line 616
    .line 617
    invoke-interface {v1}, LH3/f;->w3()Ljava/util/Map;

    .line 618
    .line 619
    .line 620
    move-result-object v1

    .line 621
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 622
    .line 623
    .line 624
    move-result v1

    .line 625
    if-nez v1, :cond_1f

    .line 626
    .line 627
    iget-object v1, p0, Ly/d;->f:LH3/f;

    .line 628
    .line 629
    invoke-interface {v1, v0}, LH3/f;->A3(Ljava/util/Map;)V

    .line 630
    .line 631
    .line 632
    :cond_1f
    invoke-virtual {p1}, LT/c;->y()Ljava/util/List;

    .line 633
    .line 634
    .line 635
    move-result-object p1

    .line 636
    if-eqz p1, :cond_2a

    .line 637
    .line 638
    invoke-virtual {p0}, Ly/d;->V5()Ljava/util/List;

    .line 639
    .line 640
    .line 641
    move-result-object v0

    .line 642
    new-instance v1, Ljava/util/ArrayList;

    .line 643
    .line 644
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 645
    .line 646
    .line 647
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 648
    .line 649
    .line 650
    move-result-object v0

    .line 651
    :cond_20
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 652
    .line 653
    .line 654
    move-result v2

    .line 655
    if-eqz v2, :cond_21

    .line 656
    .line 657
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 658
    .line 659
    .line 660
    move-result-object v2

    .line 661
    move-object v3, v2

    .line 662
    check-cast v3, Lo1/b;

    .line 663
    .line 664
    invoke-virtual {v3}, Lo1/b;->a()Lp1/a;

    .line 665
    .line 666
    .line 667
    move-result-object v3

    .line 668
    invoke-virtual {p0, v3}, Ly/d;->S7(Lp1/a;)Z

    .line 669
    .line 670
    .line 671
    move-result v3

    .line 672
    if-eqz v3, :cond_20

    .line 673
    .line 674
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 675
    .line 676
    .line 677
    goto :goto_0

    .line 678
    :cond_21
    new-instance v0, Ljava/util/ArrayList;

    .line 679
    .line 680
    const/16 v2, 0xa

    .line 681
    .line 682
    invoke-static {v1, v2}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 683
    .line 684
    .line 685
    move-result v2

    .line 686
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 687
    .line 688
    .line 689
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 690
    .line 691
    .line 692
    move-result-object v1

    .line 693
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 694
    .line 695
    .line 696
    move-result v2

    .line 697
    if-eqz v2, :cond_22

    .line 698
    .line 699
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 700
    .line 701
    .line 702
    move-result-object v2

    .line 703
    check-cast v2, Lo1/b;

    .line 704
    .line 705
    invoke-virtual {v2}, Lo1/b;->b()I

    .line 706
    .line 707
    .line 708
    move-result v2

    .line 709
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 710
    .line 711
    .line 712
    move-result-object v2

    .line 713
    invoke-interface {v0, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 714
    .line 715
    .line 716
    goto :goto_1

    .line 717
    :cond_22
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 718
    .line 719
    .line 720
    move-result v1

    .line 721
    xor-int/lit8 v1, v1, 0x1

    .line 722
    .line 723
    if-eqz v1, :cond_23

    .line 724
    .line 725
    iget-object v1, p0, Ly/d;->k:LE/d;

    .line 726
    .line 727
    invoke-virtual {v1, v0}, LE/d;->b(Ljava/util/List;)J

    .line 728
    .line 729
    .line 730
    :cond_23
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 731
    .line 732
    .line 733
    move-result-object p1

    .line 734
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 735
    .line 736
    .line 737
    move-result v0

    .line 738
    if-eqz v0, :cond_2a

    .line 739
    .line 740
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 741
    .line 742
    .line 743
    move-result-object v0

    .line 744
    check-cast v0, Le7/n;

    .line 745
    .line 746
    invoke-virtual {v0}, Le7/n;->a()Ljava/lang/Object;

    .line 747
    .line 748
    .line 749
    move-result-object v1

    .line 750
    check-cast v1, Lo1/b;

    .line 751
    .line 752
    invoke-virtual {v0}, Le7/n;->b()Ljava/lang/Object;

    .line 753
    .line 754
    .line 755
    move-result-object v0

    .line 756
    check-cast v0, Ljava/lang/String;

    .line 757
    .line 758
    invoke-virtual {v1}, Lo1/b;->a()Lp1/a;

    .line 759
    .line 760
    .line 761
    move-result-object v2

    .line 762
    invoke-virtual {p0, v2}, Ly/d;->S7(Lp1/a;)Z

    .line 763
    .line 764
    .line 765
    move-result v2

    .line 766
    if-eqz v2, :cond_29

    .line 767
    .line 768
    iget-object v3, p0, Ly/d;->k:LE/d;

    .line 769
    .line 770
    invoke-virtual {v1}, Lo1/b;->a()Lp1/a;

    .line 771
    .line 772
    .line 773
    move-result-object v2

    .line 774
    invoke-virtual {v2}, Lp1/a;->k()Ljava/lang/String;

    .line 775
    .line 776
    .line 777
    move-result-object v2

    .line 778
    if-nez v2, :cond_24

    .line 779
    .line 780
    const-string v2, ""

    .line 781
    .line 782
    :cond_24
    move-object v4, v2

    .line 783
    const/4 v2, 0x0

    .line 784
    if-eqz v0, :cond_25

    .line 785
    .line 786
    new-instance v5, Ljava/io/File;

    .line 787
    .line 788
    invoke-direct {v5, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 789
    .line 790
    .line 791
    goto :goto_3

    .line 792
    :cond_25
    move-object v5, v2

    .line 793
    :goto_3
    invoke-virtual {v1}, Lo1/b;->a()Lp1/a;

    .line 794
    .line 795
    .line 796
    move-result-object v0

    .line 797
    invoke-virtual {v0}, Lp1/a;->g()Ljava/util/Date;

    .line 798
    .line 799
    .line 800
    move-result-object v0

    .line 801
    if-eqz v0, :cond_26

    .line 802
    .line 803
    invoke-virtual {v0}, Ljava/util/Date;->getTime()J

    .line 804
    .line 805
    .line 806
    move-result-wide v6

    .line 807
    const/16 v0, 0x3e8

    .line 808
    .line 809
    int-to-long v8, v0

    .line 810
    div-long/2addr v6, v8

    .line 811
    goto :goto_4

    .line 812
    :cond_26
    const-wide/16 v6, 0x0

    .line 813
    .line 814
    :goto_4
    invoke-virtual {v1}, Lo1/b;->c()Lo1/a;

    .line 815
    .line 816
    .line 817
    move-result-object v0

    .line 818
    invoke-virtual {v0}, Lo1/a;->a()Z

    .line 819
    .line 820
    .line 821
    move-result v8

    .line 822
    invoke-virtual {v1}, Lo1/b;->a()Lp1/a;

    .line 823
    .line 824
    .line 825
    move-result-object v0

    .line 826
    invoke-virtual {v0}, Lp1/a;->h()Ljava/lang/String;

    .line 827
    .line 828
    .line 829
    move-result-object v0

    .line 830
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 831
    .line 832
    .line 833
    move-result v9

    .line 834
    if-lez v9, :cond_27

    .line 835
    .line 836
    move-object v10, v0

    .line 837
    goto :goto_5

    .line 838
    :cond_27
    move-object v10, v2

    .line 839
    :goto_5
    invoke-virtual {v1}, Lo1/b;->a()Lp1/a;

    .line 840
    .line 841
    .line 842
    move-result-object v0

    .line 843
    invoke-virtual {v0}, Lp1/a;->a()Ljava/lang/String;

    .line 844
    .line 845
    .line 846
    move-result-object v0

    .line 847
    if-eqz v0, :cond_28

    .line 848
    .line 849
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 850
    .line 851
    .line 852
    move-result v1

    .line 853
    if-lez v1, :cond_28

    .line 854
    .line 855
    move-object v11, v0

    .line 856
    goto :goto_6

    .line 857
    :cond_28
    move-object v11, v2

    .line 858
    :goto_6
    const/4 v9, 0x0

    .line 859
    invoke-virtual/range {v3 .. v11}, LE/d;->r(Ljava/lang/String;Ljava/io/File;JZZLjava/lang/String;Ljava/lang/String;)Lcom/adguard/flm/protobuf/FullFilterList;

    .line 860
    .line 861
    .line 862
    goto/16 :goto_2

    .line 863
    .line 864
    :cond_29
    iget-object v0, p0, Ly/d;->k:LE/d;

    .line 865
    .line 866
    invoke-virtual {v1}, Lo1/b;->b()I

    .line 867
    .line 868
    .line 869
    move-result v2

    .line 870
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 871
    .line 872
    .line 873
    move-result-object v2

    .line 874
    invoke-static {v2}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 875
    .line 876
    .line 877
    move-result-object v2

    .line 878
    invoke-virtual {v1}, Lo1/b;->c()Lo1/a;

    .line 879
    .line 880
    .line 881
    move-result-object v1

    .line 882
    invoke-virtual {v1}, Lo1/a;->a()Z

    .line 883
    .line 884
    .line 885
    move-result v1

    .line 886
    invoke-virtual {v0, v2, v1}, LE/d;->c(Ljava/util/List;Z)J

    .line 887
    .line 888
    .line 889
    goto/16 :goto_2

    .line 890
    .line 891
    :cond_2a
    return-void
.end method

.method public C8()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/l;->R3(Ljava/lang/Boolean;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public Ca()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/l;->e1(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final Cb(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Long;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Long;",
            "Le7/E;",
            ">;)Z"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    const-wide/16 v2, 0x0

    .line 8
    .line 9
    cmp-long v0, v0, v2

    .line 10
    .line 11
    if-gtz v0, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    return p1

    .line 15
    :cond_0
    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    return p1
.end method

.method public declared-synchronized D0()Z
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Ly/d;->a()Ljava/util/List;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 7
    .line 8
    .line 9
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    monitor-exit p0

    .line 13
    const/4 v0, 0x0

    .line 14
    return v0

    .line 15
    :cond_0
    :try_start_1
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-direct {p0, v0}, Ly/d;->Eb(Ljava/util/List;)V

    .line 20
    .line 21
    .line 22
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-direct {p0, v0}, Ly/d;->Kb(Ljava/util/List;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    .line 28
    .line 29
    monitor-exit p0

    .line 30
    const/4 v0, 0x1

    .line 31
    return v0

    .line 32
    :catchall_0
    move-exception v0

    .line 33
    monitor-exit p0

    .line 34
    throw v0
.end method

.method public D4(Ljava/util/List;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation

    .line 1
    const-string/jumbo v0, "value"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Ly/d$p;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Ly/d$p;-><init>(Ly/d;)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Ly/d$q;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Ly/d$q;-><init>(Ly/d;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, p1, v0, v1}, Ly/d;->Ob(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    return p1
.end method

.method public D7()LI3/b;
    .locals 6

    .line 1
    iget-object v0, p0, Ly/d;->f:LH3/f;

    .line 2
    .line 3
    invoke-interface {v0}, LH3/f;->y3()Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_5

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iget-object v2, p0, Ly/d;->j:LH3/d;

    .line 15
    .line 16
    invoke-virtual {v2}, LH3/d;->k()LH3/d$c;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v2}, LH3/d$c;->b()Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    :cond_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-eqz v4, :cond_1

    .line 33
    .line 34
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    move-object v5, v4

    .line 39
    check-cast v5, LI3/b;

    .line 40
    .line 41
    invoke-virtual {v5}, LI3/b;->a()I

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    if-ne v5, v0, :cond_0

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    move-object v4, v1

    .line 49
    :goto_0
    check-cast v4, LI3/b;

    .line 50
    .line 51
    if-nez v4, :cond_4

    .line 52
    .line 53
    invoke-virtual {v2}, LH3/d$c;->d()Ljava/util/List;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-static {v2}, Lf7/q;->Z(Ljava/lang/Iterable;)LM8/h;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    sget-object v3, Ly/d$g;->e:Ly/d$g;

    .line 62
    .line 63
    invoke-static {v2, v3}, LM8/k;->s(LM8/h;Lkotlin/jvm/functions/Function1;)LM8/h;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-interface {v2}, LM8/h;->iterator()Ljava/util/Iterator;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    :cond_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    if-eqz v3, :cond_3

    .line 76
    .line 77
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    move-object v4, v3

    .line 82
    check-cast v4, LI3/e;

    .line 83
    .line 84
    invoke-virtual {v4}, LI3/b;->a()I

    .line 85
    .line 86
    .line 87
    move-result v4

    .line 88
    if-ne v4, v0, :cond_2

    .line 89
    .line 90
    move-object v1, v3

    .line 91
    :cond_3
    check-cast v1, LI3/b;

    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_4
    move-object v1, v4

    .line 95
    :cond_5
    :goto_1
    return-object v1
.end method

.method public final Db()V
    .locals 6

    .line 1
    iget-object v0, p0, Ly/d;->k:LE/d;

    .line 2
    .line 3
    invoke-virtual {v0}, LE/d;->j()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ljava/util/ArrayList;

    .line 8
    .line 9
    const/16 v2, 0xa

    .line 10
    .line 11
    invoke-static {v0, v2}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_0

    .line 27
    .line 28
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    check-cast v2, Lcom/adguard/flm/protobuf/StoredFilterMetadata;

    .line 33
    .line 34
    invoke-virtual {v2}, Lcom/adguard/flm/protobuf/StoredFilterMetadata;->getId()I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 47
    .line 48
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 49
    .line 50
    .line 51
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    :cond_1
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    if-eqz v2, :cond_2

    .line 60
    .line 61
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    move-object v3, v2

    .line 66
    check-cast v3, Ljava/lang/Number;

    .line 67
    .line 68
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    const/high16 v4, -0x80000000

    .line 73
    .line 74
    if-eq v3, v4, :cond_1

    .line 75
    .line 76
    invoke-interface {v0, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_2
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    const/4 v2, 0x1

    .line 85
    xor-int/2addr v1, v2

    .line 86
    if-eqz v1, :cond_3

    .line 87
    .line 88
    iget-object v1, p0, Ly/d;->k:LE/d;

    .line 89
    .line 90
    const/4 v3, 0x0

    .line 91
    invoke-virtual {v1, v0, v3}, LE/d;->c(Ljava/util/List;Z)J

    .line 92
    .line 93
    .line 94
    :cond_3
    new-instance v1, Ljava/util/ArrayList;

    .line 95
    .line 96
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 97
    .line 98
    .line 99
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    :cond_4
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 104
    .line 105
    .line 106
    move-result v3

    .line 107
    if-eqz v3, :cond_5

    .line 108
    .line 109
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    move-object v4, v3

    .line 114
    check-cast v4, Ljava/lang/Number;

    .line 115
    .line 116
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 117
    .line 118
    .line 119
    move-result v4

    .line 120
    sget-object v5, LD/f;->a:LD/f;

    .line 121
    .line 122
    invoke-virtual {v5}, LD/f;->b()Ljava/util/List;

    .line 123
    .line 124
    .line 125
    move-result-object v5

    .line 126
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 127
    .line 128
    .line 129
    move-result-object v4

    .line 130
    invoke-interface {v5, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v4

    .line 134
    if-eqz v4, :cond_4

    .line 135
    .line 136
    invoke-interface {v1, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    goto :goto_2

    .line 140
    :cond_5
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 141
    .line 142
    .line 143
    move-result v0

    .line 144
    xor-int/2addr v0, v2

    .line 145
    if-eqz v0, :cond_6

    .line 146
    .line 147
    iget-object v0, p0, Ly/d;->k:LE/d;

    .line 148
    .line 149
    invoke-virtual {v0, v1, v2}, LE/d;->c(Ljava/util/List;Z)J

    .line 150
    .line 151
    .line 152
    :cond_6
    invoke-virtual {p0}, Ly/d;->Bb()V

    .line 153
    .line 154
    .line 155
    return-void
.end method

.method public declared-synchronized E1(Ljava/lang/String;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "rule"

    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Ly/d;->c()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    monitor-exit p0

    .line 18
    return-void

    .line 19
    :cond_0
    :try_start_1
    invoke-virtual {p0}, Ly/d;->c()Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {v0, p1}, Lf7/q;->E0(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-direct {p0, p1}, Ly/d;->Kb(Ljava/util/List;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
    .line 29
    .line 30
    monitor-exit p0

    .line 31
    return-void

    .line 32
    :catchall_0
    move-exception p1

    .line 33
    monitor-exit p0

    .line 34
    throw p1
.end method

.method public E3()Z
    .locals 1

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/l;->E3()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget-object v0, Ly/d$c;->a:Ly/d$c;

    .line 15
    .line 16
    invoke-virtual {v0}, Ly/d$c;->u()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    return v0
.end method

.method public E5()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/l;->S3(Ljava/lang/Long;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public F3(Lcom/adguard/android/storage/DnsFallbackUpstreamsType;)V
    .locals 1

    .line 1
    const-string/jumbo v0, "value"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 8
    .line 9
    invoke-interface {v0, p1}, LE1/l;->F3(Lcom/adguard/android/storage/DnsFallbackUpstreamsType;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public Fb(Ljava/lang/Long;)V
    .locals 3

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    sget-object p1, Ly/d$c;->a:Ly/d$c;

    .line 6
    .line 7
    invoke-virtual {p1}, Ly/d$c;->c()J

    .line 8
    .line 9
    .line 10
    move-result-wide v1

    .line 11
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :cond_0
    invoke-interface {v0, p1}, LE1/l;->S3(Ljava/lang/Long;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public G()Z
    .locals 1

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/l;->G()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget-object v0, Ly/d$c;->a:Ly/d$c;

    .line 15
    .line 16
    invoke-virtual {v0}, Ly/d$c;->m()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    return v0
.end method

.method public G1()Ly/c$d;
    .locals 4

    .line 1
    new-instance v0, Ly/c$d;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    invoke-static {p0, v3, v3, v1, v2}, Ly/c$a;->a(Ly/c;ZZILjava/lang/Object;)Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-direct {v0, v1}, Ly/c$d;-><init>(Ljava/util/List;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public Gb(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string/jumbo v0, "value"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 8
    .line 9
    invoke-interface {v0, p1}, LE1/l;->N3(Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public H9(Ljava/lang/Long;)Z
    .locals 1

    .line 1
    new-instance v0, Ly/d$s;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ly/d$s;-><init>(Ly/d;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, v0}, Ly/d;->Cb(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public Hb(Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string/jumbo v0, "value"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 8
    .line 9
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    sget-object p1, Ly/d$c;->a:Ly/d$c;

    .line 16
    .line 17
    invoke-virtual {p1}, Ly/d$c;->g()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    :cond_0
    invoke-interface {v0, p1}, LE1/l;->H3(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public I5()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/l;->O3(Ljava/lang/Boolean;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public Ib(Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string/jumbo v0, "value"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 8
    .line 9
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    sget-object p1, Ly/d$c;->a:Ly/d$c;

    .line 16
    .line 17
    invoke-virtual {p1}, Ly/d$c;->h()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    :cond_0
    invoke-interface {v0, p1}, LE1/l;->X3(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public J0()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/l;->J0()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Ly/d$c;->a:Ly/d$c;

    .line 10
    .line 11
    invoke-virtual {v0}, Ly/d$c;->q()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public J1()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;
    .locals 2

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/l;->J1()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Ly/d$c;->a:Ly/d$c;

    .line 10
    .line 11
    invoke-virtual {v0}, Ly/d$c;->a()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "<get-AD_BLOCK_RULES_BLOCKING_MODE>(...)"

    .line 16
    .line 17
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-object v0
.end method

.method public J6(LI3/b;I)V
    .locals 2

    .line 1
    const-string v0, "server"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ly/d;->j:LH3/d;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {v0, p1, p2, v1}, LH3/d;->g(LI3/b;IZ)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public J9(Ly/f;)V
    .locals 8

    .line 1
    const-string v0, "dnsSettings"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ly/f;->b()LC5/b;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz v0, :cond_2

    .line 12
    .line 13
    invoke-virtual {v0}, LC5/b;->a()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, LI3/b;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0}, Ly/d;->D7()LI3/b;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    if-eqz v2, :cond_0

    .line 26
    .line 27
    invoke-virtual {v2}, LI3/b;->a()I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    invoke-virtual {v0}, LI3/b;->a()I

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    if-ne v2, v3, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-virtual {p0, v0}, Ly/d;->Z9(LI3/b;)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    invoke-virtual {p0, v1}, Ly/d;->Z9(LI3/b;)V

    .line 43
    .line 44
    .line 45
    :cond_2
    :goto_0
    invoke-virtual {p1}, Ly/f;->a()Ljava/util/List;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    const/4 v2, 0x1

    .line 50
    if-eqz v0, :cond_a

    .line 51
    .line 52
    invoke-virtual {p1}, Ly/f;->c()Ljava/lang/Boolean;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 57
    .line 58
    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    if-eqz v3, :cond_6

    .line 63
    .line 64
    invoke-virtual {p0}, Ly/d;->V5()Ljava/util/List;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    new-instance v4, Ljava/util/ArrayList;

    .line 69
    .line 70
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 71
    .line 72
    .line 73
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    :cond_3
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 78
    .line 79
    .line 80
    move-result v5

    .line 81
    if-eqz v5, :cond_4

    .line 82
    .line 83
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v5

    .line 87
    move-object v6, v5

    .line 88
    check-cast v6, Lo1/b;

    .line 89
    .line 90
    invoke-virtual {v6}, Lo1/b;->a()Lp1/a;

    .line 91
    .line 92
    .line 93
    move-result-object v6

    .line 94
    invoke-virtual {p0, v6}, Ly/d;->S7(Lp1/a;)Z

    .line 95
    .line 96
    .line 97
    move-result v6

    .line 98
    if-eqz v6, :cond_3

    .line 99
    .line 100
    invoke-interface {v4, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_4
    new-instance v3, Ljava/util/ArrayList;

    .line 105
    .line 106
    const/16 v5, 0xa

    .line 107
    .line 108
    invoke-static {v4, v5}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 109
    .line 110
    .line 111
    move-result v5

    .line 112
    invoke-direct {v3, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 113
    .line 114
    .line 115
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 116
    .line 117
    .line 118
    move-result-object v4

    .line 119
    :goto_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 120
    .line 121
    .line 122
    move-result v5

    .line 123
    if-eqz v5, :cond_5

    .line 124
    .line 125
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v5

    .line 129
    check-cast v5, Lo1/b;

    .line 130
    .line 131
    invoke-virtual {v5}, Lo1/b;->b()I

    .line 132
    .line 133
    .line 134
    move-result v5

    .line 135
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 136
    .line 137
    .line 138
    move-result-object v5

    .line 139
    invoke-interface {v3, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    goto :goto_2

    .line 143
    :cond_5
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 144
    .line 145
    .line 146
    move-result v4

    .line 147
    xor-int/2addr v4, v2

    .line 148
    if-eqz v4, :cond_6

    .line 149
    .line 150
    iget-object v4, p0, Ly/d;->k:LE/d;

    .line 151
    .line 152
    invoke-virtual {v4, v3}, LE/d;->b(Ljava/util/List;)J

    .line 153
    .line 154
    .line 155
    :cond_6
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 160
    .line 161
    .line 162
    move-result v3

    .line 163
    if-eqz v3, :cond_a

    .line 164
    .line 165
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v3

    .line 169
    check-cast v3, Ly/b;

    .line 170
    .line 171
    invoke-virtual {p0}, Ly/d;->V5()Ljava/util/List;

    .line 172
    .line 173
    .line 174
    move-result-object v4

    .line 175
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 176
    .line 177
    .line 178
    move-result-object v4

    .line 179
    :cond_7
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 180
    .line 181
    .line 182
    move-result v5

    .line 183
    if-eqz v5, :cond_8

    .line 184
    .line 185
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v5

    .line 189
    move-object v6, v5

    .line 190
    check-cast v6, Lo1/b;

    .line 191
    .line 192
    invoke-virtual {v6}, Lo1/b;->a()Lp1/a;

    .line 193
    .line 194
    .line 195
    move-result-object v6

    .line 196
    invoke-virtual {v6}, Lp1/a;->k()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v6

    .line 200
    invoke-virtual {v3}, Ly/b;->d()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v7

    .line 204
    invoke-static {v6, v7}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    move-result v6

    .line 208
    if-eqz v6, :cond_7

    .line 209
    .line 210
    goto :goto_4

    .line 211
    :cond_8
    move-object v5, v1

    .line 212
    :goto_4
    check-cast v5, Lo1/b;

    .line 213
    .line 214
    if-eqz v5, :cond_9

    .line 215
    .line 216
    invoke-virtual {p0, v5, v2}, Ly/d;->Q7(Lo1/b;Z)V

    .line 217
    .line 218
    .line 219
    goto :goto_3

    .line 220
    :cond_9
    invoke-virtual {p0, v3}, Ly/d;->o9(Ly/b;)Lo1/b;

    .line 221
    .line 222
    .line 223
    goto :goto_3

    .line 224
    :cond_a
    invoke-virtual {p1}, Ly/f;->e()Ljava/util/List;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    if-eqz v0, :cond_11

    .line 229
    .line 230
    new-instance v1, Ljava/util/ArrayList;

    .line 231
    .line 232
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 233
    .line 234
    .line 235
    invoke-virtual {p0}, Ly/d;->c()Ljava/util/List;

    .line 236
    .line 237
    .line 238
    move-result-object v3

    .line 239
    invoke-static {v3}, Lf7/q;->b1(Ljava/util/Collection;)Ljava/util/List;

    .line 240
    .line 241
    .line 242
    move-result-object v3

    .line 243
    invoke-static {v0}, Lf7/q;->d1(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    :cond_b
    :goto_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 252
    .line 253
    .line 254
    move-result v4

    .line 255
    if-eqz v4, :cond_f

    .line 256
    .line 257
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    move-result-object v4

    .line 261
    check-cast v4, Ljava/lang/String;

    .line 262
    .line 263
    invoke-virtual {p0}, Ly/d;->a()Ljava/util/List;

    .line 264
    .line 265
    .line 266
    move-result-object v5

    .line 267
    invoke-interface {v5, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 268
    .line 269
    .line 270
    move-result v5

    .line 271
    if-eqz v5, :cond_e

    .line 272
    .line 273
    invoke-virtual {p1}, Ly/f;->d()Ljava/lang/Boolean;

    .line 274
    .line 275
    .line 276
    move-result-object v5

    .line 277
    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 278
    .line 279
    invoke-static {v5, v6}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 280
    .line 281
    .line 282
    move-result v5

    .line 283
    if-eqz v5, :cond_c

    .line 284
    .line 285
    goto :goto_6

    .line 286
    :cond_c
    invoke-virtual {p1}, Ly/f;->d()Ljava/lang/Boolean;

    .line 287
    .line 288
    .line 289
    move-result-object v5

    .line 290
    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 291
    .line 292
    invoke-static {v5, v6}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 293
    .line 294
    .line 295
    move-result v5

    .line 296
    if-nez v5, :cond_d

    .line 297
    .line 298
    invoke-virtual {p1}, Ly/f;->d()Ljava/lang/Boolean;

    .line 299
    .line 300
    .line 301
    move-result-object v5

    .line 302
    if-nez v5, :cond_b

    .line 303
    .line 304
    :cond_d
    invoke-virtual {p0}, Ly/d;->c()Ljava/util/List;

    .line 305
    .line 306
    .line 307
    move-result-object v5

    .line 308
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 309
    .line 310
    .line 311
    move-result v5

    .line 312
    xor-int/2addr v5, v2

    .line 313
    if-eqz v5, :cond_b

    .line 314
    .line 315
    invoke-interface {v3, v4}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 316
    .line 317
    .line 318
    goto :goto_5

    .line 319
    :cond_e
    :goto_6
    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 320
    .line 321
    .line 322
    goto :goto_5

    .line 323
    :cond_f
    invoke-virtual {p1}, Ly/f;->d()Ljava/lang/Boolean;

    .line 324
    .line 325
    .line 326
    move-result-object p1

    .line 327
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 328
    .line 329
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 330
    .line 331
    .line 332
    move-result p1

    .line 333
    if-eqz p1, :cond_10

    .line 334
    .line 335
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 336
    .line 337
    .line 338
    move-result-object p1

    .line 339
    invoke-virtual {p0, v1, p1}, Ly/d;->b1(Ljava/util/List;Ljava/util/List;)V

    .line 340
    .line 341
    .line 342
    goto :goto_7

    .line 343
    :cond_10
    invoke-virtual {p0}, Ly/d;->a()Ljava/util/List;

    .line 344
    .line 345
    .line 346
    move-result-object p1

    .line 347
    invoke-static {p1, v1}, Lf7/q;->H0(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    .line 348
    .line 349
    .line 350
    move-result-object p1

    .line 351
    invoke-virtual {p0, p1, v3}, Ly/d;->b1(Ljava/util/List;Ljava/util/List;)V

    .line 352
    .line 353
    .line 354
    :cond_11
    :goto_7
    return-void
.end method

.method public Jb(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "LI3/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string/jumbo v0, "value"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Ly/d;->j:LH3/d;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, LH3/d;->q(Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public K7(Ljava/lang/String;)Z
    .locals 2

    .line 1
    const-string/jumbo v0, "value"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Ly/d$k;->e:Ly/d$k;

    .line 8
    .line 9
    new-instance v1, Ly/d$l;

    .line 10
    .line 11
    invoke-direct {v1, p0}, Ly/d$l;-><init>(Ly/d;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, p1, v0, v1}, Ly/d;->o7(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    return p1
.end method

.method public K8()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/l;->v(Lcom/adguard/android/storage/FilterSecureDnsType;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public L()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/l;->L()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Ly/d$c;->a:Ly/d$c;

    .line 10
    .line 11
    invoke-virtual {v0}, Ly/d$c;->e()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public L2()Z
    .locals 1

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/l;->L2()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x1

    .line 15
    :goto_0
    return v0
.end method

.method public L3(I)Lo1/b;
    .locals 3

    .line 1
    invoke-virtual {p0}, Ly/d;->V5()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    move-object v2, v1

    .line 20
    check-cast v2, Lo1/b;

    .line 21
    .line 22
    invoke-virtual {v2}, Lo1/b;->b()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-ne v2, p1, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 v1, 0x0

    .line 30
    :goto_0
    check-cast v1, Lo1/b;

    .line 31
    .line 32
    return-object v1
.end method

.method public L4()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/l;->N3(Ljava/util/List;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public L6(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LE1/l;->T3(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public Lb(Ljava/lang/Long;)V
    .locals 3

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    sget-object p1, Ly/d$c;->a:Ly/d$c;

    .line 6
    .line 7
    invoke-virtual {p1}, Ly/d$c;->k()J

    .line 8
    .line 9
    .line 10
    move-result-wide v1

    .line 11
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :cond_0
    invoke-interface {v0, p1}, LE1/l;->I3(Ljava/lang/Long;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public M2()Z
    .locals 1

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/l;->M2()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x1

    .line 15
    :goto_0
    return v0
.end method

.method public M3()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly/d;->f:LH3/f;

    .line 2
    .line 3
    sget-object v1, Ly/d$c;->a:Ly/d$c;

    .line 4
    .line 5
    invoke-virtual {v1}, Ly/d$c;->v()Ljava/util/Map;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v0, v1}, LH3/f;->A3(Ljava/util/Map;)V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p0, v0}, Ly/d;->Jb(Ljava/util/List;)V

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    invoke-virtual {p0, v0}, Ly/d;->Z9(LI3/b;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public Mb(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string/jumbo v0, "value"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 8
    .line 9
    invoke-interface {v0, p1}, LE1/l;->W3(Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public N1()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LI3/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ly/d;->j:LH3/d;

    .line 2
    .line 3
    invoke-virtual {v0}, LH3/d;->k()LH3/d$c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LH3/d$c;->b()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public N3(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LE1/l;->L3(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public Nb(Ljava/lang/Long;)V
    .locals 3

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    const-wide/16 v1, 0x1388

    .line 6
    .line 7
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    :cond_0
    invoke-interface {v0, p1}, LE1/l;->Q3(Ljava/lang/Long;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public O9(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LE1/l;->V3(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public Oa(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LE1/l;->R3(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final Ob(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Le7/E;",
            ">;)Z"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v2, 0x1

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-eqz v3, :cond_3

    .line 26
    .line 27
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    check-cast v3, Ljava/lang/String;

    .line 32
    .line 33
    invoke-interface {p2, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    check-cast v3, Ljava/lang/Boolean;

    .line 38
    .line 39
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    xor-int/2addr v3, v2

    .line 44
    if-eqz v3, :cond_2

    .line 45
    .line 46
    return v1

    .line 47
    :cond_3
    :goto_0
    invoke-interface {p3, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    return v2
.end method

.method public P()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/l;->P()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Ly/d$c;->a:Ly/d$c;

    .line 10
    .line 11
    invoke-virtual {v0}, Ly/d$c;->p()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "<get-FALLBACK_DOMAINS>(...)"

    .line 16
    .line 17
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-object v0
.end method

.method public P5(I)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "LI3/d;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ly/d;->j:LH3/d;

    .line 2
    .line 3
    invoke-virtual {v0}, LH3/d;->k()LH3/d$c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LH3/d$c;->d()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, LI3/a;

    .line 31
    .line 32
    invoke-virtual {v2}, LI3/a;->g()Ljava/util/List;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-static {v1, v2}, Lf7/q;->C(Ljava/util/Collection;Ljava/lang/Iterable;)Z

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 43
    .line 44
    .line 45
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    :cond_1
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-eqz v2, :cond_2

    .line 54
    .line 55
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    instance-of v3, v2, LI3/e;

    .line 60
    .line 61
    if-eqz v3, :cond_1

    .line 62
    .line 63
    invoke-interface {v0, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_2
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    :cond_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-eqz v1, :cond_4

    .line 76
    .line 77
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    move-object v2, v1

    .line 82
    check-cast v2, LI3/e;

    .line 83
    .line 84
    invoke-virtual {v2}, LI3/b;->a()I

    .line 85
    .line 86
    .line 87
    move-result v2

    .line 88
    if-ne v2, p1, :cond_3

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_4
    const/4 v1, 0x0

    .line 92
    :goto_2
    check-cast v1, LI3/e;

    .line 93
    .line 94
    if-eqz v1, :cond_5

    .line 95
    .line 96
    invoke-virtual {v1}, LI3/e;->g()Ljava/util/List;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    if-nez p1, :cond_6

    .line 101
    .line 102
    :cond_5
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    :cond_6
    return-object p1
.end method

.method public P9(LI3/b;)LI3/a;
    .locals 5

    .line 1
    const-string v0, "server"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ly/d;->u3()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_3

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    move-object v2, v1

    .line 25
    check-cast v2, LI3/a;

    .line 26
    .line 27
    invoke-virtual {v2}, LI3/a;->g()Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    instance-of v3, v2, Ljava/util/Collection;

    .line 32
    .line 33
    if-eqz v3, :cond_1

    .line 34
    .line 35
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-eqz v3, :cond_1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    :cond_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-eqz v3, :cond_0

    .line 51
    .line 52
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    check-cast v3, LI3/e;

    .line 57
    .line 58
    invoke-virtual {v3}, LI3/b;->a()I

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    invoke-virtual {p1}, LI3/b;->a()I

    .line 63
    .line 64
    .line 65
    move-result v4

    .line 66
    if-ne v3, v4, :cond_2

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_3
    const/4 v1, 0x0

    .line 70
    :goto_1
    check-cast v1, LI3/a;

    .line 71
    .line 72
    return-object v1
.end method

.method public final Pb(LI3/b;)Ly/h;
    .locals 2

    .line 1
    invoke-virtual {p0}, Ly/d;->M2()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Lx3/b;->a(Z)Ljava/lang/Boolean;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    sget-object v0, Ly/h$b;->a:Ly/h$b;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p1}, LI3/b;->d()Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-static {p1}, Lx3/g;->b(Ljava/util/Collection;)Ljava/util/Collection;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Ljava/util/List;

    .line 25
    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0}, Ly/d;->t()J

    .line 29
    .line 30
    .line 31
    move-result-wide v0

    .line 32
    invoke-virtual {p0, p1, v0, v1}, Ly/d;->Qb(Ljava/util/List;J)Ly/h;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    sget-object v0, Ly/h$a;->a:Ly/h$a;

    .line 38
    .line 39
    :goto_0
    return-object v0
.end method

.method public Q7(Lo1/b;Z)V
    .locals 2

    .line 1
    const-string v0, "filterWithMeta"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ly/d;->k:LE/d;

    .line 7
    .line 8
    invoke-virtual {p1}, Lo1/b;->b()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-static {v1}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0, v1, p2}, LE/d;->c(Ljava/util/List;Z)J

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Ly/d;->Bb()V

    .line 24
    .line 25
    .line 26
    if-eqz p2, :cond_0

    .line 27
    .line 28
    iget-object p2, p0, Ly/d;->o:Lm3/N;

    .line 29
    .line 30
    invoke-interface {p2}, Lm3/N;->getBackground()Lm3/P;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    new-instance v0, Ly/d$r;

    .line 35
    .line 36
    invoke-direct {v0, p0, p1}, Ly/d$r;-><init>(Ly/d;Lo1/b;)V

    .line 37
    .line 38
    .line 39
    invoke-interface {p2, v0}, Lm3/P;->d(Lt7/a;)V

    .line 40
    .line 41
    .line 42
    :cond_0
    return-void
.end method

.method public Q8()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/l;->V3(Ljava/lang/Boolean;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final Qb(Ljava/util/List;J)Ly/h;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;J)",
            "Ly/h;"
        }
    .end annotation

    .line 1
    sget-object v1, Ly/h$a;->a:Ly/h$a;

    .line 2
    .line 3
    sget-object v2, Ly/d;->r:LC3/n;

    .line 4
    .line 5
    :try_start_0
    sget-object v0, Ly/i;->e:Ly/i$a;

    .line 6
    .line 7
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    invoke-virtual {v0, v3}, Ly/i$a;->a(I)Le7/n;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Le7/n;->a()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    check-cast v3, Ly/i;

    .line 20
    .line 21
    invoke-virtual {v0}, Le7/n;->b()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, LC5/a;

    .line 26
    .line 27
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object v10

    .line 31
    :goto_0
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-eqz v4, :cond_0

    .line 36
    .line 37
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    move-object v7, v4

    .line 42
    check-cast v7, Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 43
    .line 44
    move-object v11, p0

    .line 45
    :try_start_1
    iget-object v4, v11, Ly/d;->o:Lm3/N;

    .line 46
    .line 47
    invoke-interface {v4}, Lm3/N;->getBackground()Lm3/P;

    .line 48
    .line 49
    .line 50
    move-result-object v12

    .line 51
    new-instance v13, Ly/d$t;

    .line 52
    .line 53
    move-object v4, v13

    .line 54
    move-object v5, v3

    .line 55
    move-object v6, p0

    .line 56
    move-wide/from16 v8, p2

    .line 57
    .line 58
    invoke-direct/range {v4 .. v9}, Ly/d$t;-><init>(Ly/i;Ly/d;Ljava/lang/String;J)V

    .line 59
    .line 60
    .line 61
    invoke-interface {v12, v13}, Lm3/P;->d(Lt7/a;)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :catchall_0
    move-exception v0

    .line 66
    goto :goto_2

    .line 67
    :catchall_1
    move-exception v0

    .line 68
    move-object v11, p0

    .line 69
    goto :goto_2

    .line 70
    :cond_0
    move-object v11, p0

    .line 71
    invoke-virtual {v3}, Ly/i;->a()V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0}, LC5/a;->a()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    check-cast v0, Ljava/lang/Boolean;

    .line 79
    .line 80
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-eqz v0, :cond_1

    .line 85
    .line 86
    sget-object v0, Ly/h$b;->a:Ly/h$b;

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_1
    sget-object v0, Ly/h$a;->a:Ly/h$a;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 90
    .line 91
    :goto_1
    return-object v0

    .line 92
    :goto_2
    new-instance v3, Ljava/lang/StringBuilder;

    .line 93
    .line 94
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 95
    .line 96
    .line 97
    const-string v4, "Upstreams "

    .line 98
    .line 99
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    move-object v4, p1

    .line 103
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    const-string v4, " validation failed"

    .line 107
    .line 108
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    invoke-interface {v2, v3, v0}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 116
    .line 117
    .line 118
    return-object v1
.end method

.method public R()Z
    .locals 1

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/l;->R()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x1

    .line 15
    :goto_0
    return v0
.end method

.method public R3(I)LI3/b;
    .locals 3

    .line 1
    invoke-virtual {p0}, Ly/d;->N1()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    move-object v2, v1

    .line 20
    check-cast v2, LI3/b;

    .line 21
    .line 22
    invoke-virtual {v2}, LI3/b;->a()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-ne v2, p1, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 v1, 0x0

    .line 30
    :goto_0
    check-cast v1, LI3/b;

    .line 31
    .line 32
    return-object v1
.end method

.method public R4(Ljava/lang/Long;)Z
    .locals 1

    .line 1
    new-instance v0, Ly/d$h;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ly/d$h;-><init>(Ly/d;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, v0}, Ly/d;->Cb(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public S3()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/l;->I3(Ljava/lang/Long;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public S7(Lp1/a;)Z
    .locals 1

    .line 1
    const-string v0, "filter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lp1/a;->c()Lcom/adguard/android/model/filter/FilterGroup;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    sget-object v0, Lcom/adguard/android/model/filter/FilterGroup;->Custom:Lcom/adguard/android/model/filter/FilterGroup;

    .line 11
    .line 12
    if-ne p1, v0, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    :goto_0
    return p1
.end method

.method public declared-synchronized T8(ILI3/c;)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "serverType"

    .line 3
    .line 4
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Ly/d;->f:LH3/f;

    .line 8
    .line 9
    invoke-interface {v0}, LH3/f;->w3()Ljava/util/Map;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    sget-object v0, Ly/d$c;->a:Ly/d$c;

    .line 16
    .line 17
    invoke-virtual {v0}, Ly/d$c;->v()Ljava/util/Map;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    :goto_0
    iget-object v1, p0, Ly/d;->f:LH3/f;

    .line 25
    .line 26
    invoke-static {v0}, Lf7/L;->w(Ljava/util/Map;)Ljava/util/Map;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    invoke-interface {v1, v0}, LH3/f;->A3(Ljava/util/Map;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    .line 39
    .line 40
    monitor-exit p0

    .line 41
    return-void

    .line 42
    :goto_1
    monitor-exit p0

    .line 43
    throw p1
.end method

.method public U()Z
    .locals 1

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/l;->U()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget-object v0, Ly/d$c;->a:Ly/d$c;

    .line 15
    .line 16
    invoke-virtual {v0}, Ly/d$c;->w()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    return v0
.end method

.method public U2(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string/jumbo v0, "value"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 8
    .line 9
    invoke-static {p1}, Lx3/g;->b(Ljava/util/Collection;)Ljava/util/Collection;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {v0, p1}, LE1/l;->U2(Ljava/util/List;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public V5()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lo1/b;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ly/d;->T9()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public W()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/l;->W()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Ly/d$c;->a:Ly/d$c;

    .line 10
    .line 11
    invoke-virtual {v0}, Ly/d$c;->g()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "<get-CUSTOM_BLOCKING_IPV4>(...)"

    .line 16
    .line 17
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-object v0
.end method

.method public W0(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string/jumbo v0, "value"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 8
    .line 9
    invoke-interface {v0, p1}, LE1/l;->W0(Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public W1()J
    .locals 2

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/l;->W1()Ljava/lang/Long;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget-object v0, Ly/d$c;->a:Ly/d$c;

    .line 15
    .line 16
    invoke-virtual {v0}, Ly/d$c;->k()J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    :goto_0
    return-wide v0
.end method

.method public X1()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;
    .locals 1

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/l;->X1()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Ly/d$c;->a:Ly/d$c;

    .line 10
    .line 11
    invoke-virtual {v0}, Ly/d$c;->r()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public X3()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/l;->Q3(Ljava/lang/Long;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public X7(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LE1/l;->P3(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public Z9(LI3/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ly/d;->j:LH3/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LH3/d;->r(LI3/b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public a()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ly/d;->e:LE1/i;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/i;->a()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Ly/d$c;->a:Ly/d$c;

    .line 10
    .line 11
    invoke-virtual {v0}, Ly/d$c;->b()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public a6()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/l;->M3(Ljava/lang/Boolean;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public ab()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/l;->U3(Ljava/lang/Boolean;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public declared-synchronized b1(Ljava/util/List;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "rules"

    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "disabledRules"

    .line 8
    .line 9
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0, p1}, Ly/d;->Eb(Ljava/util/List;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {p0, p2}, Ly/d;->Kb(Ljava/util/List;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    .line 17
    .line 18
    monitor-exit p0

    .line 19
    return-void

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    monitor-exit p0

    .line 22
    throw p1
.end method

.method public b5(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LE1/l;->M3(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public c()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ly/d;->e:LE1/i;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/i;->c()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Ly/d$c;->a:Ly/d$c;

    .line 10
    .line 11
    invoke-virtual {v0}, Ly/d$c;->j()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public ca(ZZ)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZZ)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ly/d;->C5()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string p1, "system://"

    .line 8
    .line 9
    invoke-static {p1}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    iget-object v0, p0, Ly/d;->c:Landroid/content/Context;

    .line 15
    .line 16
    invoke-static {v0, p1, p2}, Lcom/adguard/corelibs/network/CoreNetworkUtils;->getSystemDnsServers(Landroid/content/Context;ZZ)Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    if-nez p1, :cond_1

    .line 21
    .line 22
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    :cond_1
    return-object p1
.end method

.method public d()Z
    .locals 1

    .line 1
    iget-object v0, p0, Ly/d;->e:LE1/i;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/i;->d()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x1

    .line 15
    :goto_0
    return v0
.end method

.method public d2()Z
    .locals 1

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/l;->d2()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x1

    .line 15
    :goto_0
    return v0
.end method

.method public d6()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/l;->G3(Ljava/lang/Boolean;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public e1(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V
    .locals 1

    .line 1
    const-string/jumbo v0, "value"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 8
    .line 9
    invoke-interface {v0, p1}, LE1/l;->e1(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public e4()LI3/a;
    .locals 1

    .line 1
    iget-object v0, p0, Ly/d;->j:LH3/d;

    .line 2
    .line 3
    invoke-virtual {v0}, LH3/d;->k()LH3/d$c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LH3/d$c;->f()LI3/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public f1()J
    .locals 2

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/l;->f1()Ljava/lang/Long;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget-object v0, Ly/d$c;->a:Ly/d$c;

    .line 15
    .line 16
    invoke-virtual {v0}, Ly/d$c;->c()J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    :goto_0
    return-wide v0
.end method

.method public f7()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Ly/d;->V5()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    move-object v3, v2

    .line 25
    check-cast v3, Lo1/b;

    .line 26
    .line 27
    invoke-virtual {v3}, Lo1/b;->a()Lp1/a;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-virtual {p0, v3}, Ly/d;->S7(Lp1/a;)Z

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    if-eqz v3, :cond_0

    .line 36
    .line 37
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    .line 42
    .line 43
    const/16 v2, 0xa

    .line 44
    .line 45
    invoke-static {v1, v2}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 50
    .line 51
    .line 52
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    if-eqz v2, :cond_2

    .line 61
    .line 62
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    check-cast v2, Lo1/b;

    .line 67
    .line 68
    invoke-virtual {v2}, Lo1/b;->b()I

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    invoke-interface {v0, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_2
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    const/4 v2, 0x1

    .line 85
    xor-int/2addr v1, v2

    .line 86
    if-eqz v1, :cond_3

    .line 87
    .line 88
    iget-object v1, p0, Ly/d;->k:LE/d;

    .line 89
    .line 90
    invoke-virtual {v1, v0}, LE/d;->b(Ljava/util/List;)J

    .line 91
    .line 92
    .line 93
    :cond_3
    invoke-virtual {p0}, Ly/d;->Db()V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p0}, Ly/d;->D0()Z

    .line 97
    .line 98
    .line 99
    invoke-virtual {p0, v2}, Ly/d;->j2(Z)V

    .line 100
    .line 101
    .line 102
    return-void
.end method

.method public final fa(Z)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Ly/d;->d2()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-ne p1, v0, :cond_0

    .line 6
    .line 7
    sget-object p1, Ly/d;->r:LC3/n;

    .line 8
    .line 9
    const-string v0, "DNS module already enabled, skip changing enabled state"

    .line 10
    .line 11
    invoke-interface {p1, v0}, LC3/n;->debug(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    return p1

    .line 16
    :cond_0
    invoke-virtual {p0, p1}, Ly/d;->L6(Z)V

    .line 17
    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    return p1
.end method

.method public declared-synchronized g3(Ljava/lang/String;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "rule"

    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Ly/d;->c()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0, p1}, Lf7/q;->E0(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-direct {p0, v0}, Ly/d;->Kb(Ljava/util/List;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Ly/d;->a()Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {v0, p1}, Lf7/q;->E0(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-direct {p0, p1}, Ly/d;->Eb(Ljava/util/List;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    .line 28
    .line 29
    monitor-exit p0

    .line 30
    return-void

    .line 31
    :catchall_0
    move-exception p1

    .line 32
    monitor-exit p0

    .line 33
    throw p1
.end method

.method public g5()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/l;->T3(Ljava/lang/Boolean;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public g6(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LE1/l;->U3(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public g8()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/l;->F3(Lcom/adguard/android/storage/DnsFallbackUpstreamsType;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public declared-synchronized h0(Ljava/lang/String;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "rule"

    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Ly/d;->a()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0, p1}, Lf7/q;->I0(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-direct {p0, p1}, Ly/d;->Eb(Ljava/util/List;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    .line 17
    .line 18
    monitor-exit p0

    .line 19
    return-void

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    monitor-exit p0

    .line 22
    throw p1
.end method

.method public h8()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/l;->n0(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public i1(Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;)V
    .locals 1

    .line 1
    const-string/jumbo v0, "value"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 8
    .line 9
    invoke-interface {v0, p1}, LE1/l;->i1(Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public i2()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/l;->i2()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :cond_0
    return-object v0
.end method

.method public i3()Z
    .locals 1

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/l;->i3()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x1

    .line 15
    :goto_0
    return v0
.end method

.method public ia(Ljava/lang/String;)Z
    .locals 2

    .line 1
    const-string/jumbo v0, "value"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Ly/d$m;->e:Ly/d$m;

    .line 8
    .line 9
    new-instance v1, Ly/d$n;

    .line 10
    .line 11
    invoke-direct {v1, p0}, Ly/d$n;-><init>(Ly/d;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, p1, v0, v1}, Ly/d;->o7(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    return p1
.end method

.method public ib(Ljava/lang/String;)Ly/b;
    .locals 10

    .line 1
    const-string/jumbo v0, "url"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Ly/d;->k:LE/d;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, LE/d;->e(Ljava/lang/String;)Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/4 v1, 0x0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    return-object v1

    .line 17
    :cond_0
    new-instance v9, Ly/b;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;->getFilter_body()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {v0}, Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;->getMetadata()Lcom/adguard/flm/protobuf/FilterListMetadata;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    invoke-virtual {v2}, Lcom/adguard/flm/protobuf/FilterListMetadata;->getTitle()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    move-object v5, v2

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    move-object v5, v1

    .line 36
    :goto_0
    invoke-virtual {v0}, Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;->getMetadata()Lcom/adguard/flm/protobuf/FilterListMetadata;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    if-eqz v2, :cond_2

    .line 41
    .line 42
    invoke-virtual {v2}, Lcom/adguard/flm/protobuf/FilterListMetadata;->getDescription()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    move-object v6, v2

    .line 47
    goto :goto_1

    .line 48
    :cond_2
    move-object v6, v1

    .line 49
    :goto_1
    invoke-virtual {v0}, Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;->getMetadata()Lcom/adguard/flm/protobuf/FilterListMetadata;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    if-eqz v2, :cond_3

    .line 54
    .line 55
    invoke-virtual {v2}, Lcom/adguard/flm/protobuf/FilterListMetadata;->getVersion()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    move-object v7, v2

    .line 60
    goto :goto_2

    .line 61
    :cond_3
    move-object v7, v1

    .line 62
    :goto_2
    invoke-virtual {v0}, Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;->getMetadata()Lcom/adguard/flm/protobuf/FilterListMetadata;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    if-eqz v0, :cond_4

    .line 67
    .line 68
    invoke-virtual {v0}, Lcom/adguard/flm/protobuf/FilterListMetadata;->getHomepage()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    :cond_4
    move-object v8, v1

    .line 73
    move-object v2, v9

    .line 74
    move-object v4, p1

    .line 75
    invoke-direct/range {v2 .. v8}, Ly/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    return-object v9
.end method

.method public declared-synchronized j1(Ljava/lang/String;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "rule"

    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Ly/d;->a()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    monitor-exit p0

    .line 18
    return-void

    .line 19
    :cond_0
    :try_start_1
    invoke-virtual {p0}, Ly/d;->c()Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    monitor-exit p0

    .line 30
    return-void

    .line 31
    :cond_1
    :try_start_2
    invoke-virtual {p0}, Ly/d;->c()Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {v0, p1}, Lf7/q;->I0(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-direct {p0, p1}, Ly/d;->Kb(Ljava/util/List;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 40
    .line 41
    .line 42
    monitor-exit p0

    .line 43
    return-void

    .line 44
    :catchall_0
    move-exception p1

    .line 45
    monitor-exit p0

    .line 46
    throw p1
.end method

.method public j2(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Ly/d;->e:LE1/i;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LE1/i;->h(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public j4()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/l;->X3(Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public ka()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/l;->L3(Ljava/lang/Boolean;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public l4()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Ly/d$c;->a:Ly/d$c;

    .line 2
    .line 3
    invoke-virtual {v0}, Ly/d$c;->t()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public declared-synchronized m()Z
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Ly/d;->c()Ljava/util/List;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 7
    .line 8
    .line 9
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    monitor-exit p0

    .line 13
    const/4 v0, 0x0

    .line 14
    return v0

    .line 15
    :cond_0
    :try_start_1
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-direct {p0, v0}, Ly/d;->Kb(Ljava/util/List;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 20
    .line 21
    .line 22
    monitor-exit p0

    .line 23
    const/4 v0, 0x1

    .line 24
    return v0

    .line 25
    :catchall_0
    move-exception v0

    .line 26
    monitor-exit p0

    .line 27
    throw v0
.end method

.method public m3()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;
    .locals 2

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/l;->m3()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Ly/d$c;->a:Ly/d$c;

    .line 10
    .line 11
    invoke-virtual {v0}, Ly/d$c;->a()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "<get-AD_BLOCK_RULES_BLOCKING_MODE>(...)"

    .line 16
    .line 17
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-object v0
.end method

.method public m5(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LE1/l;->J3(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public mb(ZZZ)Ly/c$e;
    .locals 42

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    if-nez p3, :cond_0

    .line 8
    .line 9
    move/from16 v40, v1

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move/from16 v40, v2

    .line 13
    .line 14
    :goto_0
    invoke-virtual/range {p0 .. p0}, Ly/d;->D7()LI3/b;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    const/4 v4, 0x2

    .line 19
    const/4 v11, 0x0

    .line 20
    invoke-static {v0, v1, v2, v4, v11}, Ly/c$a;->a(Ly/c;ZZILjava/lang/Object;)Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object v35

    .line 24
    invoke-static {v0, v2, v2, v4, v11}, Ly/c$a;->a(Ly/c;ZZILjava/lang/Object;)Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object v36

    .line 28
    invoke-virtual/range {p0 .. p0}, Ly/d;->X1()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    sget-object v5, Lcom/adguard/android/storage/DnsFallbackUpstreamsType;->None:Lcom/adguard/android/storage/DnsFallbackUpstreamsType;

    .line 33
    .line 34
    if-ne v4, v5, :cond_1

    .line 35
    .line 36
    move v9, v1

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    move v9, v2

    .line 39
    :goto_1
    if-eqz v9, :cond_2

    .line 40
    .line 41
    move/from16 v19, v2

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_2
    invoke-virtual/range {p0 .. p0}, Ly/d;->x2()Z

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    move/from16 v19, v4

    .line 49
    .line 50
    :goto_2
    if-nez v3, :cond_3

    .line 51
    .line 52
    move v4, v1

    .line 53
    goto :goto_3

    .line 54
    :cond_3
    move v4, v2

    .line 55
    :goto_3
    invoke-virtual/range {p0 .. p0}, Ly/d;->t()J

    .line 56
    .line 57
    .line 58
    move-result-wide v5

    .line 59
    if-eqz v3, :cond_4

    .line 60
    .line 61
    invoke-virtual {v3}, LI3/b;->d()Ljava/util/List;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    if-eqz v1, :cond_4

    .line 66
    .line 67
    invoke-static {v1}, Lx3/g;->b(Ljava/util/Collection;)Ljava/util/Collection;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    check-cast v1, Ljava/util/List;

    .line 72
    .line 73
    move-object v7, v1

    .line 74
    goto :goto_4

    .line 75
    :cond_4
    move-object v7, v11

    .line 76
    :goto_4
    invoke-virtual/range {p0 .. p0}, Ly/d;->L()Ljava/util/List;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-static {v1}, Lx3/g;->b(Ljava/util/Collection;)Ljava/util/Collection;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    move-object v2, v1

    .line 85
    check-cast v2, Ljava/util/List;

    .line 86
    .line 87
    invoke-virtual/range {p0 .. p0}, Ly/d;->A0()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    sget-object v3, Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;->CustomDns:Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;

    .line 92
    .line 93
    if-ne v2, v3, :cond_5

    .line 94
    .line 95
    goto :goto_5

    .line 96
    :cond_5
    move-object v1, v11

    .line 97
    :goto_5
    move-object v8, v1

    .line 98
    check-cast v8, Ljava/util/List;

    .line 99
    .line 100
    invoke-virtual/range {p0 .. p0}, Ly/d;->J0()Ljava/util/List;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    invoke-static {v1}, Lx3/g;->b(Ljava/util/Collection;)Ljava/util/Collection;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    move-object v2, v1

    .line 109
    check-cast v2, Ljava/util/List;

    .line 110
    .line 111
    invoke-virtual/range {p0 .. p0}, Ly/d;->X1()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    sget-object v3, Lcom/adguard/android/storage/DnsFallbackUpstreamsType;->CustomDns:Lcom/adguard/android/storage/DnsFallbackUpstreamsType;

    .line 116
    .line 117
    if-ne v2, v3, :cond_6

    .line 118
    .line 119
    goto :goto_6

    .line 120
    :cond_6
    move-object v1, v11

    .line 121
    :goto_6
    move-object v10, v1

    .line 122
    check-cast v10, Ljava/util/List;

    .line 123
    .line 124
    invoke-virtual/range {p0 .. p0}, Ly/d;->P()Ljava/util/List;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-virtual/range {p0 .. p0}, Ly/d;->yb()Ljava/util/List;

    .line 129
    .line 130
    .line 131
    move-result-object v16

    .line 132
    invoke-virtual/range {p0 .. p0}, Ly/d;->J1()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 133
    .line 134
    .line 135
    move-result-object v17

    .line 136
    invoke-virtual/range {p0 .. p0}, Ly/d;->m3()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 137
    .line 138
    .line 139
    move-result-object v18

    .line 140
    xor-int/lit8 v20, p1, 0x1

    .line 141
    .line 142
    invoke-virtual/range {p0 .. p0}, Ly/d;->f1()J

    .line 143
    .line 144
    .line 145
    move-result-wide v22

    .line 146
    invoke-virtual/range {p0 .. p0}, Ly/d;->W()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v24

    .line 150
    invoke-virtual/range {p0 .. p0}, Ly/d;->B()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v25

    .line 154
    invoke-virtual/range {p0 .. p0}, Ly/d;->W1()J

    .line 155
    .line 156
    .line 157
    move-result-wide v26

    .line 158
    invoke-virtual/range {p0 .. p0}, Ly/d;->r0()Z

    .line 159
    .line 160
    .line 161
    move-result v28

    .line 162
    invoke-virtual/range {p0 .. p0}, Ly/d;->U()Z

    .line 163
    .line 164
    .line 165
    move-result v29

    .line 166
    invoke-virtual/range {p0 .. p0}, Ly/d;->r1()Z

    .line 167
    .line 168
    .line 169
    move-result v30

    .line 170
    invoke-virtual/range {p0 .. p0}, Ly/d;->G()Z

    .line 171
    .line 172
    .line 173
    move-result v31

    .line 174
    sget-object v2, Ly/d$c;->a:Ly/d$c;

    .line 175
    .line 176
    invoke-virtual {v2}, Ly/d$c;->n()Z

    .line 177
    .line 178
    .line 179
    move-result v32

    .line 180
    invoke-virtual/range {p0 .. p0}, Ly/d;->i2()Ljava/util/List;

    .line 181
    .line 182
    .line 183
    move-result-object v2

    .line 184
    invoke-static {v2}, Lx3/g;->b(Ljava/util/Collection;)Ljava/util/Collection;

    .line 185
    .line 186
    .line 187
    move-result-object v2

    .line 188
    check-cast v2, Ljava/util/List;

    .line 189
    .line 190
    if-nez v2, :cond_7

    .line 191
    .line 192
    invoke-virtual/range {p0 .. p0}, Ly/d;->l4()Ljava/util/List;

    .line 193
    .line 194
    .line 195
    move-result-object v2

    .line 196
    :cond_7
    move-object/from16 v33, v2

    .line 197
    .line 198
    invoke-virtual/range {p0 .. p0}, Ly/d;->l4()Ljava/util/List;

    .line 199
    .line 200
    .line 201
    move-result-object v34

    .line 202
    invoke-virtual/range {p0 .. p0}, Ly/d;->L2()Z

    .line 203
    .line 204
    .line 205
    move-result v37

    .line 206
    invoke-virtual/range {p0 .. p0}, Ly/d;->B1()Lcom/adguard/android/storage/FilterSecureDnsType;

    .line 207
    .line 208
    .line 209
    move-result-object v38

    .line 210
    invoke-virtual/range {p0 .. p0}, Ly/d;->E3()Z

    .line 211
    .line 212
    .line 213
    move-result v39

    .line 214
    new-instance v2, Ly/c$e;

    .line 215
    .line 216
    move-object v3, v2

    .line 217
    const-wide/16 v12, 0x7d0

    .line 218
    .line 219
    const-wide/16 v14, 0x5

    .line 220
    .line 221
    move-object/from16 v41, v11

    .line 222
    .line 223
    move-object v11, v1

    .line 224
    move/from16 v21, p1

    .line 225
    .line 226
    invoke-direct/range {v3 .. v40}, Ly/c$e;-><init>(ZJLjava/util/List;Ljava/util/List;ZLjava/util/List;Ljava/util/List;JJLjava/util/List;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;ZZZJLjava/lang/String;Ljava/lang/String;JZZZZZLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZLcom/adguard/android/storage/FilterSecureDnsType;ZZ)V

    .line 227
    .line 228
    .line 229
    invoke-virtual/range {p0 .. p0}, Ly/d;->d2()Z

    .line 230
    .line 231
    .line 232
    move-result v1

    .line 233
    if-eqz v1, :cond_8

    .line 234
    .line 235
    move-object v11, v2

    .line 236
    goto :goto_7

    .line 237
    :cond_8
    move-object/from16 v11, v41

    .line 238
    .line 239
    :goto_7
    return-object v11
.end method

.method public n0(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V
    .locals 1

    .line 1
    const-string/jumbo v0, "value"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 8
    .line 9
    invoke-interface {v0, p1}, LE1/l;->n0(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public n4()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/l;->K3(Ljava/lang/Boolean;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public n5(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LE1/l;->G3(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public n8(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Ly/d;->j:LH3/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LH3/d;->p(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic nb(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LT/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ly/d;->C7(LT/c;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public o3(Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string/jumbo v0, "url"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Ly/d;->o:Lm3/N;

    .line 8
    .line 9
    invoke-interface {v0}, Lm3/N;->getBackground()Lm3/P;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Ly/d$f;

    .line 14
    .line 15
    invoke-direct {v1, p0, p1}, Ly/d$f;-><init>(Ly/d;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public o4()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/l;->i1(Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public o6()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/l;->U2(Ljava/util/List;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final o7(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "Le7/E;",
            ">;)Z"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-lez v0, :cond_0

    .line 6
    .line 7
    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    check-cast p2, Ljava/lang/Boolean;

    .line 12
    .line 13
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    if-nez p2, :cond_0

    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    return p1

    .line 21
    :cond_0
    invoke-interface {p3, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    const/4 p1, 0x1

    .line 25
    return p1
.end method

.method public o9(Ly/b;)Lo1/b;
    .locals 12

    .line 1
    const-string v0, "filterInfo"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ly/b;->e()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p1}, Ly/b;->a()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    const/4 v2, 0x0

    .line 19
    if-lez v1, :cond_3

    .line 20
    .line 21
    iget-object v3, p0, Ly/d;->k:LE/d;

    .line 22
    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    const-string v0, ""

    .line 26
    .line 27
    :cond_0
    move-object v4, v0

    .line 28
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 29
    .line 30
    .line 31
    move-result-wide v0

    .line 32
    const/16 v5, 0x3e8

    .line 33
    .line 34
    int-to-long v5, v5

    .line 35
    div-long v5, v0, v5

    .line 36
    .line 37
    invoke-virtual {p1}, Ly/b;->a()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v9

    .line 41
    invoke-virtual {p1}, Ly/b;->c()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-lez v1, :cond_1

    .line 50
    .line 51
    move-object v10, v0

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    move-object v10, v2

    .line 54
    :goto_0
    invoke-virtual {p1}, Ly/b;->b()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-lez v0, :cond_2

    .line 63
    .line 64
    move-object v11, p1

    .line 65
    goto :goto_1

    .line 66
    :cond_2
    move-object v11, v2

    .line 67
    :goto_1
    const/4 v7, 0x1

    .line 68
    const/4 v8, 0x0

    .line 69
    invoke-virtual/range {v3 .. v11}, LE/d;->s(Ljava/lang/String;JZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/adguard/flm/protobuf/FullFilterList;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    goto :goto_4

    .line 74
    :cond_3
    if-eqz v0, :cond_6

    .line 75
    .line 76
    iget-object v1, p0, Ly/d;->k:LE/d;

    .line 77
    .line 78
    invoke-virtual {p1}, Ly/b;->c()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    .line 83
    .line 84
    .line 85
    move-result v4

    .line 86
    if-lez v4, :cond_4

    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_4
    move-object v3, v2

    .line 90
    :goto_2
    invoke-virtual {p1}, Ly/b;->b()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 95
    .line 96
    .line 97
    move-result v4

    .line 98
    if-lez v4, :cond_5

    .line 99
    .line 100
    goto :goto_3

    .line 101
    :cond_5
    move-object p1, v2

    .line 102
    :goto_3
    const/4 v4, 0x0

    .line 103
    invoke-virtual {v1, v0, v4, v3, p1}, LE/d;->q(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Lcom/adguard/flm/protobuf/FullFilterList;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    goto :goto_4

    .line 108
    :cond_6
    sget-object p1, Ly/d;->r:LC3/n;

    .line 109
    .line 110
    const-string v0, "DNS filter has no content and no URL"

    .line 111
    .line 112
    invoke-interface {p1, v0}, LC3/n;->error(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    move-object p1, v2

    .line 116
    :goto_4
    if-eqz p1, :cond_7

    .line 117
    .line 118
    invoke-virtual {p0}, Ly/d;->Bb()V

    .line 119
    .line 120
    .line 121
    goto :goto_5

    .line 122
    :cond_7
    move-object p1, v2

    .line 123
    :goto_5
    if-eqz p1, :cond_8

    .line 124
    .line 125
    invoke-static {p1}, LE/e;->d(Lcom/adguard/flm/protobuf/FullFilterList;)Lo1/b;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    :cond_8
    return-object v2
.end method

.method public oa(Ly/g;)V
    .locals 5

    .line 1
    const-string v0, "dnsSettings"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ly/g;->c()Ljava/lang/Boolean;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-virtual {p0}, Ly/d;->d2()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eq v1, v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0, v0}, Ly/d;->L6(Z)V

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-virtual {p1}, Ly/g;->a()Ljava/lang/Boolean;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    invoke-virtual {p0}, Ly/d;->i3()Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eq v1, v0, :cond_1

    .line 40
    .line 41
    invoke-virtual {p0, v0}, Ly/d;->m5(Z)V

    .line 42
    .line 43
    .line 44
    :cond_1
    invoke-virtual {p1}, Ly/g;->f()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    invoke-virtual {p0}, Ly/d;->X1()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    if-eq v1, v0, :cond_2

    .line 55
    .line 56
    invoke-virtual {p0, v0}, Ly/d;->F3(Lcom/adguard/android/storage/DnsFallbackUpstreamsType;)V

    .line 57
    .line 58
    .line 59
    :cond_2
    invoke-virtual {p1}, Ly/g;->e()Ljava/lang/Long;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    if-eqz v0, :cond_3

    .line 64
    .line 65
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 66
    .line 67
    .line 68
    move-result-wide v0

    .line 69
    invoke-virtual {p0}, Ly/d;->t()J

    .line 70
    .line 71
    .line 72
    move-result-wide v2

    .line 73
    cmp-long v2, v2, v0

    .line 74
    .line 75
    if-eqz v2, :cond_3

    .line 76
    .line 77
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {p0, v0}, Ly/d;->Nb(Ljava/lang/Long;)V

    .line 82
    .line 83
    .line 84
    :cond_3
    invoke-virtual {p1}, Ly/g;->d()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    if-eqz v0, :cond_4

    .line 89
    .line 90
    sget-object v1, Ly/c$c$a;->a:Ly/c$c$a;

    .line 91
    .line 92
    invoke-virtual {p0, v0, v1}, Ly/d;->xb(Ljava/lang/String;Ly/c$c;)Z

    .line 93
    .line 94
    .line 95
    :cond_4
    invoke-virtual {p1}, Ly/g;->b()Ljava/util/List;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    if-eqz p1, :cond_8

    .line 100
    .line 101
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    if-eqz v0, :cond_8

    .line 110
    .line 111
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    check-cast v0, Ly/b;

    .line 116
    .line 117
    invoke-virtual {p0}, Ly/d;->V5()Ljava/util/List;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    :cond_5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 126
    .line 127
    .line 128
    move-result v2

    .line 129
    if-eqz v2, :cond_6

    .line 130
    .line 131
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    move-object v3, v2

    .line 136
    check-cast v3, Lo1/b;

    .line 137
    .line 138
    invoke-virtual {v3}, Lo1/b;->a()Lp1/a;

    .line 139
    .line 140
    .line 141
    move-result-object v3

    .line 142
    invoke-virtual {v3}, Lp1/a;->k()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    invoke-virtual {v0}, Ly/b;->d()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v4

    .line 150
    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v3

    .line 154
    if-eqz v3, :cond_5

    .line 155
    .line 156
    goto :goto_1

    .line 157
    :cond_6
    const/4 v2, 0x0

    .line 158
    :goto_1
    check-cast v2, Lo1/b;

    .line 159
    .line 160
    if-eqz v2, :cond_7

    .line 161
    .line 162
    const/4 v0, 0x1

    .line 163
    invoke-virtual {p0, v2, v0}, Ly/d;->Q7(Lo1/b;Z)V

    .line 164
    .line 165
    .line 166
    goto :goto_0

    .line 167
    :cond_7
    invoke-virtual {p0, v0}, Ly/d;->o9(Ly/b;)Lo1/b;

    .line 168
    .line 169
    .line 170
    goto :goto_0

    .line 171
    :cond_8
    return-void
.end method

.method public ob(LI3/b;)Z
    .locals 4

    .line 1
    const-string v0, "server"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ly/d;->j:LH3/d;

    .line 7
    .line 8
    invoke-virtual {v0}, LH3/d;->k()LH3/d$c;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, LH3/d$c;->b()Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    instance-of v1, v0, Ljava/util/Collection;

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_2

    .line 37
    .line 38
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    check-cast v1, LI3/b;

    .line 43
    .line 44
    invoke-virtual {v1}, LI3/b;->a()I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    invoke-virtual {p1}, LI3/b;->a()I

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    if-ne v1, v3, :cond_1

    .line 53
    .line 54
    const/4 v2, 0x1

    .line 55
    :cond_2
    :goto_0
    return v2
.end method

.method public q4(I)LI3/a;
    .locals 3

    .line 1
    invoke-virtual {p0}, Ly/d;->u3()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    move-object v2, v1

    .line 20
    check-cast v2, LI3/a;

    .line 21
    .line 22
    invoke-virtual {v2}, LI3/a;->d()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-ne v2, p1, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 v1, 0x0

    .line 30
    :goto_0
    check-cast v1, LI3/a;

    .line 31
    .line 32
    return-object v1
.end method

.method public r0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/l;->r0()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget-object v0, Ly/d$c;->a:Ly/d$c;

    .line 15
    .line 16
    invoke-virtual {v0}, Ly/d$c;->d()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    return v0
.end method

.method public r1()Z
    .locals 1

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/l;->r1()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget-object v0, Ly/d$c;->a:Ly/d$c;

    .line 15
    .line 16
    invoke-virtual {v0}, Ly/d$c;->o()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    return v0
.end method

.method public r6(Lo1/b;ILjava/lang/String;)Lo1/b;
    .locals 10

    .line 1
    const-string p2, "filterWithMeta"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p2, "filterBody"

    .line 7
    .line 8
    invoke-static {p3, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Ly/d;->k:LE/d;

    .line 12
    .line 13
    invoke-virtual {p1}, Lo1/b;->a()Lp1/a;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-virtual {p2}, Lp1/a;->k()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    if-nez p2, :cond_0

    .line 22
    .line 23
    const-string p2, ""

    .line 24
    .line 25
    :cond_0
    move-object v1, p2

    .line 26
    invoke-virtual {p1}, Lo1/b;->a()Lp1/a;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    invoke-virtual {p2}, Lp1/a;->g()Ljava/util/Date;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    if-eqz p2, :cond_1

    .line 35
    .line 36
    invoke-virtual {p2}, Ljava/util/Date;->getTime()J

    .line 37
    .line 38
    .line 39
    move-result-wide v2

    .line 40
    const/16 p2, 0x3e8

    .line 41
    .line 42
    int-to-long v4, p2

    .line 43
    div-long/2addr v2, v4

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    const-wide/16 v2, 0x0

    .line 46
    .line 47
    :goto_0
    invoke-virtual {p1}, Lo1/b;->c()Lo1/a;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    invoke-virtual {p2}, Lo1/a;->a()Z

    .line 52
    .line 53
    .line 54
    move-result v4

    .line 55
    invoke-virtual {p1}, Lo1/b;->a()Lp1/a;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    invoke-virtual {p2}, Lp1/a;->h()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-interface {p2}, Ljava/lang/CharSequence;->length()I

    .line 64
    .line 65
    .line 66
    move-result v5

    .line 67
    const/4 v9, 0x0

    .line 68
    if-lez v5, :cond_2

    .line 69
    .line 70
    move-object v7, p2

    .line 71
    goto :goto_1

    .line 72
    :cond_2
    move-object v7, v9

    .line 73
    :goto_1
    invoke-virtual {p1}, Lo1/b;->a()Lp1/a;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-virtual {p1}, Lp1/a;->a()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    if-eqz p1, :cond_4

    .line 82
    .line 83
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 84
    .line 85
    .line 86
    move-result p2

    .line 87
    if-lez p2, :cond_3

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_3
    move-object p1, v9

    .line 91
    :goto_2
    move-object v8, p1

    .line 92
    goto :goto_3

    .line 93
    :cond_4
    move-object v8, v9

    .line 94
    :goto_3
    const/4 v5, 0x0

    .line 95
    move-object v6, p3

    .line 96
    invoke-virtual/range {v0 .. v8}, LE/d;->s(Ljava/lang/String;JZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/adguard/flm/protobuf/FullFilterList;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    if-nez p1, :cond_5

    .line 101
    .line 102
    return-object v9

    .line 103
    :cond_5
    invoke-virtual {p0}, Ly/d;->Bb()V

    .line 104
    .line 105
    .line 106
    invoke-static {p1}, LE/e;->d(Lcom/adguard/flm/protobuf/FullFilterList;)Lo1/b;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    return-object p1
.end method

.method public r8(LI3/b;)LI3/b;
    .locals 5

    .line 1
    const-string v0, "server"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Ly/d;->Pb(LI3/b;)Ly/h;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Ly/h$b;->a:Ly/h$b;

    .line 11
    .line 12
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v1, 0x0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    sget-object v0, Ly/d;->r:LC3/n;

    .line 20
    .line 21
    invoke-virtual {p1}, LI3/b;->a()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    new-instance v2, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v3, "Failed to validate server "

    .line 31
    .line 32
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-interface {v0, p1}, LC3/n;->debug(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    return-object v1

    .line 46
    :cond_0
    iget-object v0, p0, Ly/d;->j:LH3/d;

    .line 47
    .line 48
    invoke-virtual {v0}, LH3/d;->k()LH3/d$c;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {v0}, LH3/d$c;->b()Ljava/util/List;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-eqz v2, :cond_2

    .line 65
    .line 66
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    move-object v3, v2

    .line 71
    check-cast v3, LI3/b;

    .line 72
    .line 73
    invoke-virtual {v3}, LI3/b;->a()I

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    invoke-virtual {p1}, LI3/b;->a()I

    .line 78
    .line 79
    .line 80
    move-result v4

    .line 81
    if-ne v3, v4, :cond_1

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_2
    move-object v2, v1

    .line 85
    :goto_0
    check-cast v2, LI3/b;

    .line 86
    .line 87
    if-eqz v2, :cond_5

    .line 88
    .line 89
    iget-object v0, p0, Ly/d;->j:LH3/d;

    .line 90
    .line 91
    invoke-virtual {p1}, LI3/b;->a()I

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    invoke-virtual {p1}, LI3/b;->b()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    invoke-virtual {p1}, LI3/b;->d()Ljava/util/List;

    .line 100
    .line 101
    .line 102
    move-result-object v4

    .line 103
    invoke-virtual {v0, v2, v3, v4}, LH3/d;->s(ILjava/lang/String;Ljava/util/List;)V

    .line 104
    .line 105
    .line 106
    iget-object v0, p0, Ly/d;->j:LH3/d;

    .line 107
    .line 108
    invoke-virtual {v0}, LH3/d;->k()LH3/d$c;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-virtual {v0}, LH3/d$c;->b()Ljava/util/List;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    :cond_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 121
    .line 122
    .line 123
    move-result v2

    .line 124
    if-eqz v2, :cond_4

    .line 125
    .line 126
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    move-object v3, v2

    .line 131
    check-cast v3, LI3/b;

    .line 132
    .line 133
    invoke-virtual {v3}, LI3/b;->a()I

    .line 134
    .line 135
    .line 136
    move-result v3

    .line 137
    invoke-virtual {p1}, LI3/b;->a()I

    .line 138
    .line 139
    .line 140
    move-result v4

    .line 141
    if-ne v3, v4, :cond_3

    .line 142
    .line 143
    goto :goto_1

    .line 144
    :cond_4
    move-object v2, v1

    .line 145
    :goto_1
    check-cast v2, LI3/b;

    .line 146
    .line 147
    if-eqz v2, :cond_7

    .line 148
    .line 149
    iget-object p1, p0, Ly/d;->j:LH3/d;

    .line 150
    .line 151
    invoke-virtual {p1, v2}, LH3/d;->r(LI3/b;)V

    .line 152
    .line 153
    .line 154
    move-object v1, v2

    .line 155
    goto :goto_2

    .line 156
    :cond_5
    iget-object v0, p0, Ly/d;->j:LH3/d;

    .line 157
    .line 158
    invoke-virtual {p1}, LI3/b;->b()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    invoke-virtual {p1}, LI3/b;->d()Ljava/util/List;

    .line 163
    .line 164
    .line 165
    move-result-object v2

    .line 166
    if-nez v2, :cond_6

    .line 167
    .line 168
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 169
    .line 170
    .line 171
    move-result-object v2

    .line 172
    :cond_6
    invoke-virtual {p1}, LI3/b;->c()LI3/c;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    invoke-virtual {v0, v1, v2, p1}, LH3/d;->e(Ljava/lang/String;Ljava/util/List;LI3/c;)LI3/b;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    :cond_7
    :goto_2
    return-object v1
.end method

.method public r9(Ljava/util/List;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation

    .line 1
    const-string/jumbo v0, "value"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Ly/d$i;->e:Ly/d$i;

    .line 8
    .line 9
    new-instance v1, Ly/d$j;

    .line 10
    .line 11
    invoke-direct {v1, p0}, Ly/d$j;-><init>(Ly/d;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, p1, v0, v1}, Ly/d;->Ob(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    return p1
.end method

.method public s4()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/l;->W3(Ljava/util/List;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public bridge synthetic sb()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ly/d;->zb()LT/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public t()J
    .locals 2

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/l;->t()Ljava/lang/Long;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const-wide/16 v0, 0x1388

    .line 15
    .line 16
    :goto_0
    return-wide v0
.end method

.method public t0(I)Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Ly/d;->k:LE/d;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p1}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {v0, p1}, LE/d;->i(Ljava/util/List;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-static {p1}, Lf7/q;->n0(Ljava/util/List;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lcom/adguard/flm/protobuf/RulesCountByFilter;

    .line 20
    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/adguard/flm/protobuf/RulesCountByFilter;->getRules_count()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 p1, 0x0

    .line 33
    :goto_0
    return-object p1
.end method

.method public tb(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LE1/l;->O3(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public u3()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LI3/a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ly/d;->j:LH3/d;

    .line 2
    .line 3
    invoke-virtual {v0}, LH3/d;->k()LH3/d$c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LH3/d$c;->d()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public v(Lcom/adguard/android/storage/FilterSecureDnsType;)V
    .locals 1

    .line 1
    const-string/jumbo v0, "value"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 8
    .line 9
    invoke-interface {v0, p1}, LE1/l;->v(Lcom/adguard/android/storage/FilterSecureDnsType;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public v5(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LE1/l;->K3(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public w5(Lo1/b;)LD/c;
    .locals 4

    .line 1
    const-string v0, "filterWithMeta"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ly/d;->V5()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/4 v1, 0x0

    .line 15
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Lo1/b;

    .line 26
    .line 27
    invoke-virtual {v2}, Lo1/b;->b()I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    invoke-virtual {p1}, Lo1/b;->b()I

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    if-ne v2, v3, :cond_0

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    const/4 v1, -0x1

    .line 42
    :goto_1
    iget-object v0, p0, Ly/d;->k:LE/d;

    .line 43
    .line 44
    invoke-virtual {p1}, Lo1/b;->b()I

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-static {v2}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-virtual {v0, v2}, LE/d;->h(Ljava/util/List;)Ljava/util/List;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-static {v0}, Lf7/q;->n0(Ljava/util/List;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Lcom/adguard/flm/protobuf/FilterListRulesRaw;

    .line 65
    .line 66
    if-eqz v0, :cond_2

    .line 67
    .line 68
    invoke-virtual {v0}, Lcom/adguard/flm/protobuf/FilterListRulesRaw;->getRules()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    if-nez v0, :cond_3

    .line 73
    .line 74
    :cond_2
    const-string v0, ""

    .line 75
    .line 76
    :cond_3
    iget-object v2, p0, Ly/d;->k:LE/d;

    .line 77
    .line 78
    invoke-virtual {p1}, Lo1/b;->b()I

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-static {p1}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-virtual {v2, p1}, LE/d;->b(Ljava/util/List;)J

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0}, Ly/d;->Bb()V

    .line 94
    .line 95
    .line 96
    new-instance p1, LD/c;

    .line 97
    .line 98
    invoke-direct {p1, v1, v0}, LD/c;-><init>(ILjava/lang/String;)V

    .line 99
    .line 100
    .line 101
    return-object p1
.end method

.method public wa()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/l;->J3(Ljava/lang/Boolean;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final wb(Ljava/lang/String;J)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    new-instance v1, Lcom/adguard/dnslibs/proxy/UpstreamSettings;

    .line 3
    .line 4
    invoke-direct {v1}, Lcom/adguard/dnslibs/proxy/UpstreamSettings;-><init>()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {v1, p1}, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->setAddress(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const/4 p1, 0x2

    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-static {p0, v0, v0, p1, v2}, Ly/c$a;->a(Ly/c;ZZILjava/lang/Object;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {v1, p1}, Lcom/adguard/dnslibs/proxy/UpstreamSettings;->setBootstrap(Ljava/util/List;)V

    .line 17
    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    invoke-static {v1, p2, p3, p1, v0}, Lcom/adguard/dnslibs/proxy/DnsProxy;->testUpstream(Lcom/adguard/dnslibs/proxy/UpstreamSettings;JZZ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    .line 22
    .line 23
    move v0, p1

    .line 24
    :catchall_0
    return v0
.end method

.method public x2()Z
    .locals 1

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/l;->x2()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget-object v0, Ly/d$c;->a:Ly/d$c;

    .line 15
    .line 16
    invoke-virtual {v0}, Ly/d$c;->i()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    return v0
.end method

.method public final xb(Ljava/lang/String;Ly/c$c;)Z
    .locals 12

    .line 1
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    sget-object p1, Ly/d;->r:LC3/n;

    .line 9
    .line 10
    const-string p2, "Passed DNS server is empty"

    .line 11
    .line 12
    invoke-interface {p1, p2}, LC3/n;->debug(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return v1

    .line 16
    :cond_0
    sget-object v0, Ly/d;->r:LC3/n;

    .line 17
    .line 18
    new-instance v2, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 21
    .line 22
    .line 23
    const-string v3, "Try to choose DNS server with name/upstreams "

    .line 24
    .line 25
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-interface {v0, v2}, LC3/n;->debug(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const-string v2, "system"

    .line 39
    .line 40
    invoke-static {p1, v2}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    const/4 v3, 0x0

    .line 45
    const/4 v4, 0x1

    .line 46
    if-eqz v2, :cond_1

    .line 47
    .line 48
    invoke-virtual {p0, v3}, Ly/d;->Z9(LI3/b;)V

    .line 49
    .line 50
    .line 51
    const-string p1, "Selected System DNS server"

    .line 52
    .line 53
    invoke-interface {v0, p1}, LC3/n;->debug(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    return v4

    .line 57
    :cond_1
    invoke-virtual {p0}, Ly/d;->u3()Ljava/util/List;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    if-eqz v2, :cond_3

    .line 70
    .line 71
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    move-object v5, v2

    .line 76
    check-cast v5, LI3/a;

    .line 77
    .line 78
    iget-object v6, p0, Ly/d;->h:LF5/f;

    .line 79
    .line 80
    invoke-virtual {v5, v6}, LI3/a;->f(LF5/f;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v5

    .line 84
    invoke-static {v5, p1, v4}, LN8/o;->x(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 85
    .line 86
    .line 87
    move-result v5

    .line 88
    if-eqz v5, :cond_2

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_3
    move-object v2, v3

    .line 92
    :goto_0
    check-cast v2, LI3/a;

    .line 93
    .line 94
    if-eqz v2, :cond_5

    .line 95
    .line 96
    iget-object p2, p0, Ly/d;->j:LH3/d;

    .line 97
    .line 98
    invoke-virtual {p2}, LH3/d;->k()LH3/d$c;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-virtual {p2, v2, v0}, LH3/d;->l(LI3/a;LH3/d$c;)LI3/e;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    if-eqz p2, :cond_4

    .line 107
    .line 108
    invoke-virtual {p0, p2}, Ly/d;->Z9(LI3/b;)V

    .line 109
    .line 110
    .line 111
    sget-object p2, Ly/d;->r:LC3/n;

    .line 112
    .line 113
    new-instance v0, Ljava/lang/StringBuilder;

    .line 114
    .line 115
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 116
    .line 117
    .line 118
    const-string v1, "Selected DNS provider "

    .line 119
    .line 120
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    invoke-interface {p2, p1}, LC3/n;->debug(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    return v4

    .line 134
    :cond_4
    sget-object p2, Ly/d;->r:LC3/n;

    .line 135
    .line 136
    new-instance v0, Ljava/lang/StringBuilder;

    .line 137
    .line 138
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 139
    .line 140
    .line 141
    const-string v2, "No DNS server associated with "

    .line 142
    .line 143
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    const-string p1, " name"

    .line 150
    .line 151
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    invoke-interface {p2, p1}, LC3/n;->debug(Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    return v1

    .line 162
    :cond_5
    invoke-virtual {p0}, Ly/d;->N1()Ljava/util/List;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    :cond_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 171
    .line 172
    .line 173
    move-result v2

    .line 174
    if-eqz v2, :cond_7

    .line 175
    .line 176
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v2

    .line 180
    move-object v5, v2

    .line 181
    check-cast v5, LI3/b;

    .line 182
    .line 183
    invoke-virtual {v5}, LI3/b;->b()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v5

    .line 187
    sget-object v6, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 188
    .line 189
    invoke-virtual {v5, v6}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v5

    .line 193
    const-string/jumbo v7, "toLowerCase(...)"

    .line 194
    .line 195
    .line 196
    invoke-static {v5, v7}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {p1, v6}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v6

    .line 203
    invoke-static {v6, v7}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    invoke-static {v5, v6}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    move-result v5

    .line 210
    if-eqz v5, :cond_6

    .line 211
    .line 212
    goto :goto_1

    .line 213
    :cond_7
    move-object v2, v3

    .line 214
    :goto_1
    check-cast v2, LI3/b;

    .line 215
    .line 216
    const-string v0, "Selected DNS server: "

    .line 217
    .line 218
    if-eqz v2, :cond_8

    .line 219
    .line 220
    invoke-virtual {p0, v2}, Ly/d;->Z9(LI3/b;)V

    .line 221
    .line 222
    .line 223
    sget-object p1, Ly/d;->r:LC3/n;

    .line 224
    .line 225
    invoke-virtual {v2}, LI3/b;->b()Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object p2

    .line 229
    new-instance v1, Ljava/lang/StringBuilder;

    .line 230
    .line 231
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 232
    .line 233
    .line 234
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 235
    .line 236
    .line 237
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 238
    .line 239
    .line 240
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object p2

    .line 244
    invoke-interface {p1, p2}, LC3/n;->debug(Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    return v4

    .line 248
    :cond_8
    const-string v2, ","

    .line 249
    .line 250
    const/4 v5, 0x2

    .line 251
    invoke-static {p1, v2, v1, v5, v3}, Lx3/e;->e(Ljava/lang/CharSequence;Ljava/lang/String;ZILjava/lang/Object;)Ljava/util/List;

    .line 252
    .line 253
    .line 254
    move-result-object v2

    .line 255
    new-instance v5, Ljava/util/ArrayList;

    .line 256
    .line 257
    const/16 v6, 0xa

    .line 258
    .line 259
    invoke-static {v2, v6}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 260
    .line 261
    .line 262
    move-result v6

    .line 263
    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 264
    .line 265
    .line 266
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 267
    .line 268
    .line 269
    move-result-object v2

    .line 270
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 271
    .line 272
    .line 273
    move-result v6

    .line 274
    if-eqz v6, :cond_9

    .line 275
    .line 276
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    move-result-object v6

    .line 280
    check-cast v6, Ljava/lang/String;

    .line 281
    .line 282
    const-string v7, "://"

    .line 283
    .line 284
    invoke-static {v6, v7}, Lx3/v;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 285
    .line 286
    .line 287
    move-result-object v6

    .line 288
    invoke-interface {v5, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 289
    .line 290
    .line 291
    goto :goto_2

    .line 292
    :cond_9
    invoke-virtual {p0}, Ly/d;->N1()Ljava/util/List;

    .line 293
    .line 294
    .line 295
    move-result-object v2

    .line 296
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 297
    .line 298
    .line 299
    move-result-object v2

    .line 300
    :cond_a
    :goto_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 301
    .line 302
    .line 303
    move-result v6

    .line 304
    if-eqz v6, :cond_d

    .line 305
    .line 306
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object v6

    .line 310
    move-object v7, v6

    .line 311
    check-cast v7, LI3/b;

    .line 312
    .line 313
    invoke-virtual {v7}, LI3/b;->d()Ljava/util/List;

    .line 314
    .line 315
    .line 316
    move-result-object v7

    .line 317
    if-eqz v7, :cond_a

    .line 318
    .line 319
    invoke-interface {v7}, Ljava/util/Collection;->size()I

    .line 320
    .line 321
    .line 322
    move-result v8

    .line 323
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 324
    .line 325
    .line 326
    move-result v9

    .line 327
    if-eq v8, v9, :cond_b

    .line 328
    .line 329
    goto :goto_3

    .line 330
    :cond_b
    invoke-static {v7}, Lf7/q;->b1(Ljava/util/Collection;)Ljava/util/List;

    .line 331
    .line 332
    .line 333
    move-result-object v7

    .line 334
    invoke-interface {v5}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 335
    .line 336
    .line 337
    move-result-object v8

    .line 338
    :goto_4
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 339
    .line 340
    .line 341
    move-result v9

    .line 342
    if-eqz v9, :cond_e

    .line 343
    .line 344
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 345
    .line 346
    .line 347
    move-result-object v9

    .line 348
    invoke-interface {v7, v9}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 349
    .line 350
    .line 351
    move-result v10

    .line 352
    if-nez v10, :cond_c

    .line 353
    .line 354
    goto :goto_3

    .line 355
    :cond_c
    invoke-interface {v7, v9}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 356
    .line 357
    .line 358
    goto :goto_4

    .line 359
    :cond_d
    move-object v6, v3

    .line 360
    :cond_e
    check-cast v6, LI3/b;

    .line 361
    .line 362
    if-eqz v6, :cond_f

    .line 363
    .line 364
    invoke-virtual {p0, v6}, Ly/d;->Z9(LI3/b;)V

    .line 365
    .line 366
    .line 367
    sget-object p1, Ly/d;->r:LC3/n;

    .line 368
    .line 369
    invoke-virtual {v6}, LI3/b;->b()Ljava/lang/String;

    .line 370
    .line 371
    .line 372
    move-result-object p2

    .line 373
    new-instance v1, Ljava/lang/StringBuilder;

    .line 374
    .line 375
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 376
    .line 377
    .line 378
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 379
    .line 380
    .line 381
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 382
    .line 383
    .line 384
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    move-result-object p2

    .line 388
    invoke-interface {p1, p2}, LC3/n;->debug(Ljava/lang/String;)V

    .line 389
    .line 390
    .line 391
    return v4

    .line 392
    :cond_f
    invoke-virtual {p0}, Ly/d;->u3()Ljava/util/List;

    .line 393
    .line 394
    .line 395
    move-result-object v0

    .line 396
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 397
    .line 398
    .line 399
    move-result-object v0

    .line 400
    :cond_10
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 401
    .line 402
    .line 403
    move-result v2

    .line 404
    if-eqz v2, :cond_16

    .line 405
    .line 406
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 407
    .line 408
    .line 409
    move-result-object v2

    .line 410
    check-cast v2, LI3/a;

    .line 411
    .line 412
    invoke-virtual {v2}, LI3/a;->g()Ljava/util/List;

    .line 413
    .line 414
    .line 415
    move-result-object v6

    .line 416
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 417
    .line 418
    .line 419
    move-result-object v6

    .line 420
    :cond_11
    :goto_5
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 421
    .line 422
    .line 423
    move-result v7

    .line 424
    if-eqz v7, :cond_14

    .line 425
    .line 426
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 427
    .line 428
    .line 429
    move-result-object v7

    .line 430
    move-object v8, v7

    .line 431
    check-cast v8, LI3/e;

    .line 432
    .line 433
    invoke-virtual {v8}, LI3/b;->d()Ljava/util/List;

    .line 434
    .line 435
    .line 436
    move-result-object v8

    .line 437
    if-eqz v8, :cond_11

    .line 438
    .line 439
    invoke-interface {v8}, Ljava/util/Collection;->size()I

    .line 440
    .line 441
    .line 442
    move-result v9

    .line 443
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 444
    .line 445
    .line 446
    move-result v10

    .line 447
    if-eq v9, v10, :cond_12

    .line 448
    .line 449
    goto :goto_5

    .line 450
    :cond_12
    invoke-static {v8}, Lf7/q;->b1(Ljava/util/Collection;)Ljava/util/List;

    .line 451
    .line 452
    .line 453
    move-result-object v8

    .line 454
    invoke-interface {v5}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 455
    .line 456
    .line 457
    move-result-object v9

    .line 458
    :goto_6
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 459
    .line 460
    .line 461
    move-result v10

    .line 462
    if-eqz v10, :cond_15

    .line 463
    .line 464
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 465
    .line 466
    .line 467
    move-result-object v10

    .line 468
    invoke-interface {v8, v10}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 469
    .line 470
    .line 471
    move-result v11

    .line 472
    if-nez v11, :cond_13

    .line 473
    .line 474
    goto :goto_5

    .line 475
    :cond_13
    invoke-interface {v8, v10}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 476
    .line 477
    .line 478
    goto :goto_6

    .line 479
    :cond_14
    move-object v7, v3

    .line 480
    :cond_15
    check-cast v7, LI3/e;

    .line 481
    .line 482
    if-eqz v7, :cond_10

    .line 483
    .line 484
    invoke-virtual {p0, v7}, Ly/d;->Z9(LI3/b;)V

    .line 485
    .line 486
    .line 487
    sget-object p1, Ly/d;->r:LC3/n;

    .line 488
    .line 489
    iget-object p2, p0, Ly/d;->h:LF5/f;

    .line 490
    .line 491
    invoke-virtual {v2, p2}, LI3/a;->f(LF5/f;)Ljava/lang/String;

    .line 492
    .line 493
    .line 494
    move-result-object p2

    .line 495
    new-instance v0, Ljava/lang/StringBuilder;

    .line 496
    .line 497
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 498
    .line 499
    .line 500
    const-string v1, "Selected DNS provider: "

    .line 501
    .line 502
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 503
    .line 504
    .line 505
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 506
    .line 507
    .line 508
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 509
    .line 510
    .line 511
    move-result-object p2

    .line 512
    invoke-interface {p1, p2}, LC3/n;->debug(Ljava/lang/String;)V

    .line 513
    .line 514
    .line 515
    return v4

    .line 516
    :cond_16
    invoke-static {v5}, Lg/g;->a(Ljava/util/List;)LI3/c;

    .line 517
    .line 518
    .line 519
    move-result-object v0

    .line 520
    if-nez v0, :cond_17

    .line 521
    .line 522
    sget-object p1, Ly/d;->r:LC3/n;

    .line 523
    .line 524
    const-string p2, "Received incorrect DNS server name or DNS server type"

    .line 525
    .line 526
    invoke-interface {p1, p2}, LC3/n;->debug(Ljava/lang/String;)V

    .line 527
    .line 528
    .line 529
    return v1

    .line 530
    :cond_17
    instance-of v1, p2, Ly/c$c$b;

    .line 531
    .line 532
    if-eqz v1, :cond_18

    .line 533
    .line 534
    check-cast p2, Ly/c$c$b;

    .line 535
    .line 536
    invoke-virtual {p2}, Ly/c$c$b;->a()Ljava/lang/String;

    .line 537
    .line 538
    .line 539
    move-result-object p1

    .line 540
    goto :goto_7

    .line 541
    :cond_18
    instance-of p2, p2, Ly/c$c$a;

    .line 542
    .line 543
    if-eqz p2, :cond_19

    .line 544
    .line 545
    :goto_7
    iget-object p2, p0, Ly/d;->j:LH3/d;

    .line 546
    .line 547
    invoke-virtual {p2, p1, v5, v0}, LH3/d;->e(Ljava/lang/String;Ljava/util/List;LI3/c;)LI3/b;

    .line 548
    .line 549
    .line 550
    sget-object p2, Ly/d;->r:LC3/n;

    .line 551
    .line 552
    new-instance v0, Ljava/lang/StringBuilder;

    .line 553
    .line 554
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 555
    .line 556
    .line 557
    const-string v1, "DNS server "

    .line 558
    .line 559
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 560
    .line 561
    .line 562
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 563
    .line 564
    .line 565
    const-string p1, " selected"

    .line 566
    .line 567
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 568
    .line 569
    .line 570
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 571
    .line 572
    .line 573
    move-result-object p1

    .line 574
    invoke-interface {p2, p1}, LC3/n;->debug(Ljava/lang/String;)V

    .line 575
    .line 576
    .line 577
    return v4

    .line 578
    :cond_19
    new-instance p1, Le7/l;

    .line 579
    .line 580
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 581
    .line 582
    .line 583
    throw p1
.end method

.method public final yb()Ljava/util/List;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adguard/dnslibs/proxy/FilterParams;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ly/d;->i3()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0

    .line 12
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 15
    .line 16
    .line 17
    new-instance v1, Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 20
    .line 21
    .line 22
    new-instance v2, Ljava/io/File;

    .line 23
    .line 24
    iget-object v3, p0, Ly/d;->c:Landroid/content/Context;

    .line 25
    .line 26
    invoke-virtual {v3}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    const-string v4, "dns_filters"

    .line 31
    .line 32
    invoke-direct {v2, v3, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2}, Ljava/io/File;->mkdirs()Z

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, Ly/d;->V5()Ljava/util/List;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    new-instance v4, Ljava/util/ArrayList;

    .line 43
    .line 44
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 45
    .line 46
    .line 47
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    :cond_1
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 52
    .line 53
    .line 54
    move-result v5

    .line 55
    if-eqz v5, :cond_2

    .line 56
    .line 57
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    move-object v6, v5

    .line 62
    check-cast v6, Lo1/b;

    .line 63
    .line 64
    invoke-virtual {v6}, Lo1/b;->c()Lo1/a;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    invoke-virtual {v6}, Lo1/a;->a()Z

    .line 69
    .line 70
    .line 71
    move-result v6

    .line 72
    if-eqz v6, :cond_1

    .line 73
    .line 74
    invoke-interface {v4, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_2
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 83
    .line 84
    .line 85
    move-result v4

    .line 86
    if-eqz v4, :cond_5

    .line 87
    .line 88
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    check-cast v4, Lo1/b;

    .line 93
    .line 94
    new-instance v5, Ljava/io/File;

    .line 95
    .line 96
    invoke-virtual {v4}, Lo1/b;->b()I

    .line 97
    .line 98
    .line 99
    move-result v6

    .line 100
    new-instance v7, Ljava/lang/StringBuilder;

    .line 101
    .line 102
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 103
    .line 104
    .line 105
    const-string v8, "filter_"

    .line 106
    .line 107
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    const-string v6, ".txt"

    .line 114
    .line 115
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v6

    .line 122
    invoke-direct {v5, v2, v6}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    iget-object v6, p0, Ly/d;->k:LE/d;

    .line 126
    .line 127
    invoke-virtual {v4}, Lo1/b;->b()I

    .line 128
    .line 129
    .line 130
    move-result v7

    .line 131
    invoke-virtual {v5}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v8

    .line 135
    const-string v9, "getAbsolutePath(...)"

    .line 136
    .line 137
    invoke-static {v8, v9}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v6, v7, v8}, LE/d;->t(ILjava/lang/String;)Z

    .line 141
    .line 142
    .line 143
    move-result v6

    .line 144
    const/4 v7, 0x0

    .line 145
    if-eqz v6, :cond_3

    .line 146
    .line 147
    invoke-virtual {v5}, Ljava/io/File;->exists()Z

    .line 148
    .line 149
    .line 150
    move-result v6

    .line 151
    if-eqz v6, :cond_3

    .line 152
    .line 153
    new-instance v6, Lcom/adguard/dnslibs/proxy/FilterParams;

    .line 154
    .line 155
    invoke-virtual {v4}, Lo1/b;->b()I

    .line 156
    .line 157
    .line 158
    move-result v4

    .line 159
    invoke-virtual {v5}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v5

    .line 163
    invoke-direct {v6, v4, v5, v7}, Lcom/adguard/dnslibs/proxy/FilterParams;-><init>(ILjava/lang/String;Z)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    goto :goto_1

    .line 170
    :cond_3
    invoke-virtual {v5}, Ljava/io/File;->exists()Z

    .line 171
    .line 172
    .line 173
    move-result v6

    .line 174
    if-eqz v6, :cond_4

    .line 175
    .line 176
    invoke-virtual {v5}, Ljava/io/File;->length()J

    .line 177
    .line 178
    .line 179
    move-result-wide v8

    .line 180
    const-wide/16 v10, 0x0

    .line 181
    .line 182
    cmp-long v6, v8, v10

    .line 183
    .line 184
    if-lez v6, :cond_4

    .line 185
    .line 186
    sget-object v6, Ly/d;->r:LC3/n;

    .line 187
    .line 188
    invoke-virtual {v4}, Lo1/b;->b()I

    .line 189
    .line 190
    .line 191
    move-result v8

    .line 192
    new-instance v9, Ljava/lang/StringBuilder;

    .line 193
    .line 194
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 195
    .line 196
    .line 197
    const-string v10, "Reusing existing DNS filter "

    .line 198
    .line 199
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 200
    .line 201
    .line 202
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 203
    .line 204
    .line 205
    const-string v8, ": rules not available in FLM DB"

    .line 206
    .line 207
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 208
    .line 209
    .line 210
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v8

    .line 214
    invoke-interface {v6, v8}, LC3/n;->warn(Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    new-instance v6, Lcom/adguard/dnslibs/proxy/FilterParams;

    .line 218
    .line 219
    invoke-virtual {v4}, Lo1/b;->b()I

    .line 220
    .line 221
    .line 222
    move-result v4

    .line 223
    invoke-virtual {v5}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v5

    .line 227
    invoke-direct {v6, v4, v5, v7}, Lcom/adguard/dnslibs/proxy/FilterParams;-><init>(ILjava/lang/String;Z)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 231
    .line 232
    .line 233
    goto/16 :goto_1

    .line 234
    .line 235
    :cond_4
    sget-object v5, Ly/d;->r:LC3/n;

    .line 236
    .line 237
    invoke-virtual {v4}, Lo1/b;->b()I

    .line 238
    .line 239
    .line 240
    move-result v6

    .line 241
    new-instance v7, Ljava/lang/StringBuilder;

    .line 242
    .line 243
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 244
    .line 245
    .line 246
    const-string v8, "Skipping DNS filter "

    .line 247
    .line 248
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 249
    .line 250
    .line 251
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 252
    .line 253
    .line 254
    const-string v6, ": rules not available on disk"

    .line 255
    .line 256
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 257
    .line 258
    .line 259
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v6

    .line 263
    invoke-interface {v5, v6}, LC3/n;->warn(Ljava/lang/String;)V

    .line 264
    .line 265
    .line 266
    invoke-virtual {v4}, Lo1/b;->b()I

    .line 267
    .line 268
    .line 269
    move-result v4

    .line 270
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 271
    .line 272
    .line 273
    move-result-object v4

    .line 274
    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 275
    .line 276
    .line 277
    goto/16 :goto_1

    .line 278
    .line 279
    :cond_5
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 280
    .line 281
    .line 282
    move-result v2

    .line 283
    const/4 v3, 0x1

    .line 284
    xor-int/2addr v2, v3

    .line 285
    if-eqz v2, :cond_6

    .line 286
    .line 287
    iget-object v2, p0, Ly/d;->o:Lm3/N;

    .line 288
    .line 289
    invoke-interface {v2}, Lm3/N;->getBackground()Lm3/P;

    .line 290
    .line 291
    .line 292
    move-result-object v2

    .line 293
    new-instance v4, Ly/d$e;

    .line 294
    .line 295
    invoke-direct {v4, v1, p0}, Ly/d$e;-><init>(Ljava/util/List;Ly/d;)V

    .line 296
    .line 297
    .line 298
    invoke-interface {v2, v4}, Lm3/P;->d(Lt7/a;)V

    .line 299
    .line 300
    .line 301
    :cond_6
    invoke-virtual {p0}, Ly/d;->d()Z

    .line 302
    .line 303
    .line 304
    move-result v1

    .line 305
    if-eqz v1, :cond_7

    .line 306
    .line 307
    new-instance v1, Lcom/adguard/dnslibs/proxy/FilterParams;

    .line 308
    .line 309
    const/4 v2, -0x1

    .line 310
    invoke-direct {p0}, Ly/d;->Ab()Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object v4

    .line 314
    invoke-direct {v1, v2, v4, v3}, Lcom/adguard/dnslibs/proxy/FilterParams;-><init>(ILjava/lang/String;Z)V

    .line 315
    .line 316
    .line 317
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 318
    .line 319
    .line 320
    :cond_7
    return-object v0
.end method

.method public z9()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly/d;->d:LE1/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/l;->P3(Ljava/lang/Boolean;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public za(Ljava/lang/Long;)Z
    .locals 1

    .line 1
    new-instance v0, Ly/d$o;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ly/d$o;-><init>(Ly/d;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, v0}, Ly/d;->Cb(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public zb()LT/c;
    .locals 40

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Ljava/io/File;

    .line 4
    .line 5
    iget-object v2, v0, Ly/d;->c:Landroid/content/Context;

    .line 6
    .line 7
    invoke-virtual {v2}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    const-string v3, "dns_filters"

    .line 12
    .line 13
    invoke-direct {v1, v2, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/io/File;->mkdirs()Z

    .line 17
    .line 18
    .line 19
    invoke-virtual/range {p0 .. p0}, Ly/d;->d2()Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    invoke-virtual/range {p0 .. p0}, Ly/d;->i3()Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    iget-object v2, v0, Ly/d;->f:LH3/f;

    .line 36
    .line 37
    invoke-interface {v2}, LH3/f;->y3()Ljava/lang/Integer;

    .line 38
    .line 39
    .line 40
    move-result-object v6

    .line 41
    invoke-virtual/range {p0 .. p0}, Ly/d;->N1()Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object v8

    .line 45
    iget-object v2, v0, Ly/d;->f:LH3/f;

    .line 46
    .line 47
    invoke-interface {v2}, LH3/f;->w3()Ljava/util/Map;

    .line 48
    .line 49
    .line 50
    move-result-object v9

    .line 51
    invoke-virtual/range {p0 .. p0}, Ly/d;->X1()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;

    .line 52
    .line 53
    .line 54
    move-result-object v10

    .line 55
    invoke-virtual/range {p0 .. p0}, Ly/d;->J0()Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object v11

    .line 59
    invoke-virtual/range {p0 .. p0}, Ly/d;->L()Ljava/util/List;

    .line 60
    .line 61
    .line 62
    move-result-object v12

    .line 63
    invoke-virtual/range {p0 .. p0}, Ly/d;->P()Ljava/util/List;

    .line 64
    .line 65
    .line 66
    move-result-object v13

    .line 67
    invoke-virtual/range {p0 .. p0}, Ly/d;->x2()Z

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 72
    .line 73
    .line 74
    move-result-object v14

    .line 75
    invoke-virtual/range {p0 .. p0}, Ly/d;->J1()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 76
    .line 77
    .line 78
    move-result-object v15

    .line 79
    invoke-virtual/range {p0 .. p0}, Ly/d;->m3()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 80
    .line 81
    .line 82
    move-result-object v16

    .line 83
    invoke-virtual/range {p0 .. p0}, Ly/d;->t()J

    .line 84
    .line 85
    .line 86
    move-result-wide v2

    .line 87
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 88
    .line 89
    .line 90
    move-result-object v17

    .line 91
    invoke-virtual/range {p0 .. p0}, Ly/d;->f1()J

    .line 92
    .line 93
    .line 94
    move-result-wide v2

    .line 95
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 96
    .line 97
    .line 98
    move-result-object v18

    .line 99
    invoke-virtual/range {p0 .. p0}, Ly/d;->W()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v19

    .line 103
    invoke-virtual/range {p0 .. p0}, Ly/d;->B()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v20

    .line 107
    invoke-virtual/range {p0 .. p0}, Ly/d;->W1()J

    .line 108
    .line 109
    .line 110
    move-result-wide v2

    .line 111
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 112
    .line 113
    .line 114
    move-result-object v21

    .line 115
    invoke-virtual/range {p0 .. p0}, Ly/d;->d()Z

    .line 116
    .line 117
    .line 118
    move-result v2

    .line 119
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 120
    .line 121
    .line 122
    move-result-object v22

    .line 123
    invoke-virtual/range {p0 .. p0}, Ly/d;->a()Ljava/util/List;

    .line 124
    .line 125
    .line 126
    move-result-object v23

    .line 127
    invoke-virtual/range {p0 .. p0}, Ly/d;->c()Ljava/util/List;

    .line 128
    .line 129
    .line 130
    move-result-object v24

    .line 131
    invoke-virtual/range {p0 .. p0}, Ly/d;->A0()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;

    .line 132
    .line 133
    .line 134
    move-result-object v25

    .line 135
    invoke-direct/range {p0 .. p0}, Ly/d;->T9()Ljava/util/List;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    new-instance v7, Ljava/util/ArrayList;

    .line 140
    .line 141
    const/16 v3, 0xa

    .line 142
    .line 143
    invoke-static {v2, v3}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 144
    .line 145
    .line 146
    move-result v3

    .line 147
    invoke-direct {v7, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 148
    .line 149
    .line 150
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 155
    .line 156
    .line 157
    move-result v3

    .line 158
    if-eqz v3, :cond_0

    .line 159
    .line 160
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    check-cast v3, Lo1/b;

    .line 165
    .line 166
    move-object/from16 v26, v2

    .line 167
    .line 168
    new-instance v2, Ljava/io/File;

    .line 169
    .line 170
    move-object/from16 v37, v15

    .line 171
    .line 172
    invoke-virtual {v3}, Lo1/b;->b()I

    .line 173
    .line 174
    .line 175
    move-result v15

    .line 176
    move-object/from16 v38, v14

    .line 177
    .line 178
    new-instance v14, Ljava/lang/StringBuilder;

    .line 179
    .line 180
    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    .line 181
    .line 182
    .line 183
    move-object/from16 v39, v13

    .line 184
    .line 185
    const-string v13, "filter_"

    .line 186
    .line 187
    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 188
    .line 189
    .line 190
    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 191
    .line 192
    .line 193
    const-string v13, ".txt"

    .line 194
    .line 195
    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v13

    .line 202
    invoke-direct {v2, v1, v13}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v2

    .line 209
    iget-object v13, v0, Ly/d;->k:LE/d;

    .line 210
    .line 211
    invoke-virtual {v3}, Lo1/b;->b()I

    .line 212
    .line 213
    .line 214
    move-result v14

    .line 215
    invoke-static {v2}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {v13, v14, v2}, LE/d;->t(ILjava/lang/String;)Z

    .line 219
    .line 220
    .line 221
    invoke-static {v3, v2}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 222
    .line 223
    .line 224
    move-result-object v2

    .line 225
    invoke-interface {v7, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 226
    .line 227
    .line 228
    move-object/from16 v2, v26

    .line 229
    .line 230
    move-object/from16 v15, v37

    .line 231
    .line 232
    move-object/from16 v14, v38

    .line 233
    .line 234
    move-object/from16 v13, v39

    .line 235
    .line 236
    goto :goto_0

    .line 237
    :cond_0
    move-object/from16 v39, v13

    .line 238
    .line 239
    move-object/from16 v38, v14

    .line 240
    .line 241
    move-object/from16 v37, v15

    .line 242
    .line 243
    invoke-virtual/range {p0 .. p0}, Ly/d;->r0()Z

    .line 244
    .line 245
    .line 246
    move-result v1

    .line 247
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 248
    .line 249
    .line 250
    move-result-object v27

    .line 251
    invoke-virtual/range {p0 .. p0}, Ly/d;->U()Z

    .line 252
    .line 253
    .line 254
    move-result v1

    .line 255
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 256
    .line 257
    .line 258
    move-result-object v28

    .line 259
    invoke-virtual/range {p0 .. p0}, Ly/d;->r1()Z

    .line 260
    .line 261
    .line 262
    move-result v1

    .line 263
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 264
    .line 265
    .line 266
    move-result-object v29

    .line 267
    invoke-virtual/range {p0 .. p0}, Ly/d;->G()Z

    .line 268
    .line 269
    .line 270
    move-result v1

    .line 271
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 272
    .line 273
    .line 274
    move-result-object v30

    .line 275
    invoke-virtual/range {p0 .. p0}, Ly/d;->M2()Z

    .line 276
    .line 277
    .line 278
    move-result v1

    .line 279
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 280
    .line 281
    .line 282
    move-result-object v31

    .line 283
    invoke-virtual/range {p0 .. p0}, Ly/d;->i2()Ljava/util/List;

    .line 284
    .line 285
    .line 286
    move-result-object v32

    .line 287
    invoke-virtual/range {p0 .. p0}, Ly/d;->L2()Z

    .line 288
    .line 289
    .line 290
    move-result v1

    .line 291
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 292
    .line 293
    .line 294
    move-result-object v33

    .line 295
    invoke-virtual/range {p0 .. p0}, Ly/d;->B1()Lcom/adguard/android/storage/FilterSecureDnsType;

    .line 296
    .line 297
    .line 298
    move-result-object v34

    .line 299
    invoke-virtual/range {p0 .. p0}, Ly/d;->E3()Z

    .line 300
    .line 301
    .line 302
    move-result v1

    .line 303
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 304
    .line 305
    .line 306
    move-result-object v35

    .line 307
    invoke-virtual/range {p0 .. p0}, Ly/d;->R()Z

    .line 308
    .line 309
    .line 310
    move-result v1

    .line 311
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 312
    .line 313
    .line 314
    move-result-object v36

    .line 315
    new-instance v1, LT/c;

    .line 316
    .line 317
    move-object v3, v1

    .line 318
    const/4 v2, 0x0

    .line 319
    move-object/from16 v26, v7

    .line 320
    .line 321
    move-object v7, v2

    .line 322
    invoke-direct/range {v3 .. v36}, LT/c;-><init>(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;LC5/b;Ljava/util/List;Ljava/util/Map;Lcom/adguard/android/storage/DnsFallbackUpstreamsType;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;Lcom/adguard/android/storage/FilterSecureDnsType;Ljava/lang/Boolean;Ljava/lang/Boolean;)V

    .line 323
    .line 324
    .line 325
    return-object v1
.end method
