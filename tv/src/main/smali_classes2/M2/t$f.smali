.class public final LM2/t$f;
.super Lkotlin/jvm/internal/r;
.source "EventsManagerImpl.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM2/t;->s(LM2/i;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM2/t$f$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lm6/E;",
        "invoke",
        "()V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LM2/i;

.field public final synthetic i:LM2/t;


# direct methods
.method public constructor <init>(LM2/i;LM2/t;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM2/t$f;->e:LM2/i;

    .line 2
    .line 3
    iput-object p2, p0, LM2/t$f;->i:LM2/t;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LM2/t$f;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, LM2/t$f;->e:LM2/i;

    sget-object v1, LM2/t$f$c;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v1, v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    const/4 v1, 0x2

    if-eq v0, v1, :cond_0

    const/4 v1, 0x3

    if-eq v0, v1, :cond_0

    const/4 v1, 0x4

    if-eq v0, v1, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    iget-object v0, p0, LM2/t$f;->i:LM2/t;

    invoke-static {v0}, LM2/t;->h(LM2/t;)Lx2/a;

    move-result-object v0

    new-instance v1, LM2/t$f$b;

    iget-object v2, p0, LM2/t$f;->i:LM2/t;

    invoke-direct {v1, v2}, LM2/t$f$b;-><init>(LM2/t;)V

    invoke-virtual {v0, v1}, Lx2/a;->g(Lkotlin/jvm/functions/Function1;)Lx2/f;

    move-result-object v0

    .line 4
    invoke-virtual {v0}, Lx2/f;->a()Ljava/lang/Object;

    goto :goto_0

    .line 5
    :cond_1
    iget-object v0, p0, LM2/t$f;->i:LM2/t;

    invoke-static {v0}, LM2/t;->h(LM2/t;)Lx2/a;

    move-result-object v0

    new-instance v1, LM2/t$f$a;

    iget-object v2, p0, LM2/t$f;->i:LM2/t;

    invoke-direct {v1, v2}, LM2/t$f$a;-><init>(LM2/t;)V

    invoke-virtual {v0, v1}, Lx2/a;->g(Lkotlin/jvm/functions/Function1;)Lx2/f;

    move-result-object v0

    invoke-virtual {v0}, Lx2/f;->a()Ljava/lang/Object;

    :goto_0
    return-void
.end method
