.class public final Lo2/d0$b$a$a$b$a;
.super Lkotlin/jvm/internal/r;
.source "PreferencesCatalog.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/d0$b$a$a$b;->invoke()V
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
.field public final synthetic e:Lo2/d0;


# direct methods
.method public constructor <init>(Lo2/d0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/d0$b$a$a$b$a;->e:Lo2/d0;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo2/d0$b$a$a$b$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, Lo2/d0$b$a$a$b$a;->e:Lo2/d0;

    invoke-static {v0}, Lo2/d0;->d(Lo2/d0;)LJ3/t;

    move-result-object v0

    .line 3
    new-instance v1, LJ3/h;

    .line 4
    sget-object v2, Lz/e;->QuitDialog:Lz/e;

    invoke-virtual {v2}, Lz/e;->getTitle()Ljava/lang/String;

    move-result-object v2

    .line 5
    sget-object v3, Lz/e;->SettingsScreen:Lz/e;

    invoke-virtual {v3}, Lz/e;->getTitle()Ljava/lang/String;

    move-result-object v3

    .line 6
    invoke-direct {v1, v2, v3}, LJ3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    invoke-interface {v0, v1}, LJ3/t;->b(LJ3/h;)V

    return-void
.end method
