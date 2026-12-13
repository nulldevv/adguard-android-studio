.class public final LK2/g$f;
.super Lkotlin/jvm/internal/r;
.source "TabAssistant.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LK2/g;-><init>(Landroid/content/Context;Ls1/d;Ljava/lang/String;LO0/a;Lv2/c;Lv2/A;Lm3/N;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function2<",
        "Lv2/o;",
        "Landroid/webkit/WebView;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n\u00a2\u0006\u0004\u0008\u0005\u0010\u0006"
    }
    d2 = {
        "Lv2/o;",
        "progress",
        "Landroid/webkit/WebView;",
        "view",
        "Le7/E;",
        "a",
        "(Lv2/o;Landroid/webkit/WebView;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LK2/g;


# direct methods
.method public constructor <init>(LK2/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK2/g$f;->e:LK2/g;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(Lv2/o;Landroid/webkit/WebView;)V
    .locals 3

    .line 1
    const-string v0, "progress"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LK2/g$f;->e:LK2/g;

    .line 7
    .line 8
    invoke-virtual {v0}, LK2/d;->g()Lm3/L;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, LK2/g$f$a;

    .line 13
    .line 14
    iget-object v2, p0, LK2/g$f;->e:LK2/g;

    .line 15
    .line 16
    invoke-direct {v1, p1, v2, p2}, LK2/g$f$a;-><init>(Lv2/o;LK2/g;Landroid/webkit/WebView;)V

    .line 17
    .line 18
    .line 19
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lv2/o;

    .line 2
    .line 3
    check-cast p2, Landroid/webkit/WebView;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LK2/g$f;->a(Lv2/o;Landroid/webkit/WebView;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, Le7/E;->a:Le7/E;

    .line 9
    .line 10
    return-object p1
.end method
