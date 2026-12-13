.class public final Lo2/d0$b$a$a$a$a;
.super Lkotlin/jvm/internal/r;
.source "PreferencesCatalog.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/d0$b$a$a$a;->a(Ljava/lang/Boolean;)V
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
.field public final synthetic e:Z

.field public final synthetic i:Lo2/d0;

.field public final synthetic j:Ljava/lang/Boolean;

.field public final synthetic k:Landroid/view/View;


# direct methods
.method public constructor <init>(ZLo2/d0;Ljava/lang/Boolean;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lo2/d0$b$a$a$a$a;->e:Z

    .line 2
    .line 3
    iput-object p2, p0, Lo2/d0$b$a$a$a$a;->i:Lo2/d0;

    .line 4
    .line 5
    iput-object p3, p0, Lo2/d0$b$a$a$a$a;->j:Ljava/lang/Boolean;

    .line 6
    .line 7
    iput-object p4, p0, Lo2/d0$b$a$a$a$a;->k:Landroid/view/View;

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
    invoke-virtual {p0}, Lo2/d0$b$a$a$a$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-boolean v0, p0, Lo2/d0$b$a$a$a$a;->e:Z

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, Lo2/d0$b$a$a$a$a;->i:Lo2/d0;

    invoke-static {v0}, Lo2/d0;->d(Lo2/d0;)LJ3/t;

    move-result-object v0

    .line 4
    new-instance v1, LJ3/b;

    .line 5
    sget-object v2, Lz/d;->QuitClick:Lz/d;

    invoke-virtual {v2}, Lz/d;->getTitle()Ljava/lang/String;

    move-result-object v2

    .line 6
    sget-object v3, Lz/e;->QuitDialog:Lz/e;

    invoke-virtual {v3}, Lz/e;->getTitle()Ljava/lang/String;

    move-result-object v3

    .line 7
    invoke-direct {v1, v2, v3}, LJ3/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    invoke-interface {v0, v1}, LJ3/t;->c(LJ3/b;)V

    .line 9
    iget-object v0, p0, Lo2/d0$b$a$a$a$a;->j:Ljava/lang/Boolean;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lo2/d0$b$a$a$a$a;->i:Lo2/d0;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    invoke-static {v1}, Lo2/d0;->f(Lo2/d0;)Lj1/c;

    move-result-object v1

    xor-int/lit8 v0, v0, 0x1

    invoke-interface {v1, v0}, Lj1/c;->a7(Z)V

    .line 10
    :cond_0
    iget-object v0, p0, Lo2/d0$b$a$a$a$a;->i:Lo2/d0;

    invoke-static {v0}, Lo2/d0;->c(Lo2/d0;)Lh/a;

    move-result-object v0

    iget-object v1, p0, Lo2/d0$b$a$a$a$a;->k:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    const-string v2, "getApplicationContext(...)"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v0, v1}, Lh/a;->a(Landroid/content/Context;)V

    return-void
.end method
