.class public final LK2/g$f$a;
.super Lkotlin/jvm/internal/r;
.source "TabAssistant.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LK2/g$f;->a(Lv2/o;Landroid/webkit/WebView;)V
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
.field public final synthetic e:Lv2/o;

.field public final synthetic i:LK2/g;

.field public final synthetic j:Landroid/webkit/WebView;


# direct methods
.method public constructor <init>(Lv2/o;LK2/g;Landroid/webkit/WebView;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK2/g$f$a;->e:Lv2/o;

    .line 2
    .line 3
    iput-object p2, p0, LK2/g$f$a;->i:LK2/g;

    .line 4
    .line 5
    iput-object p3, p0, LK2/g$f$a;->j:Landroid/webkit/WebView;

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
    invoke-virtual {p0}, LK2/g$f$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    new-instance v0, LK2/h$c;

    iget-object v1, p0, LK2/g$f$a;->e:Lv2/o;

    invoke-direct {v0, v1}, LK2/h$c;-><init>(Lv2/o;)V

    .line 3
    iget-object v1, p0, LK2/g$f$a;->i:LK2/g;

    invoke-static {v1}, LK2/g;->u(LK2/g;)LC5/b;

    move-result-object v1

    invoke-virtual {v1, v0}, LC5/b;->e(Ljava/lang/Object;)V

    .line 4
    iget-object v1, p0, LK2/g$f$a;->i:LK2/g;

    invoke-static {v1}, LK2/g;->s(LK2/g;)LC5/b;

    move-result-object v1

    invoke-virtual {v1}, LC5/b;->a()Ljava/lang/Object;

    move-result-object v1

    instance-of v1, v1, LK2/h$f;

    if-eqz v1, :cond_0

    return-void

    .line 5
    :cond_0
    iget-object v1, p0, LK2/g$f$a;->i:LK2/g;

    iget-object v2, p0, LK2/g$f$a;->j:Landroid/webkit/WebView;

    invoke-static {v1, v0, v2}, LK2/g;->C(LK2/g;LK2/h$c;Landroid/webkit/WebView;)V

    return-void
.end method
