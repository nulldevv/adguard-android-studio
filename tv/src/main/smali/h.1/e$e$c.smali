.class public final Lh/e$e$c;
.super Lkotlin/jvm/internal/r;
.source "CRLiteManager.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lh/e$e;->h(LI2/g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lh/e$e$c$b;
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
.field public final synthetic e:LI2/g;

.field public final synthetic i:Lh/e$e;


# direct methods
.method public constructor <init>(LI2/g;Lh/e$e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lh/e$e$c;->e:LI2/g;

    .line 2
    .line 3
    iput-object p2, p0, Lh/e$e$c;->i:Lh/e$e;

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
    invoke-virtual {p0}, Lh/e$e$c;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 5

    .line 2
    invoke-static {}, Lh/e$e;->b()LF2/n;

    move-result-object v0

    iget-object v1, p0, Lh/e$e$c;->e:LI2/g;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Internet state changed to "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", let\'s check if CRLite DB should be updated on application start up"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, LF2/n;->debug(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lh/e$e$c;->e:LI2/g;

    invoke-virtual {v0}, LI2/g;->a()LI2/f;

    move-result-object v0

    invoke-virtual {v0}, LI2/f;->a()LI2/j;

    move-result-object v0

    sget-object v1, Lh/e$e$c$b;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v1, v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_2

    const/4 v2, 0x2

    if-eq v0, v2, :cond_2

    const/4 v3, 0x3

    if-eq v0, v3, :cond_0

    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, Lh/e$e$c;->i:Lh/e$e;

    invoke-static {v0}, Lh/e$e;->d(Lh/e$e;)Le1/d;

    move-result-object v0

    const-string v3, "crlite"

    invoke-virtual {v0, v3}, LP2/c;->a(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lh/e$e$c;->i:Lh/e$e;

    .line 5
    invoke-static {}, Lh/e$e;->b()LF2/n;

    move-result-object v1

    const-string v3, "Cannot perform CRLite DB update since no UpdatableModules registered for \'crlite\' id"

    invoke-interface {v1, v3}, LF2/n;->debug(Ljava/lang/String;)V

    .line 6
    invoke-static {v0}, Lh/e$e;->a(Lh/e$e;)Lp2/e;

    move-result-object v1

    invoke-static {v0}, Lh/e$e;->c(Lh/e$e;)Ljava/util/ArrayList;

    move-result-object v0

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-static {v1, v0, v3, v2, v4}, Lp2/e$a;->b(Lp2/e;Ljava/util/List;ZILjava/lang/Object;)V

    return-void

    .line 7
    :cond_1
    new-instance v0, Lp2/j;

    invoke-direct {v0, v1}, Lp2/j;-><init>(I)V

    .line 8
    iget-object v1, p0, Lh/e$e$c;->i:Lh/e$e;

    invoke-static {v1}, Lh/e$e;->d(Lh/e$e;)Le1/d;

    move-result-object v1

    new-instance v2, Lh/e$e$c$a;

    iget-object v4, p0, Lh/e$e$c;->i:Lh/e$e;

    invoke-direct {v2, v4, v0}, Lh/e$e$c$a;-><init>(Lh/e$e;Lp2/j;)V

    invoke-virtual {v1, v3, v2}, LP2/c;->c(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 9
    invoke-virtual {v0}, Lp2/j;->a()V

    :goto_0
    return-void

    .line 10
    :cond_2
    iget-object v0, p0, Lh/e$e$c;->e:LI2/g;

    .line 11
    invoke-static {}, Lh/e$e;->b()LF2/n;

    move-result-object v1

    invoke-virtual {v0}, LI2/g;->a()LI2/f;

    move-result-object v0

    invoke-virtual {v0}, LI2/f;->a()LI2/j;

    move-result-object v0

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Cannot perform CRLite DB update with connectivity state \'"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, "\'"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v1, v0}, LF2/n;->debug(Ljava/lang/String;)V

    return-void
.end method
