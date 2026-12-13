.class public final Ll5/f$a;
.super Ljava/lang/Object;
.source "SwitchState.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ll5/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static a(Ll5/f;)Ll5/f;
    .locals 2

    .line 1
    sget-object v0, Ll5/f$f;->a:Ll5/f$f;

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object p0, Ll5/f$d;->a:Ll5/f$d;

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    sget-object v0, Ll5/f$e;->a:Ll5/f$e;

    .line 13
    .line 14
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    sget-object p0, Ll5/f$b;->a:Ll5/f$b;

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    sget-object v0, Ll5/f$d;->a:Ll5/f$d;

    .line 24
    .line 25
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    sget-object p0, Ll5/f$b;->a:Ll5/f$b;

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_2
    sget-object v1, Ll5/f$c;->a:Ll5/f$c;

    .line 35
    .line 36
    invoke-static {p0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_3

    .line 41
    .line 42
    :goto_0
    move-object p0, v0

    .line 43
    goto :goto_1

    .line 44
    :cond_3
    sget-object v1, Ll5/f$b;->a:Ll5/f$b;

    .line 45
    .line 46
    invoke-static {p0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    if-eqz p0, :cond_4

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :goto_1
    return-object p0

    .line 54
    :cond_4
    new-instance p0, Le7/l;

    .line 55
    .line 56
    invoke-direct {p0}, Le7/l;-><init>()V

    .line 57
    .line 58
    .line 59
    throw p0
.end method
