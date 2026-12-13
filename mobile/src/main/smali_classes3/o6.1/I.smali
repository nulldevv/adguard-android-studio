.class public final Lo6/I;
.super Lcom/google/crypto/tink/shaded/protobuf/y;
.source "Keyset.java"

# interfaces
.implements Lcom/google/crypto/tink/shaded/protobuf/T;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo6/I$b;,
        Lo6/I$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/crypto/tink/shaded/protobuf/y<",
        "Lo6/I;",
        "Lo6/I$b;",
        ">;",
        "Lcom/google/crypto/tink/shaded/protobuf/T;"
    }
.end annotation


# static fields
.field private static final DEFAULT_INSTANCE:Lo6/I;

.field public static final KEY_FIELD_NUMBER:I = 0x2

.field private static volatile PARSER:Lcom/google/crypto/tink/shaded/protobuf/a0; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/crypto/tink/shaded/protobuf/a0<",
            "Lo6/I;",
            ">;"
        }
    .end annotation
.end field

.field public static final PRIMARY_KEY_ID_FIELD_NUMBER:I = 0x1


# instance fields
.field private key_:Lcom/google/crypto/tink/shaded/protobuf/A$i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/crypto/tink/shaded/protobuf/A$i<",
            "Lo6/I$c;",
            ">;"
        }
    .end annotation
.end field

