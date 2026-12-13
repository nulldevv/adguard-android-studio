.class public final LJ2/a$b;
.super Lkotlin/jvm/internal/r;
.source "AppLanguageViewModel.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LJ2/a;->p(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LJ2/a$a;",
        "LJ2/a$a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LJ2/a$a;",
        "configuration",
        "a",
        "(LJ2/a$a;)LJ2/a$a;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LJ2/a;

.field public final synthetic i:Ljava/lang/String;


# direct methods
.method public constructor <init>(LJ2/a;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ2/a$b;->e:LJ2/a;

    .line 2
    .line 3
    iput-object p2, p0, LJ2/a$b;->i:Ljava/lang/String;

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
.method public final a(LJ2/a$a;)LJ2/a$a;
    .locals 2

    .line 1
    const-string v0, "configuration"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LJ2/a$b;->e:LJ2/a;

    .line 7
    .line 8
    invoke-static {v0}, LJ2/a;->m(LJ2/a;)La1/a;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, LJ2/a$b;->i:Ljava/lang/String;

    .line 13
    .line 14
    invoke-interface {v0, v1}, La1/a;->l3(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, LJ2/a$b;->i:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {p1, v0}, LJ2/a$a;->h(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LJ2/a$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LJ2/a$b;->a(LJ2/a$a;)LJ2/a$a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
