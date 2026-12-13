.class public final LD2/e;
.super Ljava/lang/Object;
.source "MobileThemeResolver.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LD2/e$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a/\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0008\u0002\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u0004H\u0000\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u001a)\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0008\u0002\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u0004H\u0000\u00a2\u0006\u0004\u0008\t\u0010\n\"\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\u000c\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/adguard/android/storage/Theme;",
        "theme",
        "",
        "highContrastTheme",
        "Lkotlin/Function0;",
        "isSystemDarkTheme",
        "",
        "c",
        "(Lcom/adguard/android/storage/Theme;ZLt7/a;)I",
        "a",
        "(Lcom/adguard/android/storage/Theme;Lt7/a;)Ljava/lang/Integer;",
        "LC3/a;",
        "LC3/a;",
        "LOG",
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
.field public static final a:LC3/a;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LC3/a;

    .line 2
    .line 3
    sget-object v1, LC3/q;->a:LC3/q;

    .line 4
    .line 5
    const-class v2, LD2/d;

    .line 6
    .line 7
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v1, v2}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-direct {v0, v1}, LC3/a;-><init>(LC3/n;)V

    .line 16
    .line 17
    .line 18
    sput-object v0, LD2/e;->a:LC3/a;

    .line 19
    .line 20
    return-void
.end method

.method public static final a(Lcom/adguard/android/storage/Theme;Lt7/a;)Ljava/lang/Integer;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/storage/Theme;",
            "Lt7/a<",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Integer;"
        }
    .end annotation

    .line 1
    const-string v0, "theme"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "isSystemDarkTheme"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, LD2/e$a;->a:[I

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    aget p0, v0, p0

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    if-eq p0, v0, :cond_3

    .line 21
    .line 22
    const/4 v0, 0x2

    .line 23
    if-eq p0, v0, :cond_1

    .line 24
    .line 25
    const/4 p1, 0x3

    .line 26
    if-eq p0, p1, :cond_3

    .line 27
    .line 28
    const/4 p1, 0x4

    .line 29
    if-ne p0, p1, :cond_0

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_0
    new-instance p0, Le7/l;

    .line 33
    .line 34
    invoke-direct {p0}, Le7/l;-><init>()V

    .line 35
    .line 36
    .line 37
    throw p0

    .line 38
    :cond_1
    invoke-interface {p1}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    check-cast p0, Ljava/lang/Boolean;

    .line 43
    .line 44
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    if-eqz p0, :cond_2

    .line 49
    .line 50
    sget p0, Le/m;->c:I

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    sget p0, Le/m;->e:I

    .line 54
    .line 55
    :goto_0
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    goto :goto_2

    .line 60
    :cond_3
    :goto_1
    const/4 p0, 0x0

    .line 61
    :goto_2
    return-object p0
.end method

.method public static synthetic b(Lcom/adguard/android/storage/Theme;Lt7/a;ILjava/lang/Object;)Ljava/lang/Integer;
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x2

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    sget-object p1, LD2/e$b;->e:LD2/e$b;

    .line 6
    .line 7
    :cond_0
    invoke-static {p0, p1}, LD2/e;->a(Lcom/adguard/android/storage/Theme;Lt7/a;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static final c(Lcom/adguard/android/storage/Theme;ZLt7/a;)I
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/storage/Theme;",
            "Z",
            "Lt7/a<",
            "Ljava/lang/Boolean;",
            ">;)I"
        }
    .end annotation

    .line 1
    const-string v0, "theme"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "isSystemDarkTheme"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, LD2/e$a;->a:[I

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    aget v0, v0, v1

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    if-eq v0, v1, :cond_0

    .line 21
    .line 22
    const/4 v1, 0x2

    .line 23
    if-eq v0, v1, :cond_0

    .line 24
    .line 25
    move-object p2, p0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface {p2}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    check-cast p2, Ljava/lang/Boolean;

    .line 32
    .line 33
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 34
    .line 35
    .line 36
    move-result p2

    .line 37
    if-eqz p2, :cond_1

    .line 38
    .line 39
    sget-object p2, Lcom/adguard/android/storage/Theme;->Dark:Lcom/adguard/android/storage/Theme;

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    sget-object p2, Lcom/adguard/android/storage/Theme;->Light:Lcom/adguard/android/storage/Theme;

    .line 43
    .line 44
    :goto_0
    sget-object v0, Lcom/adguard/android/storage/Theme;->Light:Lcom/adguard/android/storage/Theme;

    .line 45
    .line 46
    if-ne p2, v0, :cond_2

    .line 47
    .line 48
    if-nez p1, :cond_2

    .line 49
    .line 50
    sget p2, Le/m;->i:I

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_2
    if-ne p2, v0, :cond_3

    .line 54
    .line 55
    if-eqz p1, :cond_3

    .line 56
    .line 57
    sget p2, Le/m;->h:I

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_3
    sget-object v0, Lcom/adguard/android/storage/Theme;->Dark:Lcom/adguard/android/storage/Theme;

    .line 61
    .line 62
    if-ne p2, v0, :cond_4

    .line 63
    .line 64
    if-nez p1, :cond_4

    .line 65
    .line 66
    sget p2, Le/m;->f:I

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_4
    if-ne p2, v0, :cond_5

    .line 70
    .line 71
    if-eqz p1, :cond_5

    .line 72
    .line 73
    sget p2, Le/m;->g:I

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_5
    sget p2, Le/m;->i:I

    .line 77
    .line 78
    sget-object v0, LD2/e;->a:LC3/a;

    .line 79
    .line 80
    const-string v1, "The theme hasn\'t been resolved, let\'s take the default one (light)"

    .line 81
    .line 82
    invoke-virtual {v0, v1}, LC3/a;->j(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    :goto_1
    sget-object v0, LD2/e;->a:LC3/a;

    .line 86
    .line 87
    new-instance v1, LD2/e$d;

    .line 88
    .line 89
    invoke-direct {v1, p0, p1, p2}, LD2/e$d;-><init>(Lcom/adguard/android/storage/Theme;ZI)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0, v1}, LC3/a;->o(Lt7/a;)V

    .line 93
    .line 94
    .line 95
    return p2
.end method

.method public static synthetic d(Lcom/adguard/android/storage/Theme;ZLt7/a;ILjava/lang/Object;)I
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x4

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    sget-object p2, LD2/e$c;->e:LD2/e$c;

    .line 6
    .line 7
    :cond_0
    invoke-static {p0, p1, p2}, LD2/e;->c(Lcom/adguard/android/storage/Theme;ZLt7/a;)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method
