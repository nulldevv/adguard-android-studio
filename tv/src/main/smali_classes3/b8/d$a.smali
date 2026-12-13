.class public final Lb8/d$a;
.super Lt6/l;
.source "ChannelFlow.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb8/d;->d(Lb8/d;La8/f;Lr6/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lt6/l;",
        "Lkotlin/jvm/functions/Function2<",
        "LX7/G;",
        "Lr6/d<",
        "-",
        "Lm6/E;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\u0008\u0000\u0010\u0000*\u00020\u0001H\u008a@\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "T",
        "LX7/G;",
        "Lm6/E;",
        "<anonymous>",
        "(LX7/G;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation

.annotation runtime Lt6/f;
    c = "kotlinx.coroutines.flow.internal.ChannelFlow$collect$2"
    f = "ChannelFlow.kt"
    l = {
        0x7b
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public e:I

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:La8/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "La8/f<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final synthetic k:Lb8/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb8/d<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(La8/f;Lb8/d;Lr6/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "La8/f<",
            "-TT;>;",
            "Lb8/d<",
            "TT;>;",
            "Lr6/d<",
            "-",
            "Lb8/d$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lb8/d$a;->j:La8/f;

    .line 2
    .line 3
    iput-object p2, p0, Lb8/d$a;->k:Lb8/d;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lt6/l;-><init>(ILr6/d;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lr6/d;)Lr6/d;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lr6/d<",
            "*>;)",
            "Lr6/d<",
            "Lm6/E;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lb8/d$a;

    .line 2
    .line 3
    iget-object v1, p0, Lb8/d$a;->j:La8/f;

    .line 4
    .line 5
    iget-object v2, p0, Lb8/d$a;->k:Lb8/d;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, p2}, Lb8/d$a;-><init>(La8/f;Lb8/d;Lr6/d;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lb8/d$a;->i:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final invoke(LX7/G;Lr6/d;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LX7/G;",
            "Lr6/d<",
            "-",
            "Lm6/E;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lb8/d$a;->create(Ljava/lang/Object;Lr6/d;)Lr6/d;

    move-result-object p1

    check-cast p1, Lb8/d$a;

    sget-object p2, Lm6/E;->a:Lm6/E;

    invoke-virtual {p1, p2}, Lb8/d$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LX7/G;

    check-cast p2, Lr6/d;

    invoke-virtual {p0, p1, p2}, Lb8/d$a;->invoke(LX7/G;Lr6/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    invoke-static {}, Ls6/b;->d()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lb8/d$a;->e:I

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    invoke-static {p1}, Lm6/p;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p1

    .line 24
    :cond_1
    invoke-static {p1}, Lm6/p;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lb8/d$a;->i:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p1, LX7/G;

    .line 30
    .line 31
    iget-object v1, p0, Lb8/d$a;->j:La8/f;

    .line 32
    .line 33
    iget-object v3, p0, Lb8/d$a;->k:Lb8/d;

    .line 34
    .line 35
    invoke-virtual {v3, p1}, Lb8/d;->i(LX7/G;)LZ7/t;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iput v2, p0, Lb8/d$a;->e:I

    .line 40
    .line 41
    invoke-static {v1, p1, p0}, La8/g;->e(La8/f;LZ7/t;Lr6/d;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    if-ne p1, v0, :cond_2

    .line 46
    .line 47
    return-object v0

    .line 48
    :cond_2
    :goto_0
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 49
    .line 50
    return-object p1
.end method
