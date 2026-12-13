.class public final Lo2/r$e;
.super Lkotlin/jvm/internal/r;
.source "ExtensionsCatalog.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/r;->a()Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function2<",
        "Ljava/lang/Boolean;",
        "Lo2/z0;",
        "Lo2/N0;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n\u00a2\u0006\u0004\u0008\u0005\u0010\u0006"
    }
    d2 = {
        "",
        "enabled",
        "Lo2/z0;",
        "<anonymous parameter 1>",
        "Lo2/N0;",
        "a",
        "(ZLo2/z0;)Lo2/N0;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lo2/r;

.field public final synthetic i:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lo2/r;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/r$e;->e:Lo2/r;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/r$e;->i:Ljava/lang/String;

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
.method public final a(ZLo2/z0;)Lo2/N0;
    .locals 2

    .line 1
    const-string v0, "<anonymous parameter 1>"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p2, Lo2/r$e$a;

    .line 7
    .line 8
    iget-object v0, p0, Lo2/r$e;->e:Lo2/r;

    .line 9
    .line 10
    iget-object v1, p0, Lo2/r$e;->i:Ljava/lang/String;

    .line 11
    .line 12
    invoke-direct {p2, v0, p1, v1}, Lo2/r$e$a;-><init>(Lo2/r;ZLjava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-static {p2}, Lo2/c0;->d(Lt7/a;)Lo2/N0;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    check-cast p2, Lo2/z0;

    .line 8
    .line 9
    invoke-virtual {p0, p1, p2}, Lo2/r$e;->a(ZLo2/z0;)Lo2/N0;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
