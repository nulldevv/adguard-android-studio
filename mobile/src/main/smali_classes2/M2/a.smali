.class public final LM2/a;
.super Ljava/lang/Object;
.source "HomeCardsComposer.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM2/a$a;,
        LM2/a$b;,
        LM2/a$c;,
        LM2/a$d;,
        LM2/a$e;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u0000 \u001d2\u00020\u0001:\u0004\u001d\u001b\u0007\u000fB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J5\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u000c\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\t0\u000b2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000bH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\'\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013JO\u0010\u001b\u001a\u00020\u001a*\u0008\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0011\u001a\u00020\u000e2\u000c\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00020\t0\u000b2\u000c\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\t0\u000bH\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ=\u0010\u001d\u001a\u00020\u001a*\u0008\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u000c\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00020\t0\u000b2\u000c\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\t0\u000bH\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001e\u00a8\u0006\u001f"
    }
    d2 = {
        "LM2/a;",
        "",
        "<init>",
        "()V",
        "LM2/a$b;",
        "input",
        "LM2/a$c;",
        "c",
        "(LM2/a$b;)LM2/a$c;",
        "Lcom/adguard/android/model/Card;",
        "card",
        "",
        "applicableCardIds",
        "previousApplicableCardIds",
        "",
        "d",
        "(Lcom/adguard/android/model/Card;Ljava/util/Set;Ljava/util/Set;)Z",
        "httpsApplicable",
        "e",
        "(Lcom/adguard/android/model/Card;LM2/a$b;Z)Z",
        "",
        "LI2/G$g;",
        "LJ/l;",
        "httpsFilteringState",
        "hidden",
        "shown",
        "Le7/E;",
        "b",
        "(Ljava/util/List;LM2/a$b;LJ/l;ZLjava/util/Set;Ljava/util/Set;)V",
        "a",
        "(Ljava/util/List;LM2/a$b;Ljava/util/Set;Ljava/util/Set;)V",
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
.field public static final a:LM2/a$a;

.field public static final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adguard/android/model/Card;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LM2/a$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LM2/a$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LM2/a;->a:LM2/a$a;

    .line 8
    .line 9
    sget-object v0, Lcom/adguard/android/model/Card;->BackgroundWork:Lcom/adguard/android/model/Card;

    .line 10
    .line 11
    sget-object v1, Lcom/adguard/android/model/Card;->UnlockAdvancedFeatures:Lcom/adguard/android/model/Card;

    .line 12
    .line 13
    sget-object v2, Lcom/adguard/android/model/Card;->MorePrivacyTools:Lcom/adguard/android/model/Card;

    .line 14
    .line 15
    sget-object v3, Lcom/adguard/android/model/Card;->WatchVideosAdFree:Lcom/adguard/android/model/Card;

    .line 16
    .line 17
    filled-new-array {v0, v1, v2, v3}, [Lcom/adguard/android/model/Card;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {v0}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, LM2/a;->b:Ljava/util/List;

    .line 26
    .line 27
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
.method public final a(Ljava/util/List;LM2/a$b;Ljava/util/Set;Ljava/util/Set;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LI2/G$g;",
            ">;",
            "LM2/a$b;",
            "Ljava/util/Set<",
            "+",
            "Lcom/adguard/android/model/Card;",
            ">;",
            "Ljava/util/Set<",
            "+",
            "Lcom/adguard/android/model/Card;",
            ">;)V"
        }
    .end annotation

    .line 1
    sget-object v0, LM2/a;->b:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_6

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/adguard/android/model/Card;

    .line 18
    .line 19
    invoke-interface {p4, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    invoke-interface {p3, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    sget-object v2, LM2/a$e;->a:[I

    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    aget v1, v2, v1

    .line 39
    .line 40
    const/4 v2, 0x2

    .line 41
    if-eq v1, v2, :cond_5

    .line 42
    .line 43
    const/4 v2, 0x3

    .line 44
    if-eq v1, v2, :cond_4

    .line 45
    .line 46
    const/4 v2, 0x4

    .line 47
    if-eq v1, v2, :cond_3

    .line 48
    .line 49
    const/4 v2, 0x5

    .line 50
    if-eq v1, v2, :cond_2

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    new-instance v1, LI2/G$g$h;

    .line 54
    .line 55
    invoke-direct {v1}, LI2/G$g$h;-><init>()V

    .line 56
    .line 57
    .line 58
    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_3
    new-instance v1, LI2/G$g$c;

    .line 63
    .line 64
    invoke-direct {v1}, LI2/G$g$c;-><init>()V

    .line 65
    .line 66
    .line 67
    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_4
    invoke-virtual {p2}, LM2/a$b;->h()Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-eqz v1, :cond_0

    .line 76
    .line 77
    new-instance v1, LI2/G$g$g;

    .line 78
    .line 79
    invoke-virtual {p2}, LM2/a$b;->i()Ls2/x;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    invoke-direct {v1, v2}, LI2/G$g$g;-><init>(Ls2/x;)V

    .line 84
    .line 85
    .line 86
    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_5
    invoke-virtual {p2}, LM2/a$b;->a()Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    if-eqz v1, :cond_0

    .line 95
    .line 96
    new-instance v1, LI2/G$g$a;

    .line 97
    .line 98
    const/4 v2, 0x1

    .line 99
    invoke-direct {v1, v2}, LI2/G$g$a;-><init>(Z)V

    .line 100
    .line 101
    .line 102
    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_6
    return-void
.end method

.method public final b(Ljava/util/List;LM2/a$b;LJ/l;ZLjava/util/Set;Ljava/util/Set;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LI2/G$g;",
            ">;",
            "LM2/a$b;",
            "LJ/l;",
            "Z",
            "Ljava/util/Set<",
            "+",
            "Lcom/adguard/android/model/Card;",
            ">;",
            "Ljava/util/Set<",
            "+",
            "Lcom/adguard/android/model/Card;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, LM2/a$b;->g()LM2/a$d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    if-eqz p4, :cond_0

    .line 8
    .line 9
    sget-object p4, Lcom/adguard/android/model/Card;->HttpsFiltering:Lcom/adguard/android/model/Card;

    .line 10
    .line 11
    invoke-interface {p5, p4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p4

    .line 15
    if-nez p4, :cond_0

    .line 16
    .line 17
    new-instance p4, LI2/G$g$b;

    .line 18
    .line 19
    invoke-direct {p4, p3}, LI2/G$g$b;-><init>(LJ/l;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {p1, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-virtual {p2}, LM2/a$b;->a()Z

    .line 26
    .line 27
    .line 28
    move-result p3

    .line 29
    const/4 p4, 0x1

    .line 30
    if-eqz p3, :cond_1

    .line 31
    .line 32
    sget-object p3, Lcom/adguard/android/model/Card;->BackgroundWork:Lcom/adguard/android/model/Card;

    .line 33
    .line 34
    invoke-interface {p5, p3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_1

    .line 39
    .line 40
    invoke-interface {p6, p3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result p3

    .line 44
    if-nez p3, :cond_1

    .line 45
    .line 46
    new-instance p3, LI2/G$g$a;

    .line 47
    .line 48
    invoke-direct {p3, p4}, LI2/G$g$a;-><init>(Z)V

    .line 49
    .line 50
    .line 51
    invoke-interface {p1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    :cond_1
    invoke-virtual {p2}, LM2/a$b;->h()Z

    .line 55
    .line 56
    .line 57
    move-result p3

    .line 58
    if-eqz p3, :cond_2

    .line 59
    .line 60
    sget-object p3, Lcom/adguard/android/model/Card;->UnlockAdvancedFeatures:Lcom/adguard/android/model/Card;

    .line 61
    .line 62
    invoke-interface {p5, p3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    if-nez v1, :cond_2

    .line 67
    .line 68
    invoke-interface {p6, p3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result p3

    .line 72
    if-nez p3, :cond_2

    .line 73
    .line 74
    new-instance p3, LI2/G$g$g;

    .line 75
    .line 76
    invoke-virtual {p2}, LM2/a$b;->i()Ls2/x;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-direct {p3, v1}, LI2/G$g$g;-><init>(Ls2/x;)V

    .line 81
    .line 82
    .line 83
    invoke-interface {p1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    :cond_2
    sget-object p3, Lcom/adguard/android/model/Card;->MorePrivacyTools:Lcom/adguard/android/model/Card;

    .line 87
    .line 88
    invoke-interface {p5, p3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    if-nez v1, :cond_3

    .line 93
    .line 94
    invoke-interface {p6, p3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result p3

    .line 98
    if-nez p3, :cond_3

    .line 99
    .line 100
    new-instance p3, LI2/G$g$c;

    .line 101
    .line 102
    invoke-direct {p3}, LI2/G$g$c;-><init>()V

    .line 103
    .line 104
    .line 105
    invoke-interface {p1, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    :cond_3
    invoke-virtual {p2}, LM2/a$b;->e()Z

    .line 109
    .line 110
    .line 111
    move-result p2

    .line 112
    if-eqz p2, :cond_4

    .line 113
    .line 114
    sget-object p2, Lcom/adguard/android/model/Card;->PrivateBrowser:Lcom/adguard/android/model/Card;

    .line 115
    .line 116
    invoke-interface {p5, p2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result p2

    .line 120
    if-nez p2, :cond_4

    .line 121
    .line 122
    new-instance p2, LI2/G$g$d;

    .line 123
    .line 124
    invoke-direct {p2, p4}, LI2/G$g$d;-><init>(Z)V

    .line 125
    .line 126
    .line 127
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    :cond_4
    sget-object p2, Lcom/adguard/android/model/Card;->WatchVideosAdFree:Lcom/adguard/android/model/Card;

    .line 131
    .line 132
    invoke-interface {p5, p2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result p3

    .line 136
    if-nez p3, :cond_5

    .line 137
    .line 138
    invoke-interface {p6, p2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result p2

    .line 142
    if-nez p2, :cond_5

    .line 143
    .line 144
    new-instance p2, LI2/G$g$h;

    .line 145
    .line 146
    invoke-direct {p2}, LI2/G$g$h;-><init>()V

    .line 147
    .line 148
    .line 149
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    :cond_5
    new-instance p2, LI2/G$g$f$a;

    .line 153
    .line 154
    invoke-virtual {v0}, LM2/a$d;->c()Lcom/adguard/android/storage/DatePeriod;

    .line 155
    .line 156
    .line 157
    move-result-object p3

    .line 158
    invoke-virtual {v0}, LM2/a$d;->a()J

    .line 159
    .line 160
    .line 161
    move-result-wide p4

    .line 162
    invoke-direct {p2, p3, p4, p5}, LI2/G$g$f$a;-><init>(Lcom/adguard/android/storage/DatePeriod;J)V

    .line 163
    .line 164
    .line 165
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    new-instance p2, LI2/G$g$f$c;

    .line 169
    .line 170
    invoke-virtual {v0}, LM2/a$d;->c()Lcom/adguard/android/storage/DatePeriod;

    .line 171
    .line 172
    .line 173
    move-result-object p3

    .line 174
    invoke-virtual {v0}, LM2/a$d;->d()J

    .line 175
    .line 176
    .line 177
    move-result-wide p4

    .line 178
    invoke-direct {p2, p3, p4, p5}, LI2/G$g$f$c;-><init>(Lcom/adguard/android/storage/DatePeriod;J)V

    .line 179
    .line 180
    .line 181
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    new-instance p2, LI2/G$g$f$b;

    .line 185
    .line 186
    invoke-virtual {v0}, LM2/a$d;->c()Lcom/adguard/android/storage/DatePeriod;

    .line 187
    .line 188
    .line 189
    move-result-object p3

    .line 190
    invoke-virtual {v0}, LM2/a$d;->b()J

    .line 191
    .line 192
    .line 193
    move-result-wide p4

    .line 194
    invoke-direct {p2, p3, p4, p5}, LI2/G$g$f$b;-><init>(Lcom/adguard/android/storage/DatePeriod;J)V

    .line 195
    .line 196
    .line 197
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    return-void
.end method

.method public final c(LM2/a$b;)LM2/a$c;
    .locals 13

    .line 1
    const-string v0, "input"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LM2/a$b;->c()LJ/l;

    .line 7
    .line 8
    .line 9
    move-result-object v4

    .line 10
    if-eqz v4, :cond_0

    .line 11
    .line 12
    invoke-virtual {v4}, LJ/l;->e()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :goto_0
    invoke-static {}, Lf7/V;->b()Ljava/util/Set;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    sget-object v2, Lcom/adguard/android/model/Card;->HttpsFiltering:Lcom/adguard/android/model/Card;

    .line 28
    .line 29
    invoke-interface {v1, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    :cond_1
    invoke-virtual {p1}, LM2/a$b;->a()Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_2

    .line 37
    .line 38
    sget-object v2, Lcom/adguard/android/model/Card;->BackgroundWork:Lcom/adguard/android/model/Card;

    .line 39
    .line 40
    invoke-interface {v1, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    :cond_2
    invoke-virtual {p1}, LM2/a$b;->h()Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-eqz v2, :cond_3

    .line 48
    .line 49
    sget-object v2, Lcom/adguard/android/model/Card;->UnlockAdvancedFeatures:Lcom/adguard/android/model/Card;

    .line 50
    .line 51
    invoke-interface {v1, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    :cond_3
    sget-object v2, Lcom/adguard/android/model/Card;->MorePrivacyTools:Lcom/adguard/android/model/Card;

    .line 55
    .line 56
    invoke-interface {v1, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1}, LM2/a$b;->e()Z

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    if-eqz v2, :cond_4

    .line 64
    .line 65
    sget-object v2, Lcom/adguard/android/model/Card;->PrivateBrowser:Lcom/adguard/android/model/Card;

    .line 66
    .line 67
    invoke-interface {v1, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    :cond_4
    sget-object v2, Lcom/adguard/android/model/Card;->WatchVideosAdFree:Lcom/adguard/android/model/Card;

    .line 71
    .line 72
    invoke-interface {v1, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    invoke-static {v1}, Lf7/V;->a(Ljava/util/Set;)Ljava/util/Set;

    .line 76
    .line 77
    .line 78
    move-result-object v8

    .line 79
    invoke-virtual {p1}, LM2/a$b;->b()Ljava/util/List;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    new-instance v9, Ljava/util/ArrayList;

    .line 84
    .line 85
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 86
    .line 87
    .line 88
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    :cond_5
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    if-eqz v2, :cond_6

    .line 97
    .line 98
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    move-object v3, v2

    .line 103
    check-cast v3, Lcom/adguard/android/model/Card;

    .line 104
    .line 105
    invoke-virtual {p1}, LM2/a$b;->d()Ljava/util/Set;

    .line 106
    .line 107
    .line 108
    move-result-object v5

    .line 109
    invoke-virtual {p0, v3, v8, v5}, LM2/a;->d(Lcom/adguard/android/model/Card;Ljava/util/Set;Ljava/util/Set;)Z

    .line 110
    .line 111
    .line 112
    move-result v3

    .line 113
    if-nez v3, :cond_5

    .line 114
    .line 115
    invoke-interface {v9, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    goto :goto_1

    .line 119
    :cond_6
    invoke-static {v9}, Lf7/q;->d1(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 120
    .line 121
    .line 122
    move-result-object v10

    .line 123
    invoke-virtual {p1}, LM2/a$b;->f()Ljava/util/Set;

    .line 124
    .line 125
    .line 126
    move-result-object v11

    .line 127
    new-instance v12, Ljava/util/ArrayList;

    .line 128
    .line 129
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 130
    .line 131
    .line 132
    move-object v1, p0

    .line 133
    move-object v2, v12

    .line 134
    move-object v3, p1

    .line 135
    move v5, v0

    .line 136
    move-object v6, v10

    .line 137
    move-object v7, v11

    .line 138
    invoke-virtual/range {v1 .. v7}, LM2/a;->b(Ljava/util/List;LM2/a$b;LJ/l;ZLjava/util/Set;Ljava/util/Set;)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {p0, v12, p1, v10, v11}, LM2/a;->a(Ljava/util/List;LM2/a$b;Ljava/util/Set;Ljava/util/Set;)V

    .line 142
    .line 143
    .line 144
    instance-of v1, v10, Ljava/util/Collection;

    .line 145
    .line 146
    if-eqz v1, :cond_7

    .line 147
    .line 148
    invoke-interface {v10}, Ljava/util/Collection;->isEmpty()Z

    .line 149
    .line 150
    .line 151
    move-result v1

    .line 152
    if-eqz v1, :cond_7

    .line 153
    .line 154
    goto :goto_2

    .line 155
    :cond_7
    invoke-interface {v10}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    :cond_8
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 160
    .line 161
    .line 162
    move-result v2

    .line 163
    if-eqz v2, :cond_9

    .line 164
    .line 165
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v2

    .line 169
    check-cast v2, Lcom/adguard/android/model/Card;

    .line 170
    .line 171
    invoke-virtual {p0, v2, p1, v0}, LM2/a;->e(Lcom/adguard/android/model/Card;LM2/a$b;Z)Z

    .line 172
    .line 173
    .line 174
    move-result v2

    .line 175
    if-eqz v2, :cond_8

    .line 176
    .line 177
    new-instance p1, LI2/G$g$e;

    .line 178
    .line 179
    invoke-direct {p1}, LI2/G$g$e;-><init>()V

    .line 180
    .line 181
    .line 182
    invoke-interface {v12, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    :cond_9
    :goto_2
    new-instance p1, LM2/a$c;

    .line 186
    .line 187
    invoke-direct {p1, v12, v9, v8}, LM2/a$c;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/Set;)V

    .line 188
    .line 189
    .line 190
    return-object p1
.end method

.method public final d(Lcom/adguard/android/model/Card;Ljava/util/Set;Ljava/util/Set;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/model/Card;",
            "Ljava/util/Set<",
            "+",
            "Lcom/adguard/android/model/Card;",
            ">;",
            "Ljava/util/Set<",
            "+",
            "Lcom/adguard/android/model/Card;",
            ">;)Z"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/model/Card;->HttpsFiltering:Lcom/adguard/android/model/Card;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eq p1, v0, :cond_0

    .line 5
    .line 6
    sget-object v0, Lcom/adguard/android/model/Card;->BackgroundWork:Lcom/adguard/android/model/Card;

    .line 7
    .line 8
    if-eq p1, v0, :cond_0

    .line 9
    .line 10
    return v1

    .line 11
    :cond_0
    if-nez p3, :cond_1

    .line 12
    .line 13
    return v1

    .line 14
    :cond_1
    invoke-interface {p2, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    if-eqz p2, :cond_2

    .line 19
    .line 20
    invoke-interface {p3, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-nez p1, :cond_2

    .line 25
    .line 26
    const/4 v1, 0x1

    .line 27
    :cond_2
    return v1
.end method

.method public final e(Lcom/adguard/android/model/Card;LM2/a$b;Z)Z
    .locals 1

    .line 1
    sget-object v0, LM2/a$e;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    packed-switch p1, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    new-instance p1, Le7/l;

    .line 13
    .line 14
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 15
    .line 16
    .line 17
    throw p1

    .line 18
    :pswitch_0
    const/4 p3, 0x0

    .line 19
    goto :goto_0

    .line 20
    :pswitch_1
    invoke-virtual {p2}, LM2/a$b;->e()Z

    .line 21
    .line 22
    .line 23
    move-result p3

    .line 24
    goto :goto_0

    .line 25
    :pswitch_2
    const/4 p3, 0x1

    .line 26
    goto :goto_0

    .line 27
    :pswitch_3
    invoke-virtual {p2}, LM2/a$b;->h()Z

    .line 28
    .line 29
    .line 30
    move-result p3

    .line 31
    goto :goto_0

    .line 32
    :pswitch_4
    invoke-virtual {p2}, LM2/a$b;->a()Z

    .line 33
    .line 34
    .line 35
    move-result p3

    .line 36
    :goto_0
    :pswitch_5
    return p3

    .line 37
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method
