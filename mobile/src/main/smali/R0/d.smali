.class public final LR0/d;
.super Ljava/lang/Object;
.source "PromotionManagerImpl.kt"

# interfaces
.implements LR0/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LR0/d$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u0000 (2\u00020\u0001:\u0001\u0013B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u001cR\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010\u001eR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010 R\u0014\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008!\u0010\"R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010#R\u001a\u0010\'\u001a\u0008\u0012\u0004\u0012\u00020\u00150$8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008%\u0010&\u00a8\u0006)"
    }
    d2 = {
        "LR0/d;",
        "LR0/c;",
        "LD1/h;",
        "links",
        "La1/a;",
        "settingsManager",
        "LD1/a;",
        "configurations",
        "LF5/f;",
        "localization",
        "LR0/b;",
        "campaignFactory",
        "LQ3/a;",
        "httpClient",
        "LX3/c;",
        "jsonSerializer",
        "<init>",
        "(LD1/h;La1/a;LD1/a;LF5/f;LR0/b;LQ3/a;LX3/c;)V",
        "LR0/a;",
        "a",
        "()LR0/a;",
        "LS0/b;",
        "g",
        "()LS0/b;",
        "LD1/h;",
        "b",
        "La1/a;",
        "c",
        "LD1/a;",
        "d",
        "LF5/f;",
        "e",
        "LR0/b;",
        "f",
        "LQ3/a;",
        "LX3/c;",
        "Lj3/a;",
        "h",
        "Lj3/a;",
        "campaignResponseCache",
        "i",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final i:LR0/d$a;

.field public static final j:LC3/n;

.field public static final k:Lj3/b$a;


# instance fields
.field public final a:LD1/h;

.field public final b:La1/a;

.field public final c:LD1/a;

.field public final d:LF5/f;

.field public final e:LR0/b;

.field public final f:LQ3/a;

.field public final g:LX3/c;

.field public final h:Lj3/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lj3/a<",
            "LS0/b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LR0/d$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LR0/d$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LR0/d;->i:LR0/d$a;

    .line 8
    .line 9
    sget-object v0, LC3/q;->a:LC3/q;

    .line 10
    .line 11
    const-class v1, LR0/d;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, LR0/d;->j:LC3/n;

    .line 22
    .line 23
    new-instance v0, Lj3/b$a;

    .line 24
    .line 25
    const-wide/32 v1, 0x927c0

    .line 26
    .line 27
    .line 28
    invoke-direct {v0, v1, v2}, Lj3/b$a;-><init>(J)V

    .line 29
    .line 30
    .line 31
    sput-object v0, LR0/d;->k:Lj3/b$a;

    .line 32
    .line 33
    return-void
.end method

.method public constructor <init>(LD1/h;La1/a;LD1/a;LF5/f;LR0/b;LQ3/a;LX3/c;)V
    .locals 1

    .line 1
    const-string v0, "links"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "settingsManager"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "configurations"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "localization"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "campaignFactory"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "httpClient"

    .line 27
    .line 28
    invoke-static {p6, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "jsonSerializer"

    .line 32
    .line 33
    invoke-static {p7, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object p1, p0, LR0/d;->a:LD1/h;

    .line 40
    .line 41
    iput-object p2, p0, LR0/d;->b:La1/a;

    .line 42
    .line 43
    iput-object p3, p0, LR0/d;->c:LD1/a;

    .line 44
    .line 45
    iput-object p4, p0, LR0/d;->d:LF5/f;

    .line 46
    .line 47
    iput-object p5, p0, LR0/d;->e:LR0/b;

    .line 48
    .line 49
    iput-object p6, p0, LR0/d;->f:LQ3/a;

    .line 50
    .line 51
    iput-object p7, p0, LR0/d;->g:LX3/c;

    .line 52
    .line 53
    new-instance v0, Lj3/a;

    .line 54
    .line 55
    sget-object p2, LR0/d;->k:Lj3/b$a;

    .line 56
    .line 57
    new-instance p5, LR0/d$b;

    .line 58
    .line 59
    invoke-direct {p5, p0}, LR0/d$b;-><init>(LR0/d;)V

    .line 60
    .line 61
    .line 62
    const/4 p6, 0x4

    .line 63
    const/4 p7, 0x0

    .line 64
    const/4 p3, 0x1

    .line 65
    const/4 p4, 0x0

    .line 66
    move-object p1, v0

    .line 67
    invoke-direct/range {p1 .. p7}, Lj3/a;-><init>(Lj3/b;ZZLt7/a;ILkotlin/jvm/internal/h;)V

    .line 68
    .line 69
    .line 70
    iput-object v0, p0, LR0/d;->h:Lj3/a;

    .line 71
    .line 72
    return-void
.end method

.method public static final synthetic b(LR0/d;)LD1/a;
    .locals 0

    .line 1
    iget-object p0, p0, LR0/d;->c:LD1/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic c()LC3/n;
    .locals 1

    .line 1
    sget-object v0, LR0/d;->j:LC3/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic d(LR0/d;)LD1/h;
    .locals 0

    .line 1
    iget-object p0, p0, LR0/d;->a:LD1/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic e(LR0/d;)La1/a;
    .locals 0

    .line 1
    iget-object p0, p0, LR0/d;->b:La1/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic f(LR0/d;)LS0/b;
    .locals 0

    .line 1
    invoke-virtual {p0}, LR0/d;->g()LS0/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public a()LR0/a;
    .locals 3

    .line 1
    iget-object v0, p0, LR0/d;->e:LR0/b;

    .line 2
    .line 3
    iget-object v1, p0, LR0/d;->h:Lj3/a;

    .line 4
    .line 5
    invoke-virtual {v1}, Lj3/a;->b()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, LS0/b;

    .line 10
    .line 11
    new-instance v2, Ljava/util/Date;

    .line 12
    .line 13
    invoke-direct {v2}, Ljava/util/Date;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1, v2}, LR0/b;->b(LS0/b;Ljava/util/Date;)LR0/a;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    return-object v0
.end method

.method public final g()LS0/b;
    .locals 5

    .line 1
    iget-object v0, p0, LR0/d;->d:LF5/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LF5/f;->a()LF5/e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LF5/e;->c()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sget-object v1, LR0/d;->j:LC3/n;

    .line 12
    .line 13
    new-instance v2, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    const-string v3, "Let\'s request the active promotion campaign for the \'"

    .line 19
    .line 20
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v3, "\' locale"

    .line 27
    .line 28
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-interface {v1, v2}, LC3/n;->info(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    iget-object v2, p0, LR0/d;->f:LQ3/a;

    .line 39
    .line 40
    iget-object v3, p0, LR0/d;->a:LD1/h;

    .line 41
    .line 42
    invoke-interface {v3}, LD1/h;->o()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    new-instance v4, LR0/d$c;

    .line 47
    .line 48
    invoke-direct {v4, p0, v0}, LR0/d$c;-><init>(LR0/d;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-interface {v2, v3, v4}, LQ3/a;->d(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)LQ3/l;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0}, LQ3/l;->c()I

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    new-instance v3, Ljava/lang/StringBuilder;

    .line 60
    .line 61
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 62
    .line 63
    .line 64
    const-string v4, "The promotion request is answered with the response code "

    .line 65
    .line 66
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    invoke-interface {v1, v2}, LC3/n;->info(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0}, LQ3/l;->c()I

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    const/16 v3, 0xc8

    .line 84
    .line 85
    if-eq v2, v3, :cond_1

    .line 86
    .line 87
    const/16 v0, 0xcc

    .line 88
    .line 89
    if-eq v2, v0, :cond_0

    .line 90
    .line 91
    const/4 v0, 0x0

    .line 92
    goto :goto_0

    .line 93
    :cond_0
    sget-object v0, LS0/b$b;->b:LS0/b$b;

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_1
    sget-object v2, LS0/b;->a:LS0/b$a;

    .line 97
    .line 98
    iget-object v3, p0, LR0/d;->g:LX3/c;

    .line 99
    .line 100
    invoke-static {v0, v2, v3}, LQ3/m;->a(LQ3/l;LX3/a;LX3/c;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    check-cast v0, LS0/b;

    .line 105
    .line 106
    instance-of v2, v0, LS0/b$c;

    .line 107
    .line 108
    if-eqz v2, :cond_2

    .line 109
    .line 110
    move-object v2, v0

    .line 111
    check-cast v2, LS0/b$c;

    .line 112
    .line 113
    invoke-virtual {v2}, LS0/b$c;->d()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    new-instance v3, Ljava/lang/StringBuilder;

    .line 118
    .line 119
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 120
    .line 121
    .line 122
    const-string v4, "The promotion campaign \'"

    .line 123
    .line 124
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    const-string v2, "\' is received"

    .line 131
    .line 132
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    invoke-interface {v1, v2}, LC3/n;->info(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    :cond_2
    :goto_0
    return-object v0
.end method