.field private primaryKeyId_:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lo6/I;

    .line 2
    .line 3
    invoke-direct {v0}, Lo6/I;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lo6/I;->DEFAULT_INSTANCE:Lo6/I;

    .line 7
    .line 8
    const-class v1, Lo6/I;

    .line 9
    .line 10
    invoke-static {v1, v0}, Lcom/google/crypto/tink/shaded/protobuf/y;->S(Ljava/lang/Class;Lcom/google/crypto/tink/shaded/protobuf/y;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/y;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/y;->x()Lcom/google/crypto/tink/shaded/protobuf/A$i;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lo6/I;->key_:Lcom/google/crypto/tink/shaded/protobuf/A$i;

    .line 9
    .line 10
    return-void
.end method

.method public static synthetic V()Lo6/I;
    .locals 1

    .line 1
    sget-object v0, Lo6/I;->DEFAULT_INSTANCE:Lo6/I;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic W(Lo6/I;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lo6/I;->i0(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic X(Lo6/I;Lo6/I$c;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lo6/I;->Y(Lo6/I$c;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static e0()Lo6/I$b;
    .locals 1

    .line 1
    sget-object v0, Lo6/I;->DEFAULT_INSTANCE:Lo6/I;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/y;->t()Lcom/google/crypto/tink/shaded/protobuf/y$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lo6/I$b;

    .line 8
    .line 9
    return-object v0
.end method

.method public static g0(Ljava/io/InputStream;Lcom/google/crypto/tink/shaded/protobuf/p;)Lo6/I;
    .locals 1

    .line 1
    sget-object v0, Lo6/I;->DEFAULT_INSTANCE:Lo6/I;

    .line 2
    .line 3
    invoke-static {v0, p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/y;->M(Lcom/google/crypto/tink/shaded/protobuf/y;Ljava/io/InputStream;Lcom/google/crypto/tink/shaded/protobuf/p;)Lcom/google/crypto/tink/shaded/protobuf/y;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lo6/I;

    .line 8
    .line 9
    return-object p0
.end method

.method public static h0([BLcom/google/crypto/tink/shaded/protobuf/p;)Lo6/I;
    .locals 1

    .line 1
    sget-object v0, Lo6/I;->DEFAULT_INSTANCE:Lo6/I;

    .line 2
    .line 3
    invoke-static {v0, p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/y;->O(Lcom/google/crypto/tink/shaded/protobuf/y;[BLcom/google/crypto/tink/shaded/protobuf/p;)Lcom/google/crypto/tink/shaded/protobuf/y;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lo6/I;

    .line 8
    .line 9
    return-object p0
.end method


# virtual methods
.method public final Y(Lo6/I$c;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lo6/I;->Z()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lo6/I;->key_:Lcom/google/crypto/tink/shaded/protobuf/A$i;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final Z()V
    .locals 2

    .line 1
    iget-object v0, p0, Lo6/I;->key_:Lcom/google/crypto/tink/shaded/protobuf/A$i;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/google/crypto/tink/shaded/protobuf/A$i;->P0()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/crypto/tink/shaded/protobuf/y;->H(Lcom/google/crypto/tink/shaded/protobuf/A$i;)Lcom/google/crypto/tink/shaded/protobuf/A$i;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lo6/I;->key_:Lcom/google/crypto/tink/shaded/protobuf/A$i;

    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public bridge synthetic a()Lcom/google/crypto/tink/shaded/protobuf/S;
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/google/crypto/tink/shaded/protobuf/y;->z()Lcom/google/crypto/tink/shaded/protobuf/y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public a0(I)Lo6/I$c;
    .locals 1

    .line 1
    iget-object v0, p0, Lo6/I;->key_:Lcom/google/crypto/tink/shaded/protobuf/A$i;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lo6/I$c;

    .line 8
    .line 9
    return-object p1
.end method

.method public bridge synthetic b()Lcom/google/crypto/tink/shaded/protobuf/S$a;
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/google/crypto/tink/shaded/protobuf/y;->U()Lcom/google/crypto/tink/shaded/protobuf/y$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public b0()I
    .locals 1

    .line 1
    iget-object v0, p0, Lo6/I;->key_:Lcom/google/crypto/tink/shaded/protobuf/A$i;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public c0()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lo6/I$c;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lo6/I;->key_:Lcom/google/crypto/tink/shaded/protobuf/A$i;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic d()Lcom/google/crypto/tink/shaded/protobuf/S$a;
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/google/crypto/tink/shaded/protobuf/y;->I()Lcom/google/crypto/tink/shaded/protobuf/y$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public d0()I
    .locals 1

    .line 1
    iget v0, p0, Lo6/I;->primaryKeyId_:I

    .line 2
    .line 3
    return v0
.end method

.method public final i0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lo6/I;->primaryKeyId_:I

    .line 2
    .line 3
    return-void
.end method

.method public final w(Lcom/google/crypto/tink/shaded/protobuf/y$f;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    sget-object p2, Lo6/I$a;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, p2, p1

    .line 8
    .line 9
    const/4 p2, 0x0

    .line 10
    packed-switch p1, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 14
    .line 15
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 16
    .line 17
    .line 18
    throw p1

    .line 19
    :pswitch_0
    return-object p2

    .line 20
    :pswitch_1
    const/4 p1, 0x1

    .line 21
    invoke-static {p1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1

    .line 26
    :pswitch_2
    sget-object p1, Lo6/I;->PARSER:Lcom/google/crypto/tink/shaded/protobuf/a0;

    .line 27
    .line 28
    if-nez p1, :cond_1

    .line 29
    .line 30
    const-class p2, Lo6/I;

    .line 31
    .line 32
    monitor-enter p2

    .line 33
    :try_start_0
    sget-object p1, Lo6/I;->PARSER:Lcom/google/crypto/tink/shaded/protobuf/a0;

    .line 34
    .line 35
    if-nez p1, :cond_0

    .line 36
    .line 37
    new-instance p1, Lcom/google/crypto/tink/shaded/protobuf/y$b;

    .line 38
    .line 39
    sget-object p3, Lo6/I;->DEFAULT_INSTANCE:Lo6/I;

    .line 40
    .line 41
    invoke-direct {p1, p3}, Lcom/google/crypto/tink/shaded/protobuf/y$b;-><init>(Lcom/google/crypto/tink/shaded/protobuf/y;)V

    .line 42
    .line 43
    .line 44
    sput-object p1, Lo6/I;->PARSER:Lcom/google/crypto/tink/shaded/protobuf/a0;

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :catchall_0
    move-exception p1

    .line 48
    goto :goto_1

    .line 49
    :cond_0
    :goto_0
    monitor-exit p2

    .line 50
    goto :goto_2

    .line 51
    :goto_1
    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    throw p1

    .line 53
    :cond_1
    :goto_2
    return-object p1

    .line 54
    :pswitch_3
    sget-object p1, Lo6/I;->DEFAULT_INSTANCE:Lo6/I;

    .line 55
    .line 56
    return-object p1

    .line 57
    :pswitch_4
    const-string p1, "primaryKeyId_"

    .line 58
    .line 59
    const-string p2, "key_"

    .line 60
    .line 61
    const-class p3, Lo6/I$c;

    .line 62
    .line 63
    filled-new-array {p1, p2, p3}, [Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    const-string p2, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b"

    .line 68
    .line 69
    sget-object p3, Lo6/I;->DEFAULT_INSTANCE:Lo6/I;

    .line 70
    .line 71
    invoke-static {p3, p2, p1}, Lcom/google/crypto/tink/shaded/protobuf/y;->J(Lcom/google/crypto/tink/shaded/protobuf/S;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    return-object p1

    .line 76
    :pswitch_5
    new-instance p1, Lo6/I$b;

    .line 77
    .line 78
    invoke-direct {p1, p2}, Lo6/I$b;-><init>(Lo6/I$a;)V

    .line 79
    .line 80
    .line 81
    return-object p1

    .line 82
    :pswitch_6
    new-instance p1, Lo6/I;

    .line 83
    .line 84
    invoke-direct {p1}, Lo6/I;-><init>()V

    .line 85
    .line 86
    .line 87
    return-object p1

    .line 88
    nop

    .line 89
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
