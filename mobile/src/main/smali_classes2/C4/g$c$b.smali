.class public final LC4/g$c$b;
.super Lkotlin/jvm/internal/r;
.source "SceneDialogPackager.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LC4/g$c;->invoke()V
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
.field public final synthetic e:LC4/g;

.field public final synthetic i:Landroid/content/Intent;

.field public final synthetic j:Landroid/os/Bundle;


# direct methods
.method public constructor <init>(LC4/g;Landroid/content/Intent;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    iput-object p1, p0, LC4/g$c$b;->e:LC4/g;

    .line 2
    .line 3
    iput-object p2, p0, LC4/g$c$b;->i:Landroid/content/Intent;

    .line 4
    .line 5
    iput-object p3, p0, LC4/g$c$b;->j:Landroid/os/Bundle;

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
    invoke-virtual {p0}, LC4/g$c$b;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    :try_start_0
    iget-object v0, p0, LC4/g$c$b;->e:LC4/g;

    invoke-virtual {v0}, LC4/h;->c()Landroid/app/Activity;

    move-result-object v0

    iget-object v1, p0, LC4/g$c$b;->i:Landroid/content/Intent;

    iget-object v2, p0, LC4/g$c$b;->j:Landroid/os/Bundle;

    invoke-virtual {v0, v1, v2}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;Landroid/os/Bundle;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    .line 3
    invoke-static {}, LC4/g;->r()LC3/n;

    move-result-object v1

    const-string v2, "Failed to execute the \'startActivity\' function"

    invoke-interface {v1, v2, v0}, LC3/n;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method
