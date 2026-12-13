.class public final LG3/d$c$b;
.super Lkotlin/jvm/internal/r;
.source "TvDialog.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG3/d$c;->invoke()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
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
.field public final synthetic e:Landroid/app/Activity;

.field public final synthetic i:Landroid/content/Intent;

.field public final synthetic j:Lp2/e;

.field public final synthetic k:J


# direct methods
.method public constructor <init>(Landroid/app/Activity;Landroid/content/Intent;Lp2/e;J)V
    .locals 0

    .line 1
    iput-object p1, p0, LG3/d$c$b;->e:Landroid/app/Activity;

    .line 2
    .line 3
    iput-object p2, p0, LG3/d$c$b;->i:Landroid/content/Intent;

    .line 4
    .line 5
    iput-object p3, p0, LG3/d$c$b;->j:Lp2/e;

    .line 6
    .line 7
    iput-wide p4, p0, LG3/d$c$b;->k:J

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LG3/d$c$b;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    :try_start_0
    iget-object v0, p0, LG3/d$c$b;->e:Landroid/app/Activity;

    iget-object v1, p0, LG3/d$c$b;->i:Landroid/content/Intent;

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;Landroid/os/Bundle;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    .line 3
    invoke-static {}, LG3/d;->a()LF2/n;

    move-result-object v1

    const-string v2, "Failed to execute the \'startActivity\' function"

    invoke-interface {v1, v2, v0}, LF2/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 4
    iget-object v0, p0, LG3/d$c$b;->j:Lp2/e;

    new-instance v1, LH3/a;

    iget-wide v2, p0, LG3/d$c$b;->k:J

    invoke-direct {v1, v2, v3}, LH3/a;-><init>(J)V

    .line 5
    const-class v2, LH3/a;

    invoke-static {v2}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v2

    invoke-interface {v0, v2, v1}, Lp2/e;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_0
    return-void
.end method
