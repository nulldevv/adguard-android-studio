.class public final Lo2/O0$a$a;
.super Lkotlin/jvm/internal/r;
.source "UpdatesSettingsCatalog.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/O0$a;->invoke()V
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
.field public final synthetic e:Landroid/app/Activity;

.field public final synthetic i:Landroid/view/View;

.field public final synthetic j:Lcom/adguard/android/storage/AutoUpdatePeriod;

.field public final synthetic k:La1/a;


# direct methods
.method public constructor <init>(Landroid/app/Activity;Landroid/view/View;Lcom/adguard/android/storage/AutoUpdatePeriod;La1/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/O0$a$a;->e:Landroid/app/Activity;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/O0$a$a;->i:Landroid/view/View;

    .line 4
    .line 5
    iput-object p3, p0, Lo2/O0$a$a;->j:Lcom/adguard/android/storage/AutoUpdatePeriod;

    .line 6
    .line 7
    iput-object p4, p0, Lo2/O0$a$a;->k:La1/a;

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
    invoke-virtual {p0}, Lo2/O0$a$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 7

    .line 2
    iget-object v0, p0, Lo2/O0$a$a;->e:Landroid/app/Activity;

    iget-object v3, p0, Lo2/O0$a$a;->i:Landroid/view/View;

    new-instance v4, Lo2/O0$a$a$a;

    iget-object v1, p0, Lo2/O0$a$a;->j:Lcom/adguard/android/storage/AutoUpdatePeriod;

    iget-object v2, p0, Lo2/O0$a$a;->k:La1/a;

    invoke-direct {v4, v1, v2}, Lo2/O0$a$a$a;-><init>(Lcom/adguard/android/storage/AutoUpdatePeriod;La1/a;)V

    const/4 v5, 0x4

    const/4 v6, 0x0

    const-string v1, "Auto-update period"

    const/4 v2, 0x0

    invoke-static/range {v0 .. v6}, LC4/l;->b(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Landroid/view/View;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly4/d;

    return-void
.end method
