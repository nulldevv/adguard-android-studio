.class public final Ls/c$i;
.super Lkotlin/jvm/internal/r;
.source "ConflictCaseManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ls/c;->Kb(LT0/i;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ls/c$i$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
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
.field public final synthetic e:LT0/i;

.field public final synthetic i:Ls/c;


# direct methods
.method public constructor <init>(LT0/i;Ls/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ls/c$i;->e:LT0/i;

    .line 2
    .line 3
    iput-object p2, p0, Ls/c$i;->i:Ls/c;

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
    invoke-virtual {p0}, Ls/c$i;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, Ls/c$i;->e:LT0/i;

    invoke-virtual {v0}, LT0/i;->f()LT0/i$d;

    move-result-object v0

    sget-object v1, Ls/c$i$a;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v1, v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    const/4 v1, 0x2

    if-eq v0, v1, :cond_1

    const/4 v1, 0x5

    if-eq v0, v1, :cond_0

    goto :goto_1

    .line 3
    :cond_0
    iget-object v0, p0, Ls/c$i;->i:Ls/c;

    sget-object v1, Ls/e;->Watching:Ls/e;

    invoke-static {v0, v1}, Ls/c;->wb(Ls/c;Ls/e;)V

    .line 4
    iget-object v0, p0, Ls/c$i;->i:Ls/c;

    .line 5
    invoke-static {v0}, Ls/c;->o7(Ls/c;)[Ls/a;

    move-result-object v1

    array-length v2, v1

    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Ls/a;

    .line 6
    invoke-static {v0, v1}, Ls/c;->C7(Ls/c;[Ls/a;)V

    goto :goto_1

    .line 7
    :cond_1
    iget-object v0, p0, Ls/c$i;->i:Ls/c;

    sget-object v1, Ls/e;->Standby:Ls/e;

    invoke-static {v0, v1}, Ls/c;->wb(Ls/c;Ls/e;)V

    .line 8
    iget-object v0, p0, Ls/c$i;->i:Ls/c;

    invoke-static {v0}, Ls/c;->R0(Ls/c;)Ljava/util/HashMap;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v0

    const-string v1, "<get-values>(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, p0, Ls/c$i;->i:Ls/c;

    .line 9
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ls/c$e;

    .line 10
    invoke-static {v1}, Ls/c;->U0(Ls/c;)LG0/c;

    move-result-object v3

    invoke-virtual {v2}, Ls/c$e;->a()LS4/e;

    move-result-object v2

    invoke-virtual {v3, v2}, LS4/b;->k(LS4/e;)V

    goto :goto_0

    .line 11
    :cond_2
    iget-object v0, p0, Ls/c$i;->i:Ls/c;

    invoke-static {v0}, Ls/c;->R0(Ls/c;)Ljava/util/HashMap;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    :goto_1
    return-void
.end method
