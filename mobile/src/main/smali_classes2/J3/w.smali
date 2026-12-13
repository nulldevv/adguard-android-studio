.class public final LJ3/w;
.super Ljava/lang/Object;
.source "EventsRetentionCohortCalculator.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R\u0014\u0010\u000c\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000b\u00a8\u0006\r"
    }
    d2 = {
        "LJ3/w;",
        "",
        "<init>",
        "()V",
        "",
        "userStartInteractionTimeMs",
        "LJ3/l;",
        "a",
        "(Ljava/lang/Long;)LJ3/l;",
        "LC3/n;",
        "b",
        "LC3/n;",
        "log",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final a:LJ3/w;

.field public static final b:LC3/n;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LJ3/w;

    .line 2
    .line 3
    invoke-direct {v0}, LJ3/w;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LJ3/w;->a:LJ3/w;

    .line 7
    .line 8
    sget-object v0, LC3/q;->a:LC3/q;

    .line 9
    .line 10
    const-class v1, LJ3/w;

    .line 11
    .line 12
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v1}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sput-object v0, LJ3/w;->b:LC3/n;

    .line 21
    .line 22
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Long;)LJ3/l;
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_5

    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 5
    .line 6
    .line 7
    move-result-wide v1

    .line 8
    const-wide/16 v3, 0x0

    .line 9
    .line 10
    cmp-long v1, v1, v3

    .line 11
    .line 12
    if-lez v1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object p1, v0

    .line 16
    :goto_0
    if-eqz p1, :cond_5

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    invoke-static {}, Lx5/i;->a()J

    .line 23
    .line 24
    .line 25
    move-result-wide v5

    .line 26
    sub-long v7, v5, v0

    .line 27
    .line 28
    cmp-long p1, v7, v3

    .line 29
    .line 30
    if-gez p1, :cond_1

    .line 31
    .line 32
    sget-object p1, LJ3/w;->b:LC3/n;

    .line 33
    .line 34
    new-instance v2, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 37
    .line 38
    .line 39
    const-string v3, "Negative elapsed time detected: current="

    .line 40
    .line 41
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string v3, ", start="

    .line 48
    .line 49
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v2, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string v0, ". Returning Day_1."

    .line 56
    .line 57
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-interface {p1, v0}, LC3/n;->warn(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    sget-object p1, LJ3/l;->Day_1:LJ3/l;

    .line 68
    .line 69
    return-object p1

    .line 70
    :cond_1
    sget-object p1, LO8/b;->e:LO8/b$a;

    .line 71
    .line 72
    sget-object p1, LO8/e;->MILLISECONDS:LO8/e;

    .line 73
    .line 74
    invoke-static {v7, v8, p1}, LO8/d;->q(JLO8/e;)J

    .line 75
    .line 76
    .line 77
    move-result-wide v0

    .line 78
    invoke-static {v0, v1}, LO8/b;->i(J)J

    .line 79
    .line 80
    .line 81
    move-result-wide v0

    .line 82
    long-to-float p1, v0

    .line 83
    const/high16 v0, 0x41c00000    # 24.0f

    .line 84
    .line 85
    div-float/2addr p1, v0

    .line 86
    const/high16 v0, 0x3f800000    # 1.0f

    .line 87
    .line 88
    cmpg-float v0, p1, v0

    .line 89
    .line 90
    if-gtz v0, :cond_2

    .line 91
    .line 92
    sget-object p1, LJ3/l;->Day_1:LJ3/l;

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_2
    const/high16 v0, 0x40e00000    # 7.0f

    .line 96
    .line 97
    cmpg-float v0, p1, v0

    .line 98
    .line 99
    if-gtz v0, :cond_3

    .line 100
    .line 101
    sget-object p1, LJ3/l;->Week_1:LJ3/l;

    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_3
    const/high16 v0, 0x41f00000    # 30.0f

    .line 105
    .line 106
    cmpg-float p1, p1, v0

    .line 107
    .line 108
    if-gtz p1, :cond_4

    .line 109
    .line 110
    sget-object p1, LJ3/l;->Month_1:LJ3/l;

    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_4
    sget-object p1, LJ3/l;->Longtime:LJ3/l;

    .line 114
    .line 115
    :goto_1
    return-object p1

    .line 116
    :cond_5
    sget-object p1, LJ3/w;->b:LC3/n;

    .line 117
    .line 118
    const-string v1, "Can\'t calculate retention cohort, user hasn\'t started interaction yet"

    .line 119
    .line 120
    invoke-interface {p1, v1}, LC3/n;->debug(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    return-object v0
.end method
