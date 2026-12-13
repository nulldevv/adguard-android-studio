.class public final LJ/p$a;
.super Ljava/lang/Object;
.source "RootGeneration.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "LJ/p$a;",
        "",
        "<init>",
        "()V",
        "LI5/b$b;",
        "rootMethod",
        "",
        "magiskVersion",
        "LJ/p;",
        "a",
        "(LI5/b$b;I)LJ/p;",
        "base_mobileRelease"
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
    invoke-direct {p0}, LJ/p$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(LI5/b$b;I)LJ/p;
    .locals 1

    .line 1
    const-string v0, "rootMethod"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LI5/b$b$b;->a:LI5/b$b$b;

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    sget-object p1, LJ/p;->Legacy:LJ/p;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    sget-object v0, LI5/b$b$a$a;->a:LI5/b$b$a$a;

    .line 18
    .line 19
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    sget-object p1, LJ/p;->Modern:LJ/p;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    sget-object v0, LI5/b$b$a$b;->a:LI5/b$b$a$b;

    .line 29
    .line 30
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_4

    .line 35
    .line 36
    const/16 p1, 0x18

    .line 37
    .line 38
    if-lt p2, p1, :cond_2

    .line 39
    .line 40
    sget-object p1, LJ/p;->Modern:LJ/p;

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    if-ltz p2, :cond_3

    .line 44
    .line 45
    if-ge p2, p1, :cond_3

    .line 46
    .line 47
    sget-object p1, LJ/p;->Legacy:LJ/p;

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_3
    sget-object p1, LJ/p;->Unknown:LJ/p;

    .line 51
    .line 52
    :goto_0
    return-object p1

    .line 53
    :cond_4
    new-instance p1, Le7/l;

    .line 54
    .line 55
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 56
    .line 57
    .line 58
    throw p1
.end method
