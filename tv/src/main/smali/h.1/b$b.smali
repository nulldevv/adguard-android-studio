.class public final Lh/b$b;
.super Lkotlin/jvm/internal/r;
.source "ApplicationExitManagerImpl.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lh/b;->a(Landroid/content/Context;)V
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
.field public final synthetic e:Lh/b;

.field public final synthetic i:Landroid/content/Context;


# direct methods
.method public constructor <init>(Lh/b;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lh/b$b;->e:Lh/b;

    .line 2
    .line 3
    iput-object p2, p0, Lh/b$b;->i:Landroid/content/Context;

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
    invoke-virtual {p0}, Lh/b$b;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    invoke-static {}, Lh/b;->d()LF2/n;

    move-result-object v0

    const-string v1, "Request `exit from the AdGuard application` received"

    invoke-interface {v0, v1}, LF2/n;->info(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lh/b$b;->e:Lh/b;

    invoke-static {v0}, Lh/b;->f(Lh/b;)LN0/g;

    move-result-object v0

    invoke-virtual {v0}, LN0/g;->g1()V

    .line 4
    iget-object v0, p0, Lh/b$b;->e:Lh/b;

    invoke-static {v0}, Lh/b;->b(Lh/b;)Ln/a;

    move-result-object v0

    invoke-virtual {v0}, Ln/a;->m()Lp2/r;

    move-result-object v0

    invoke-virtual {v0}, Lp2/r;->c()Ljava/lang/Object;

    .line 5
    iget-object v0, p0, Lh/b$b;->e:Lh/b;

    invoke-static {v0}, Lh/b;->g(Lh/b;)LW0/d;

    move-result-object v0

    invoke-virtual {v0}, LW0/d;->G()Lp2/r;

    move-result-object v0

    invoke-virtual {v0}, Lp2/r;->c()Ljava/lang/Object;

    .line 6
    iget-object v0, p0, Lh/b$b;->e:Lh/b;

    invoke-static {v0}, Lh/b;->c(Lh/b;)LE/l;

    move-result-object v0

    invoke-virtual {v0}, LE/l;->g2()Lp2/r;

    move-result-object v0

    invoke-virtual {v0}, Lp2/r;->c()Ljava/lang/Object;

    .line 7
    sget-object v0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->r:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;

    iget-object v1, p0, Lh/b$b;->i:Landroid/content/Context;

    invoke-virtual {v0, v1}, Lg3/a;->k(Landroid/content/Context;)V

    .line 8
    sget-object v0, Lcom/adguard/android/service/StartOnBootService;->m:Lcom/adguard/android/service/StartOnBootService$a;

    iget-object v1, p0, Lh/b$b;->i:Landroid/content/Context;

    invoke-virtual {v0, v1}, Lcom/adguard/android/service/StartOnBootService$a;->k(Landroid/content/Context;)V

    .line 9
    iget-object v0, p0, Lh/b$b;->e:Lh/b;

    invoke-static {v0}, Lh/b;->e(Lh/b;)LB0/c;

    move-result-object v0

    invoke-virtual {v0}, LB0/c;->H()V

    .line 10
    sget-object v0, LF2/r;->a:LF2/r;

    invoke-virtual {v0}, LF2/r;->c()V

    const/4 v0, 0x0

    .line 11
    invoke-static {v0}, Ljava/lang/System;->exit(I)V

    new-instance v0, Ljava/lang/RuntimeException;

    const-string v1, "System.exit returned normally, while it was supposed to halt JVM."

    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
