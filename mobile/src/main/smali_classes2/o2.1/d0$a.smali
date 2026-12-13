.class public final Lo2/d0$a;
.super Lkotlin/jvm/internal/r;
.source "PreferencesCatalog.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/d0;->a()Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function2<",
        "Lo2/z0;",
        "Landroid/view/View;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n\u00a2\u0006\u0004\u0008\u0005\u0010\u0006"
    }
    d2 = {
        "Lo2/z0;",
        "host",
        "Landroid/view/View;",
        "sourceView",
        "Le7/E;",
        "a",
        "(Lo2/z0;Landroid/view/View;)V"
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

.field public final synthetic i:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lo2/d0;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/d0$a;->e:Lo2/d0;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/d0$a;->i:Ljava/lang/String;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(Lo2/z0;Landroid/view/View;)V
    .locals 11

    .line 1
    const-string v0, "host"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "sourceView"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lo2/d0$a;->e:Lo2/d0;

    .line 12
    .line 13
    invoke-static {v0}, Lo2/d0;->d(Lo2/d0;)LJ3/t;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, LJ3/b;

    .line 18
    .line 19
    sget-object v2, Lz/d;->AdguardProductsClick:Lz/d;

    .line 20
    .line 21
    invoke-virtual {v2}, Lz/d;->getTitle()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    sget-object v3, Lz/e;->SettingsScreen:Lz/e;

    .line 26
    .line 27
    invoke-virtual {v3}, Lz/e;->getTitle()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-direct {v1, v2, v3}, LJ3/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-interface {v0, v1}, LJ3/t;->c(LJ3/b;)V

    .line 35
    .line 36
    .line 37
    invoke-interface {p1}, Lo2/z0;->k()Landroid/app/Activity;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    if-nez v5, :cond_0

    .line 42
    .line 43
    return-void

    .line 44
    :cond_0
    sget-object v4, Lg5/k;->a:Lg5/k;

    .line 45
    .line 46
    iget-object v6, p0, Lo2/d0$a;->i:Ljava/lang/String;

    .line 47
    .line 48
    const/16 v9, 0x8

    .line 49
    .line 50
    const/4 v10, 0x0

    .line 51
    const/4 v8, 0x0

    .line 52
    move-object v7, p2

    .line 53
    invoke-static/range {v4 .. v10}, Lg5/k;->F(Lg5/k;Landroid/content/Context;Ljava/lang/String;Landroid/view/View;ZILjava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lo2/z0;

    .line 2
    .line 3
    check-cast p2, Landroid/view/View;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lo2/d0$a;->a(Lo2/z0;Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, Le7/E;->a:Le7/E;

    .line 9
    .line 10
    return-object p1
.end method
