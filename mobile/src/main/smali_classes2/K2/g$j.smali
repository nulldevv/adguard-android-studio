.class public final LK2/g$j;
.super Lkotlin/jvm/internal/r;
.source "TabAssistant.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LK2/g;->O(Landroid/webkit/WebView;Z)Ljava/lang/String;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "LC5/b<",
        "Ljava/lang/String;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LC5/b;",
        "",
        "a",
        "()LC5/b;"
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

.field public final synthetic i:Landroid/webkit/WebView;

.field public final synthetic j:Z


# direct methods
.method public constructor <init>(LK2/g;Landroid/webkit/WebView;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, LK2/g$j;->e:LK2/g;

    .line 2
    .line 3
    iput-object p2, p0, LK2/g$j;->i:Landroid/webkit/WebView;

    .line 4
    .line 5
    iput-boolean p3, p0, LK2/g$j;->j:Z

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
.method public final a()LC5/b;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LC5/b<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LC5/b;

    .line 2
    .line 3
    iget-object v1, p0, LK2/g$j;->e:LK2/g;

    .line 4
    .line 5
    invoke-static {v1}, LK2/g;->r(LK2/g;)Lv2/c;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, LK2/g$j;->e:LK2/g;

    .line 10
    .line 11
    invoke-static {v2}, LK2/g;->x(LK2/g;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    iget-object v3, p0, LK2/g$j;->i:Landroid/webkit/WebView;

    .line 16
    .line 17
    iget-boolean v4, p0, LK2/g$j;->j:Z

    .line 18
    .line 19
    invoke-virtual {v1, v2, v3, v4}, Lv2/c;->l(Ljava/lang/String;Landroid/webkit/WebView;Z)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-direct {v0, v1}, LC5/b;-><init>(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LK2/g$j;->a()LC5/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
