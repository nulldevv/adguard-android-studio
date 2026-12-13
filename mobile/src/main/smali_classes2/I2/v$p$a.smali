.class public final LI2/v$p$a;
.super Lkotlin/jvm/internal/r;
.source "ExtensionEditorViewModel.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/v$p;->invoke()V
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
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LI2/v$b;",
        "configuration",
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
.field public final synthetic e:LI2/v;

.field public final synthetic i:Ljava/lang/String;


# direct methods
.method public constructor <init>(LI2/v;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/v$p$a;->e:LI2/v;

    .line 2
    .line 3
    iput-object p2, p0, LI2/v$p$a;->i:Ljava/lang/String;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(LI2/v$b;)LI2/v$b;
    .locals 2

    .line 1
    const-string v0, "configuration"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LI2/v$p$a;->e:LI2/v;

    .line 7
    .line 8
    iget-object v1, p0, LI2/v$p$a;->i:Ljava/lang/String;

    .line 9
    .line 10
    invoke-static {v0, v1}, LI2/v;->v(LI2/v;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, LI2/v$p$a;->i:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {p1, v0}, LI2/v$b;->h(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, LI2/v$p$a;->e:LI2/v;

    .line 19
    .line 20
    invoke-static {v0, p1}, LI2/v;->m(LI2/v;LI2/v$b;)LI2/v$b;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LI2/v$b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LI2/v$p$a;->a(LI2/v$b;)LI2/v$b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
