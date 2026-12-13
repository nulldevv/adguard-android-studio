.class public final LZ7/b$d;
.super Lt6/d;
.source "BufferedChannel.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ7/b;->p0(LZ7/b;Lr6/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lt6/d;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lt6/f;
    c = "kotlinx.coroutines.channels.BufferedChannel"
    f = "BufferedChannel.kt"
    l = {
        0x2e3
    }
    m = "receiveCatching-JP2dKIU$suspendImpl"
.end annotation


# instance fields
.field public synthetic e:Ljava/lang/Object;

.field public final synthetic i:LZ7/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LZ7/b<",
            "TE;>;"
        }
    .end annotation
.end field

.field public j:I


# direct methods
.method public constructor <init>(LZ7/b;Lr6/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LZ7/b<",
            "TE;>;",
            "Lr6/d<",
            "-",
            "LZ7/b$d;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LZ7/b$d;->i:LZ7/b;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lt6/d;-><init>(Lr6/d;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iput-object p1, p0, LZ7/b$d;->e:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LZ7/b$d;->j:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LZ7/b$d;->j:I

    .line 9
    .line 10
    iget-object p1, p0, LZ7/b$d;->i:LZ7/b;

    .line 11
    .line 12
    invoke-static {p1, p0}, LZ7/b;->p0(LZ7/b;Lr6/d;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {}, Ls6/b;->d()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-ne p1, v0, :cond_0

    .line 21
    .line 22
    return-object p1

    .line 23
    :cond_0
    invoke-static {p1}, LZ7/h;->b(Ljava/lang/Object;)LZ7/h;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method
