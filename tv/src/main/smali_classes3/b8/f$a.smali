.class public final Lb8/f$a;
.super Lt6/l;
.source "ChannelFlow.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb8/f;->l(La8/f;Lr6/g;Lr6/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lt6/l;",
        "Lkotlin/jvm/functions/Function2<",
        "La8/f<",
        "-TT;>;",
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
        "\u0000\u0012\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\u0008\u0000\u0010\u0000\"\u0004\u0008\u0001\u0010\u00012\u000c\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00028\u00010\u0002H\u008a@\u00a2\u0006\u0004\u0008\u0005\u0010\u0006"
    }
    d2 = {
        "S",
        "T",
        "La8/f;",
        "it",
        "Lm6/E;",
        "<anonymous>",
        "(La8/f;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation

.annotation runtime Lt6/f;
    c = "kotlinx.coroutines.flow.internal.ChannelFlowOperator$collectWithContextUndispatched$2"
    f = "ChannelFlow.kt"
    l = {
        0x98
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public e:I

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:Lb8/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb8/f<",
            "TS;TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lb8/f;Lr6/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lb8/f<",
            "TS;TT;>;",
            "Lr6/d<",
            "-",
            "Lb8/f$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lb8/f$a;->j:Lb8/f;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lt6/l;-><init>(ILr6/d;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lr6/d;)Lr6/d;
    .locals 2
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
    new-instance v0, Lb8/f$a;

    .line 2
    .line 3
    iget-object v1, p0, Lb8/f$a;->j:Lb8/f;

    .line 4
    .line 5
    invoke-direct {v0, v1, p2}, Lb8/f$a;-><init>(Lb8/f;Lr6/d;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lb8/f$a;->i:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final invoke(La8/f;Lr6/d;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "La8/f<",
            "-TT;>;",
            "Lr6/d<",
            "-",
            "Lm6/E;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lb8/f$a;->create(Ljava/lang/Object;Lr6/d;)Lr6/d;

    move-result-object p1

    check-cast p1, Lb8/f$a;

    sget-object p2, Lm6/E;->a:Lm6/E;

    invoke-virtual {p1, p2}, Lb8/f$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, La8/f;

    check-cast p2, Lr6/d;

    invoke-virtual {p0, p1, p2}, Lb8/f$a;->invoke(La8/f;Lr6/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-static {}, Ls6/b;->d()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lb8/f$a;->e:I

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
    iget-object p1, p0, Lb8/f$a;->i:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p1, La8/f;

    .line 30
    .line 31
    iget-object v1, p0, Lb8/f$a;->j:Lb8/f;

    .line 32
    .line 33
    iput v2, p0, Lb8/f$a;->e:I

    .line 34
    .line 35
    invoke-virtual {v1, p1, p0}, Lb8/f;->m(La8/f;Lr6/d;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    if-ne p1, v0, :cond_2

    .line 40
    .line 41
    return-object v0

    .line 42
    :cond_2
    :goto_0
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 43
    .line 44
    return-object p1
.end method
