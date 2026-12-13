.class public final Lw/c;
.super Ljava/lang/Object;
.source "DnsFilteringManagerImpl.kt"

# interfaces
.implements Lw/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lw/c$b;,
        Lw/c$c;,
        Lw/c$d;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00f0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0010\u0008\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u001c\n\u0002\u0018\u0002\n\u0002\u0008\u001a\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0013\n\u0002\u0018\u0002\n\u0002\u00082\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0018\u0000 \u00f8\u00012\u00020\u0001:\u0004\u00f9\u0001jlBo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002\u00a2\u0006\u0004\u0008!\u0010\"J%\u0010(\u001a\u00020 2\u000c\u0010%\u001a\u0008\u0012\u0004\u0012\u00020$0#2\u0006\u0010\'\u001a\u00020&H\u0002\u00a2\u0006\u0004\u0008(\u0010)J\u001f\u0010,\u001a\u00020+2\u0006\u0010*\u001a\u00020$2\u0006\u0010\'\u001a\u00020&H\u0002\u00a2\u0006\u0004\u0008,\u0010-J\u0015\u0010/\u001a\u0008\u0012\u0004\u0012\u00020.0#H\u0002\u00a2\u0006\u0004\u0008/\u00100J\u000f\u00101\u001a\u00020$H\u0002\u00a2\u0006\u0004\u00081\u00102J\u0017\u00104\u001a\u00020+2\u0006\u00103\u001a\u00020+H\u0002\u00a2\u0006\u0004\u00084\u00105J\u000f\u00107\u001a\u000206H\u0002\u00a2\u0006\u0004\u00087\u00108J\u0015\u0010:\u001a\u0008\u0012\u0004\u0012\u0002090#H\u0002\u00a2\u0006\u0004\u0008:\u00100J\u001f\u0010>\u001a\u00020+2\u0006\u0010;\u001a\u00020$2\u0006\u0010=\u001a\u00020<H\u0002\u00a2\u0006\u0004\u0008>\u0010?J\u0017\u0010A\u001a\u0002062\u0006\u0010@\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008A\u0010BJ\u0017\u0010C\u001a\u0002062\u0006\u0010@\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008C\u0010BJ\u0017\u0010D\u001a\u0002062\u0006\u0010@\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008D\u0010BJ\u0017\u0010E\u001a\u0002062\u0006\u0010@\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008E\u0010BJ\u001f\u0010H\u001a\u0002062\u0006\u0010F\u001a\u0002092\u0006\u0010G\u001a\u00020+H\u0016\u00a2\u0006\u0004\u0008H\u0010IJ\u0019\u0010J\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016\u00a2\u0006\u0004\u0008J\u0010KJ\u0017\u0010N\u001a\u0002062\u0006\u0010M\u001a\u00020LH\u0016\u00a2\u0006\u0004\u0008N\u0010OJ\u0017\u0010P\u001a\u00020+2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016\u00a2\u0006\u0004\u0008P\u0010QJ%\u0010T\u001a\u0008\u0012\u0004\u0012\u00020$0#2\u0006\u0010R\u001a\u00020+2\u0006\u0010S\u001a\u00020+H\u0016\u00a2\u0006\u0004\u0008T\u0010UJ)\u0010Z\u001a\u0004\u0018\u00010Y2\u0006\u0010V\u001a\u00020+2\u0006\u0010W\u001a\u00020+2\u0006\u0010X\u001a\u00020+H\u0016\u00a2\u0006\u0004\u0008Z\u0010[J\u0019\u0010\\\u001a\u0004\u0018\u0001092\u0006\u0010M\u001a\u00020LH\u0016\u00a2\u0006\u0004\u0008\\\u0010]J\u0019\u0010_\u001a\u0004\u0018\u00010^2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016\u00a2\u0006\u0004\u0008_\u0010`J\u0019\u0010b\u001a\u0004\u0018\u00010\u001e2\u0006\u0010a\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008b\u0010cJ\u000f\u0010e\u001a\u00020dH\u0016\u00a2\u0006\u0004\u0008e\u0010fJ\u000f\u0010h\u001a\u00020gH\u0016\u00a2\u0006\u0004\u0008h\u0010iR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008j\u0010kR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008l\u0010mR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008n\u0010oR\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008p\u0010qR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008r\u0010sR\u0014\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008t\u0010uR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008v\u0010wR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008x\u0010yR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008z\u0010{R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008|\u0010}R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008~\u0010\u007fR\u0016\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0080\u0001\u0010\u0081\u0001R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0082\u0001\u0010\u0083\u0001R\u001c\u0010\u0087\u0001\u001a\u00070\u0084\u0001R\u00020\u00008\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0085\u0001\u0010\u0086\u0001R5\u0010\u008c\u0001\u001a\u0008\u0012\u0004\u0012\u00020$0#2\r\u0010\u0088\u0001\u001a\u0008\u0012\u0004\u0012\u00020$0#8V@RX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u0089\u0001\u00100\"\u0006\u0008\u008a\u0001\u0010\u008b\u0001R4\u0010\u008e\u0001\u001a\u0008\u0012\u0004\u0012\u00020$0#2\r\u0010\u0088\u0001\u001a\u0008\u0012\u0004\u0012\u00020$0#8V@RX\u0096\u000e\u00a2\u0006\u000e\u001a\u0004\u0008j\u00100\"\u0006\u0008\u008d\u0001\u0010\u008b\u0001R*\u0010\u0093\u0001\u001a\u00020+2\u0007\u0010\u0088\u0001\u001a\u00020+8V@VX\u0096\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u008f\u0001\u0010\u0090\u0001\"\u0006\u0008\u0091\u0001\u0010\u0092\u0001R*\u0010\u0096\u0001\u001a\u00020+2\u0007\u0010\u0088\u0001\u001a\u00020+8V@VX\u0096\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u0094\u0001\u0010\u0090\u0001\"\u0006\u0008\u0095\u0001\u0010\u0092\u0001R.\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u001e2\t\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u001e8V@VX\u0096\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u0097\u0001\u0010\u0098\u0001\"\u0006\u0008\u0099\u0001\u0010\u009a\u0001R5\u0010\u009e\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u001e0#2\r\u0010\u0088\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u001e0#8V@VX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u009c\u0001\u00100\"\u0006\u0008\u009d\u0001\u0010\u008b\u0001R,\u0010\u00a4\u0001\u001a\u00030\u009f\u00012\u0008\u0010\u0088\u0001\u001a\u00030\u009f\u00018V@VX\u0096\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00a0\u0001\u0010\u00a1\u0001\"\u0006\u0008\u00a2\u0001\u0010\u00a3\u0001R5\u0010\u00a7\u0001\u001a\u0008\u0012\u0004\u0012\u00020$0#2\r\u0010\u0088\u0001\u001a\u0008\u0012\u0004\u0012\u00020$0#8V@VX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00a5\u0001\u00100\"\u0006\u0008\u00a6\u0001\u0010\u008b\u0001R,\u0010\u00ad\u0001\u001a\u00030\u00a8\u00012\u0008\u0010\u0088\u0001\u001a\u00030\u00a8\u00018V@VX\u0096\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00a9\u0001\u0010\u00aa\u0001\"\u0006\u0008\u00ab\u0001\u0010\u00ac\u0001R5\u0010\u00b0\u0001\u001a\u0008\u0012\u0004\u0012\u00020$0#2\r\u0010\u0088\u0001\u001a\u0008\u0012\u0004\u0012\u00020$0#8V@VX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00ae\u0001\u00100\"\u0006\u0008\u00af\u0001\u0010\u008b\u0001R5\u0010\u00b3\u0001\u001a\u0008\u0012\u0004\u0012\u00020$0#2\r\u0010\u0088\u0001\u001a\u0008\u0012\u0004\u0012\u00020$0#8V@VX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00b1\u0001\u00100\"\u0006\u0008\u00b2\u0001\u0010\u008b\u0001R*\u0010\u00b6\u0001\u001a\u00020+2\u0007\u0010\u0088\u0001\u001a\u00020+8V@VX\u0096\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00b4\u0001\u0010\u0090\u0001\"\u0006\u0008\u00b5\u0001\u0010\u0092\u0001R*\u0010\u00b9\u0001\u001a\u00020+2\u0007\u0010\u0088\u0001\u001a\u00020+8V@VX\u0096\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00b7\u0001\u0010\u0090\u0001\"\u0006\u0008\u00b8\u0001\u0010\u0092\u0001R\u0017\u0010\u00bb\u0001\u001a\u00020+8VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00ba\u0001\u0010\u0090\u0001R,\u0010\u00c1\u0001\u001a\u00030\u00bc\u00012\u0008\u0010\u0088\u0001\u001a\u00030\u00bc\u00018V@VX\u0096\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00bd\u0001\u0010\u00be\u0001\"\u0006\u0008\u00bf\u0001\u0010\u00c0\u0001R,\u0010\u00c4\u0001\u001a\u00030\u00bc\u00012\u0008\u0010\u0088\u0001\u001a\u00030\u00bc\u00018V@VX\u0096\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00c2\u0001\u0010\u00be\u0001\"\u0006\u0008\u00c3\u0001\u0010\u00c0\u0001R\u0017\u0010\u00c7\u0001\u001a\u00020&8VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00c5\u0001\u0010\u00c6\u0001R\u001c\u0010\u00c9\u0001\u001a\u0008\u0012\u0004\u0012\u0002090#8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00c8\u0001\u00100R)\u0010\u00cb\u0001\u001a\u00020+2\u0007\u0010\u0088\u0001\u001a\u00020+8V@VX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008l\u0010\u0090\u0001\"\u0006\u0008\u00ca\u0001\u0010\u0092\u0001R\u001c\u0010\u00cd\u0001\u001a\u0008\u0012\u0004\u0012\u00020^0#8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00cc\u0001\u00100R\u0017\u0010\u00cf\u0001\u001a\u00020&8VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00ce\u0001\u0010\u00c6\u0001R(\u0010\u00d2\u0001\u001a\u00020$2\u0007\u0010\u0088\u0001\u001a\u00020$8V@VX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u00d0\u0001\u00102\"\u0005\u0008\u00d1\u0001\u0010BR(\u0010\u00d5\u0001\u001a\u00020$2\u0007\u0010\u0088\u0001\u001a\u00020$8V@VX\u0096\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u00d3\u0001\u00102\"\u0005\u0008\u00d4\u0001\u0010BR*\u0010\u00d8\u0001\u001a\u00020+2\u0007\u0010\u0088\u0001\u001a\u00020+8V@VX\u0096\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00d6\u0001\u0010\u0090\u0001\"\u0006\u0008\u00d7\u0001\u0010\u0092\u0001R*\u0010\u00db\u0001\u001a\u00020+2\u0007\u0010\u0088\u0001\u001a\u00020+8V@VX\u0096\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00d9\u0001\u0010\u0090\u0001\"\u0006\u0008\u00da\u0001\u0010\u0092\u0001R*\u0010\u00de\u0001\u001a\u00020+2\u0007\u0010\u0088\u0001\u001a\u00020+8V@VX\u0096\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00dc\u0001\u0010\u0090\u0001\"\u0006\u0008\u00dd\u0001\u0010\u0092\u0001R*\u0010\u00e1\u0001\u001a\u00020+2\u0007\u0010\u0088\u0001\u001a\u00020+8V@VX\u0096\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00df\u0001\u0010\u0090\u0001\"\u0006\u0008\u00e0\u0001\u0010\u0092\u0001R*\u0010\u00e4\u0001\u001a\u00020+2\u0007\u0010\u0088\u0001\u001a\u00020+8V@VX\u0096\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00e2\u0001\u0010\u0090\u0001\"\u0006\u0008\u00e3\u0001\u0010\u0092\u0001R\u0017\u0010\u00e6\u0001\u001a\u00020&8VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00e5\u0001\u0010\u00c6\u0001R5\u0010\u00e9\u0001\u001a\u0008\u0012\u0004\u0012\u00020$0#2\r\u0010\u0088\u0001\u001a\u0008\u0012\u0004\u0012\u00020$0#8V@VX\u0096\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00e7\u0001\u00100\"\u0006\u0008\u00e8\u0001\u0010\u008b\u0001R\u001c\u0010\u00eb\u0001\u001a\u0008\u0012\u0004\u0012\u00020$0#8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00ea\u0001\u00100R*\u0010\u00ee\u0001\u001a\u00020+2\u0007\u0010\u0088\u0001\u001a\u00020+8V@VX\u0096\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00ec\u0001\u0010\u0090\u0001\"\u0006\u0008\u00ed\u0001\u0010\u0092\u0001R,\u0010\u00f4\u0001\u001a\u00030\u00ef\u00012\u0008\u0010\u0088\u0001\u001a\u00030\u00ef\u00018V@VX\u0096\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00f0\u0001\u0010\u00f1\u0001\"\u0006\u0008\u00f2\u0001\u0010\u00f3\u0001R*\u0010\u00f7\u0001\u001a\u00020+2\u0007\u0010\u0088\u0001\u001a\u00020+8V@VX\u0096\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00f5\u0001\u0010\u0090\u0001\"\u0006\u0008\u00f6\u0001\u0010\u0092\u0001\u00a8\u0006\u00fa\u0001"
    }
    d2 = {
        "Lw/c;",
        "Lw/b;",
        "Landroid/content/Context;",
        "context",
        "Lt1/l;",
        "dnsSettingsStorage",
        "Lt1/i;",
        "dnsFiltersStorage",
        "LK2/f;",
        "dnsServersStorage",
        "Lk/b;",
        "automationManager",
        "LB4/f;",
        "localization",
        "Lp2/e;",
        "bus",
        "LK2/d;",
        "dnsServersManager",
        "LC/d;",
        "flmCrud",
        "LC/f;",
        "flmUpdate",
        "Lz2/b;",
        "routingProvider",
        "LK2/g;",
        "dnsValidator",
        "Lp2/M;",
        "threading",
        "<init>",
        "(Landroid/content/Context;Lt1/l;Lt1/i;LK2/f;Lk/b;LB4/f;Lp2/e;LK2/d;LC/d;LC/f;Lz2/b;LK2/g;Lp2/M;)V",
        "LL2/b;",
        "server",
        "Lw/d;",
        "I2",
        "(LL2/b;)Lw/d;",
        "",
        "",
        "upstreams",
        "",
        "timeout",
        "J2",
        "(Ljava/util/List;J)Lw/d;",
        "upstream",
        "",
        "b2",
        "(Ljava/lang/String;J)Z",
        "Lcom/adguard/dnslibs/proxy/FilterParams;",
        "d2",
        "()Ljava/util/List;",
        "s2",
        "()Ljava/lang/String;",
        "enable",
        "a2",
        "(Z)Z",
        "Lm6/E;",
        "F2",
        "()V",
        "Lg1/b;",
        "Z1",
        "dnsServer",
        "Lw/b$b;",
        "strategy",
        "c2",
        "(Ljava/lang/String;Lw/b$b;)Z",
        "rule",
        "t",
        "(Ljava/lang/String;)V",
        "j0",
        "D",
        "H",
        "filterWithMeta",
        "enabled",
        "F1",
        "(Lg1/b;Z)V",
        "k1",
        "(LL2/b;)LL2/b;",
        "",
        "id",
        "r1",
        "(I)V",
        "R0",
        "(LL2/b;)Z",
        "skipVpnInterfaces",
        "useFallbackDns",
        "E1",
        "(ZZ)Ljava/util/List;",
        "ipv6FilteringEnabled",
        "httpsFilteringEnabled",
        "http3FilteringEnabled",
        "Lw/b$d;",
        "O1",
        "(ZZZ)Lw/b$d;",
        "u0",
        "(I)Lg1/b;",
        "LL2/a;",
        "i1",
        "(LL2/b;)LL2/a;",
        "name",
        "H0",
        "(Ljava/lang/String;)LL2/b;",
        "LP/c;",
        "e2",
        "()LP/c;",
        "Lw/b$c;",
        "I",
        "()Lw/b$c;",
        "c",
        "Landroid/content/Context;",
        "d",
        "Lt1/l;",
        "e",
        "Lt1/i;",
        "f",
        "LK2/f;",
        "g",
        "Lk/b;",
        "h",
        "LB4/f;",
        "i",
        "Lp2/e;",
        "j",
        "LK2/d;",
        "k",
        "LC/d;",
        "l",
        "LC/f;",
        "m",
        "Lz2/b;",
        "n",
        "LK2/g;",
        "o",
        "Lp2/M;",
        "Lw/c$d;",
        "p",
        "Lw/c$d;",
        "dnsFilteringAutomatableModuleAssistant",
        "value",
        "a",
        "G2",
        "(Ljava/util/List;)V",
        "allUserRules",
        "H2",
        "disabledUserRules",
        "R",
        "()Z",
        "W0",
        "(Z)V",
        "dnsModuleEnabled",
        "l0",
        "setDnsFilteringEnabled",
        "dnsFilteringEnabled",
        "g1",
        "()LL2/b;",
        "G0",
        "(LL2/b;)V",
        "selectedServer",
        "L",
        "setCustomServers",
        "customServers",
        "Lcom/adguard/android/storage/DnsFallbackUpstreamsType;",
        "v2",
        "()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;",
        "setFallbackUpstreamsType",
        "(Lcom/adguard/android/storage/DnsFallbackUpstreamsType;)V",
        "fallbackUpstreamsType",
        "u2",
        "setFallbackUpstreams",
        "fallbackUpstreams",
        "Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;",
        "j2",
        "()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;",
        "setBootstrapUpstreamsType",
        "(Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;)V",
        "bootstrapUpstreamsType",
        "i2",
        "setBootstrapUpstreams",
        "bootstrapUpstreams",
        "t2",
        "setFallbackDomains",
        "fallbackDomains",
        "n2",
        "setDetectSearchDomains",
        "detectSearchDomains",
        "E2",
        "setUseSystemDnsResolverForAutomaticDns",
        "useSystemDnsResolverForAutomaticDns",
        "C2",
        "systemResolverUsedForAutomaticDns",
        "Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;",
        "f2",
        "()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;",
        "setAdBlockRulesBlockingMode",
        "(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V",
        "adBlockRulesBlockingMode",
        "y2",
        "setHostsRulesBlockingMode",
        "hostsRulesBlockingMode",
        "B2",
        "()J",
        "requestTimeout",
        "M0",
        "filtersWithMeta",
        "U",
        "userFiltersEnabled",
        "p0",
        "providers",
        "h2",
        "blockedResponseTtlSecs",
        "k2",
        "setCustomBlockingIpv4",
        "customBlockingIpv4",
        "l2",
        "setCustomBlockingIpv6",
        "customBlockingIpv6",
        "g2",
        "setBlockEch",
        "blockEch",
        "D2",
        "setTryHttp3ForDoH",
        "tryHttp3ForDoH",
        "q2",
        "setEnableServfailOnUpstreamsFailure",
        "enableServfailOnUpstreamsFailure",
        "p2",
        "setEnableFallbackForNonFallbackDomains",
        "enableFallbackForNonFallbackDomains",
        "r2",
        "setEnableUpstreamsValidation",
        "enableUpstreamsValidation",
        "o2",
        "dnsCacheSize",
        "z2",
        "setOutboundProxyUpstreams",
        "outboundProxyUpstreams",
        "m2",
        "defaultOutboundProxyUpstreams",
        "w2",
        "setFilterSecureDnsEnabled",
        "filterSecureDnsEnabled",
        "Lcom/adguard/android/storage/FilterSecureDnsType;",
        "x2",
        "()Lcom/adguard/android/storage/FilterSecureDnsType;",
        "setFilterSecureDnsType",
        "(Lcom/adguard/android/storage/FilterSecureDnsType;)V",
        "filterSecureDnsType",
        "A2",
        "setPostQuantumCryptographyEnabled",
        "postQuantumCryptographyEnabled",
        "q",
        "b",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final q:Lw/c$b;

.field public static final r:LF2/n;


# instance fields
.field public final c:Landroid/content/Context;

.field public final d:Lt1/l;

.field public final e:Lt1/i;

.field public final f:LK2/f;

.field public final g:Lk/b;

.field public final h:LB4/f;

.field public final i:Lp2/e;

.field public final j:LK2/d;

.field public final k:LC/d;

.field public final l:LC/f;

.field public final m:Lz2/b;

.field public final n:LK2/g;

.field public final o:Lp2/M;

.field public final p:Lw/c$d;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lw/c$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lw/c$b;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lw/c;->q:Lw/c$b;

    .line 8
    .line 9
    sget-object v0, LF2/q;->a:LF2/q;

    .line 10
    .line 11
    const-class v1, Lw/c;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LF2/q;->b(Lkotlin/reflect/KClass;)LF2/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Lw/c;->r:LF2/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lt1/l;Lt1/i;LK2/f;Lk/b;LB4/f;Lp2/e;LK2/d;LC/d;LC/f;Lz2/b;LK2/g;Lp2/M;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "dnsSettingsStorage"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "dnsFiltersStorage"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "dnsServersStorage"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "automationManager"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "localization"

    .line 27
    .line 28
    invoke-static {p6, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "bus"

    .line 32
    .line 33
    invoke-static {p7, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v0, "dnsServersManager"

    .line 37
    .line 38
    invoke-static {p8, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const-string v0, "flmCrud"

    .line 42
    .line 43
    invoke-static {p9, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    const-string v0, "flmUpdate"

    .line 47
    .line 48
    invoke-static {p10, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    const-string v0, "routingProvider"

    .line 52
    .line 53
    invoke-static {p11, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    const-string v0, "dnsValidator"

    .line 57
    .line 58
    invoke-static {p12, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    const-string/jumbo v0, "threading"

    .line 62
    .line 63
    .line 64
    invoke-static {p13, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 68
    .line 69
    .line 70
    iput-object p1, p0, Lw/c;->c:Landroid/content/Context;

    .line 71
    .line 72
    iput-object p2, p0, Lw/c;->d:Lt1/l;

    .line 73
    .line 74
    iput-object p3, p0, Lw/c;->e:Lt1/i;

    .line 75
    .line 76
    iput-object p4, p0, Lw/c;->f:LK2/f;

    .line 77
    .line 78
    iput-object p5, p0, Lw/c;->g:Lk/b;

    .line 79
    .line 80
    iput-object p6, p0, Lw/c;->h:LB4/f;

    .line 81
    .line 82
    iput-object p7, p0, Lw/c;->i:Lp2/e;

    .line 83
    .line 84
    iput-object p8, p0, Lw/c;->j:LK2/d;

    .line 85
    .line 86
    iput-object p9, p0, Lw/c;->k:LC/d;

    .line 87
    .line 88
    iput-object p10, p0, Lw/c;->l:LC/f;

    .line 89
    .line 90
    iput-object p11, p0, Lw/c;->m:Lz2/b;

    .line 91
    .line 92
    iput-object p12, p0, Lw/c;->n:LK2/g;

    .line 93
    .line 94
    iput-object p13, p0, Lw/c;->o:Lp2/M;

    .line 95
    .line 96
    new-instance p1, Lw/c$d;

    .line 97
    .line 98
    invoke-direct {p1, p0}, Lw/c$d;-><init>(Lw/c;)V

    .line 99
    .line 100
    .line 101
    iput-object p1, p0, Lw/c;->p:Lw/c$d;

    .line 102
    .line 103
    invoke-interface {p13}, Lp2/M;->getBackground()Lp2/O;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    new-instance p2, Lw/c$a;

    .line 108
    .line 109
    invoke-direct {p2, p0}, Lw/c$a;-><init>(Lw/c;)V

    .line 110
    .line 111
    .line 112
    invoke-interface {p1, p2}, Lp2/O;->a(LB6/a;)V

    .line 113
    .line 114
    .line 115
    return-void
.end method

.method private G2(Ljava/util/List;)V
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
    iget-object v0, p0, Lw/c;->e:Lt1/i;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lt1/i;->f(Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private H2(Ljava/util/List;)V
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
    iget-object v0, p0, Lw/c;->e:Lt1/i;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lt1/i;->h(Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static final synthetic O0(Lw/c;Ljava/lang/String;J)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lw/c;->b2(Ljava/lang/String;J)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic R1(Lw/c;Ljava/lang/String;Lw/b$b;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lw/c;->c2(Ljava/lang/String;Lw/b$b;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic S1(Lw/c;)Lk/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lw/c;->g:Lk/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic T1()Lw/c$b;
    .locals 1

    .line 1
    sget-object v0, Lw/c;->q:Lw/c$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic U1(Lw/c;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lw/c;->c:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic V1(Lw/c;)Lw/c$d;
    .locals 0

    .line 1
    iget-object p0, p0, Lw/c;->p:Lw/c$d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic W1(Lw/c;)LC/f;
    .locals 0

    .line 1
    iget-object p0, p0, Lw/c;->l:LC/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic X1()LF2/n;
    .locals 1

    .line 1
    sget-object v0, Lw/c;->r:LF2/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic Y1(Lw/c;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lw/c;->F2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final Z1()Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lg1/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lw/c;->k:LC/d;

    .line 2
    .line 3
    invoke-virtual {v0}, LC/d;->d()Ljava/util/List;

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
    invoke-static {v1}, LC/e;->d(Ljava/util/List;)Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    return-object v0
.end method

.method private final s2()Ljava/lang/String;
    .locals 11

    .line 1
    invoke-virtual {p0}, Lw/c;->a()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lw/c;->c()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v1}, Ln6/q;->d1(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {v0, v1}, Ln6/q;->D0(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;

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
    invoke-static/range {v2 .. v10}, Ln6/q;->v0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    return-object v0
.end method

.method public static final synthetic z0(Lw/c;Z)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lw/c;->a2(Z)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method


# virtual methods
.method public A2()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lw/c;->d:Lt1/l;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/l;->J0()Ljava/lang/Boolean;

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
    sget-object v0, Lw/c$c;->a:Lw/c$c;

    .line 15
    .line 16
    invoke-virtual {v0}, Lw/c$c;->u()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    return v0
.end method

.method public B2()J
    .locals 2

    .line 1
    iget-object v0, p0, Lw/c;->d:Lt1/l;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/l;->m0()Ljava/lang/Long;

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

.method public C2()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lw/c;->E2()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Ln2/a;->a:Ln2/a;

    .line 8
    .line 9
    invoke-virtual {v0}, Ln2/a;->e()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lw/c;->m:Lz2/b;

    .line 16
    .line 17
    invoke-interface {v0}, Lz2/b;->z0()Z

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

.method public declared-synchronized D(Ljava/lang/String;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "rule"

    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lw/c;->a()Ljava/util/List;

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
    invoke-virtual {p0}, Lw/c;->c()Ljava/util/List;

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
    invoke-virtual {p0}, Lw/c;->c()Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {v0, p1}, Ln6/q;->I0(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-direct {p0, p1}, Lw/c;->H2(Ljava/util/List;)V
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

.method public D2()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lw/c;->d:Lt1/l;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/l;->s0()Ljava/lang/Boolean;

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
    sget-object v0, Lw/c$c;->a:Lw/c$c;

    .line 15
    .line 16
    invoke-virtual {v0}, Lw/c$c;->v()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    return v0
.end method

.method public E1(ZZ)Ljava/util/List;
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
    invoke-virtual {p0}, Lw/c;->C2()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string/jumbo p1, "system://"

    .line 8
    .line 9
    .line 10
    invoke-static {p1}, Ln6/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :cond_0
    iget-object v0, p0, Lw/c;->c:Landroid/content/Context;

    .line 16
    .line 17
    invoke-static {v0, p1, p2}, Lcom/adguard/corelibs/network/CoreNetworkUtils;->getSystemDnsServers(Landroid/content/Context;ZZ)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-nez p1, :cond_1

    .line 22
    .line 23
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    :cond_1
    return-object p1
.end method

.method public E2()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lw/c;->d:Lt1/l;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/l;->r0()Ljava/lang/Boolean;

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

.method public F1(Lg1/b;Z)V
    .locals 2

    .line 1
    const-string v0, "filterWithMeta"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lw/c;->k:LC/d;

    .line 7
    .line 8
    invoke-virtual {p1}, Lg1/b;->b()I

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
    invoke-static {v1}, Ln6/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0, v1, p2}, LC/d;->a(Ljava/util/List;Z)J

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lw/c;->F2()V

    .line 24
    .line 25
    .line 26
    if-eqz p2, :cond_0

    .line 27
    .line 28
    iget-object p2, p0, Lw/c;->o:Lp2/M;

    .line 29
    .line 30
    invoke-interface {p2}, Lp2/M;->getBackground()Lp2/O;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    new-instance v0, Lw/c$g;

    .line 35
    .line 36
    invoke-direct {v0, p0, p1}, Lw/c$g;-><init>(Lw/c;Lg1/b;)V

    .line 37
    .line 38
    .line 39
    invoke-interface {p2, v0}, Lp2/O;->a(LB6/a;)V

    .line 40
    .line 41
    .line 42
    :cond_0
    return-void
.end method

.method public final F2()V
    .locals 3

    .line 1
    iget-object v0, p0, Lw/c;->i:Lp2/e;

    .line 2
    .line 3
    new-instance v1, Lh3/b;

    .line 4
    .line 5
    sget-object v2, Lo1/p;->DnsFiltersMeta:Lo1/p;

    .line 6
    .line 7
    invoke-direct {v1, v2}, Lh3/b;-><init>(Lh3/c;)V

    .line 8
    .line 9
    .line 10
    const-class v2, Lh3/b;

    .line 11
    .line 12
    invoke-static {v2}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-interface {v0, v2, v1}, Lp2/e;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public G0(LL2/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lw/c;->j:LK2/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LK2/d;->o(LL2/b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public declared-synchronized H(Ljava/lang/String;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "rule"

    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lw/c;->c()Ljava/util/List;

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
    invoke-virtual {p0}, Lw/c;->c()Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {v0, p1}, Ln6/q;->E0(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-direct {p0, p1}, Lw/c;->H2(Ljava/util/List;)V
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

.method public H0(Ljava/lang/String;)LL2/b;
    .locals 3

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lw/c;->L()Ljava/util/List;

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
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_1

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
    check-cast v2, LL2/b;

    .line 26
    .line 27
    invoke-virtual {v2}, LL2/b;->b()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-static {v2, p1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v1, 0x0

    .line 39
    :goto_0
    check-cast v1, LL2/b;

    .line 40
    .line 41
    return-object v1
.end method

.method public I()Lw/b$c;
    .locals 4

    .line 1
    new-instance v0, Lw/b$c;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    invoke-static {p0, v3, v3, v1, v2}, Lw/b$a;->a(Lw/b;ZZILjava/lang/Object;)Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-direct {v0, v1}, Lw/b$c;-><init>(Ljava/util/List;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public final I2(LL2/b;)Lw/d;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lw/c;->r2()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, LA2/b;->a(Z)Ljava/lang/Boolean;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    sget-object v0, Lw/d$b;->a:Lw/d$b;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p1}, LL2/b;->d()Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-static {p1}, LA2/g;->b(Ljava/util/Collection;)Ljava/util/Collection;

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
    invoke-virtual {p0}, Lw/c;->B2()J

    .line 29
    .line 30
    .line 31
    move-result-wide v0

    .line 32
    invoke-virtual {p0, p1, v0, v1}, Lw/c;->J2(Ljava/util/List;J)Lw/d;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    sget-object v0, Lw/d$a;->a:Lw/d$a;

    .line 38
    .line 39
    :goto_0
    return-object v0
.end method

.method public final J2(Ljava/util/List;J)Lw/d;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;J)",
            "Lw/d;"
        }
    .end annotation

    .line 1
    sget-object v1, Lw/d$a;->a:Lw/d$a;

    .line 2
    .line 3
    sget-object v2, Lw/c;->r:LF2/n;

    .line 4
    .line 5
    :try_start_0
    sget-object v0, Lw/e;->e:Lw/e$a;

    .line 6
    .line 7
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    invoke-virtual {v0, v3}, Lw/e$a;->a(I)Lm6/n;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lm6/n;->a()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    check-cast v3, Lw/e;

    .line 20
    .line 21
    invoke-virtual {v0}, Lm6/n;->b()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Ly4/a;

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
    iget-object v4, v11, Lw/c;->o:Lp2/M;

    .line 46
    .line 47
    invoke-interface {v4}, Lp2/M;->getBackground()Lp2/O;

    .line 48
    .line 49
    .line 50
    move-result-object v12

    .line 51
    new-instance v13, Lw/c$h;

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
    invoke-direct/range {v4 .. v9}, Lw/c$h;-><init>(Lw/e;Lw/c;Ljava/lang/String;J)V

    .line 59
    .line 60
    .line 61
    invoke-interface {v12, v13}, Lp2/O;->a(LB6/a;)V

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
    invoke-virtual {v3}, Lw/e;->a()V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0}, Ly4/a;->a()Ljava/lang/Object;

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
    sget-object v0, Lw/d$b;->a:Lw/d$b;

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_1
    sget-object v0, Lw/d$a;->a:Lw/d$a;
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
    invoke-interface {v2, v3, v0}, LF2/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 116
    .line 117
    .line 118
    return-object v1
.end method

.method public L()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LL2/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lw/c;->j:LK2/d;

    .line 2
    .line 3
    invoke-virtual {v0}, LK2/d;->i()LK2/d$c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LK2/d$c;->b()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public M0()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lg1/b;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lw/c;->Z1()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public O1(ZZZ)Lw/b$d;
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
    invoke-virtual/range {p0 .. p0}, Lw/c;->g1()LL2/b;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    const/4 v4, 0x2

    .line 19
    const/4 v11, 0x0

    .line 20
    invoke-static {v0, v1, v2, v4, v11}, Lw/b$a;->a(Lw/b;ZZILjava/lang/Object;)Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object v35

    .line 24
    invoke-static {v0, v2, v2, v4, v11}, Lw/b$a;->a(Lw/b;ZZILjava/lang/Object;)Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object v36

    .line 28
    invoke-virtual/range {p0 .. p0}, Lw/c;->v2()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;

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
    invoke-virtual/range {p0 .. p0}, Lw/c;->n2()Z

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
    invoke-virtual/range {p0 .. p0}, Lw/c;->B2()J

    .line 56
    .line 57
    .line 58
    move-result-wide v5

    .line 59
    if-eqz v3, :cond_4

    .line 60
    .line 61
    invoke-virtual {v3}, LL2/b;->d()Ljava/util/List;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    if-eqz v1, :cond_4

    .line 66
    .line 67
    invoke-static {v1}, LA2/g;->b(Ljava/util/Collection;)Ljava/util/Collection;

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
    invoke-virtual/range {p0 .. p0}, Lw/c;->i2()Ljava/util/List;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-static {v1}, LA2/g;->b(Ljava/util/Collection;)Ljava/util/Collection;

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
    invoke-virtual/range {p0 .. p0}, Lw/c;->j2()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;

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
    invoke-virtual/range {p0 .. p0}, Lw/c;->u2()Ljava/util/List;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    invoke-static {v1}, LA2/g;->b(Ljava/util/Collection;)Ljava/util/Collection;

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
    invoke-virtual/range {p0 .. p0}, Lw/c;->v2()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;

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
    invoke-virtual/range {p0 .. p0}, Lw/c;->t2()Ljava/util/List;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-virtual/range {p0 .. p0}, Lw/c;->d2()Ljava/util/List;

    .line 129
    .line 130
    .line 131
    move-result-object v16

    .line 132
    invoke-virtual/range {p0 .. p0}, Lw/c;->f2()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 133
    .line 134
    .line 135
    move-result-object v17

    .line 136
    invoke-virtual/range {p0 .. p0}, Lw/c;->y2()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 137
    .line 138
    .line 139
    move-result-object v18

    .line 140
    xor-int/lit8 v20, p1, 0x1

    .line 141
    .line 142
    invoke-virtual/range {p0 .. p0}, Lw/c;->h2()J

    .line 143
    .line 144
    .line 145
    move-result-wide v22

    .line 146
    invoke-virtual/range {p0 .. p0}, Lw/c;->k2()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v24

    .line 150
    invoke-virtual/range {p0 .. p0}, Lw/c;->l2()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v25

    .line 154
    invoke-virtual/range {p0 .. p0}, Lw/c;->o2()J

    .line 155
    .line 156
    .line 157
    move-result-wide v26

    .line 158
    invoke-virtual/range {p0 .. p0}, Lw/c;->g2()Z

    .line 159
    .line 160
    .line 161
    move-result v28

    .line 162
    invoke-virtual/range {p0 .. p0}, Lw/c;->D2()Z

    .line 163
    .line 164
    .line 165
    move-result v29

    .line 166
    invoke-virtual/range {p0 .. p0}, Lw/c;->q2()Z

    .line 167
    .line 168
    .line 169
    move-result v30

    .line 170
    invoke-virtual/range {p0 .. p0}, Lw/c;->p2()Z

    .line 171
    .line 172
    .line 173
    move-result v31

    .line 174
    sget-object v2, Lw/c$c;->a:Lw/c$c;

    .line 175
    .line 176
    invoke-virtual {v2}, Lw/c$c;->n()Z

    .line 177
    .line 178
    .line 179
    move-result v32

    .line 180
    invoke-virtual/range {p0 .. p0}, Lw/c;->z2()Ljava/util/List;

    .line 181
    .line 182
    .line 183
    move-result-object v2

    .line 184
    invoke-static {v2}, LA2/g;->b(Ljava/util/Collection;)Ljava/util/Collection;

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
    invoke-virtual/range {p0 .. p0}, Lw/c;->m2()Ljava/util/List;

    .line 193
    .line 194
    .line 195
    move-result-object v2

    .line 196
    :cond_7
    move-object/from16 v33, v2

    .line 197
    .line 198
    invoke-virtual/range {p0 .. p0}, Lw/c;->m2()Ljava/util/List;

    .line 199
    .line 200
    .line 201
    move-result-object v34

    .line 202
    invoke-virtual/range {p0 .. p0}, Lw/c;->w2()Z

    .line 203
    .line 204
    .line 205
    move-result v37

    .line 206
    invoke-virtual/range {p0 .. p0}, Lw/c;->x2()Lcom/adguard/android/storage/FilterSecureDnsType;

    .line 207
    .line 208
    .line 209
    move-result-object v38

    .line 210
    invoke-virtual/range {p0 .. p0}, Lw/c;->A2()Z

    .line 211
    .line 212
    .line 213
    move-result v39

    .line 214
    new-instance v2, Lw/b$d;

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
    invoke-direct/range {v3 .. v40}, Lw/b$d;-><init>(ZJLjava/util/List;Ljava/util/List;ZLjava/util/List;Ljava/util/List;JJLjava/util/List;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;ZZZJLjava/lang/String;Ljava/lang/String;JZZZZZLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZLcom/adguard/android/storage/FilterSecureDnsType;ZZ)V

    .line 227
    .line 228
    .line 229
    invoke-virtual/range {p0 .. p0}, Lw/c;->R()Z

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

.method public bridge synthetic P1()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lw/c;->e2()LP/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public R()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lw/c;->d:Lt1/l;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/l;->R()Ljava/lang/Boolean;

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

.method public R0(LL2/b;)Z
    .locals 4

    .line 1
    const-string v0, "server"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lw/c;->j:LK2/d;

    .line 7
    .line 8
    invoke-virtual {v0}, LK2/d;->i()LK2/d$c;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, LK2/d$c;->b()Ljava/util/List;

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
    check-cast v1, LL2/b;

    .line 43
    .line 44
    invoke-virtual {v1}, LL2/b;->a()I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    invoke-virtual {p1}, LL2/b;->a()I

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

.method public U(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lw/c;->e:Lt1/i;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Lt1/i;->i(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public W0(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lw/c;->d:Lt1/l;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Lt1/l;->B0(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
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
    iget-object v0, p0, Lw/c;->e:Lt1/i;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/i;->a()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lw/c$c;->a:Lw/c$c;

    .line 10
    .line 11
    invoke-virtual {v0}, Lw/c$c;->b()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public final a2(Z)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lw/c;->R()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-ne p1, v0, :cond_0

    .line 6
    .line 7
    sget-object p1, Lw/c;->r:LF2/n;

    .line 8
    .line 9
    const-string v0, "DNS module already enabled, skip changing enabled state"

    .line 10
    .line 11
    invoke-interface {p1, v0}, LF2/n;->debug(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    return p1

    .line 16
    :cond_0
    invoke-virtual {p0, p1}, Lw/c;->W0(Z)V

    .line 17
    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    return p1
.end method

.method public final b2(Ljava/lang/String;J)Z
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
    invoke-static {p0, v0, v0, p1, v2}, Lw/b$a;->a(Lw/b;ZZILjava/lang/Object;)Ljava/util/List;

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
    iget-object v0, p0, Lw/c;->e:Lt1/i;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/i;->c()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lw/c$c;->a:Lw/c$c;

    .line 10
    .line 11
    invoke-virtual {v0}, Lw/c$c;->j()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public final c2(Ljava/lang/String;Lw/b$b;)Z
    .locals 11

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
    sget-object p1, Lw/c;->r:LF2/n;

    .line 9
    .line 10
    const-string p2, "Passed DNS server is empty"

    .line 11
    .line 12
    invoke-interface {p1, p2}, LF2/n;->debug(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return v1

    .line 16
    :cond_0
    sget-object v0, Lw/c;->r:LF2/n;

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
    invoke-interface {v0, v2}, LF2/n;->debug(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const-string/jumbo v2, "system"

    .line 39
    .line 40
    .line 41
    invoke-static {p1, v2}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    const/4 v3, 0x0

    .line 46
    const/4 v4, 0x1

    .line 47
    if-eqz v2, :cond_1

    .line 48
    .line 49
    invoke-virtual {p0, v3}, Lw/c;->G0(LL2/b;)V

    .line 50
    .line 51
    .line 52
    const-string p1, "Selected System DNS server"

    .line 53
    .line 54
    invoke-interface {v0, p1}, LF2/n;->debug(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    return v4

    .line 58
    :cond_1
    invoke-virtual {p0}, Lw/c;->p0()Ljava/util/List;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    if-eqz v2, :cond_3

    .line 71
    .line 72
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    move-object v5, v2

    .line 77
    check-cast v5, LL2/a;

    .line 78
    .line 79
    iget-object v6, p0, Lw/c;->h:LB4/f;

    .line 80
    .line 81
    invoke-virtual {v5, v6}, LL2/a;->e(LB4/f;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v5

    .line 85
    invoke-static {v5, p1, v4}, LV7/o;->x(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 86
    .line 87
    .line 88
    move-result v5

    .line 89
    if-eqz v5, :cond_2

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_3
    move-object v2, v3

    .line 93
    :goto_0
    check-cast v2, LL2/a;

    .line 94
    .line 95
    if-eqz v2, :cond_5

    .line 96
    .line 97
    iget-object p2, p0, Lw/c;->j:LK2/d;

    .line 98
    .line 99
    invoke-virtual {p2}, LK2/d;->i()LK2/d$c;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-virtual {p2, v2, v0}, LK2/d;->j(LL2/a;LK2/d$c;)LL2/e;

    .line 104
    .line 105
    .line 106
    move-result-object p2

    .line 107
    if-eqz p2, :cond_4

    .line 108
    .line 109
    invoke-virtual {p0, p2}, Lw/c;->G0(LL2/b;)V

    .line 110
    .line 111
    .line 112
    sget-object p2, Lw/c;->r:LF2/n;

    .line 113
    .line 114
    new-instance v0, Ljava/lang/StringBuilder;

    .line 115
    .line 116
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 117
    .line 118
    .line 119
    const-string v1, "Selected DNS provider "

    .line 120
    .line 121
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    invoke-interface {p2, p1}, LF2/n;->debug(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    return v4

    .line 135
    :cond_4
    sget-object p2, Lw/c;->r:LF2/n;

    .line 136
    .line 137
    new-instance v0, Ljava/lang/StringBuilder;

    .line 138
    .line 139
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 140
    .line 141
    .line 142
    const-string v2, "No DNS server associated with "

    .line 143
    .line 144
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    const-string p1, " name"

    .line 151
    .line 152
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    invoke-interface {p2, p1}, LF2/n;->debug(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    return v1

    .line 163
    :cond_5
    invoke-virtual {p0}, Lw/c;->L()Ljava/util/List;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    :cond_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 172
    .line 173
    .line 174
    move-result v2

    .line 175
    if-eqz v2, :cond_7

    .line 176
    .line 177
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    move-object v5, v2

    .line 182
    check-cast v5, LL2/b;

    .line 183
    .line 184
    invoke-virtual {v5}, LL2/b;->b()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v5

    .line 188
    sget-object v6, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 189
    .line 190
    invoke-virtual {v5, v6}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v5

    .line 194
    const-string/jumbo v7, "toLowerCase(...)"

    .line 195
    .line 196
    .line 197
    invoke-static {v5, v7}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {p1, v6}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v6

    .line 204
    invoke-static {v6, v7}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    invoke-static {v5, v6}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    move-result v5

    .line 211
    if-eqz v5, :cond_6

    .line 212
    .line 213
    goto :goto_1

    .line 214
    :cond_7
    move-object v2, v3

    .line 215
    :goto_1
    check-cast v2, LL2/b;

    .line 216
    .line 217
    const-string v0, "Selected DNS server: "

    .line 218
    .line 219
    if-eqz v2, :cond_8

    .line 220
    .line 221
    invoke-virtual {p0, v2}, Lw/c;->G0(LL2/b;)V

    .line 222
    .line 223
    .line 224
    sget-object p1, Lw/c;->r:LF2/n;

    .line 225
    .line 226
    invoke-virtual {v2}, LL2/b;->b()Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object p2

    .line 230
    new-instance v1, Ljava/lang/StringBuilder;

    .line 231
    .line 232
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 233
    .line 234
    .line 235
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 236
    .line 237
    .line 238
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 239
    .line 240
    .line 241
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object p2

    .line 245
    invoke-interface {p1, p2}, LF2/n;->debug(Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    return v4

    .line 249
    :cond_8
    const-string v2, ","

    .line 250
    .line 251
    const/4 v5, 0x2

    .line 252
    invoke-static {p1, v2, v1, v5, v3}, LA2/e;->e(Ljava/lang/CharSequence;Ljava/lang/String;ZILjava/lang/Object;)Ljava/util/List;

    .line 253
    .line 254
    .line 255
    move-result-object p1

    .line 256
    new-instance v2, Ljava/util/ArrayList;

    .line 257
    .line 258
    const/16 v5, 0xa

    .line 259
    .line 260
    invoke-static {p1, v5}, Ln6/q;->x(Ljava/lang/Iterable;I)I

    .line 261
    .line 262
    .line 263
    move-result v5

    .line 264
    invoke-direct {v2, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 265
    .line 266
    .line 267
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 268
    .line 269
    .line 270
    move-result-object p1

    .line 271
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 272
    .line 273
    .line 274
    move-result v5

    .line 275
    if-eqz v5, :cond_9

    .line 276
    .line 277
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    move-result-object v5

    .line 281
    check-cast v5, Ljava/lang/String;

    .line 282
    .line 283
    const-string v6, "://"

    .line 284
    .line 285
    invoke-static {v5, v6}, LA2/u;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object v5

    .line 289
    invoke-interface {v2, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    goto :goto_2

    .line 293
    :cond_9
    invoke-virtual {p0}, Lw/c;->L()Ljava/util/List;

    .line 294
    .line 295
    .line 296
    move-result-object p1

    .line 297
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 298
    .line 299
    .line 300
    move-result-object p1

    .line 301
    :cond_a
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 302
    .line 303
    .line 304
    move-result v5

    .line 305
    if-eqz v5, :cond_d

    .line 306
    .line 307
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 308
    .line 309
    .line 310
    move-result-object v5

    .line 311
    move-object v6, v5

    .line 312
    check-cast v6, LL2/b;

    .line 313
    .line 314
    invoke-virtual {v6}, LL2/b;->d()Ljava/util/List;

    .line 315
    .line 316
    .line 317
    move-result-object v6

    .line 318
    if-eqz v6, :cond_a

    .line 319
    .line 320
    invoke-interface {v6}, Ljava/util/Collection;->size()I

    .line 321
    .line 322
    .line 323
    move-result v7

    .line 324
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 325
    .line 326
    .line 327
    move-result v8

    .line 328
    if-eq v7, v8, :cond_b

    .line 329
    .line 330
    goto :goto_3

    .line 331
    :cond_b
    invoke-static {v6}, Ln6/q;->b1(Ljava/util/Collection;)Ljava/util/List;

    .line 332
    .line 333
    .line 334
    move-result-object v6

    .line 335
    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 336
    .line 337
    .line 338
    move-result-object v7

    .line 339
    :goto_4
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 340
    .line 341
    .line 342
    move-result v8

    .line 343
    if-eqz v8, :cond_e

    .line 344
    .line 345
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 346
    .line 347
    .line 348
    move-result-object v8

    .line 349
    invoke-interface {v6, v8}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 350
    .line 351
    .line 352
    move-result v9

    .line 353
    if-nez v9, :cond_c

    .line 354
    .line 355
    goto :goto_3

    .line 356
    :cond_c
    invoke-interface {v6, v8}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 357
    .line 358
    .line 359
    goto :goto_4

    .line 360
    :cond_d
    move-object v5, v3

    .line 361
    :cond_e
    check-cast v5, LL2/b;

    .line 362
    .line 363
    if-eqz v5, :cond_f

    .line 364
    .line 365
    invoke-virtual {p0, v5}, Lw/c;->G0(LL2/b;)V

    .line 366
    .line 367
    .line 368
    sget-object p1, Lw/c;->r:LF2/n;

    .line 369
    .line 370
    invoke-virtual {v5}, LL2/b;->b()Ljava/lang/String;

    .line 371
    .line 372
    .line 373
    move-result-object p2

    .line 374
    new-instance v1, Ljava/lang/StringBuilder;

    .line 375
    .line 376
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 377
    .line 378
    .line 379
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 380
    .line 381
    .line 382
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 383
    .line 384
    .line 385
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    move-result-object p2

    .line 389
    invoke-interface {p1, p2}, LF2/n;->debug(Ljava/lang/String;)V

    .line 390
    .line 391
    .line 392
    return v4

    .line 393
    :cond_f
    invoke-virtual {p0}, Lw/c;->p0()Ljava/util/List;

    .line 394
    .line 395
    .line 396
    move-result-object p1

    .line 397
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 398
    .line 399
    .line 400
    move-result-object p1

    .line 401
    :cond_10
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 402
    .line 403
    .line 404
    move-result v0

    .line 405
    if-eqz v0, :cond_16

    .line 406
    .line 407
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 408
    .line 409
    .line 410
    move-result-object v0

    .line 411
    check-cast v0, LL2/a;

    .line 412
    .line 413
    invoke-virtual {v0}, LL2/a;->f()Ljava/util/List;

    .line 414
    .line 415
    .line 416
    move-result-object v5

    .line 417
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 418
    .line 419
    .line 420
    move-result-object v5

    .line 421
    :cond_11
    :goto_5
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 422
    .line 423
    .line 424
    move-result v6

    .line 425
    if-eqz v6, :cond_14

    .line 426
    .line 427
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 428
    .line 429
    .line 430
    move-result-object v6

    .line 431
    move-object v7, v6

    .line 432
    check-cast v7, LL2/e;

    .line 433
    .line 434
    invoke-virtual {v7}, LL2/b;->d()Ljava/util/List;

    .line 435
    .line 436
    .line 437
    move-result-object v7

    .line 438
    if-eqz v7, :cond_11

    .line 439
    .line 440
    invoke-interface {v7}, Ljava/util/Collection;->size()I

    .line 441
    .line 442
    .line 443
    move-result v8

    .line 444
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 445
    .line 446
    .line 447
    move-result v9

    .line 448
    if-eq v8, v9, :cond_12

    .line 449
    .line 450
    goto :goto_5

    .line 451
    :cond_12
    invoke-static {v7}, Ln6/q;->b1(Ljava/util/Collection;)Ljava/util/List;

    .line 452
    .line 453
    .line 454
    move-result-object v7

    .line 455
    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 456
    .line 457
    .line 458
    move-result-object v8

    .line 459
    :goto_6
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 460
    .line 461
    .line 462
    move-result v9

    .line 463
    if-eqz v9, :cond_15

    .line 464
    .line 465
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 466
    .line 467
    .line 468
    move-result-object v9

    .line 469
    invoke-interface {v7, v9}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 470
    .line 471
    .line 472
    move-result v10

    .line 473
    if-nez v10, :cond_13

    .line 474
    .line 475
    goto :goto_5

    .line 476
    :cond_13
    invoke-interface {v7, v9}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 477
    .line 478
    .line 479
    goto :goto_6

    .line 480
    :cond_14
    move-object v6, v3

    .line 481
    :cond_15
    check-cast v6, LL2/e;

    .line 482
    .line 483
    if-eqz v6, :cond_10

    .line 484
    .line 485
    invoke-virtual {p0, v6}, Lw/c;->G0(LL2/b;)V

    .line 486
    .line 487
    .line 488
    sget-object p1, Lw/c;->r:LF2/n;

    .line 489
    .line 490
    iget-object p2, p0, Lw/c;->h:LB4/f;

    .line 491
    .line 492
    invoke-virtual {v0, p2}, LL2/a;->e(LB4/f;)Ljava/lang/String;

    .line 493
    .line 494
    .line 495
    move-result-object p2

    .line 496
    new-instance v0, Ljava/lang/StringBuilder;

    .line 497
    .line 498
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 499
    .line 500
    .line 501
    const-string v1, "Selected DNS provider: "

    .line 502
    .line 503
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 504
    .line 505
    .line 506
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 507
    .line 508
    .line 509
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 510
    .line 511
    .line 512
    move-result-object p2

    .line 513
    invoke-interface {p1, p2}, LF2/n;->debug(Ljava/lang/String;)V

    .line 514
    .line 515
    .line 516
    return v4

    .line 517
    :cond_16
    invoke-static {v2}, Lg/d;->a(Ljava/util/List;)LL2/c;

    .line 518
    .line 519
    .line 520
    move-result-object p1

    .line 521
    if-nez p1, :cond_17

    .line 522
    .line 523
    sget-object p1, Lw/c;->r:LF2/n;

    .line 524
    .line 525
    const-string p2, "Received incorrect DNS server name or DNS server type"

    .line 526
    .line 527
    invoke-interface {p1, p2}, LF2/n;->debug(Ljava/lang/String;)V

    .line 528
    .line 529
    .line 530
    return v1

    .line 531
    :cond_17
    instance-of v0, p2, Lw/b$b$a;

    .line 532
    .line 533
    if-eqz v0, :cond_18

    .line 534
    .line 535
    check-cast p2, Lw/b$b$a;

    .line 536
    .line 537
    invoke-virtual {p2}, Lw/b$b$a;->a()Ljava/lang/String;

    .line 538
    .line 539
    .line 540
    move-result-object p2

    .line 541
    iget-object v0, p0, Lw/c;->j:LK2/d;

    .line 542
    .line 543
    invoke-virtual {v0, p2, v2, p1}, LK2/d;->e(Ljava/lang/String;Ljava/util/List;LL2/c;)LL2/b;

    .line 544
    .line 545
    .line 546
    sget-object p1, Lw/c;->r:LF2/n;

    .line 547
    .line 548
    new-instance v0, Ljava/lang/StringBuilder;

    .line 549
    .line 550
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 551
    .line 552
    .line 553
    const-string v1, "DNS server "

    .line 554
    .line 555
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 556
    .line 557
    .line 558
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 559
    .line 560
    .line 561
    const-string p2, " selected"

    .line 562
    .line 563
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 564
    .line 565
    .line 566
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 567
    .line 568
    .line 569
    move-result-object p2

    .line 570
    invoke-interface {p1, p2}, LF2/n;->debug(Ljava/lang/String;)V

    .line 571
    .line 572
    .line 573
    return v4

    .line 574
    :cond_18
    new-instance p1, Lm6/l;

    .line 575
    .line 576
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 577
    .line 578
    .line 579
    throw p1
.end method

.method public d()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lw/c;->e:Lt1/i;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/i;->d()Ljava/lang/Boolean;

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

.method public final d2()Ljava/util/List;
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
    invoke-virtual {p0}, Lw/c;->l0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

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
    iget-object v3, p0, Lw/c;->c:Landroid/content/Context;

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
    invoke-virtual {p0}, Lw/c;->M0()Ljava/util/List;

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
    check-cast v6, Lg1/b;

    .line 63
    .line 64
    invoke-virtual {v6}, Lg1/b;->c()Lg1/a;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    invoke-virtual {v6}, Lg1/a;->a()Z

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
    check-cast v4, Lg1/b;

    .line 93
    .line 94
    new-instance v5, Ljava/io/File;

    .line 95
    .line 96
    invoke-virtual {v4}, Lg1/b;->b()I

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
    iget-object v6, p0, Lw/c;->k:LC/d;

    .line 126
    .line 127
    invoke-virtual {v4}, Lg1/b;->b()I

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
    invoke-static {v8, v9}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v6, v7, v8}, LC/d;->f(ILjava/lang/String;)Z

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
    invoke-virtual {v4}, Lg1/b;->b()I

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
    sget-object v6, Lw/c;->r:LF2/n;

    .line 187
    .line 188
    invoke-virtual {v4}, Lg1/b;->b()I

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
    invoke-interface {v6, v8}, LF2/n;->warn(Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    new-instance v6, Lcom/adguard/dnslibs/proxy/FilterParams;

    .line 218
    .line 219
    invoke-virtual {v4}, Lg1/b;->b()I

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
    sget-object v5, Lw/c;->r:LF2/n;

    .line 236
    .line 237
    invoke-virtual {v4}, Lg1/b;->b()I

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
    invoke-interface {v5, v6}, LF2/n;->warn(Ljava/lang/String;)V

    .line 264
    .line 265
    .line 266
    invoke-virtual {v4}, Lg1/b;->b()I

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
    iget-object v2, p0, Lw/c;->o:Lp2/M;

    .line 288
    .line 289
    invoke-interface {v2}, Lp2/M;->getBackground()Lp2/O;

    .line 290
    .line 291
    .line 292
    move-result-object v2

    .line 293
    new-instance v4, Lw/c$e;

    .line 294
    .line 295
    invoke-direct {v4, v1, p0}, Lw/c$e;-><init>(Ljava/util/List;Lw/c;)V

    .line 296
    .line 297
    .line 298
    invoke-interface {v2, v4}, Lp2/O;->a(LB6/a;)V

    .line 299
    .line 300
    .line 301
    :cond_6
    invoke-virtual {p0}, Lw/c;->d()Z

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
    invoke-direct {p0}, Lw/c;->s2()Ljava/lang/String;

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

.method public e2()LP/c;
    .locals 40

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Ljava/io/File;

    .line 4
    .line 5
    iget-object v2, v0, Lw/c;->c:Landroid/content/Context;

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
    invoke-virtual/range {p0 .. p0}, Lw/c;->R()Z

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
    invoke-virtual/range {p0 .. p0}, Lw/c;->l0()Z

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
    iget-object v2, v0, Lw/c;->f:LK2/f;

    .line 36
    .line 37
    invoke-interface {v2}, LK2/f;->t0()Ljava/lang/Integer;

    .line 38
    .line 39
    .line 40
    move-result-object v6

    .line 41
    invoke-virtual/range {p0 .. p0}, Lw/c;->L()Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object v8

    .line 45
    iget-object v2, v0, Lw/c;->f:LK2/f;

    .line 46
    .line 47
    invoke-interface {v2}, LK2/f;->r0()Ljava/util/Map;

    .line 48
    .line 49
    .line 50
    move-result-object v9

    .line 51
    invoke-virtual/range {p0 .. p0}, Lw/c;->v2()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;

    .line 52
    .line 53
    .line 54
    move-result-object v10

    .line 55
    invoke-virtual/range {p0 .. p0}, Lw/c;->u2()Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object v11

    .line 59
    invoke-virtual/range {p0 .. p0}, Lw/c;->i2()Ljava/util/List;

    .line 60
    .line 61
    .line 62
    move-result-object v12

    .line 63
    invoke-virtual/range {p0 .. p0}, Lw/c;->t2()Ljava/util/List;

    .line 64
    .line 65
    .line 66
    move-result-object v13

    .line 67
    invoke-virtual/range {p0 .. p0}, Lw/c;->n2()Z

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
    invoke-virtual/range {p0 .. p0}, Lw/c;->f2()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 76
    .line 77
    .line 78
    move-result-object v15

    .line 79
    invoke-virtual/range {p0 .. p0}, Lw/c;->y2()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 80
    .line 81
    .line 82
    move-result-object v16

    .line 83
    invoke-virtual/range {p0 .. p0}, Lw/c;->B2()J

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
    invoke-virtual/range {p0 .. p0}, Lw/c;->h2()J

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
    invoke-virtual/range {p0 .. p0}, Lw/c;->k2()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v19

    .line 103
    invoke-virtual/range {p0 .. p0}, Lw/c;->l2()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v20

    .line 107
    invoke-virtual/range {p0 .. p0}, Lw/c;->o2()J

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
    invoke-virtual/range {p0 .. p0}, Lw/c;->d()Z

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
    invoke-virtual/range {p0 .. p0}, Lw/c;->a()Ljava/util/List;

    .line 124
    .line 125
    .line 126
    move-result-object v23

    .line 127
    invoke-virtual/range {p0 .. p0}, Lw/c;->c()Ljava/util/List;

    .line 128
    .line 129
    .line 130
    move-result-object v24

    .line 131
    invoke-virtual/range {p0 .. p0}, Lw/c;->j2()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;

    .line 132
    .line 133
    .line 134
    move-result-object v25

    .line 135
    invoke-direct/range {p0 .. p0}, Lw/c;->Z1()Ljava/util/List;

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
    invoke-static {v2, v3}, Ln6/q;->x(Ljava/lang/Iterable;I)I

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
    check-cast v3, Lg1/b;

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
    invoke-virtual {v3}, Lg1/b;->b()I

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
    iget-object v13, v0, Lw/c;->k:LC/d;

    .line 210
    .line 211
    invoke-virtual {v3}, Lg1/b;->b()I

    .line 212
    .line 213
    .line 214
    move-result v14

    .line 215
    invoke-static {v2}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {v13, v14, v2}, LC/d;->f(ILjava/lang/String;)Z

    .line 219
    .line 220
    .line 221
    invoke-static {v3, v2}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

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
    invoke-virtual/range {p0 .. p0}, Lw/c;->g2()Z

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
    invoke-virtual/range {p0 .. p0}, Lw/c;->D2()Z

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
    invoke-virtual/range {p0 .. p0}, Lw/c;->q2()Z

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
    invoke-virtual/range {p0 .. p0}, Lw/c;->p2()Z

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
    invoke-virtual/range {p0 .. p0}, Lw/c;->r2()Z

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
    invoke-virtual/range {p0 .. p0}, Lw/c;->z2()Ljava/util/List;

    .line 284
    .line 285
    .line 286
    move-result-object v32

    .line 287
    invoke-virtual/range {p0 .. p0}, Lw/c;->w2()Z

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
    invoke-virtual/range {p0 .. p0}, Lw/c;->x2()Lcom/adguard/android/storage/FilterSecureDnsType;

    .line 296
    .line 297
    .line 298
    move-result-object v34

    .line 299
    invoke-virtual/range {p0 .. p0}, Lw/c;->A2()Z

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
    invoke-virtual/range {p0 .. p0}, Lw/c;->E2()Z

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
    new-instance v1, LP/c;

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
    invoke-direct/range {v3 .. v36}, LP/c;-><init>(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ly4/b;Ljava/util/List;Ljava/util/Map;Lcom/adguard/android/storage/DnsFallbackUpstreamsType;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;Lcom/adguard/android/storage/FilterSecureDnsType;Ljava/lang/Boolean;Ljava/lang/Boolean;)V

    .line 323
    .line 324
    .line 325
    return-object v1
.end method

.method public f2()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;
    .locals 2

    .line 1
    iget-object v0, p0, Lw/c;->d:Lt1/l;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/l;->A0()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lw/c$c;->a:Lw/c$c;

    .line 10
    .line 11
    invoke-virtual {v0}, Lw/c$c;->a()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "<get-AD_BLOCK_RULES_BLOCKING_MODE>(...)"

    .line 16
    .line 17
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-object v0
.end method

.method public g1()LL2/b;
    .locals 6

    .line 1
    iget-object v0, p0, Lw/c;->f:LK2/f;

    .line 2
    .line 3
    invoke-interface {v0}, LK2/f;->t0()Ljava/lang/Integer;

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
    iget-object v2, p0, Lw/c;->j:LK2/d;

    .line 15
    .line 16
    invoke-virtual {v2}, LK2/d;->i()LK2/d$c;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v2}, LK2/d$c;->b()Ljava/util/List;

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
    check-cast v5, LL2/b;

    .line 40
    .line 41
    invoke-virtual {v5}, LL2/b;->a()I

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
    check-cast v4, LL2/b;

    .line 50
    .line 51
    if-nez v4, :cond_4

    .line 52
    .line 53
    invoke-virtual {v2}, LK2/d$c;->d()Ljava/util/List;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-static {v2}, Ln6/q;->Z(Ljava/lang/Iterable;)LU7/h;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    sget-object v3, Lw/c$f;->e:Lw/c$f;

    .line 62
    .line 63
    invoke-static {v2, v3}, LU7/k;->s(LU7/h;Lkotlin/jvm/functions/Function1;)LU7/h;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-interface {v2}, LU7/h;->iterator()Ljava/util/Iterator;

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
    check-cast v4, LL2/e;

    .line 83
    .line 84
    invoke-virtual {v4}, LL2/b;->a()I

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
    check-cast v1, LL2/b;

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

.method public g2()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lw/c;->d:Lt1/l;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/l;->u0()Ljava/lang/Boolean;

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
    sget-object v0, Lw/c$c;->a:Lw/c$c;

    .line 15
    .line 16
    invoke-virtual {v0}, Lw/c$c;->d()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    return v0
.end method

.method public h2()J
    .locals 2

    .line 1
    iget-object v0, p0, Lw/c;->d:Lt1/l;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/l;->x0()Ljava/lang/Long;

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
    sget-object v0, Lw/c$c;->a:Lw/c$c;

    .line 15
    .line 16
    invoke-virtual {v0}, Lw/c$c;->c()J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    :goto_0
    return-wide v0
.end method

.method public i1(LL2/b;)LL2/a;
    .locals 5

    .line 1
    const-string v0, "server"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lw/c;->p0()Ljava/util/List;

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
    check-cast v2, LL2/a;

    .line 26
    .line 27
    invoke-virtual {v2}, LL2/a;->f()Ljava/util/List;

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
    check-cast v3, LL2/e;

    .line 57
    .line 58
    invoke-virtual {v3}, LL2/b;->a()I

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    invoke-virtual {p1}, LL2/b;->a()I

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
    check-cast v1, LL2/a;

    .line 71
    .line 72
    return-object v1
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
    iget-object v0, p0, Lw/c;->d:Lt1/l;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/l;->p0()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lw/c$c;->a:Lw/c$c;

    .line 10
    .line 11
    invoke-virtual {v0}, Lw/c$c;->e()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public declared-synchronized j0(Ljava/lang/String;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "rule"

    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lw/c;->c()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0, p1}, Ln6/q;->E0(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-direct {p0, v0}, Lw/c;->H2(Ljava/util/List;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lw/c;->a()Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {v0, p1}, Ln6/q;->E0(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-direct {p0, p1}, Lw/c;->G2(Ljava/util/List;)V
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

.method public j2()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;
    .locals 1

    .line 1
    iget-object v0, p0, Lw/c;->d:Lt1/l;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/l;->v0()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lw/c$c;->a:Lw/c$c;

    .line 10
    .line 11
    invoke-virtual {v0}, Lw/c$c;->f()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public k1(LL2/b;)LL2/b;
    .locals 5

    .line 1
    const-string v0, "server"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lw/c;->I2(LL2/b;)Lw/d;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Lw/d$b;->a:Lw/d$b;

    .line 11
    .line 12
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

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
    sget-object v0, Lw/c;->r:LF2/n;

    .line 20
    .line 21
    invoke-virtual {p1}, LL2/b;->a()I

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
    invoke-interface {v0, p1}, LF2/n;->debug(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    return-object v1

    .line 46
    :cond_0
    iget-object v0, p0, Lw/c;->j:LK2/d;

    .line 47
    .line 48
    invoke-virtual {v0}, LK2/d;->i()LK2/d$c;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {v0}, LK2/d$c;->b()Ljava/util/List;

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
    check-cast v3, LL2/b;

    .line 72
    .line 73
    invoke-virtual {v3}, LL2/b;->a()I

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    invoke-virtual {p1}, LL2/b;->a()I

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
    check-cast v2, LL2/b;

    .line 86
    .line 87
    if-eqz v2, :cond_5

    .line 88
    .line 89
    iget-object v0, p0, Lw/c;->j:LK2/d;

    .line 90
    .line 91
    invoke-virtual {p1}, LL2/b;->a()I

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    invoke-virtual {p1}, LL2/b;->b()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    invoke-virtual {p1}, LL2/b;->d()Ljava/util/List;

    .line 100
    .line 101
    .line 102
    move-result-object v4

    .line 103
    invoke-virtual {v0, v2, v3, v4}, LK2/d;->p(ILjava/lang/String;Ljava/util/List;)V

    .line 104
    .line 105
    .line 106
    iget-object v0, p0, Lw/c;->j:LK2/d;

    .line 107
    .line 108
    invoke-virtual {v0}, LK2/d;->i()LK2/d$c;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-virtual {v0}, LK2/d$c;->b()Ljava/util/List;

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
    check-cast v3, LL2/b;

    .line 132
    .line 133
    invoke-virtual {v3}, LL2/b;->a()I

    .line 134
    .line 135
    .line 136
    move-result v3

    .line 137
    invoke-virtual {p1}, LL2/b;->a()I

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
    check-cast v2, LL2/b;

    .line 146
    .line 147
    if-eqz v2, :cond_7

    .line 148
    .line 149
    iget-object p1, p0, Lw/c;->j:LK2/d;

    .line 150
    .line 151
    invoke-virtual {p1, v2}, LK2/d;->o(LL2/b;)V

    .line 152
    .line 153
    .line 154
    move-object v1, v2

    .line 155
    goto :goto_2

    .line 156
    :cond_5
    iget-object v0, p0, Lw/c;->j:LK2/d;

    .line 157
    .line 158
    invoke-virtual {p1}, LL2/b;->b()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    invoke-virtual {p1}, LL2/b;->d()Ljava/util/List;

    .line 163
    .line 164
    .line 165
    move-result-object v2

    .line 166
    if-nez v2, :cond_6

    .line 167
    .line 168
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    .line 169
    .line 170
    .line 171
    move-result-object v2

    .line 172
    :cond_6
    invoke-virtual {p1}, LL2/b;->c()LL2/c;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    invoke-virtual {v0, v1, v2, p1}, LK2/d;->e(Ljava/lang/String;Ljava/util/List;LL2/c;)LL2/b;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    :cond_7
    :goto_2
    return-object v1
.end method

.method public k2()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lw/c;->d:Lt1/l;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/l;->t0()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lw/c$c;->a:Lw/c$c;

    .line 10
    .line 11
    invoke-virtual {v0}, Lw/c$c;->g()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "<get-CUSTOM_BLOCKING_IPV4>(...)"

    .line 16
    .line 17
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-object v0
.end method

.method public l0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lw/c;->d:Lt1/l;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/l;->l0()Ljava/lang/Boolean;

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

.method public l2()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lw/c;->d:Lt1/l;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/l;->n0()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lw/c$c;->a:Lw/c$c;

    .line 10
    .line 11
    invoke-virtual {v0}, Lw/c$c;->h()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "<get-CUSTOM_BLOCKING_IPV6>(...)"

    .line 16
    .line 17
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-object v0
.end method

.method public m2()Ljava/util/List;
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
    sget-object v0, Lw/c$c;->a:Lw/c$c;

    .line 2
    .line 3
    invoke-virtual {v0}, Lw/c$c;->t()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public n2()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lw/c;->d:Lt1/l;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/l;->F0()Ljava/lang/Boolean;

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
    sget-object v0, Lw/c$c;->a:Lw/c$c;

    .line 15
    .line 16
    invoke-virtual {v0}, Lw/c$c;->i()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    return v0
.end method

.method public o2()J
    .locals 2

    .line 1
    iget-object v0, p0, Lw/c;->d:Lt1/l;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/l;->C0()Ljava/lang/Long;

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
    sget-object v0, Lw/c$c;->a:Lw/c$c;

    .line 15
    .line 16
    invoke-virtual {v0}, Lw/c$c;->k()J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    :goto_0
    return-wide v0
.end method

.method public p0()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LL2/a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lw/c;->j:LK2/d;

    .line 2
    .line 3
    invoke-virtual {v0}, LK2/d;->i()LK2/d$c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LK2/d$c;->d()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public p2()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lw/c;->d:Lt1/l;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/l;->o0()Ljava/lang/Boolean;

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
    sget-object v0, Lw/c$c;->a:Lw/c$c;

    .line 15
    .line 16
    invoke-virtual {v0}, Lw/c$c;->m()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    return v0
.end method

.method public q2()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lw/c;->d:Lt1/l;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/l;->y0()Ljava/lang/Boolean;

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
    sget-object v0, Lw/c$c;->a:Lw/c$c;

    .line 15
    .line 16
    invoke-virtual {v0}, Lw/c$c;->o()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    return v0
.end method

.method public r1(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lw/c;->j:LK2/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LK2/d;->n(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public r2()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lw/c;->d:Lt1/l;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/l;->H0()Ljava/lang/Boolean;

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

.method public declared-synchronized t(Ljava/lang/String;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "rule"

    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lw/c;->a()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0, p1}, Ln6/q;->I0(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-direct {p0, p1}, Lw/c;->G2(Ljava/util/List;)V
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

.method public t2()Ljava/util/List;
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
    iget-object v0, p0, Lw/c;->d:Lt1/l;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/l;->q0()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lw/c$c;->a:Lw/c$c;

    .line 10
    .line 11
    invoke-virtual {v0}, Lw/c$c;->p()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "<get-FALLBACK_DOMAINS>(...)"

    .line 16
    .line 17
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-object v0
.end method

.method public u0(I)Lg1/b;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lw/c;->M0()Ljava/util/List;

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
    check-cast v2, Lg1/b;

    .line 21
    .line 22
    invoke-virtual {v2}, Lg1/b;->b()I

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
    check-cast v1, Lg1/b;

    .line 31
    .line 32
    return-object v1
.end method

.method public u2()Ljava/util/List;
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
    iget-object v0, p0, Lw/c;->d:Lt1/l;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/l;->w0()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lw/c$c;->a:Lw/c$c;

    .line 10
    .line 11
    invoke-virtual {v0}, Lw/c$c;->q()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public v2()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;
    .locals 1

    .line 1
    iget-object v0, p0, Lw/c;->d:Lt1/l;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/l;->D0()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lw/c$c;->a:Lw/c$c;

    .line 10
    .line 11
    invoke-virtual {v0}, Lw/c$c;->r()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public w2()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lw/c;->d:Lt1/l;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/l;->G0()Ljava/lang/Boolean;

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

.method public x2()Lcom/adguard/android/storage/FilterSecureDnsType;
    .locals 1

    .line 1
    iget-object v0, p0, Lw/c;->d:Lt1/l;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/l;->z0()Lcom/adguard/android/storage/FilterSecureDnsType;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lw/c$c;->a:Lw/c$c;

    .line 10
    .line 11
    invoke-virtual {v0}, Lw/c$c;->s()Lcom/adguard/android/storage/FilterSecureDnsType;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public y2()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;
    .locals 2

    .line 1
    iget-object v0, p0, Lw/c;->d:Lt1/l;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/l;->I0()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lw/c$c;->a:Lw/c$c;

    .line 10
    .line 11
    invoke-virtual {v0}, Lw/c$c;->a()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "<get-AD_BLOCK_RULES_BLOCKING_MODE>(...)"

    .line 16
    .line 17
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-object v0
.end method

.method public z2()Ljava/util/List;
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
    iget-object v0, p0, Lw/c;->d:Lt1/l;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/l;->E0()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :cond_0
    return-object v0
.end method
