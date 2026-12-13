.class public final LC1/c$c;
.super Lkotlin/jvm/internal/r;
.source "BaseSplashActivity.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LC1/c;->r(LZ1/a;)V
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
.field public final synthetic e:LZ1/a;

.field public final synthetic i:LC1/c;


# direct methods
.method public constructor <init>(LZ1/a;LC1/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LC1/c$c;->e:LZ1/a;

    .line 2
    .line 3
    iput-object p2, p0, LC1/c$c;->i:LC1/c;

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
    invoke-virtual {p0}, LC1/c$c;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    invoke-static {}, LC1/c;->n()LF2/n;

    move-result-object v0

    iget-object v1, p0, LC1/c$c;->e:LZ1/a;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "App is initialized, the first start-up step: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, LF2/n;->info(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, LC1/c$c;->i:LC1/c;

    invoke-static {v0}, LC1/c;->o(LC1/c;)LD1/b;

    move-result-object v0

    iget-object v1, p0, LC1/c$c;->i:LC1/c;

    iget-object v2, p0, LC1/c$c;->e:LZ1/a;

    invoke-virtual {v1}, LC1/c;->w()Landroid/os/Bundle;

    move-result-object v3

    invoke-virtual {v0, v1, v2, v3}, LD1/b;->f(Landroid/app/Activity;LZ1/a;Landroid/os/Bundle;)V

    return-void
.end method
