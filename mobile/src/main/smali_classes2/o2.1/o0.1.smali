.class public final Lo2/o0;
.super Ljava/lang/Object;
.source "RowCustomization.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u001a\u0013\u0010\u0007\u001a\u00020\u0004*\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0007\u0010\u0006\" \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0002\u0010\n\"\u0014\u0010\r\u001a\u00020\u00018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u000c\" \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\n\u00a8\u0006\u000f"
    }
    d2 = {
        "Lo2/y0;",
        "Lo2/q0;",
        "a",
        "(Lo2/y0;)Lo2/q0;",
        "",
        "c",
        "(Lo2/y0;)I",
        "b",
        "",
        "Lo2/A0;",
        "Ljava/util/Map;",
        "endImages",
        "Lo2/q0;",
        "defaultRowEndImage",
        "summaryMaxLines",
        "base_mobileRelease"
    }
    k = 0x2
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final a:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lo2/A0;",
            "Lo2/q0;",
            ">;"
        }
    .end annotation
.end field

.field public static final b:Lo2/q0;

.field public static final c:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lo2/A0;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, Lo2/A0$d;

    .line 2
    .line 3
    sget-object v1, Lo2/K0;->RootExit:Lo2/K0;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 6
    .line 7
    .line 8
    sget-object v1, Lo2/q0$b;->a:Lo2/q0$b;

    .line 9
    .line 10
    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v2, Lo2/A0$d;

    .line 15
    .line 16
    sget-object v3, Lo2/K0;->RootAdguardProducts:Lo2/K0;

    .line 17
    .line 18
    invoke-direct {v2, v3}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 19
    .line 20
    .line 21
    new-instance v3, Lo2/q0$a;

    .line 22
    .line 23
    sget v4, Le/e;->E1:I

    .line 24
    .line 25
    invoke-direct {v3, v4}, Lo2/q0$a;-><init>(I)V

    .line 26
    .line 27
    .line 28
    invoke-static {v2, v3}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    new-instance v3, Lo2/A0$d;

    .line 33
    .line 34
    sget-object v4, Lo2/K0;->AutomationPinCode:Lo2/K0;

    .line 35
    .line 36
    invoke-direct {v3, v4}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 37
    .line 38
    .line 39
    invoke-static {v3, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    new-instance v4, Lo2/A0$d;

    .line 44
    .line 45
    sget-object v5, Lo2/K0;->HttpsFilteredWebsitesAllowlist:Lo2/K0;

    .line 46
    .line 47
    invoke-direct {v4, v5}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 48
    .line 49
    .line 50
    invoke-static {v4, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    new-instance v5, Lo2/A0$d;

    .line 55
    .line 56
    sget-object v6, Lo2/K0;->HttpsFilteredWebsitesBlocklist:Lo2/K0;

    .line 57
    .line 58
    invoke-direct {v5, v6}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 59
    .line 60
    .line 61
    invoke-static {v5, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    filled-new-array {v0, v2, v3, v4, v1}, [Le7/n;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-static {v0}, Lf7/L;->k([Le7/n;)Ljava/util/Map;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    sput-object v0, Lo2/o0;->a:Ljava/util/Map;

    .line 74
    .line 75
    new-instance v0, Lo2/q0$a;

    .line 76
    .line 77
    sget v1, Le/e;->j0:I

    .line 78
    .line 79
    invoke-direct {v0, v1}, Lo2/q0$a;-><init>(I)V

    .line 80
    .line 81
    .line 82
    sput-object v0, Lo2/o0;->b:Lo2/q0;

    .line 83
    .line 84
    new-instance v0, Lo2/A0$d;

    .line 85
    .line 86
    sget-object v1, Lo2/K0;->ProxyServer:Lo2/K0;

    .line 87
    .line 88
    invoke-direct {v0, v1}, Lo2/A0$d;-><init>(Lo2/K0;)V

    .line 89
    .line 90
    .line 91
    const/4 v1, 0x2

    .line 92
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-static {v0}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    sput-object v0, Lo2/o0;->c:Ljava/util/Map;

    .line 105
    .line 106
    return-void
.end method

.method public static final a(Lo2/y0;)Lo2/q0;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lo2/o0;->a:Ljava/util/Map;

    .line 7
    .line 8
    invoke-virtual {p0}, Lo2/y0;->e()Lo2/A0;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Lo2/q0;

    .line 17
    .line 18
    if-nez p0, :cond_0

    .line 19
    .line 20
    sget-object p0, Lo2/o0;->b:Lo2/q0;

    .line 21
    .line 22
    :cond_0
    return-object p0
.end method

.method public static final b(Lo2/y0;)I
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lo2/o0;->c:Ljava/util/Map;

    .line 7
    .line 8
    invoke-virtual {p0}, Lo2/y0;->e()Lo2/A0;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Ljava/lang/Integer;

    .line 17
    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 p0, -0x1

    .line 26
    :goto_0
    return p0
.end method

.method public static final c(Lo2/y0;)I
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lo2/y0;->b()Lo2/v0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Lo2/v0;->c()Lo2/B0;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    sget-object v0, Lo2/C0;->a:Lo2/C0;

    .line 15
    .line 16
    invoke-virtual {v0}, Lo2/C0;->k()Lo2/B0;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    if-eqz p0, :cond_0

    .line 25
    .line 26
    const/4 p0, 0x3

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 p0, 0x2

    .line 29
    :goto_0
    return p0
.end method
