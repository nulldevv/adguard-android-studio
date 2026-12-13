.class public final LW/a$a;
.super Ljava/lang/Object;
.source "LocalizationSettingsImpExData.kt"

# interfaces
.implements La3/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LW/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "La3/a<",
        "LW/a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0086\u0003\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "LW/a$a;",
        "La3/a;",
        "LW/a;",
        "<init>",
        "()V",
        "c",
        "()LW/a;",
        "Lf3/a;",
        "view",
        "b",
        "(Lf3/a;)LW/a;",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 2
    invoke-direct {p0}, LW/a$a;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lf3/a;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LW/a$a;->b(Lf3/a;)LW/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b(Lf3/a;)LW/a;
    .locals 5

    .line 1
    const-string/jumbo v0, "view"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    new-instance v0, LW/a;

    .line 8
    .line 9
    sget-object v1, LJ/b;->FiltersLocalizations:LJ/b;

    .line 10
    .line 11
    invoke-virtual {v1}, LJ/b;->getIdentifier()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    new-instance v2, Le3/a;

    .line 16
    .line 17
    sget-object v3, LW/a$a$a;->e:LW/a$a$a;

    .line 18
    .line 19
    invoke-direct {v2, v3}, Le3/a;-><init>(LB6/a;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {p1, v1, v2}, Lf3/a;->p(Ljava/lang/String;La3/a;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Ljava/util/Map;

    .line 27
    .line 28
    sget-object v2, LJ/b;->TagsLocalizations:LJ/b;

    .line 29
    .line 30
    invoke-virtual {v2}, LJ/b;->getIdentifier()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    new-instance v3, Le3/a;

    .line 35
    .line 36
    sget-object v4, LW/a$a$b;->e:LW/a$a$b;

    .line 37
    .line 38
    invoke-direct {v3, v4}, Le3/a;-><init>(LB6/a;)V

    .line 39
    .line 40
    .line 41
    invoke-interface {p1, v2, v3}, Lf3/a;->p(Ljava/lang/String;La3/a;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    check-cast p1, Ljava/util/Map;

    .line 46
    .line 47
    invoke-direct {v0, v1, p1}, LW/a;-><init>(Ljava/util/Map;Ljava/util/Map;)V

    .line 48
    .line 49
    .line 50
    return-object v0
.end method

.method public final c()LW/a;
    .locals 2

    .line 1
    new-instance v0, LW/a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1, v1}, LW/a;-><init>(Ljava/util/Map;Ljava/util/Map;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method
