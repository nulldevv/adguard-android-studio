.class public final LI2/v$m$a;
.super Lkotlin/jvm/internal/r;
.source "ExtensionEditorViewModel.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/v$m;->invoke()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LI2/v$b;",
        "LI2/v$b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0002\u001a\u00020\u00002\u0008\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LI2/v$b;",
        "it",
        "a",
        "(LI2/v$b;)LI2/v$b;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LI2/v$d;

.field public final synthetic i:LI2/v$e;

.field public final synthetic j:LI2/v;


# direct methods
.method public constructor <init>(LI2/v$d;LI2/v$e;LI2/v;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/v$m$a;->e:LI2/v$d;

    .line 2
    .line 3
    iput-object p2, p0, LI2/v$m$a;->i:LI2/v$e;

    .line 4
    .line 5
    iput-object p3, p0, LI2/v$m$a;->j:LI2/v;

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


# virtual methods
.method public final a(LI2/v$b;)LI2/v$b;
    .locals 6

    .line 1
    new-instance p1, LI2/v$b;

    .line 2
    .line 3
    iget-object v1, p0, LI2/v$m$a;->e:LI2/v$d;

    .line 4
    .line 5
    iget-object v2, p0, LI2/v$m$a;->i:LI2/v$e;

    .line 6
    .line 7
    iget-object v0, p0, LI2/v$m$a;->j:LI2/v;

    .line 8
    .line 9
    invoke-static {v0}, LI2/v;->n(LI2/v;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    sget-object v4, LI2/v$g$a;->a:LI2/v$g$a;

    .line 14
    .line 15
    const/4 v5, 0x0

    .line 16
    move-object v0, p1

    .line 17
    invoke-direct/range {v0 .. v5}, LI2/v$b;-><init>(LI2/v$d;LI2/v$e;Ljava/lang/String;LI2/v$g;LI2/v$f;)V

    .line 18
    .line 19
    .line 20
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LI2/v$b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LI2/v$m$a;->a(LI2/v$b;)LI2/v$b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
