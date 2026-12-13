.class public final Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity;
.super LQ3/d;
.source "TvLicenseOrTrialExpiredActivity.kt"

# interfaces
.implements LG1/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$a;,
        Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$b;,
        Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0018\u0000 \u00192\u00020\u00012\u00020\u0002:\u0002\u001a\u001bB\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0019\u0010\u0008\u001a\u00020\u00072\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\u000c\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0010\u001a\u0004\u0008\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010\u0010\u001a\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u001c"
    }
    d2 = {
        "Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity;",
        "LQ3/d;",
        "LG1/a;",
        "<init>",
        "()V",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "Lm6/E;",
        "k",
        "(Landroid/os/Bundle;)V",
        "LX1/b$b;",
        "configuration",
        "H",
        "(LX1/b$b;)V",
        "LX1/b;",
        "q",
        "Lm6/g;",
        "G",
        "()LX1/b;",
        "vm",
        "LB4/f;",
        "r",
        "F",
        "()LB4/f;",
        "localization",
        "s",
        "a",
        "b",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final s:Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$a;


# instance fields
.field public final q:Lm6/g;

.field public final r:Lm6/g;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity;->s:Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 6

    .line 1
    invoke-direct {p0}, LQ3/d;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$h;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$h;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v2, Landroidx/lifecycle/ViewModelLazy;

    .line 11
    .line 12
    const-class v3, LX1/b;

    .line 13
    .line 14
    invoke-static {v3}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    new-instance v4, Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$i;

    .line 19
    .line 20
    invoke-direct {v4, p0}, Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$i;-><init>(Landroidx/activity/ComponentActivity;)V

    .line 21
    .line 22
    .line 23
    new-instance v5, Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$j;

    .line 24
    .line 25
    invoke-direct {v5, v1, p0}, Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$j;-><init>(LB6/a;Landroidx/activity/ComponentActivity;)V

    .line 26
    .line 27
    .line 28
    invoke-direct {v2, v3, v4, v0, v5}, Landroidx/lifecycle/ViewModelLazy;-><init>(Lkotlin/reflect/KClass;LB6/a;LB6/a;LB6/a;)V

    .line 29
    .line 30
    .line 31
    iput-object v2, p0, Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity;->q:Lm6/g;

    .line 32
    .line 33
    sget-object v0, Ly2/d;->a:Ly2/d;

    .line 34
    .line 35
    new-instance v0, Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$g;

    .line 36
    .line 37
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$g;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-static {v0}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iput-object v0, p0, Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity;->r:Lm6/g;

    .line 45
    .line 46
    return-void
.end method

.method public static synthetic A(Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity;->D(Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic B(Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$b;Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity;->C(Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$b;Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final C(Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$b;Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity;Landroid/view/View;)V
    .locals 2

    .line 1
    const-string v0, "$expiredType"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string/jumbo v0, "this$0"

    .line 7
    .line 8
    .line 9
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    sget-object v0, Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$c;->a:[I

    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    aget p0, v0, p0

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    const-string v1, "<get-lifecycle>(...)"

    .line 22
    .line 23
    if-eq p0, v0, :cond_1

    .line 24
    .line 25
    const/4 v0, 0x2

    .line 26
    if-eq p0, v0, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-virtual {p1}, Landroidx/activity/ComponentActivity;->getLifecycle()Landroidx/lifecycle/Lifecycle;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-static {p0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-static {p2}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    invoke-static {p1, p1, p0, p2}, LG1/b;->d(LG1/a;Landroid/app/Activity;Landroidx/lifecycle/Lifecycle;Landroid/view/View;)LG3/c;

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    invoke-virtual {p1}, Landroidx/activity/ComponentActivity;->getLifecycle()Landroidx/lifecycle/Lifecycle;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-static {p0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-static {p2}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    invoke-static {p1, p1, p0, p2}, LG1/b;->e(LG1/a;Landroid/app/Activity;Landroidx/lifecycle/Lifecycle;Landroid/view/View;)LG3/c;

    .line 54
    .line 55
    .line 56
    :goto_0
    return-void
.end method

.method public static final D(Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity;Landroid/view/View;)V
    .locals 9

    .line 1
    const-string/jumbo p1, "this$0"

    .line 2
    .line 3
    .line 4
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity;->G()LX1/b;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, LX1/b;->i()V

    .line 12
    .line 13
    .line 14
    sget-object v0, Lc4/f;->a:Lc4/f;

    .line 15
    .line 16
    const/16 v7, 0x3c

    .line 17
    .line 18
    const/4 v8, 0x0

    .line 19
    const-class v2, Lcom/adguard/android/ui/activity/tv/TvAuthActivity;

    .line 20
    .line 21
    const/4 v3, 0x0

    .line 22
    const/4 v4, 0x0

    .line 23
    const/4 v5, 0x0

    .line 24
    const/4 v6, 0x0

    .line 25
    move-object v1, p0

    .line 26
    invoke-static/range {v0 .. v8}, Lc4/f;->i(Lc4/f;Landroid/content/Context;Ljava/lang/Class;Landroid/os/Bundle;Landroid/content/Intent;Landroid/net/Uri;IILjava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public static final synthetic E(Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity;LX1/b$b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity;->H(LX1/b$b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final F()LB4/f;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity;->r:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LB4/f;

    .line 8
    .line 9
    return-object v0
.end method

.method public final G()LX1/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity;->q:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LX1/b;

    .line 8
    .line 9
    return-object v0
.end method

.method public final H(LX1/b$b;)V
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    sget v3, Le/e;->e1:I

    .line 5
    .line 6
    invoke-virtual {v0, v3}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v3

    .line 10
    const-string v4, "findViewById(...)"

    .line 11
    .line 12
    invoke-static {v3, v4}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    check-cast v3, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 16
    .line 17
    sget v4, Le/e;->z1:I

    .line 18
    .line 19
    invoke-virtual {v0, v4}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    check-cast v4, Landroid/widget/TextView;

    .line 24
    .line 25
    if-nez v4, :cond_0

    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    sget-object v5, Le2/a;->a:Le2/a;

    .line 29
    .line 30
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity;->F()LB4/f;

    .line 31
    .line 32
    .line 33
    move-result-object v6

    .line 34
    sget-object v7, Le2/a$a;->SinceMillions:Le2/a$a;

    .line 35
    .line 36
    invoke-virtual {v5, v6, v7}, Le2/a;->a(LB4/f;Le2/a$a;)Lu4/b;

    .line 37
    .line 38
    .line 39
    move-result-object v8

    .line 40
    invoke-virtual/range {p1 .. p1}, LX1/b$b;->a()J

    .line 41
    .line 42
    .line 43
    move-result-wide v9

    .line 44
    const/4 v12, 0x2

    .line 45
    const/4 v13, 0x0

    .line 46
    const/4 v11, 0x0

    .line 47
    invoke-static/range {v8 .. v13}, Lu4/b;->b(Lu4/b;JIILjava/lang/Object;)Lt4/v;

    .line 48
    .line 49
    .line 50
    move-result-object v6

    .line 51
    invoke-static {v6, v0}, Lg/i;->b(Lt4/v;Landroid/content/Context;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity;->F()LB4/f;

    .line 56
    .line 57
    .line 58
    move-result-object v8

    .line 59
    invoke-virtual {v5, v8, v7}, Le2/a;->a(LB4/f;Le2/a$a;)Lu4/b;

    .line 60
    .line 61
    .line 62
    move-result-object v9

    .line 63
    invoke-virtual/range {p1 .. p1}, LX1/b$b;->b()J

    .line 64
    .line 65
    .line 66
    move-result-wide v10

    .line 67
    const/4 v13, 0x2

    .line 68
    const/4 v14, 0x0

    .line 69
    const/4 v12, 0x0

    .line 70
    invoke-static/range {v9 .. v14}, Lu4/b;->b(Lu4/b;JIILjava/lang/Object;)Lt4/v;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    invoke-static {v5, v0}, Lg/i;->b(Lt4/v;Landroid/content/Context;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    new-instance v7, Lv4/a;

    .line 79
    .line 80
    invoke-direct {v7}, Lv4/a;-><init>()V

    .line 81
    .line 82
    .line 83
    invoke-virtual/range {p1 .. p1}, LX1/b$b;->c()J

    .line 84
    .line 85
    .line 86
    move-result-wide v8

    .line 87
    const/4 v11, 0x2

    .line 88
    const/4 v12, 0x0

    .line 89
    const/4 v10, 0x0

    .line 90
    invoke-static/range {v7 .. v12}, Lu4/b;->b(Lu4/b;JIILjava/lang/Object;)Lt4/v;

    .line 91
    .line 92
    .line 93
    move-result-object v7

    .line 94
    invoke-static {v7, v0}, Lg/i;->d(Lt4/v;Landroid/content/Context;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v7

    .line 98
    sget v8, Le/j;->B3:I

    .line 99
    .line 100
    invoke-virtual {v0, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v8

    .line 104
    const-string v9, "getString(...)"

    .line 105
    .line 106
    invoke-static {v8, v9}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    sget v10, Le/j;->y3:I

    .line 110
    .line 111
    filled-new-array {v6}, [Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v11

    .line 115
    invoke-virtual {v0, v10, v11}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v10

    .line 119
    invoke-static {v10, v9}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    sget v11, Le/j;->E3:I

    .line 123
    .line 124
    filled-new-array {v5}, [Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v12

    .line 128
    invoke-virtual {v0, v11, v12}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v11

    .line 132
    invoke-static {v11, v9}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    sget v12, Le/j;->A3:I

    .line 136
    .line 137
    filled-new-array {v7}, [Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v13

    .line 141
    invoke-virtual {v0, v12, v13}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v12

    .line 145
    invoke-static {v12, v9}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 149
    .line 150
    .line 151
    move-result v6

    .line 152
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 153
    .line 154
    .line 155
    move-result v5

    .line 156
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 157
    .line 158
    .line 159
    move-result v7

    .line 160
    sget-object v9, Le2/b;->a:Le2/b;

    .line 161
    .line 162
    const/high16 v13, 0x42000000    # 32.0f

    .line 163
    .line 164
    invoke-virtual {v9, v0, v13}, Le2/b;->a(Landroid/content/Context;F)I

    .line 165
    .line 166
    .line 167
    move-result v9

    .line 168
    new-instance v13, Landroid/text/SpannableStringBuilder;

    .line 169
    .line 170
    invoke-direct {v13}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v13, v8}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 174
    .line 175
    .line 176
    const-string v14, "\n\n"

    .line 177
    .line 178
    invoke-virtual {v13, v14}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 179
    .line 180
    .line 181
    invoke-virtual {v13, v10}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 182
    .line 183
    .line 184
    invoke-virtual {v13, v14}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 185
    .line 186
    .line 187
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 188
    .line 189
    .line 190
    move-result v8

    .line 191
    add-int/lit8 v8, v8, 0x2

    .line 192
    .line 193
    new-instance v15, Landroid/text/style/AbsoluteSizeSpan;

    .line 194
    .line 195
    invoke-direct {v15, v9, v2}, Landroid/text/style/AbsoluteSizeSpan;-><init>(IZ)V

    .line 196
    .line 197
    .line 198
    add-int/2addr v6, v8

    .line 199
    const/16 v1, 0x21

    .line 200
    .line 201
    invoke-virtual {v13, v15, v8, v6, v1}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {v13, v11}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 205
    .line 206
    .line 207
    invoke-virtual {v13, v14}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 208
    .line 209
    .line 210
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 211
    .line 212
    .line 213
    move-result v6

    .line 214
    add-int/lit8 v6, v6, 0x2

    .line 215
    .line 216
    add-int/2addr v8, v6

    .line 217
    new-instance v6, Landroid/text/style/AbsoluteSizeSpan;

    .line 218
    .line 219
    invoke-direct {v6, v9, v2}, Landroid/text/style/AbsoluteSizeSpan;-><init>(IZ)V

    .line 220
    .line 221
    .line 222
    add-int/2addr v5, v8

    .line 223
    invoke-virtual {v13, v6, v8, v5, v1}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v13, v12}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 227
    .line 228
    .line 229
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 230
    .line 231
    .line 232
    move-result v5

    .line 233
    add-int/lit8 v5, v5, 0x2

    .line 234
    .line 235
    add-int/2addr v8, v5

    .line 236
    new-instance v5, Landroid/text/style/AbsoluteSizeSpan;

    .line 237
    .line 238
    invoke-direct {v5, v9, v2}, Landroid/text/style/AbsoluteSizeSpan;-><init>(IZ)V

    .line 239
    .line 240
    .line 241
    add-int/2addr v7, v8

    .line 242
    invoke-virtual {v13, v5, v8, v7, v1}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v4, v13}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 246
    .line 247
    .line 248
    sget-object v16, Ld4/a;->a:Ld4/a;

    .line 249
    .line 250
    const/4 v1, 0x1

    .line 251
    new-array v5, v1, [Landroid/view/View;

    .line 252
    .line 253
    aput-object v3, v5, v2

    .line 254
    .line 255
    new-array v1, v1, [Landroid/view/View;

    .line 256
    .line 257
    aput-object v4, v1, v2

    .line 258
    .line 259
    const/16 v22, 0x1a

    .line 260
    .line 261
    const/16 v23, 0x0

    .line 262
    .line 263
    const/16 v18, 0x0

    .line 264
    .line 265
    const/16 v20, 0x0

    .line 266
    .line 267
    const/16 v21, 0x0

    .line 268
    .line 269
    move-object/from16 v17, v5

    .line 270
    .line 271
    move-object/from16 v19, v1

    .line 272
    .line 273
    invoke-static/range {v16 .. v23}, Ld4/a;->p(Ld4/a;[Landroid/view/View;Z[Landroid/view/View;ZLB6/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 274
    .line 275
    .line 276
    return-void
.end method

.method public k(Landroid/os/Bundle;)V
    .locals 5

    .line 1
    invoke-super {p0, p1}, LQ3/d;->k(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    sget p1, Le/f;->b:I

    .line 5
    .line 6
    invoke-virtual {p0, p1}, LQ3/d;->setContentView(I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const-string v0, "expired_type_key"

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    instance-of v0, p1, Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$b;

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    check-cast p1, Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$b;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p1, 0x0

    .line 27
    :goto_0
    if-nez p1, :cond_1

    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    sget-object v0, Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$c;->a:[I

    .line 31
    .line 32
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    aget v1, v0, v1

    .line 37
    .line 38
    const/4 v2, 0x2

    .line 39
    const/4 v3, 0x1

    .line 40
    if-eq v1, v3, :cond_3

    .line 41
    .line 42
    if-ne v1, v2, :cond_2

    .line 43
    .line 44
    sget v1, Le/j;->F3:I

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_2
    new-instance p1, Lm6/l;

    .line 48
    .line 49
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 50
    .line 51
    .line 52
    throw p1

    .line 53
    :cond_3
    sget v1, Le/j;->C3:I

    .line 54
    .line 55
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    aget v0, v0, v4

    .line 60
    .line 61
    if-eq v0, v3, :cond_5

    .line 62
    .line 63
    if-ne v0, v2, :cond_4

    .line 64
    .line 65
    sget v0, Le/j;->z3:I

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_4
    new-instance p1, Lm6/l;

    .line 69
    .line 70
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 71
    .line 72
    .line 73
    throw p1

    .line 74
    :cond_5
    sget v0, Le/j;->D3:I

    .line 75
    .line 76
    :goto_2
    sget v2, Le/e;->P:I

    .line 77
    .line 78
    invoke-virtual {p0, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    check-cast v2, Landroid/widget/Button;

    .line 83
    .line 84
    sget v3, Le/e;->F1:I

    .line 85
    .line 86
    invoke-virtual {p0, v3}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    check-cast v3, Landroid/widget/TextView;

    .line 91
    .line 92
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-virtual {v3, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 104
    .line 105
    .line 106
    new-instance v0, LE1/b;

    .line 107
    .line 108
    invoke-direct {v0, p1, p0}, LE1/b;-><init>(Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$b;Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 112
    .line 113
    .line 114
    sget p1, Le/e;->S0:I

    .line 115
    .line 116
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    check-cast p1, Landroid/widget/Button;

    .line 121
    .line 122
    new-instance v0, LE1/c;

    .line 123
    .line 124
    invoke-direct {v0, p0}, LE1/c;-><init>(Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity;->G()LX1/b;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    invoke-virtual {p1}, LX1/b;->k()V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity;->G()LX1/b;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    invoke-virtual {p1}, LX1/b;->h()Lc4/h;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    new-instance v0, Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$d;

    .line 146
    .line 147
    invoke-direct {v0, p0}, Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$d;-><init>(Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity;)V

    .line 148
    .line 149
    .line 150
    new-instance v1, Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$f;

    .line 151
    .line 152
    invoke-direct {v1, v0}, Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$f;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {p1, p0, v1}, Lc4/h;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity;->G()LX1/b;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    invoke-virtual {p1}, LX1/b;->g()Lc4/h;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    new-instance v0, Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$e;

    .line 167
    .line 168
    invoke-direct {v0, p0}, Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$e;-><init>(Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity;)V

    .line 169
    .line 170
    .line 171
    new-instance v1, Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$f;

    .line 172
    .line 173
    invoke-direct {v1, v0}, Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$f;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {p1, p0, v1}, Lc4/h;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 177
    .line 178
    .line 179
    return-void
.end method
