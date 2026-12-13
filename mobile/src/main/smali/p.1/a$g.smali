.class public final Lp/a$g;
.super Lkotlin/jvm/internal/r;
.source "BatteryManager.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lp/a;->r(Lcom/adguard/android/management/ApplicationLifecycleManager$b;)V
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
.field public final synthetic e:Lp/a;

.field public final synthetic i:Lcom/adguard/android/management/ApplicationLifecycleManager$b;


# direct methods
.method public constructor <init>(Lp/a;Lcom/adguard/android/management/ApplicationLifecycleManager$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp/a$g;->e:Lp/a;

    .line 2
    .line 3
    iput-object p2, p0, Lp/a$g;->i:Lcom/adguard/android/management/ApplicationLifecycleManager$b;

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
    invoke-virtual {p0}, Lp/a$g;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    iget-object v0, p0, Lp/a$g;->e:Lp/a;

    iget-object v1, p0, Lp/a$g;->i:Lcom/adguard/android/management/ApplicationLifecycleManager$b;

    invoke-virtual {v1}, Lcom/adguard/android/management/ApplicationLifecycleManager$b;->a()Z

    move-result v1

    invoke-static {v0, v1}, Lp/a;->f(Lp/a;Z)V

    return-void
.end method
