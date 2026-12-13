.class public final LJ/j;
.super Ljava/lang/Object;
.source "HttpsFilteringManagerImpl.kt"

# interfaces
.implements LJ/i;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ/j$c;,
        LJ/j$d;,
        LJ/j$e;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0092\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0010\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0014\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008C\u0018\u0000 \u00f7\u00012\u00020\u0001:\u0004\u0097\u0001\u0099\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0019H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ)\u0010 \u001a\u00020\u00162\u0018\u0010\u001f\u001a\u0014\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u001e0\u001d\u0012\u0004\u0012\u00020\u00160\u001cH\u0002\u00a2\u0006\u0004\u0008 \u0010!J)\u0010\"\u001a\u00020\u00162\u0018\u0010\u001f\u001a\u0014\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u001e0\u001d\u0012\u0004\u0012\u00020\u00160\u001cH\u0002\u00a2\u0006\u0004\u0008\"\u0010!J)\u0010#\u001a\u00020\u00162\u0018\u0010\u001f\u001a\u0014\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u001e0\u001d\u0012\u0004\u0012\u00020\u00160\u001cH\u0002\u00a2\u0006\u0004\u0008#\u0010!J)\u0010$\u001a\u00020\u00162\u0018\u0010\u001f\u001a\u0014\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u001e0\u001d\u0012\u0004\u0012\u00020\u00160\u001cH\u0002\u00a2\u0006\u0004\u0008$\u0010!J)\u0010%\u001a\u00020\u00162\u0018\u0010\u001f\u001a\u0014\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u001e0\u001d\u0012\u0004\u0012\u00020\u00160\u001cH\u0002\u00a2\u0006\u0004\u0008%\u0010!J)\u0010&\u001a\u00020\u00162\u0018\u0010\u001f\u001a\u0014\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u001e0\u001d\u0012\u0004\u0012\u00020\u00160\u001cH\u0002\u00a2\u0006\u0004\u0008&\u0010!J1\u0010)\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\'2\u0018\u0010\u001f\u001a\u0014\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u001e0\u001d\u0012\u0004\u0012\u00020\u00160\u001cH\u0002\u00a2\u0006\u0004\u0008)\u0010*J\u001b\u0010-\u001a\u00020\u001e*\u00020\u001e2\u0006\u0010,\u001a\u00020+H\u0002\u00a2\u0006\u0004\u0008-\u0010.J\u0015\u00101\u001a\u0004\u0018\u000100*\u00020/H\u0002\u00a2\u0006\u0004\u00081\u00102J\u0013\u00103\u001a\u00020\u001e*\u00020/H\u0002\u00a2\u0006\u0004\u00083\u00104J\u0013\u00105\u001a\u00020\u001e*\u00020/H\u0002\u00a2\u0006\u0004\u00085\u00104J\u0017\u00107\u001a\u00020\u00162\u0006\u00106\u001a\u00020+H\u0016\u00a2\u0006\u0004\u00087\u00108J\u000f\u0010:\u001a\u000209H\u0016\u00a2\u0006\u0004\u0008:\u0010;J\u0019\u0010>\u001a\u0004\u0018\u00010=2\u0006\u0010<\u001a\u00020/H\u0016\u00a2\u0006\u0004\u0008>\u0010?J\u0017\u0010@\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\'H\u0016\u00a2\u0006\u0004\u0008@\u0010AJ\u000f\u0010B\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008B\u0010CJ\u000f\u0010D\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008D\u0010CJ\u000f\u0010E\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008E\u0010CJ\u000f\u0010F\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008F\u0010CJ\u000f\u0010G\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008G\u0010CJ\u000f\u0010H\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008H\u0010CJ\u0017\u0010I\u001a\u00020\u001e2\u0006\u0010<\u001a\u00020/H\u0016\u00a2\u0006\u0004\u0008I\u00104J!\u0010L\u001a\u00020\u00162\u0008\u0010K\u001a\u0004\u0018\u00010J2\u0006\u0010<\u001a\u00020/H\u0016\u00a2\u0006\u0004\u0008L\u0010MJ\u000f\u0010O\u001a\u00020NH\u0016\u00a2\u0006\u0004\u0008O\u0010PJ\u001b\u0010T\u001a\u000e\u0012\u0004\u0012\u00020R\u0012\u0004\u0012\u00020S0QH\u0016\u00a2\u0006\u0004\u0008T\u0010UJ9\u0010Z\u001a\u0008\u0012\u0004\u0012\u00020\u00160Y2\u0006\u0010V\u001a\u00020R2\u001a\u0010X\u001a\u0016\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u001e0W\u0012\u0006\u0012\u0004\u0018\u00010+0\u001cH\u0016\u00a2\u0006\u0004\u0008Z\u0010[J?\u0010]\u001a\u0008\u0012\u0004\u0012\u00020\u00160Y2\u000c\u0010\\\u001a\u0008\u0012\u0004\u0012\u00020R0W2\u001a\u0010X\u001a\u0016\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u001e0W\u0012\u0006\u0012\u0004\u0018\u00010+0\u001cH\u0016\u00a2\u0006\u0004\u0008]\u0010^J\u001d\u0010_\u001a\u0008\u0012\u0004\u0012\u00020\u00160Y2\u0006\u0010V\u001a\u00020RH\u0016\u00a2\u0006\u0004\u0008_\u0010`J\u0015\u0010a\u001a\u0008\u0012\u0004\u0012\u00020\u00160YH\u0016\u00a2\u0006\u0004\u0008a\u0010bJ\'\u0010e\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\'2\u0006\u0010c\u001a\u00020\u001e2\u0006\u0010d\u001a\u00020+H\u0016\u00a2\u0006\u0004\u0008e\u0010fJ\'\u0010h\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\'2\u0006\u0010c\u001a\u00020\u001e2\u0006\u0010g\u001a\u00020+H\u0016\u00a2\u0006\u0004\u0008h\u0010fJ\u0019\u0010k\u001a\u0004\u0018\u00010j2\u0006\u0010i\u001a\u00020\u001eH\u0016\u00a2\u0006\u0004\u0008k\u0010lJ\u0017\u0010m\u001a\u00020+2\u0006\u0010i\u001a\u00020\u001eH\u0016\u00a2\u0006\u0004\u0008m\u0010nJ\'\u0010p\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\'2\u0006\u0010c\u001a\u00020\u001e2\u0006\u0010o\u001a\u00020RH\u0016\u00a2\u0006\u0004\u0008p\u0010qJ\u001f\u0010r\u001a\u00020R2\u0006\u0010(\u001a\u00020\'2\u0006\u0010c\u001a\u00020\u001eH\u0016\u00a2\u0006\u0004\u0008r\u0010sJ/\u0010v\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\'2\u0006\u0010t\u001a\u00020\u001e2\u0006\u0010u\u001a\u00020\u001e2\u0006\u0010g\u001a\u00020+H\u0016\u00a2\u0006\u0004\u0008v\u0010wJ\u001f\u0010x\u001a\u00020+2\u0006\u0010(\u001a\u00020\'2\u0006\u0010c\u001a\u00020\u001eH\u0016\u00a2\u0006\u0004\u0008x\u0010yJ\u001f\u0010z\u001a\u00020+2\u0006\u0010(\u001a\u00020\'2\u0006\u0010c\u001a\u00020\u001eH\u0016\u00a2\u0006\u0004\u0008z\u0010yJ\u0011\u0010|\u001a\u0004\u0018\u00010{H\u0016\u00a2\u0006\u0004\u0008|\u0010}J\u0015\u0010~\u001a\u0008\u0012\u0004\u0012\u00020\u001e0WH\u0016\u00a2\u0006\u0004\u0008~\u0010\u007fJ\u0017\u0010\u0080\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u001e0WH\u0016\u00a2\u0006\u0005\u0008\u0080\u0001\u0010\u007fJ\u0013\u0010\u0082\u0001\u001a\u00030\u0081\u0001H\u0016\u00a2\u0006\u0006\u0008\u0082\u0001\u0010\u0083\u0001J!\u0010\u0084\u0001\u001a\u00020+2\u0006\u0010(\u001a\u00020\'2\u0006\u0010c\u001a\u00020\u001eH\u0016\u00a2\u0006\u0005\u0008\u0084\u0001\u0010yJ\u0013\u0010\u0086\u0001\u001a\u00030\u0085\u0001H\u0016\u00a2\u0006\u0006\u0008\u0086\u0001\u0010\u0087\u0001J\u001c\u0010\u0089\u0001\u001a\u00020\u00162\u0008\u0010\u0088\u0001\u001a\u00030\u0085\u0001H\u0016\u00a2\u0006\u0006\u0008\u0089\u0001\u0010\u008a\u0001J\u001c\u0010\u008d\u0001\u001a\u00020\u00162\u0008\u0010\u008c\u0001\u001a\u00030\u008b\u0001H\u0016\u00a2\u0006\u0006\u0008\u008d\u0001\u0010\u008e\u0001J\u001b\u0010\u0090\u0001\u001a\u00030\u008f\u00012\u0006\u0010<\u001a\u00020/H\u0016\u00a2\u0006\u0006\u0008\u0090\u0001\u0010\u0091\u0001J\u0013\u0010\u0093\u0001\u001a\u00030\u0092\u0001H\u0016\u00a2\u0006\u0006\u0008\u0093\u0001\u0010\u0094\u0001J\u0011\u0010\u0095\u0001\u001a\u00020\u0016H\u0016\u00a2\u0006\u0005\u0008\u0095\u0001\u0010CJ\u0011\u0010\u0096\u0001\u001a\u00020\u0016H\u0016\u00a2\u0006\u0005\u0008\u0096\u0001\u0010CR\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0097\u0001\u0010\u0098\u0001R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0099\u0001\u0010\u009a\u0001R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u009b\u0001\u0010\u009c\u0001R\u0016\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u009d\u0001\u0010\u009e\u0001R\u0016\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u009f\u0001\u0010\u00a0\u0001R\u0016\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00a1\u0001\u0010\u00a2\u0001R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00a3\u0001\u0010\u00a4\u0001R\u0016\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00a5\u0001\u0010\u00a6\u0001R!\u0010\u00ac\u0001\u001a\u00030\u00a7\u00018BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\u0008\u00a8\u0001\u0010\u00a9\u0001\u001a\u0006\u0008\u00aa\u0001\u0010\u00ab\u0001R\u0018\u0010\u00b0\u0001\u001a\u00030\u00ad\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00ae\u0001\u0010\u00af\u0001R\u0018\u0010\u00b4\u0001\u001a\u00030\u00b1\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00b2\u0001\u0010\u00b3\u0001R\u0018\u0010\u00b8\u0001\u001a\u00030\u00b5\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00b6\u0001\u0010\u00b7\u0001R.\u0010\u00be\u0001\u001a\u0004\u0018\u0001092\t\u0010\u00b9\u0001\u001a\u0004\u0018\u0001098\u0002@BX\u0082\u000e\u00a2\u0006\u0010\n\u0006\u0008\u00ba\u0001\u0010\u00bb\u0001\"\u0006\u0008\u00bc\u0001\u0010\u00bd\u0001R4\u0010,\u001a\u0008\u0012\u0004\u0012\u00020\u001e0W2\r\u0010\u00b9\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u001e0W8V@RX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00bf\u0001\u0010\u007f\"\u0006\u0008\u00c0\u0001\u0010\u00c1\u0001R5\u0010\u00c4\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u001e0W2\r\u0010\u00b9\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u001e0W8V@RX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00c2\u0001\u0010\u007f\"\u0006\u0008\u00c3\u0001\u0010\u00c1\u0001R5\u0010\u00c7\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u001e0W2\r\u0010\u00b9\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u001e0W8V@RX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00c5\u0001\u0010\u007f\"\u0006\u0008\u00c6\u0001\u0010\u00c1\u0001R5\u0010\u00ca\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u001e0W2\r\u0010\u00b9\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u001e0W8V@RX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00c8\u0001\u0010\u007f\"\u0006\u0008\u00c9\u0001\u0010\u00c1\u0001R5\u0010\u00cd\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u001e0W2\r\u0010\u00b9\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u001e0W8V@RX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00cb\u0001\u0010\u007f\"\u0006\u0008\u00cc\u0001\u0010\u00c1\u0001R5\u0010\u00d0\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u001e0W2\r\u0010\u00b9\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u001e0W8V@RX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00ce\u0001\u0010\u007f\"\u0006\u0008\u00cf\u0001\u0010\u00c1\u0001R5\u0010\u00d3\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u001e0W2\r\u0010\u00b9\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u001e0W8V@RX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00d1\u0001\u0010\u007f\"\u0006\u0008\u00d2\u0001\u0010\u00c1\u0001R5\u0010\u00d6\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u001e0W2\r\u0010\u00b9\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u001e0W8V@RX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00d4\u0001\u0010\u007f\"\u0006\u0008\u00d5\u0001\u0010\u00c1\u0001R5\u0010\u00d9\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u001e0W2\r\u0010\u00b9\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u001e0W8V@RX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00d7\u0001\u0010\u007f\"\u0006\u0008\u00d8\u0001\u0010\u00c1\u0001R)\u0010\u00dd\u0001\u001a\u00020+2\u0007\u0010\u00b9\u0001\u001a\u00020+8B@BX\u0082\u000e\u00a2\u0006\u000f\u001a\u0006\u0008\u00da\u0001\u0010\u00db\u0001\"\u0005\u0008\u00dc\u0001\u00108R)\u0010\u00e0\u0001\u001a\u00020+2\u0007\u0010\u00b9\u0001\u001a\u00020+8V@VX\u0096\u000e\u00a2\u0006\u000f\u001a\u0006\u0008\u00de\u0001\u0010\u00db\u0001\"\u0005\u0008\u00df\u0001\u00108R(\u0010(\u001a\u00020\'2\u0007\u0010\u00b9\u0001\u001a\u00020\'8V@VX\u0096\u000e\u00a2\u0006\u000f\u001a\u0006\u0008\u00e1\u0001\u0010\u00e2\u0001\"\u0005\u0008\u00e3\u0001\u0010AR)\u0010\u00e6\u0001\u001a\u00020+2\u0007\u0010\u00b9\u0001\u001a\u00020+8V@VX\u0096\u000e\u00a2\u0006\u000f\u001a\u0006\u0008\u00e4\u0001\u0010\u00db\u0001\"\u0005\u0008\u00e5\u0001\u00108R)\u0010\u00e9\u0001\u001a\u00020+2\u0007\u0010\u00b9\u0001\u001a\u00020+8V@VX\u0096\u000e\u00a2\u0006\u000f\u001a\u0006\u0008\u00e7\u0001\u0010\u00db\u0001\"\u0005\u0008\u00e8\u0001\u00108R\u001c\u0010\u00eb\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u001e0W8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00ea\u0001\u0010\u007fR\u001c\u0010\u00ed\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u001e0W8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00ec\u0001\u0010\u007fR)\u0010\u00f0\u0001\u001a\u00020+2\u0007\u0010\u00b9\u0001\u001a\u00020+8V@VX\u0096\u000e\u00a2\u0006\u000f\u001a\u0006\u0008\u00ee\u0001\u0010\u00db\u0001\"\u0005\u0008\u00ef\u0001\u00108R)\u0010\u00f3\u0001\u001a\u00020+2\u0007\u0010\u00b9\u0001\u001a\u00020+8V@VX\u0096\u000e\u00a2\u0006\u000f\u001a\u0006\u0008\u00f1\u0001\u0010\u00db\u0001\"\u0005\u0008\u00f2\u0001\u00108R)\u0010\u00f6\u0001\u001a\u00020+2\u0007\u0010\u00b9\u0001\u001a\u00020+8V@VX\u0096\u000e\u00a2\u0006\u000f\u001a\u0006\u0008\u00f4\u0001\u0010\u00db\u0001\"\u0005\u0008\u00f5\u0001\u00108\u00a8\u0006\u00f8\u0001"
    }
    d2 = {
        "LJ/j;",
        "LJ/i;",
        "LE1/B;",
        "storage",
        "LD1/a;",
        "configurations",
        "Lo0/a;",
        "processInfoProvider",
        "LF/b;",
        "permissionsProvider",
        "Lh/d;",
        "appsProvider",
        "Lq4/a;",
        "fsAdapter",
        "Lm3/e;",
        "bus",
        "Lm3/N;",
        "threading",
        "<init>",
        "(LE1/B;LD1/a;Lo0/a;LF/b;Lh/d;Lq4/a;Lm3/e;Lm3/N;)V",
        "LJ/d;",
        "event",
        "Le7/E;",
        "Hb",
        "(LJ/d;)V",
        "Lh/d$e;",
        "Gb",
        "(Lh/d$e;)V",
        "Lkotlin/Function1;",
        "",
        "",
        "block",
        "Wb",
        "(Lkotlin/jvm/functions/Function1;)V",
        "Vb",
        "Zb",
        "Yb",
        "ac",
        "Xb",
        "Lcom/adguard/android/management/https/HttpsFilteringMode;",
        "mode",
        "bc",
        "(Lcom/adguard/android/management/https/HttpsFilteringMode;Lkotlin/jvm/functions/Function1;)V",
        "",
        "allowlist",
        "s6",
        "(Ljava/lang/String;Z)Ljava/lang/String;",
        "LJ/q;",
        "LJ/a;",
        "xb",
        "(LJ/q;)LJ/a;",
        "zb",
        "(LJ/q;)Ljava/lang/String;",
        "yb",
        "state",
        "R7",
        "(Z)V",
        "LJ/l;",
        "B4",
        "()LJ/l;",
        "certificateType",
        "Landroid/content/Intent;",
        "V7",
        "(LJ/q;)Landroid/content/Intent;",
        "u7",
        "(Lcom/adguard/android/management/https/HttpsFilteringMode;)V",
        "Xa",
        "()V",
        "p9",
        "u4",
        "T4",
        "Y6",
        "j8",
        "K5",
        "Landroid/net/Uri;",
        "uri",
        "E8",
        "(Landroid/net/Uri;LJ/q;)V",
        "LJ/h;",
        "m4",
        "()LJ/h;",
        "",
        "",
        "LF/a;",
        "C1",
        "()Ljava/util/Map;",
        "uid",
        "",
        "getFilterHttpsTraffic",
        "Lm3/s;",
        "T6",
        "(ILkotlin/jvm/functions/Function1;)Lm3/s;",
        "uids",
        "B6",
        "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Lm3/s;",
        "p8",
        "(I)Lm3/s;",
        "i7",
        "()Lm3/s;",
        "rule",
        "enabled",
        "W7",
        "(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;Z)V",
        "excludeSubdomains",
        "t4",
        "packageName",
        "LD1/g;",
        "B8",
        "(Ljava/lang/String;)LD1/g;",
        "y7",
        "(Ljava/lang/String;)Z",
        "index",
        "J7",
        "(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;I)V",
        "c8",
        "(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;)I",
        "oldRule",
        "newRule",
        "w4",
        "(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;Ljava/lang/String;Z)V",
        "H4",
        "(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;)Z",
        "Ua",
        "LJ/i$e;",
        "R2",
        "()LJ/i$e;",
        "N6",
        "()Ljava/util/List;",
        "o7",
        "LJ/i$d;",
        "G1",
        "()LJ/i$d;",
        "aa",
        "LY/a;",
        "C7",
        "()LY/a;",
        "params",
        "A5",
        "(LY/a;)V",
        "LJ/k;",
        "httpsFilteringSettingsFromLink",
        "b6",
        "(LJ/k;)V",
        "LJ/g;",
        "k9",
        "(LJ/q;)LJ/g;",
        "LJ/f;",
        "J4",
        "()LJ/f;",
        "ta",
        "s7",
        "c",
        "LE1/B;",
        "d",
        "LD1/a;",
        "e",
        "Lo0/a;",
        "f",
        "LF/b;",
        "g",
        "Lh/d;",
        "h",
        "Lq4/a;",
        "i",
        "Lm3/e;",
        "j",
        "Lm3/N;",
        "LJ/j$c;",
        "k",
        "Le7/g;",
        "fa",
        "()LJ/j$c;",
        "assistant",
        "LJ/e;",
        "l",
        "LJ/e;",
        "httpCertificateAssistant",
        "",
        "m",
        "Ljava/lang/Object;",
        "stateSync",
        "Lm3/L;",
        "n",
        "Lm3/L;",
        "singleThreadForPermissions",
        "value",
        "o",
        "LJ/l;",
        "Ub",
        "(LJ/l;)V",
        "httpsFilteringState",
        "eb",
        "Ib",
        "(Ljava/util/List;)V",
        "a8",
        "Lb",
        "blocklist",
        "Cb",
        "Qb",
        "disabledBlocklistRules",
        "Db",
        "Rb",
        "excludedSubdomainsAllowlistRules",
        "w2",
        "Nb",
        "deletedAllowlistDefaultRules",
        "Bb",
        "Pb",
        "disabledAllowlistDefaultRules",
        "E",
        "Jb",
        "allowlistCustomRules",
        "Ab",
        "Ob",
        "disabledAllowlistCustomRules",
        "Eb",
        "Sb",
        "excludedSubdomainsBlocklistRules",
        "Fb",
        "()Z",
        "Tb",
        "httpsFilteringEnabledState",
        "F",
        "K4",
        "filterWithEvCertificate",
        "v1",
        "()Lcom/adguard/android/management/https/HttpsFilteringMode;",
        "A1",
        "T9",
        "Kb",
        "allowlistEnabled",
        "wb",
        "Mb",
        "blocklistEnabled",
        "S8",
        "filterHttpsTrafficDefaultExclusions",
        "a4",
        "filterHttpsTrafficDefaultInclusions",
        "D3",
        "t9",
        "ocspCheckEnabled",
        "M1",
        "Na",
        "enableEch",
        "o2",
        "x6",
        "http3FilteringEnabled",
        "p",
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
.field public static final p:LJ/j$d;

.field public static final q:LC3/a;


# instance fields
.field public final c:LE1/B;

.field public final d:LD1/a;

.field public final e:Lo0/a;

.field public final f:LF/b;

.field public final g:Lh/d;

.field public final h:Lq4/a;

.field public final i:Lm3/e;

.field public final j:Lm3/N;

.field public final k:Le7/g;

.field public final l:LJ/e;

.field public final m:Ljava/lang/Object;

.field public final n:Lm3/L;

.field public o:LJ/l;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LJ/j$d;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LJ/j$d;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LJ/j;->p:LJ/j$d;

    .line 8
    .line 9
    new-instance v0, LC3/a;

    .line 10
    .line 11
    sget-object v1, LC3/q;->a:LC3/q;

    .line 12
    .line 13
    const-class v2, LJ/j;

    .line 14
    .line 15
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1, v2}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-direct {v0, v1}, LC3/a;-><init>(LC3/n;)V

    .line 24
    .line 25
    .line 26
    sput-object v0, LJ/j;->q:LC3/a;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>(LE1/B;LD1/a;Lo0/a;LF/b;Lh/d;Lq4/a;Lm3/e;Lm3/N;)V
    .locals 6

    .line 1
    const-string v0, "storage"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "configurations"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "processInfoProvider"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "permissionsProvider"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "appsProvider"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "fsAdapter"

    .line 27
    .line 28
    invoke-static {p6, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "bus"

    .line 32
    .line 33
    invoke-static {p7, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v0, "threading"

    .line 37
    .line 38
    invoke-static {p8, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, LJ/j;->c:LE1/B;

    .line 45
    .line 46
    iput-object p2, p0, LJ/j;->d:LD1/a;

    .line 47
    .line 48
    iput-object p3, p0, LJ/j;->e:Lo0/a;

    .line 49
    .line 50
    iput-object p4, p0, LJ/j;->f:LF/b;

    .line 51
    .line 52
    iput-object p5, p0, LJ/j;->g:Lh/d;

    .line 53
    .line 54
    iput-object p6, p0, LJ/j;->h:Lq4/a;

    .line 55
    .line 56
    iput-object p7, p0, LJ/j;->i:Lm3/e;

    .line 57
    .line 58
    iput-object p8, p0, LJ/j;->j:Lm3/N;

    .line 59
    .line 60
    sget-object p3, LJ/j$i;->e:LJ/j$i;

    .line 61
    .line 62
    invoke-static {p3}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 63
    .line 64
    .line 65
    move-result-object p3

    .line 66
    iput-object p3, p0, LJ/j;->k:Le7/g;

    .line 67
    .line 68
    new-instance p3, LJ/e;

    .line 69
    .line 70
    invoke-direct {p3, p1, p2}, LJ/e;-><init>(LE1/B;LD1/a;)V

    .line 71
    .line 72
    .line 73
    iput-object p3, p0, LJ/j;->l:LJ/e;

    .line 74
    .line 75
    new-instance p1, Ljava/lang/Object;

    .line 76
    .line 77
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 78
    .line 79
    .line 80
    iput-object p1, p0, LJ/j;->m:Ljava/lang/Object;

    .line 81
    .line 82
    const-string p1, "https-filtering-manager-permissions"

    .line 83
    .line 84
    invoke-interface {p8, p1}, Lm3/N;->b(Ljava/lang/String;)Lm3/L;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    iput-object p1, p0, LJ/j;->n:Lm3/L;

    .line 89
    .line 90
    new-instance v5, LJ/j$a;

    .line 91
    .line 92
    invoke-direct {v5, p0}, LJ/j$a;-><init>(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    const-class p1, LJ/d;

    .line 96
    .line 97
    invoke-static {p1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    const/4 v2, 0x0

    .line 102
    const/4 v3, 0x0

    .line 103
    const/4 v4, 0x1

    .line 104
    move-object v0, p7

    .line 105
    invoke-interface/range {v0 .. v5}, Lm3/e;->b(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Lp3/a;

    .line 106
    .line 107
    .line 108
    new-instance p6, LJ/j$b;

    .line 109
    .line 110
    invoke-direct {p6, p0}, LJ/j$b;-><init>(Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    const-class p1, Lh/d$e;

    .line 114
    .line 115
    invoke-static {p1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 116
    .line 117
    .line 118
    move-result-object p2

    .line 119
    const/4 p3, 0x0

    .line 120
    const/4 p4, 0x0

    .line 121
    const/4 p5, 0x1

    .line 122
    move-object p1, p7

    .line 123
    invoke-interface/range {p1 .. p6}, Lm3/e;->b(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Lp3/a;

    .line 124
    .line 125
    .line 126
    sget-object p1, LJ/j;->q:LC3/a;

    .line 127
    .line 128
    const-string p2, "HTTPS filtering manager is initialized"

    .line 129
    .line 130
    invoke-virtual {p1, p2}, LC3/a;->info(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    return-void
.end method

.method public static final synthetic D(LJ/j;)Lm3/e;
    .locals 0

    .line 1
    iget-object p0, p0, LJ/j;->i:Lm3/e;

    .line 2
    .line 3
    return-object p0
.end method

.method private final Gb(Lh/d$e;)V
    .locals 2

    .line 1
    iget-object v0, p0, LJ/j;->n:Lm3/L;

    .line 2
    .line 3
    new-instance v1, LJ/j$p;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, LJ/j$p;-><init>(LJ/j;Lh/d$e;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static final synthetic K1()LC3/a;
    .locals 1

    .line 1
    sget-object v0, LJ/j;->q:LC3/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic O2(LJ/j;LJ/d;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LJ/j;->Hb(LJ/d;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic R0(LJ/j;LJ/q;)LJ/a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LJ/j;->xb(LJ/q;)LJ/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic S2(LJ/j;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LJ/j;->Xb(Lkotlin/jvm/functions/Function1;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic U0(LJ/j;)Lq4/a;
    .locals 0

    .line 1
    iget-object p0, p0, LJ/j;->h:Lq4/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic c2(LJ/j;)LF/b;
    .locals 0

    .line 1
    iget-object p0, p0, LJ/j;->f:LF/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic e2(LJ/j;Lh/d$e;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LJ/j;->Gb(Lh/d$e;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic z(LJ/j;)Lh/d;
    .locals 0

    .line 1
    iget-object p0, p0, LJ/j;->g:Lh/d;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public A1(Lcom/adguard/android/management/https/HttpsFilteringMode;)V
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
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 8
    .line 9
    invoke-interface {v0, p1}, LE1/B;->A1(Lcom/adguard/android/management/https/HttpsFilteringMode;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public A5(LY/a;)V
    .locals 2

    .line 1
    const-string v0, "params"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LY/a;->r()Ljava/lang/Boolean;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v1, p0, LJ/j;->c:LE1/B;

    .line 13
    .line 14
    invoke-interface {v1}, LE1/B;->W3()Ljava/lang/Boolean;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    iget-object v1, p0, LJ/j;->c:LE1/B;

    .line 25
    .line 26
    invoke-interface {v1, v0}, LE1/B;->Z3(Ljava/lang/Boolean;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    invoke-virtual {p1}, LY/a;->o()Ljava/lang/Boolean;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    invoke-virtual {p0}, LJ/j;->F()Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eq v1, v0, :cond_1

    .line 44
    .line 45
    invoke-virtual {p0, v0}, LJ/j;->K4(Z)V

    .line 46
    .line 47
    .line 48
    :cond_1
    invoke-virtual {p1}, LY/a;->s()Lcom/adguard/android/management/https/HttpsFilteringMode;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    if-eqz v0, :cond_2

    .line 53
    .line 54
    invoke-virtual {p0}, LJ/j;->v1()Lcom/adguard/android/management/https/HttpsFilteringMode;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    if-eq v1, v0, :cond_2

    .line 59
    .line 60
    invoke-virtual {p0, v0}, LJ/j;->A1(Lcom/adguard/android/management/https/HttpsFilteringMode;)V

    .line 61
    .line 62
    .line 63
    :cond_2
    invoke-virtual {p1}, LY/a;->e()Ljava/lang/Boolean;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    if-eqz v0, :cond_3

    .line 68
    .line 69
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    invoke-virtual {p0}, LJ/j;->T9()Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    if-eq v1, v0, :cond_3

    .line 78
    .line 79
    invoke-virtual {p0, v0}, LJ/j;->Kb(Z)V

    .line 80
    .line 81
    .line 82
    :cond_3
    invoke-virtual {p1}, LY/a;->g()Ljava/lang/Boolean;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    if-eqz v0, :cond_4

    .line 87
    .line 88
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    invoke-virtual {p0}, LJ/j;->wb()Z

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    if-eq v1, v0, :cond_4

    .line 97
    .line 98
    invoke-virtual {p0, v0}, LJ/j;->Mb(Z)V

    .line 99
    .line 100
    .line 101
    :cond_4
    invoke-virtual {p1}, LY/a;->c()Ljava/util/List;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    if-eqz v0, :cond_5

    .line 106
    .line 107
    invoke-virtual {p0}, LJ/j;->eb()Ljava/util/List;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    if-nez v1, :cond_5

    .line 116
    .line 117
    invoke-virtual {p0, v0}, LJ/j;->Ib(Ljava/util/List;)V

    .line 118
    .line 119
    .line 120
    :cond_5
    invoke-virtual {p1}, LY/a;->f()Ljava/util/List;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    if-eqz v0, :cond_6

    .line 125
    .line 126
    invoke-virtual {p0}, LJ/j;->a8()Ljava/util/List;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v1

    .line 134
    if-nez v1, :cond_6

    .line 135
    .line 136
    invoke-virtual {p0, v0}, LJ/j;->Lb(Ljava/util/List;)V

    .line 137
    .line 138
    .line 139
    :cond_6
    invoke-virtual {p1}, LY/a;->h()Ljava/util/List;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    if-eqz v0, :cond_7

    .line 144
    .line 145
    invoke-virtual {p0}, LJ/j;->w2()Ljava/util/List;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v1

    .line 153
    if-nez v1, :cond_7

    .line 154
    .line 155
    invoke-virtual {p0, v0}, LJ/j;->Nb(Ljava/util/List;)V

    .line 156
    .line 157
    .line 158
    :cond_7
    invoke-virtual {p1}, LY/a;->j()Ljava/util/List;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    if-eqz v0, :cond_8

    .line 163
    .line 164
    invoke-virtual {p0}, LJ/j;->Bb()Ljava/util/List;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v1

    .line 172
    if-nez v1, :cond_8

    .line 173
    .line 174
    invoke-virtual {p0, v0}, LJ/j;->Pb(Ljava/util/List;)V

    .line 175
    .line 176
    .line 177
    :cond_8
    invoke-virtual {p1}, LY/a;->d()Ljava/util/List;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    if-eqz v0, :cond_9

    .line 182
    .line 183
    invoke-virtual {p0}, LJ/j;->E()Ljava/util/List;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    move-result v1

    .line 191
    if-nez v1, :cond_9

    .line 192
    .line 193
    invoke-virtual {p0, v0}, LJ/j;->Jb(Ljava/util/List;)V

    .line 194
    .line 195
    .line 196
    :cond_9
    invoke-virtual {p1}, LY/a;->i()Ljava/util/List;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    if-eqz v0, :cond_a

    .line 201
    .line 202
    invoke-virtual {p0}, LJ/j;->Ab()Ljava/util/List;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    move-result v1

    .line 210
    if-nez v1, :cond_a

    .line 211
    .line 212
    invoke-virtual {p0, v0}, LJ/j;->Ob(Ljava/util/List;)V

    .line 213
    .line 214
    .line 215
    :cond_a
    invoke-virtual {p1}, LY/a;->k()Ljava/util/List;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    if-eqz v0, :cond_b

    .line 220
    .line 221
    invoke-virtual {p0}, LJ/j;->Cb()Ljava/util/List;

    .line 222
    .line 223
    .line 224
    move-result-object v1

    .line 225
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 226
    .line 227
    .line 228
    move-result v1

    .line 229
    if-nez v1, :cond_b

    .line 230
    .line 231
    invoke-virtual {p0, v0}, LJ/j;->Qb(Ljava/util/List;)V

    .line 232
    .line 233
    .line 234
    :cond_b
    invoke-virtual {p1}, LY/a;->m()Ljava/util/List;

    .line 235
    .line 236
    .line 237
    move-result-object v0

    .line 238
    if-eqz v0, :cond_c

    .line 239
    .line 240
    invoke-virtual {p0}, LJ/j;->Db()Ljava/util/List;

    .line 241
    .line 242
    .line 243
    move-result-object v1

    .line 244
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 245
    .line 246
    .line 247
    move-result v1

    .line 248
    if-nez v1, :cond_c

    .line 249
    .line 250
    invoke-virtual {p0, v0}, LJ/j;->Rb(Ljava/util/List;)V

    .line 251
    .line 252
    .line 253
    :cond_c
    invoke-virtual {p1}, LY/a;->n()Ljava/util/List;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    if-eqz v0, :cond_d

    .line 258
    .line 259
    invoke-virtual {p0}, LJ/j;->Eb()Ljava/util/List;

    .line 260
    .line 261
    .line 262
    move-result-object v1

    .line 263
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 264
    .line 265
    .line 266
    move-result v1

    .line 267
    if-nez v1, :cond_d

    .line 268
    .line 269
    invoke-virtual {p0, v0}, LJ/j;->Sb(Ljava/util/List;)V

    .line 270
    .line 271
    .line 272
    :cond_d
    invoke-virtual {p1}, LY/a;->l()Ljava/lang/Boolean;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    if-eqz v0, :cond_e

    .line 277
    .line 278
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 279
    .line 280
    .line 281
    move-result v0

    .line 282
    invoke-virtual {p0}, LJ/j;->M1()Z

    .line 283
    .line 284
    .line 285
    move-result v1

    .line 286
    if-eq v1, v0, :cond_e

    .line 287
    .line 288
    invoke-virtual {p0, v0}, LJ/j;->Na(Z)V

    .line 289
    .line 290
    .line 291
    :cond_e
    invoke-virtual {p1}, LY/a;->q()Ljava/lang/Boolean;

    .line 292
    .line 293
    .line 294
    move-result-object v0

    .line 295
    if-eqz v0, :cond_f

    .line 296
    .line 297
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 298
    .line 299
    .line 300
    move-result v0

    .line 301
    invoke-virtual {p0}, LJ/j;->o2()Z

    .line 302
    .line 303
    .line 304
    move-result v1

    .line 305
    if-eq v1, v0, :cond_f

    .line 306
    .line 307
    invoke-virtual {p0, v0}, LJ/j;->x6(Z)V

    .line 308
    .line 309
    .line 310
    :cond_f
    invoke-virtual {p1}, LY/a;->t()Ljava/lang/Boolean;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    if-eqz v0, :cond_10

    .line 315
    .line 316
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 317
    .line 318
    .line 319
    move-result v0

    .line 320
    invoke-virtual {p0}, LJ/j;->D3()Z

    .line 321
    .line 322
    .line 323
    move-result v1

    .line 324
    if-eq v1, v0, :cond_10

    .line 325
    .line 326
    invoke-virtual {p0, v0}, LJ/j;->t9(Z)V

    .line 327
    .line 328
    .line 329
    :cond_10
    iget-object v0, p0, LJ/j;->n:Lm3/L;

    .line 330
    .line 331
    new-instance v1, LJ/j$h;

    .line 332
    .line 333
    invoke-direct {v1, p1, p0}, LJ/j$h;-><init>(LY/a;LJ/j;)V

    .line 334
    .line 335
    .line 336
    invoke-static {v0, v1}, Lm3/Q;->a(Lm3/P;Lt7/a;)Lm3/s;

    .line 337
    .line 338
    .line 339
    move-result-object p1

    .line 340
    invoke-virtual {p1}, Lm3/s;->c()Ljava/lang/Object;

    .line 341
    .line 342
    .line 343
    return-void
.end method

.method public Ab()Ljava/util/List;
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
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/B;->N3()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LJ/j;->fa()LJ/j$c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, LJ/j$c;->g()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :cond_0
    return-object v0
.end method

.method public B4()LJ/l;
    .locals 3

    .line 1
    new-instance v0, LJ/l;

    .line 2
    .line 3
    invoke-virtual {p0}, LJ/j;->Fb()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    iget-object v2, p0, LJ/j;->l:LJ/e;

    .line 8
    .line 9
    invoke-virtual {v2}, LJ/e;->o()LJ/b;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-direct {v0, v1, v2}, LJ/l;-><init>(ZLJ/b;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, LJ/j;->Ub(LJ/l;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public B6(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Lm3/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/Boolean;",
            ">;)",
            "Lm3/s<",
            "Le7/E;",
            ">;"
        }
    .end annotation

    .line 1
    const-string/jumbo v0, "uids"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "getFilterHttpsTraffic"

    .line 8
    .line 9
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, LJ/j;->n:Lm3/L;

    .line 13
    .line 14
    new-instance v1, LJ/j$z;

    .line 15
    .line 16
    invoke-direct {v1, p0, p1, p2}, LJ/j$z;-><init>(LJ/j;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V

    .line 17
    .line 18
    .line 19
    invoke-static {v0, v1}, Lm3/Q;->a(Lm3/P;Lt7/a;)Lm3/s;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method

.method public B8(Ljava/lang/String;)LD1/g;
    .locals 2

    .line 1
    const-string v0, "packageName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LJ/j;->f:LF/b;

    .line 7
    .line 8
    sget-object v1, LF/b$e;->HttpsFiltering:LF/b$e;

    .line 9
    .line 10
    invoke-virtual {v0, v1, p1}, LF/b;->m(LF/b$e;Ljava/lang/String;)LD1/g;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public Bb()Ljava/util/List;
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
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/B;->Q3()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LJ/j;->fa()LJ/j$c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, LJ/j$c;->h()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :cond_0
    return-object v0
.end method

.method public C1()Ljava/util/Map;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "LF/a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ/j;->n:Lm3/L;

    .line 2
    .line 3
    new-instance v1, LJ/j$q;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LJ/j$q;-><init>(LJ/j;)V

    .line 6
    .line 7
    .line 8
    invoke-static {v0, v1}, Lm3/Q;->a(Lm3/P;Lt7/a;)Lm3/s;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lm3/s;->c()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/util/Map;

    .line 17
    .line 18
    return-object v0
.end method

.method public C7()LY/a;
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LJ/j;->c:LE1/B;

    .line 4
    .line 5
    invoke-interface {v1}, LE1/B;->W3()Ljava/lang/Boolean;

    .line 6
    .line 7
    .line 8
    move-result-object v3

    .line 9
    invoke-virtual/range {p0 .. p0}, LJ/j;->F()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    invoke-virtual/range {p0 .. p0}, LJ/j;->v1()Lcom/adguard/android/management/https/HttpsFilteringMode;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    invoke-virtual/range {p0 .. p0}, LJ/j;->T9()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 26
    .line 27
    .line 28
    move-result-object v6

    .line 29
    invoke-virtual/range {p0 .. p0}, LJ/j;->wb()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 34
    .line 35
    .line 36
    move-result-object v7

    .line 37
    invoke-virtual/range {p0 .. p0}, LJ/j;->eb()Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object v8

    .line 41
    invoke-virtual/range {p0 .. p0}, LJ/j;->a8()Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object v9

    .line 45
    invoke-virtual/range {p0 .. p0}, LJ/j;->w2()Ljava/util/List;

    .line 46
    .line 47
    .line 48
    move-result-object v10

    .line 49
    invoke-virtual/range {p0 .. p0}, LJ/j;->Bb()Ljava/util/List;

    .line 50
    .line 51
    .line 52
    move-result-object v11

    .line 53
    invoke-virtual/range {p0 .. p0}, LJ/j;->E()Ljava/util/List;

    .line 54
    .line 55
    .line 56
    move-result-object v12

    .line 57
    invoke-virtual/range {p0 .. p0}, LJ/j;->Ab()Ljava/util/List;

    .line 58
    .line 59
    .line 60
    move-result-object v13

    .line 61
    invoke-virtual/range {p0 .. p0}, LJ/j;->Cb()Ljava/util/List;

    .line 62
    .line 63
    .line 64
    move-result-object v14

    .line 65
    invoke-virtual/range {p0 .. p0}, LJ/j;->Db()Ljava/util/List;

    .line 66
    .line 67
    .line 68
    move-result-object v15

    .line 69
    invoke-virtual/range {p0 .. p0}, LJ/j;->Eb()Ljava/util/List;

    .line 70
    .line 71
    .line 72
    move-result-object v16

    .line 73
    invoke-virtual/range {p0 .. p0}, LJ/j;->M1()Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 78
    .line 79
    .line 80
    move-result-object v17

    .line 81
    invoke-virtual/range {p0 .. p0}, LJ/j;->o2()Z

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 86
    .line 87
    .line 88
    move-result-object v18

    .line 89
    invoke-virtual/range {p0 .. p0}, LJ/j;->D3()Z

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 94
    .line 95
    .line 96
    move-result-object v19

    .line 97
    invoke-virtual/range {p0 .. p0}, LJ/j;->C1()Ljava/util/Map;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    new-instance v2, Ljava/util/ArrayList;

    .line 106
    .line 107
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 108
    .line 109
    .line 110
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 115
    .line 116
    .line 117
    move-result v20

    .line 118
    if-eqz v20, :cond_1

    .line 119
    .line 120
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v20

    .line 124
    check-cast v20, LF/a;

    .line 125
    .line 126
    invoke-virtual/range {v20 .. v20}, Lz1/m;->d()Ljava/util/List;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    move-object/from16 v21, v1

    .line 131
    .line 132
    new-instance v1, Ljava/util/ArrayList;

    .line 133
    .line 134
    move-object/from16 v22, v15

    .line 135
    .line 136
    const/16 v15, 0xa

    .line 137
    .line 138
    invoke-static {v0, v15}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 139
    .line 140
    .line 141
    move-result v15

    .line 142
    invoke-direct {v1, v15}, Ljava/util/ArrayList;-><init>(I)V

    .line 143
    .line 144
    .line 145
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 150
    .line 151
    .line 152
    move-result v15

    .line 153
    if-eqz v15, :cond_0

    .line 154
    .line 155
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v15

    .line 159
    check-cast v15, Ljava/lang/String;

    .line 160
    .line 161
    move-object/from16 v23, v0

    .line 162
    .line 163
    invoke-virtual/range {v20 .. v20}, Lz1/m;->b()Ljava/lang/Boolean;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    invoke-static {v15, v0}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    invoke-interface {v1, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-object/from16 v0, v23

    .line 175
    .line 176
    goto :goto_1

    .line 177
    :cond_0
    invoke-static {v2, v1}, Lf7/q;->C(Ljava/util/Collection;Ljava/lang/Iterable;)Z

    .line 178
    .line 179
    .line 180
    move-object/from16 v0, p0

    .line 181
    .line 182
    move-object/from16 v1, v21

    .line 183
    .line 184
    move-object/from16 v15, v22

    .line 185
    .line 186
    goto :goto_0

    .line 187
    :cond_1
    move-object/from16 v22, v15

    .line 188
    .line 189
    invoke-static {v2}, Lf7/L;->s(Ljava/lang/Iterable;)Ljava/util/Map;

    .line 190
    .line 191
    .line 192
    move-result-object v20

    .line 193
    new-instance v0, LY/a;

    .line 194
    .line 195
    move-object v2, v0

    .line 196
    invoke-direct/range {v2 .. v20}, LY/a;-><init>(Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Map;)V

    .line 197
    .line 198
    .line 199
    return-object v0
.end method

.method public Cb()Ljava/util/List;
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
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/B;->X3()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LJ/j;->fa()LJ/j$c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, LJ/j$c;->i()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :cond_0
    return-object v0
.end method

.method public D3()Z
    .locals 1

    .line 1
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/B;->D3()Ljava/lang/Boolean;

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
    invoke-virtual {p0}, LJ/j;->fa()LJ/j$c;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, LJ/j$c;->s()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    :goto_0
    return v0
.end method

.method public Db()Ljava/util/List;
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
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/B;->L3()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LJ/j;->fa()LJ/j$c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, LJ/j$c;->m()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :cond_0
    return-object v0
.end method

.method public E()Ljava/util/List;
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
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/B;->E()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LJ/j;->fa()LJ/j$c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, LJ/j$c;->b()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :cond_0
    return-object v0
.end method

.method public E8(Landroid/net/Uri;LJ/q;)V
    .locals 2

    .line 1
    const-string v0, "certificateType"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LJ/j;->j:Lm3/N;

    .line 7
    .line 8
    invoke-interface {v0}, Lm3/N;->getBackground()Lm3/P;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, LJ/j$o;

    .line 13
    .line 14
    invoke-direct {v1, p0, p2, p1}, LJ/j$o;-><init>(LJ/j;LJ/q;Landroid/net/Uri;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public Eb()Ljava/util/List;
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
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/B;->f4()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LJ/j;->fa()LJ/j$c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, LJ/j$c;->n()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :cond_0
    return-object v0
.end method

.method public F()Z
    .locals 1

    .line 1
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/B;->F()Ljava/lang/Boolean;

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
    invoke-virtual {p0}, LJ/j;->fa()LJ/j$c;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, LJ/j$c;->o()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    :goto_0
    return v0
.end method

.method public final Fb()Z
    .locals 1

    .line 1
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/B;->W3()Ljava/lang/Boolean;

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
    invoke-virtual {p0}, LJ/j;->fa()LJ/j$c;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, LJ/j$c;->q()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    :goto_0
    return v0
.end method

.method public G1()LJ/i$d;
    .locals 2

    .line 1
    new-instance v0, LJ/i$d;

    .line 2
    .line 3
    invoke-virtual {p0}, LJ/j;->B4()LJ/l;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, LJ/i$d;-><init>(LJ/l;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public H4(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;)Z
    .locals 3

    .line 1
    const-string v0, "mode"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "rule"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, LJ/j$e;->a:[I

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    aget p1, v0, p1

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    const/4 v1, 0x1

    .line 21
    if-eq p1, v1, :cond_2

    .line 22
    .line 23
    const/4 v2, 0x2

    .line 24
    if-ne p1, v2, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0}, LJ/j;->Cb()Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-interface {p1, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-nez p1, :cond_3

    .line 35
    .line 36
    :cond_0
    :goto_0
    move v0, v1

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    new-instance p1, Le7/l;

    .line 39
    .line 40
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 41
    .line 42
    .line 43
    throw p1

    .line 44
    :cond_2
    invoke-virtual {p0}, LJ/j;->Ab()Ljava/util/List;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-interface {p1, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-eqz p1, :cond_0

    .line 53
    .line 54
    invoke-virtual {p0}, LJ/j;->Bb()Ljava/util/List;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-interface {p1, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    if-nez p1, :cond_3

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_3
    :goto_1
    return v0
.end method

.method public final Hb(LJ/d;)V
    .locals 2

    .line 1
    sget-object p1, LJ/j;->q:LC3/a;

    .line 2
    .line 3
    const-string v0, "HTTPS CA state may changed, let\'s reset the cache"

    .line 4
    .line 5
    invoke-virtual {p1, v0}, LC3/a;->debug(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, LJ/j;->l:LJ/e;

    .line 9
    .line 10
    invoke-virtual {p1}, LJ/e;->F()V

    .line 11
    .line 12
    .line 13
    new-instance p1, LJ/l;

    .line 14
    .line 15
    invoke-virtual {p0}, LJ/j;->Fb()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iget-object v1, p0, LJ/j;->l:LJ/e;

    .line 20
    .line 21
    invoke-virtual {v1}, LJ/e;->o()LJ/b;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-direct {p1, v0, v1}, LJ/l;-><init>(ZLJ/b;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, p1}, LJ/j;->Ub(LJ/l;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final Ib(Ljava/util/List;)V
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
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LE1/B;->c4(Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public J4()LJ/f;
    .locals 1

    .line 1
    iget-object v0, p0, LJ/j;->l:LJ/e;

    .line 2
    .line 3
    invoke-virtual {v0}, LJ/e;->h()LJ/f;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public J7(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;I)V
    .locals 1

    .line 1
    const-string v0, "mode"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "rule"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lcom/adguard/android/management/https/HttpsFilteringMode;->AllExceptDomainsFromList:Lcom/adguard/android/management/https/HttpsFilteringMode;

    .line 12
    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, LJ/j;->eb()Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v0, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    new-instance p1, LJ/j$f;

    .line 26
    .line 27
    invoke-direct {p1, p2}, LJ/j$f;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, p1}, LJ/j;->Xb(Lkotlin/jvm/functions/Function1;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    new-instance v0, LJ/j$g;

    .line 35
    .line 36
    invoke-direct {v0, p3, p2}, LJ/j$g;-><init>(ILjava/lang/String;)V

    .line 37
    .line 38
    .line 39
    sget-object p2, LJ/j$e;->a:[I

    .line 40
    .line 41
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    aget p1, p2, p1

    .line 46
    .line 47
    const/4 p2, 0x1

    .line 48
    if-eq p1, p2, :cond_2

    .line 49
    .line 50
    const/4 p2, 0x2

    .line 51
    if-eq p1, p2, :cond_1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    invoke-virtual {p0, v0}, LJ/j;->Wb(Lkotlin/jvm/functions/Function1;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_2
    invoke-virtual {p0, v0}, LJ/j;->Vb(Lkotlin/jvm/functions/Function1;)V

    .line 59
    .line 60
    .line 61
    :goto_0
    return-void
.end method

.method public final Jb(Ljava/util/List;)V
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
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LE1/B;->a4(Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public K4(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LE1/B;->G3(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public K5(LJ/q;)Ljava/lang/String;
    .locals 3

    .line 1
    const-string v0, "certificateType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, LJ/j;->yb(LJ/q;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    new-instance v0, Ljava/text/SimpleDateFormat;

    .line 11
    .line 12
    const-string v1, "ddMM_HHmmss"

    .line 13
    .line 14
    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 15
    .line 16
    invoke-direct {v0, v1, v2}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 17
    .line 18
    .line 19
    new-instance v1, Ljava/util/Date;

    .line 20
    .line 21
    invoke-direct {v1}, Ljava/util/Date;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    new-instance v1, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string p1, "_"

    .line 37
    .line 38
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string p1, ".crt"

    .line 45
    .line 46
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    return-object p1
.end method

.method public Kb(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LE1/B;->K3(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final Lb(Ljava/util/List;)V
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
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LE1/B;->U3(Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public M1()Z
    .locals 1

    .line 1
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/B;->M1()Ljava/lang/Boolean;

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
    invoke-virtual {p0}, LJ/j;->fa()LJ/j$c;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, LJ/j$c;->j()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    :goto_0
    return v0
.end method

.method public Mb(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LE1/B;->S3(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public N6()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LJ/j;->eb()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, LJ/j;->E()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v0, v1}, Lf7/q;->H0(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p0}, LJ/j;->Ab()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {v1}, Lf7/q;->d1(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-static {v0, v1}, Lf7/q;->D0(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p0}, LJ/j;->Bb()Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-static {v1}, Lf7/q;->d1(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-static {v0, v1}, Lf7/q;->D0(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {p0}, LJ/j;->w2()Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-static {v1}, Lf7/q;->d1(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-static {v0, v1}, Lf7/q;->D0(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    new-instance v1, Ljava/util/ArrayList;

    .line 50
    .line 51
    const/16 v2, 0xa

    .line 52
    .line 53
    invoke-static {v0, v2}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 58
    .line 59
    .line 60
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    if-eqz v2, :cond_0

    .line 69
    .line 70
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    check-cast v2, Ljava/lang/String;

    .line 75
    .line 76
    const/4 v3, 0x1

    .line 77
    invoke-virtual {p0, v2, v3}, LJ/j;->s6(Ljava/lang/String;Z)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_0
    return-object v1
.end method

.method public Na(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LE1/B;->F3(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final Nb(Ljava/util/List;)V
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
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LE1/B;->I3(Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final Ob(Ljava/util/List;)V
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
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LE1/B;->h4(Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final Pb(Ljava/util/List;)V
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
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LE1/B;->e4(Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final Qb(Ljava/util/List;)V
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
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LE1/B;->P3(Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public R2()LJ/i$e;
    .locals 11

    .line 1
    invoke-virtual {p0}, LJ/j;->B4()LJ/l;

    .line 2
    .line 3
    .line 4
    move-result-object v2

    .line 5
    invoke-virtual {p0}, LJ/j;->v1()Lcom/adguard/android/management/https/HttpsFilteringMode;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, LJ/j$e;->a:[I

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    aget v0, v1, v0

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    if-eq v0, v1, :cond_1

    .line 19
    .line 20
    const/4 v1, 0x2

    .line 21
    if-ne v0, v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0}, LJ/j;->o7()Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    :goto_0
    move-object v3, v0

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v0, Le7/l;

    .line 30
    .line 31
    invoke-direct {v0}, Le7/l;-><init>()V

    .line 32
    .line 33
    .line 34
    throw v0

    .line 35
    :cond_1
    invoke-virtual {p0}, LJ/j;->N6()Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    goto :goto_0

    .line 40
    :goto_1
    new-instance v10, LJ/i$e;

    .line 41
    .line 42
    invoke-virtual {p0}, LJ/j;->v1()Lcom/adguard/android/management/https/HttpsFilteringMode;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {p0}, LJ/j;->F()Z

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    invoke-virtual {p0}, LJ/j;->M1()Z

    .line 51
    .line 52
    .line 53
    move-result v5

    .line 54
    invoke-virtual {p0}, LJ/j;->D3()Z

    .line 55
    .line 56
    .line 57
    move-result v6

    .line 58
    invoke-virtual {p0}, LJ/j;->fa()LJ/j$c;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {v0}, LJ/j$c;->k()Z

    .line 63
    .line 64
    .line 65
    move-result v7

    .line 66
    invoke-virtual {p0}, LJ/j;->fa()LJ/j$c;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {v0}, LJ/j$c;->l()Z

    .line 71
    .line 72
    .line 73
    move-result v8

    .line 74
    invoke-virtual {p0}, LJ/j;->o2()Z

    .line 75
    .line 76
    .line 77
    move-result v9

    .line 78
    move-object v0, v10

    .line 79
    invoke-direct/range {v0 .. v9}, LJ/i$e;-><init>(Lcom/adguard/android/management/https/HttpsFilteringMode;LJ/l;Ljava/util/List;ZZZZZZ)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v10}, LJ/i$e;->h()LJ/l;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {v0}, LJ/l;->e()Z

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    if-eqz v1, :cond_2

    .line 91
    .line 92
    invoke-virtual {v0}, LJ/l;->f()Z

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    if-eqz v0, :cond_2

    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_2
    const/4 v10, 0x0

    .line 100
    :goto_2
    return-object v10
.end method

.method public declared-synchronized R7(Z)V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, LJ/j;->q:LC3/a;

    .line 3
    .line 4
    iget-object v1, p0, LJ/j;->c:LE1/B;

    .line 5
    .line 6
    invoke-interface {v1}, LE1/B;->W3()Ljava/lang/Boolean;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    new-instance v2, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    const-string v3, "Request \'enable/disable HTTPS filtering\' received, the current state is "

    .line 16
    .line 17
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", the new one is "

    .line 24
    .line 25
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v0, v1}, LC3/a;->info(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, LJ/j;->Fb()Z

    .line 39
    .line 40
    .line 41
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    if-ne v0, p1, :cond_0

    .line 43
    .line 44
    monitor-exit p0

    .line 45
    return-void

    .line 46
    :cond_0
    :try_start_1
    invoke-virtual {p0, p1}, LJ/j;->Tb(Z)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 47
    .line 48
    .line 49
    monitor-exit p0

    .line 50
    return-void

    .line 51
    :catchall_0
    move-exception p1

    .line 52
    monitor-exit p0

    .line 53
    throw p1
.end method

.method public final Rb(Ljava/util/List;)V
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
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LE1/B;->J3(Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public S8()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ/j;->f:LF/b;

    .line 2
    .line 3
    invoke-virtual {v0}, LF/b;->n()Ljava/util/List;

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
    check-cast v2, LD1/g;

    .line 33
    .line 34
    invoke-virtual {v2}, LD1/g;->a()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    return-object v1
.end method

.method public final Sb(Ljava/util/List;)V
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
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LE1/B;->O3(Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public T4()V
    .locals 2

    .line 1
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/B;->G3(Ljava/lang/Boolean;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public T6(ILkotlin/jvm/functions/Function1;)Lm3/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/Boolean;",
            ">;)",
            "Lm3/s<",
            "Le7/E;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "getFilterHttpsTraffic"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LJ/j;->n:Lm3/L;

    .line 7
    .line 8
    new-instance v1, LJ/j$y;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1, p2}, LJ/j$y;-><init>(LJ/j;ILkotlin/jvm/functions/Function1;)V

    .line 11
    .line 12
    .line 13
    invoke-static {v0, v1}, Lm3/Q;->a(Lm3/P;Lt7/a;)Lm3/s;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public T9()Z
    .locals 1

    .line 1
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/B;->T3()Ljava/lang/Boolean;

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
    invoke-virtual {p0}, LJ/j;->fa()LJ/j$c;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, LJ/j$c;->c()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    :goto_0
    return v0
.end method

.method public final Tb(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LE1/B;->Z3(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public Ua(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;)Z
    .locals 1

    .line 1
    const-string v0, "mode"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "rule"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, LJ/j$e;->a:[I

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    aget p1, v0, p1

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    if-eq p1, v0, :cond_1

    .line 21
    .line 22
    const/4 v0, 0x2

    .line 23
    if-ne p1, v0, :cond_0

    .line 24
    .line 25
    invoke-virtual {p0}, LJ/j;->Eb()Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-interface {p1, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    new-instance p1, Le7/l;

    .line 35
    .line 36
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 37
    .line 38
    .line 39
    throw p1

    .line 40
    :cond_1
    invoke-virtual {p0}, LJ/j;->Db()Ljava/util/List;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-interface {p1, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    :goto_0
    return p1
.end method

.method public final Ub(LJ/l;)V
    .locals 5

    .line 1
    iget-object v0, p0, LJ/j;->m:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LJ/j;->o:LJ/l;

    .line 5
    .line 6
    invoke-static {v1, p1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    sget-object v1, LJ/j;->q:LC3/a;

    .line 13
    .line 14
    iget-object v2, p0, LJ/j;->o:LJ/l;

    .line 15
    .line 16
    new-instance v3, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string v4, "HTTPS Filtering state changed, old: "

    .line 22
    .line 23
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string v2, ", new: "

    .line 30
    .line 31
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {v1, v2}, LC3/a;->info(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, LJ/j;->o:LJ/l;

    .line 45
    .line 46
    iget-object p1, p0, LJ/j;->i:Lm3/e;

    .line 47
    .line 48
    sget-object v1, LJ/m;->a:LJ/m;

    .line 49
    .line 50
    const-class v2, LJ/m;

    .line 51
    .line 52
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-interface {p1, v2, v1}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :catchall_0
    move-exception p1

    .line 61
    goto :goto_1

    .line 62
    :cond_0
    :goto_0
    sget-object p1, Le7/E;->a:Le7/E;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 63
    .line 64
    monitor-exit v0

    .line 65
    return-void

    .line 66
    :goto_1
    monitor-exit v0

    .line 67
    throw p1
.end method

.method public V7(LJ/q;)Landroid/content/Intent;
    .locals 5

    .line 1
    const-string v0, "certificateType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, LJ/j;->xb(LJ/q;)LJ/a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, p1}, LJ/j;->zb(LJ/q;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    sget-object v1, LJ/j;->q:LC3/a;

    .line 15
    .line 16
    new-instance v2, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string v3, "Request \'create an intent to install CA "

    .line 22
    .line 23
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string v3, " to the system\' received"

    .line 30
    .line 31
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v1, v2}, LC3/a;->info(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const/4 v2, 0x0

    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    :try_start_0
    invoke-virtual {v0}, LJ/a;->a()[B

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    if-nez v0, :cond_0

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    invoke-static {}, Landroid/security/KeyChain;->createInstallIntent()Landroid/content/Intent;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    const-string v3, "name"

    .line 56
    .line 57
    invoke-virtual {v1, v3, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 58
    .line 59
    .line 60
    const-string v3, "CERT"

    .line 61
    .line 62
    invoke-virtual {v1, v3, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;[B)Landroid/content/Intent;

    .line 63
    .line 64
    .line 65
    goto :goto_2

    .line 66
    :catchall_0
    move-exception v0

    .line 67
    goto :goto_1

    .line 68
    :cond_1
    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 69
    .line 70
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 71
    .line 72
    .line 73
    const-string v3, "Can\'t create an intent to install CA "

    .line 74
    .line 75
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    const-string v3, " to the system: can\'t get the certificate or it is null"

    .line 82
    .line 83
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-virtual {v1, v0}, LC3/a;->warn(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 91
    .line 92
    .line 93
    return-object v2

    .line 94
    :goto_1
    sget-object v1, LJ/j;->q:LC3/a;

    .line 95
    .line 96
    new-instance v3, Ljava/lang/StringBuilder;

    .line 97
    .line 98
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 99
    .line 100
    .line 101
    const-string v4, "Error while creating an \'install CA to System\' intent for "

    .line 102
    .line 103
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    invoke-virtual {v1, p1, v0}, LC3/a;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 114
    .line 115
    .line 116
    move-object v1, v2

    .line 117
    :goto_2
    if-eqz v1, :cond_2

    .line 118
    .line 119
    iget-object p1, p0, LJ/j;->l:LJ/e;

    .line 120
    .line 121
    invoke-virtual {p1}, LJ/e;->F()V

    .line 122
    .line 123
    .line 124
    move-object v2, v1

    .line 125
    :cond_2
    return-object v2
.end method

.method public final Vb(Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LJ/j;->E()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lf7/q;->b1(Ljava/util/Collection;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, LJ/j;->Jb(Ljava/util/List;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public W7(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;Z)V
    .locals 1

    .line 1
    const-string v0, "mode"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "rule"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, LJ/j$A;

    .line 12
    .line 13
    invoke-direct {v0, p3, p2}, LJ/j$A;-><init>(ZLjava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object p2, LJ/j$e;->a:[I

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    aget p1, p2, p1

    .line 23
    .line 24
    const/4 p2, 0x1

    .line 25
    if-eq p1, p2, :cond_1

    .line 26
    .line 27
    const/4 p2, 0x2

    .line 28
    if-eq p1, p2, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-virtual {p0, v0}, LJ/j;->ac(Lkotlin/jvm/functions/Function1;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    invoke-virtual {p0, v0}, LJ/j;->Yb(Lkotlin/jvm/functions/Function1;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v0}, LJ/j;->Zb(Lkotlin/jvm/functions/Function1;)V

    .line 39
    .line 40
    .line 41
    :goto_0
    return-void
.end method

.method public final Wb(Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LJ/j;->a8()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lf7/q;->b1(Ljava/util/Collection;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, LJ/j;->Lb(Ljava/util/List;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public Xa()V
    .locals 2

    .line 1
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/B;->F3(Ljava/lang/Boolean;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final Xb(Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LJ/j;->w2()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lf7/q;->b1(Ljava/util/Collection;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, LJ/j;->Nb(Ljava/util/List;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public Y6()V
    .locals 2

    .line 1
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/B;->A1(Lcom/adguard/android/management/https/HttpsFilteringMode;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final Yb(Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LJ/j;->Ab()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lf7/q;->b1(Ljava/util/Collection;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, LJ/j;->Ob(Ljava/util/List;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final Zb(Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LJ/j;->Bb()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lf7/q;->b1(Ljava/util/Collection;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, LJ/j;->Pb(Ljava/util/List;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public a4()Ljava/util/List;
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
    iget-object v0, p0, LJ/j;->f:LF/b;

    .line 2
    .line 3
    invoke-virtual {v0}, LF/b;->o()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public a8()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/B;->b4()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lx5/b;->a:Lx5/b;

    .line 10
    .line 11
    const-string v1, "/preset/https/ssl_block_list.txt"

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    invoke-virtual {v0, v1, v2}, Lx5/b;->e(Ljava/lang/String;Z)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, LJ/j;->fa()LJ/j$c;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, LJ/j$c;->d()Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    :cond_0
    return-object v0
.end method

.method public aa(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;)Z
    .locals 1

    .line 1
    const-string v0, "mode"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "rule"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, LJ/j$e;->a:[I

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    aget p1, v0, p1

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    if-eq p1, v0, :cond_1

    .line 21
    .line 22
    const/4 v0, 0x2

    .line 23
    if-ne p1, v0, :cond_0

    .line 24
    .line 25
    invoke-virtual {p0}, LJ/j;->a8()Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-interface {p1, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    new-instance p1, Le7/l;

    .line 35
    .line 36
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 37
    .line 38
    .line 39
    throw p1

    .line 40
    :cond_1
    invoke-virtual {p0}, LJ/j;->E()Ljava/util/List;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-interface {p1, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-nez p1, :cond_3

    .line 49
    .line 50
    invoke-virtual {p0}, LJ/j;->eb()Ljava/util/List;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-interface {p1, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    if-eqz p1, :cond_2

    .line 59
    .line 60
    invoke-virtual {p0}, LJ/j;->w2()Ljava/util/List;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-interface {p1, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    if-nez p1, :cond_2

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_2
    const/4 v0, 0x0

    .line 72
    :cond_3
    :goto_0
    return v0
.end method

.method public final ac(Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LJ/j;->Cb()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lf7/q;->b1(Ljava/util/Collection;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, LJ/j;->Qb(Ljava/util/List;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public b6(LJ/k;)V
    .locals 1

    .line 1
    const-string v0, "httpsFilteringSettingsFromLink"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LJ/k;->a()Ljava/lang/Boolean;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 13
    .line 14
    invoke-interface {v0}, LE1/B;->W3()Ljava/lang/Boolean;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0, p1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 25
    .line 26
    invoke-interface {v0, p1}, LE1/B;->Z3(Ljava/lang/Boolean;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public final bc(Lcom/adguard/android/management/https/HttpsFilteringMode;Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/management/https/HttpsFilteringMode;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    sget-object v0, LJ/j$e;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p1, v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p0}, LJ/j;->Eb()Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-static {p1}, Lf7/q;->b1(Ljava/util/Collection;)Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, p1}, LJ/j;->Sb(Ljava/util/List;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    invoke-virtual {p0}, LJ/j;->Db()Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-static {p1}, Lf7/q;->b1(Ljava/util/Collection;)Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, p1}, LJ/j;->Rb(Ljava/util/List;)V

    .line 43
    .line 44
    .line 45
    :goto_0
    return-void
.end method

.method public c8(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;)I
    .locals 3

    .line 1
    const-string v0, "mode"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "rule"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lkotlin/jvm/internal/E;

    .line 12
    .line 13
    invoke-direct {v0}, Lkotlin/jvm/internal/E;-><init>()V

    .line 14
    .line 15
    .line 16
    const/4 v1, -0x1

    .line 17
    iput v1, v0, Lkotlin/jvm/internal/E;->e:I

    .line 18
    .line 19
    sget-object v1, LJ/j$e;->a:[I

    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    aget v1, v1, v2

    .line 26
    .line 27
    const/4 v2, 0x1

    .line 28
    if-eq v1, v2, :cond_1

    .line 29
    .line 30
    const/4 v2, 0x2

    .line 31
    if-eq v1, v2, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    new-instance v1, LJ/j$t;

    .line 35
    .line 36
    invoke-direct {v1, v0, p2}, LJ/j$t;-><init>(Lkotlin/jvm/internal/E;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, v1}, LJ/j;->Wb(Lkotlin/jvm/functions/Function1;)V

    .line 40
    .line 41
    .line 42
    new-instance v1, LJ/j$u;

    .line 43
    .line 44
    invoke-direct {v1, p2}, LJ/j$u;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, v1}, LJ/j;->ac(Lkotlin/jvm/functions/Function1;)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    new-instance v1, LJ/j$r;

    .line 52
    .line 53
    invoke-direct {v1, v0, p2, p0}, LJ/j$r;-><init>(Lkotlin/jvm/internal/E;Ljava/lang/String;LJ/j;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0, v1}, LJ/j;->Vb(Lkotlin/jvm/functions/Function1;)V

    .line 57
    .line 58
    .line 59
    new-instance v1, LJ/j$s;

    .line 60
    .line 61
    invoke-direct {v1, p2}, LJ/j$s;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0, v1}, LJ/j;->Yb(Lkotlin/jvm/functions/Function1;)V

    .line 65
    .line 66
    .line 67
    :goto_0
    new-instance v1, LJ/j$v;

    .line 68
    .line 69
    invoke-direct {v1, p2}, LJ/j$v;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0, p1, v1}, LJ/j;->bc(Lcom/adguard/android/management/https/HttpsFilteringMode;Lkotlin/jvm/functions/Function1;)V

    .line 73
    .line 74
    .line 75
    iget p1, v0, Lkotlin/jvm/internal/E;->e:I

    .line 76
    .line 77
    return p1
.end method

.method public eb()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/B;->Y3()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lx5/b;->a:Lx5/b;

    .line 10
    .line 11
    const-string v1, "/preset/https/ssl_allow_list.txt"

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    invoke-virtual {v0, v1, v2}, Lx5/b;->e(Ljava/lang/String;Z)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, LJ/j;->fa()LJ/j$c;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, LJ/j$c;->a()Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    :cond_0
    return-object v0
.end method

.method public final fa()LJ/j$c;
    .locals 1

    .line 1
    iget-object v0, p0, LJ/j;->k:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LJ/j$c;

    .line 8
    .line 9
    return-object v0
.end method

.method public i7()Lm3/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lm3/s<",
            "Le7/E;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ/j;->n:Lm3/L;

    .line 2
    .line 3
    new-instance v1, LJ/j$x;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LJ/j$x;-><init>(LJ/j;)V

    .line 6
    .line 7
    .line 8
    invoke-static {v0, v1}, Lm3/Q;->a(Lm3/P;Lt7/a;)Lm3/s;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public j8()V
    .locals 2

    .line 1
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/B;->Z3(Ljava/lang/Boolean;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public k9(LJ/q;)LJ/g;
    .locals 5

    .line 1
    const-string v0, "certificateType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LJ/j;->l:LJ/e;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, LJ/e;->C(LJ/q;)LJ/g;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget-object v1, LJ/j;->q:LC3/a;

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {v0}, LJ/g;->a()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    new-instance v3, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 25
    .line 26
    .line 27
    const-string v4, "HTTPS CA "

    .line 28
    .line 29
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string p1, " remove result: "

    .line 36
    .line 37
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {v1, p1}, LC3/a;->debug(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    return-object v0
.end method

.method public m4()LJ/h;
    .locals 5

    .line 1
    new-instance v0, LJ/h;

    .line 2
    .line 3
    invoke-virtual {p0}, LJ/j;->B4()LJ/l;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p0}, LJ/j;->C1()Ljava/util/Map;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {p0}, LJ/j;->a4()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    iget-object v4, p0, LJ/j;->e:Lo0/a;

    .line 16
    .line 17
    invoke-direct {v0, v1, v2, v3, v4}, LJ/h;-><init>(LJ/l;Ljava/util/Map;Ljava/util/List;Lo0/a;)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method

.method public bridge synthetic nb(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LY/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LJ/j;->A5(LY/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public o2()Z
    .locals 1

    .line 1
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/B;->o2()Ljava/lang/Boolean;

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
    invoke-virtual {p0}, LJ/j;->fa()LJ/j$c;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, LJ/j$c;->p()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    :goto_0
    return v0
.end method

.method public o7()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LJ/j;->a8()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, LJ/j;->Cb()Ljava/util/List;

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
    move-result-object v0

    .line 17
    new-instance v1, Ljava/util/ArrayList;

    .line 18
    .line 19
    const/16 v2, 0xa

    .line 20
    .line 21
    invoke-static {v0, v2}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 26
    .line 27
    .line 28
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_0

    .line 37
    .line 38
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    check-cast v2, Ljava/lang/String;

    .line 43
    .line 44
    const/4 v3, 0x0

    .line 45
    invoke-virtual {p0, v2, v3}, LJ/j;->s6(Ljava/lang/String;Z)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    return-object v1
.end method

.method public p8(I)Lm3/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lm3/s<",
            "Le7/E;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ/j;->n:Lm3/L;

    .line 2
    .line 3
    new-instance v1, LJ/j$w;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, LJ/j$w;-><init>(LJ/j;I)V

    .line 6
    .line 7
    .line 8
    invoke-static {v0, v1}, Lm3/Q;->a(Lm3/P;Lt7/a;)Lm3/s;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public p9()V
    .locals 2

    .line 1
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/B;->g4(Ljava/lang/Boolean;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final s6(Ljava/lang/String;Z)Ljava/lang/String;
    .locals 7

    .line 1
    const-string v0, "\""

    .line 2
    .line 3
    if-eqz p2, :cond_2

    .line 4
    .line 5
    invoke-virtual {p0}, LJ/j;->Db()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-interface {p2, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    if-nez p2, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p2, 0x2

    .line 17
    const/4 v1, 0x0

    .line 18
    const-string v2, "$app="

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-static {p1, v2, v3, p2, v1}, LN8/o;->P(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    if-nez p2, :cond_1

    .line 26
    .line 27
    new-instance p2, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    const/4 v5, 0x4

    .line 47
    const/4 v6, 0x0

    .line 48
    const-string v2, "$app"

    .line 49
    .line 50
    const-string v3, "\"$app"

    .line 51
    .line 52
    const/4 v4, 0x0

    .line 53
    move-object v1, p1

    .line 54
    invoke-static/range {v1 .. v6}, LN8/o;->G(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    new-instance p2, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    goto :goto_0

    .line 74
    :cond_2
    invoke-virtual {p0}, LJ/j;->Eb()Ljava/util/List;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    invoke-interface {p2, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result p2

    .line 82
    if-eqz p2, :cond_3

    .line 83
    .line 84
    new-instance p2, Ljava/lang/StringBuilder;

    .line 85
    .line 86
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    :cond_3
    :goto_0
    return-object p1
.end method

.method public s7()V
    .locals 1

    .line 1
    iget-object v0, p0, LJ/j;->l:LJ/e;

    .line 2
    .line 3
    invoke-virtual {v0}, LJ/e;->e()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic sb()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ/j;->C7()LY/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public t4(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;Z)V
    .locals 1

    .line 1
    const-string v0, "mode"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "rule"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, LJ/j$B;

    .line 12
    .line 13
    invoke-direct {v0, p3, p2}, LJ/j$B;-><init>(ZLjava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1, v0}, LJ/j;->bc(Lcom/adguard/android/management/https/HttpsFilteringMode;Lkotlin/jvm/functions/Function1;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public t9(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LE1/B;->d4(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public ta()V
    .locals 1

    .line 1
    iget-object v0, p0, LJ/j;->l:LJ/e;

    .line 2
    .line 3
    invoke-virtual {v0}, LJ/e;->f()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public u4()V
    .locals 2

    .line 1
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, LE1/B;->d4(Ljava/lang/Boolean;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public u7(Lcom/adguard/android/management/https/HttpsFilteringMode;)V
    .locals 2

    .line 1
    const-string v0, "mode"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LJ/j$e;->a:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    aget p1, v0, p1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    const/4 v1, 0x0

    .line 16
    if-eq p1, v0, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x2

    .line 19
    if-eq p1, v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object p1, p0, LJ/j;->c:LE1/B;

    .line 23
    .line 24
    invoke-interface {p1, v1}, LE1/B;->P3(Ljava/util/List;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, LJ/j;->c:LE1/B;

    .line 28
    .line 29
    invoke-interface {p1, v1}, LE1/B;->O3(Ljava/util/List;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, LJ/j;->c:LE1/B;

    .line 33
    .line 34
    invoke-interface {p1, v1}, LE1/B;->U3(Ljava/util/List;)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    iget-object p1, p0, LJ/j;->c:LE1/B;

    .line 39
    .line 40
    invoke-interface {p1, v1}, LE1/B;->e4(Ljava/util/List;)V

    .line 41
    .line 42
    .line 43
    iget-object p1, p0, LJ/j;->c:LE1/B;

    .line 44
    .line 45
    invoke-interface {p1, v1}, LE1/B;->h4(Ljava/util/List;)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, LJ/j;->c:LE1/B;

    .line 49
    .line 50
    invoke-interface {p1, v1}, LE1/B;->a4(Ljava/util/List;)V

    .line 51
    .line 52
    .line 53
    iget-object p1, p0, LJ/j;->c:LE1/B;

    .line 54
    .line 55
    invoke-interface {p1, v1}, LE1/B;->J3(Ljava/util/List;)V

    .line 56
    .line 57
    .line 58
    iget-object p1, p0, LJ/j;->c:LE1/B;

    .line 59
    .line 60
    invoke-interface {p1, v1}, LE1/B;->I3(Ljava/util/List;)V

    .line 61
    .line 62
    .line 63
    :goto_0
    return-void
.end method

.method public v1()Lcom/adguard/android/management/https/HttpsFilteringMode;
    .locals 1

    .line 1
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/B;->v1()Lcom/adguard/android/management/https/HttpsFilteringMode;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LJ/j;->fa()LJ/j$c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, LJ/j$c;->r()Lcom/adguard/android/management/https/HttpsFilteringMode;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :cond_0
    return-object v0
.end method

.method public w2()Ljava/util/List;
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
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/B;->w2()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LJ/j;->fa()LJ/j$c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, LJ/j$c;->f()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :cond_0
    return-object v0
.end method

.method public w4(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 3

    .line 1
    const-string v0, "mode"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "oldRule"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "newRule"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v0, Lkotlin/jvm/internal/E;

    .line 17
    .line 18
    invoke-direct {v0}, Lkotlin/jvm/internal/E;-><init>()V

    .line 19
    .line 20
    .line 21
    const/4 v1, -0x1

    .line 22
    iput v1, v0, Lkotlin/jvm/internal/E;->e:I

    .line 23
    .line 24
    sget-object v1, LJ/j$e;->a:[I

    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    aget v1, v1, v2

    .line 31
    .line 32
    const/4 v2, 0x1

    .line 33
    if-eq v1, v2, :cond_1

    .line 34
    .line 35
    const/4 v2, 0x2

    .line 36
    if-eq v1, v2, :cond_0

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    new-instance v1, LJ/j$m;

    .line 40
    .line 41
    invoke-direct {v1, v0, p2, p3}, LJ/j$m;-><init>(Lkotlin/jvm/internal/E;Ljava/lang/String;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, v1}, LJ/j;->Wb(Lkotlin/jvm/functions/Function1;)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    new-instance v1, LJ/j$j;

    .line 49
    .line 50
    invoke-direct {v1, v0, p2, p0, p3}, LJ/j$j;-><init>(Lkotlin/jvm/internal/E;Ljava/lang/String;LJ/j;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, v1}, LJ/j;->Vb(Lkotlin/jvm/functions/Function1;)V

    .line 54
    .line 55
    .line 56
    new-instance v0, LJ/j$k;

    .line 57
    .line 58
    invoke-direct {v0, p0, p2}, LJ/j$k;-><init>(LJ/j;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0, v0}, LJ/j;->Xb(Lkotlin/jvm/functions/Function1;)V

    .line 62
    .line 63
    .line 64
    new-instance v0, LJ/j$l;

    .line 65
    .line 66
    invoke-direct {v0, p0, p2, p3}, LJ/j$l;-><init>(LJ/j;Ljava/lang/String;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, v0}, LJ/j;->Vb(Lkotlin/jvm/functions/Function1;)V

    .line 70
    .line 71
    .line 72
    :goto_0
    new-instance v0, LJ/j$n;

    .line 73
    .line 74
    invoke-direct {v0, p2, p4, p3}, LJ/j$n;-><init>(Ljava/lang/String;ZLjava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0, p1, v0}, LJ/j;->bc(Lcom/adguard/android/management/https/HttpsFilteringMode;Lkotlin/jvm/functions/Function1;)V

    .line 78
    .line 79
    .line 80
    return-void
.end method

.method public wb()Z
    .locals 1

    .line 1
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 2
    .line 3
    invoke-interface {v0}, LE1/B;->V3()Ljava/lang/Boolean;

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
    invoke-virtual {p0}, LJ/j;->fa()LJ/j$c;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, LJ/j$c;->e()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    :goto_0
    return v0
.end method

.method public x6(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LJ/j;->c:LE1/B;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, LE1/B;->g4(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final xb(LJ/q;)LJ/a;
    .locals 1

    .line 1
    sget-object v0, LJ/j$e;->b:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    iget-object p1, p0, LJ/j;->l:LJ/e;

    .line 16
    .line 17
    invoke-virtual {p1}, LJ/e;->q()LJ/a;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance p1, Le7/l;

    .line 23
    .line 24
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 25
    .line 26
    .line 27
    throw p1

    .line 28
    :cond_1
    iget-object p1, p0, LJ/j;->l:LJ/e;

    .line 29
    .line 30
    invoke-virtual {p1}, LJ/e;->v()LJ/a;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    :goto_0
    return-object p1
.end method

.method public y7(Ljava/lang/String;)Z
    .locals 1

    .line 1
    const-string v0, "packageName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LJ/j;->f:LF/b;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, LF/b;->t(Ljava/lang/String;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    return p1
.end method

.method public final yb(LJ/q;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, LJ/j$e;->b:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    iget-object p1, p0, LJ/j;->d:LD1/a;

    .line 16
    .line 17
    invoke-interface {p1}, LD1/a;->u()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance p1, Le7/l;

    .line 23
    .line 24
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 25
    .line 26
    .line 27
    throw p1

    .line 28
    :cond_1
    iget-object p1, p0, LJ/j;->d:LD1/a;

    .line 29
    .line 30
    invoke-interface {p1}, LD1/a;->s()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    :goto_0
    return-object p1
.end method

.method public final zb(LJ/q;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, LJ/j$e;->b:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    iget-object p1, p0, LJ/j;->d:LD1/a;

    .line 16
    .line 17
    invoke-interface {p1}, LD1/a;->j()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance p1, Le7/l;

    .line 23
    .line 24
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 25
    .line 26
    .line 27
    throw p1

    .line 28
    :cond_1
    iget-object p1, p0, LJ/j;->d:LD1/a;

    .line 29
    .line 30
    invoke-interface {p1}, LD1/a;->n()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    :goto_0
    return-object p1
.end method
