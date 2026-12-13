.class public final LC4/a$c$b;
.super Lkotlin/jvm/internal/r;
.source "AbstractDialogPackager.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LC4/a$c;->invoke()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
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
        "\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u000b\u001a\u00020\u0008\"\u0008\u0008\u0000\u0010\u0001*\u00020\u0000\"\u000e\u0008\u0001\u0010\u0003*\u0008\u0012\u0004\u0012\u00028\u00000\u0002\"\u0014\u0008\u0002\u0010\u0005*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\"\u0008\u0008\u0003\u0010\u0007*\u00020\u0006H\n\u00a2\u0006\u0004\u0008\t\u0010\n"
    }
    d2 = {
        "LC4/j;",
        "S",
        "LA4/u;",
        "T",
        "LI4/e;",
        "E",
        "LI4/d;",
        "C",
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
.field public final synthetic e:LC4/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC4/a<",
            "TS;TT;TE;TC;>;"
        }
    .end annotation
.end field

.field public final synthetic i:Landroid/content/Intent;

.field public final synthetic j:Landroid/os/Bundle;


# direct methods
.method public constructor <init>(LC4/a;Landroid/content/Intent;Landroid/os/Bundle;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC4/a<",
            "TS;TT;TE;TC;>;",
            "Landroid/content/Intent;",
            "Landroid/os/Bundle;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LC4/a$c$b;->e:LC4/a;

    .line 2
    .line 3
    iput-object p2, p0, LC4/a$c$b;->i:Landroid/content/Intent;

    .line 4
    .line 5
    iput-object p3, p0, LC4/a$c$b;->j:Landroid/os/Bundle;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LC4/a$c$b;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    :try_start_0
    iget-object v0, p0, LC4/a$c$b;->e:LC4/a;

    invoke-virtual {v0}, LC4/a;->j()Landroid/app/Activity;

    move-result-object v0

    iget-object v1, p0, LC4/a$c$b;->i:Landroid/content/Intent;

    iget-object v2, p0, LC4/a$c$b;->j:Landroid/os/Bundle;

    invoke-virtual {v0, v1, v2}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;Landroid/os/Bundle;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    .line 3
    invoke-static {}, LC4/a;->d()LC3/n;

    move-result-object v1

    const-string v2, "Failed to execute the \'startActivity\' function"

    invoke-interface {v1, v2, v0}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method
