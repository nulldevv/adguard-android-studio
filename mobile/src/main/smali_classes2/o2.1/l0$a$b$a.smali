.class public final Lo2/l0$a$b$a;
.super Lkotlin/jvm/internal/r;
.source "RootSettingActions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/l0$a$b;->a(LD4/g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LD4/e;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LD4/e;",
        "Le7/E;",
        "b",
        "(LD4/e;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lkotlin/jvm/internal/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/G<",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Landroid/app/Activity;

.field public final synthetic j:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Boolean;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/G;Landroid/app/Activity;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/G<",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;",
            ">;",
            "Landroid/app/Activity;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lo2/l0$a$b$a;->e:Lkotlin/jvm/internal/G;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/l0$a$b$a;->i:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p3, p0, Lo2/l0$a$b$a;->j:Lkotlin/jvm/functions/Function1;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static synthetic a(Lkotlin/jvm/internal/G;Landroid/app/Activity;Lkotlin/jvm/functions/Function1;Ly4/b;LD4/j;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lo2/l0$a$b$a;->c(Lkotlin/jvm/internal/G;Landroid/app/Activity;Lkotlin/jvm/functions/Function1;Ly4/b;LD4/j;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lkotlin/jvm/internal/G;Landroid/app/Activity;Lkotlin/jvm/functions/Function1;Ly4/b;LD4/j;)V
    .locals 1

    .line 1
    const-string v0, "$neverAskCheckbox"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$activity"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "$onExitConfirmed"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "<anonymous parameter 0>"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string p3, "progress"

    .line 22
    .line 23
    invoke-static {p4, p3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object p0, p0, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;

    .line 29
    .line 30
    if-eqz p0, :cond_0

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;->isChecked()Z

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const/4 p0, 0x0

    .line 42
    :goto_0
    invoke-interface {p4}, LD4/j;->start()V

    .line 43
    .line 44
    .line 45
    sget-object p3, Lo2/l0;->a:Lo2/l0;

    .line 46
    .line 47
    invoke-static {p3, p1}, Lo2/l0;->a(Lo2/l0;Landroid/app/Activity;)V

    .line 48
    .line 49
    .line 50
    invoke-interface {p2, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    return-void
.end method


# virtual methods
.method public final b(LD4/e;)V
    .locals 4

    .line 1
    const-string v0, "$this$negative"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LD4/e;->d()Li5/d;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget v1, Le/l;->Rj:I

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Li5/d;->h(I)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lo2/l0$a$b$a;->e:Lkotlin/jvm/internal/G;

    .line 16
    .line 17
    iget-object v1, p0, Lo2/l0$a$b$a;->i:Landroid/app/Activity;

    .line 18
    .line 19
    iget-object v2, p0, Lo2/l0$a$b$a;->j:Lkotlin/jvm/functions/Function1;

    .line 20
    .line 21
    new-instance v3, Lo2/m0;

    .line 22
    .line 23
    invoke-direct {v3, v0, v1, v2}, Lo2/m0;-><init>(Lkotlin/jvm/internal/G;Landroid/app/Activity;Lkotlin/jvm/functions/Function1;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v3}, LD4/e;->e(Ly4/d$b;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LD4/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lo2/l0$a$b$a;->b(LD4/e;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
