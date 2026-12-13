.class public final Lo2/M0;
.super Ljava/lang/Object;
.source "ToggleBehaviors.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a/\u0010\u0007\u001a\u00020\u00062\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u001a7\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "Lkotlin/Function0;",
        "",
        "state",
        "Lkotlin/Function1;",
        "Le7/E;",
        "write",
        "Lo2/t0$g;",
        "b",
        "(Lt7/a;Lkotlin/jvm/functions/Function1;)Lo2/t0$g;",
        "Lo2/B0;",
        "route",
        "Lo2/t0$e;",
        "a",
        "(Lo2/B0;Lt7/a;Lkotlin/jvm/functions/Function1;)Lo2/t0$e;",
        "base_mobileRelease"
    }
    k = 0x2
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public static final a(Lo2/B0;Lt7/a;Lkotlin/jvm/functions/Function1;)Lo2/t0$e;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lo2/B0;",
            "Lt7/a<",
            "Ljava/lang/Boolean;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Le7/E;",
            ">;)",
            "Lo2/t0$e;"
        }
    .end annotation

    .line 1
    const-string v0, "route"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "state"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "write"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v0, Lo2/t0$e;

    .line 17
    .line 18
    new-instance v1, Lo2/t0$f;

    .line 19
    .line 20
    new-instance v2, Lo2/M0$a;

    .line 21
    .line 22
    invoke-direct {v2, p2}, Lo2/M0$a;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 23
    .line 24
    .line 25
    invoke-direct {v1, p1, v2}, Lo2/t0$f;-><init>(Lt7/a;Lkotlin/jvm/functions/Function2;)V

    .line 26
    .line 27
    .line 28
    invoke-direct {v0, p0, v1}, Lo2/t0$e;-><init>(Lo2/B0;Lo2/t0$f;)V

    .line 29
    .line 30
    .line 31
    return-object v0
.end method

.method public static final b(Lt7/a;Lkotlin/jvm/functions/Function1;)Lo2/t0$g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt7/a<",
            "Ljava/lang/Boolean;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Le7/E;",
            ">;)",
            "Lo2/t0$g;"
        }
    .end annotation

    .line 1
    const-string v0, "state"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "write"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lo2/t0$g;

    .line 12
    .line 13
    new-instance v1, Lo2/t0$f;

    .line 14
    .line 15
    new-instance v2, Lo2/M0$b;

    .line 16
    .line 17
    invoke-direct {v2, p1}, Lo2/M0$b;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 18
    .line 19
    .line 20
    invoke-direct {v1, p0, v2}, Lo2/t0$f;-><init>(Lt7/a;Lkotlin/jvm/functions/Function2;)V

    .line 21
    .line 22
    .line 23
    invoke-direct {v0, v1}, Lo2/t0$g;-><init>(Lo2/t0$f;)V

    .line 24
    .line 25
    .line 26
    return-object v0
.end method
