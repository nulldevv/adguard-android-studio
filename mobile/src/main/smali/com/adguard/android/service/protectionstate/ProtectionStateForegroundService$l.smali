.class public final Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$l;
.super Lkotlin/jvm/internal/r;
.source "ProtectionStateForegroundService.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->onStartCommand(Landroid/content/Intent;II)I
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
.field public final synthetic e:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;

.field public final synthetic i:Landroid/content/Intent;

.field public final synthetic j:I


# direct methods
.method public constructor <init>(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;Landroid/content/Intent;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$l;->e:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$l;->i:Landroid/content/Intent;

    .line 4
    .line 5
    iput p3, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$l;->j:I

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
    invoke-virtual {p0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$l;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 5

    .line 2
    sget-object v0, LW3/f;->a:LW3/f;

    iget-object v1, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$l;->e:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;

    invoke-static {v1}, LG2/c;->a(Landroid/content/Context;)LW3/e;

    move-result-object v1

    invoke-virtual {v0, v1}, LW3/f;->g(LW3/e;)Lm3/s;

    .line 3
    iget-object v0, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$l;->e:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;

    invoke-static {v0}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->e(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;)Lcom/adguard/android/service/protectionstate/b;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adguard/android/service/protectionstate/b;->m()Lm3/L;

    move-result-object v0

    new-instance v1, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$l$a;

    iget-object v2, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$l;->i:Landroid/content/Intent;

    iget v3, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$l;->j:I

    iget-object v4, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$l;->e:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;

    invoke-direct {v1, v2, v3, v4}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$l$a;-><init>(Landroid/content/Intent;ILcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;)V

    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    return-void
.end method
