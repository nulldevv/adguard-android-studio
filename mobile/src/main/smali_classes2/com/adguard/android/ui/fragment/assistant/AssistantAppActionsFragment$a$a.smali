.class public final Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment$a$a;
.super Lkotlin/jvm/internal/r;
.source "AssistantAppActionsFragment.kt"

# interfaces
.implements Lt7/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment$a;-><init>(Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment;LI2/m$a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/o<",
        "LN4/e0$a;",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;",
        "LN4/P$b;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0008\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n\u00a2\u0006\u0004\u0008\u0008\u0010\t"
    }
    d2 = {
        "LN4/e0$a;",
        "LN4/e0;",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;",
        "view",
        "LN4/P$b;",
        "LN4/P;",
        "<anonymous parameter 1>",
        "Le7/E;",
        "a",
        "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment;

.field public final synthetic i:LI2/m$a;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment;LI2/m$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment$a$a;->e:Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment$a$a;->i:LI2/m$a;

    .line 4
    .line 5
    const/4 p1, 0x3

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V
    .locals 6

    .line 1
    const-string v0, "$this$null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "view"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "<anonymous parameter 1>"

    .line 12
    .line 13
    invoke-static {p3, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment$a$a;->e:Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment;

    .line 17
    .line 18
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment;->y(Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment;)Lx5/n;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iget-object p3, p0, Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment$a$a;->i:LI2/m$a;

    .line 23
    .line 24
    invoke-virtual {p3}, LI2/m$a;->c()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    invoke-virtual {p1, p3}, Lx5/n;->i(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, LE5/b;

    .line 33
    .line 34
    const/4 p3, 0x0

    .line 35
    if-eqz p1, :cond_0

    .line 36
    .line 37
    invoke-virtual {p1}, LE5/b;->a()Landroid/graphics/drawable/Drawable;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    move-object p1, p3

    .line 43
    :goto_0
    const/4 v0, 0x0

    .line 44
    const/4 v1, 0x2

    .line 45
    invoke-static {p2, p1, v0, v1, p3}, Lp5/l$a;->b(Lp5/l;Landroid/graphics/drawable/Drawable;ZILjava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment$a$a;->i:LI2/m$a;

    .line 49
    .line 50
    invoke-virtual {p1}, LI2/m$a;->a()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleTitle(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment$a$a;->i:LI2/m$a;

    .line 58
    .line 59
    invoke-virtual {p1}, LI2/m$a;->b()LH/w;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    instance-of p3, p1, LH/k;

    .line 64
    .line 65
    if-eqz p3, :cond_1

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_1
    instance-of p3, p1, LH/l;

    .line 69
    .line 70
    if-eqz p3, :cond_2

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_2
    instance-of p3, p1, LH/m;

    .line 74
    .line 75
    if-eqz p3, :cond_3

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_3
    instance-of p3, p1, LH/p;

    .line 79
    .line 80
    if-eqz p3, :cond_4

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_4
    instance-of p3, p1, LH/q;

    .line 84
    .line 85
    if-eqz p3, :cond_5

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_5
    instance-of p3, p1, LH/r;

    .line 89
    .line 90
    if-eqz p3, :cond_6

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_6
    instance-of p3, p1, LH/n;

    .line 94
    .line 95
    if-eqz p3, :cond_7

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_7
    instance-of p3, p1, LH/o;

    .line 99
    .line 100
    if-eqz p3, :cond_8

    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_8
    instance-of p3, p1, LH/s;

    .line 104
    .line 105
    if-eqz p3, :cond_9

    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_9
    instance-of p3, p1, LH/t;

    .line 109
    .line 110
    if-eqz p3, :cond_a

    .line 111
    .line 112
    :goto_1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment$a$a;->e:Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment;

    .line 113
    .line 114
    sget v1, Le/l;->Y2:I

    .line 115
    .line 116
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment$a$a;->i:LI2/m$a;

    .line 117
    .line 118
    invoke-virtual {p1}, LI2/m$a;->d()J

    .line 119
    .line 120
    .line 121
    move-result-wide v2

    .line 122
    invoke-virtual {v0, v2, v3}, LQ1/i;->x(J)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    const/4 v4, 0x4

    .line 131
    const/4 v5, 0x0

    .line 132
    const/4 v3, 0x0

    .line 133
    invoke-static/range {v0 .. v5}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleSummary(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    goto :goto_2

    .line 141
    :cond_a
    if-nez p1, :cond_b

    .line 142
    .line 143
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment$a$a;->e:Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment;

    .line 144
    .line 145
    sget v1, Le/l;->Z2:I

    .line 146
    .line 147
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment$a$a;->i:LI2/m$a;

    .line 148
    .line 149
    invoke-virtual {p1}, LI2/m$a;->d()J

    .line 150
    .line 151
    .line 152
    move-result-wide v2

    .line 153
    invoke-virtual {v0, v2, v3}, LQ1/i;->x(J)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    const/4 v4, 0x4

    .line 162
    const/4 v5, 0x0

    .line 163
    const/4 v3, 0x0

    .line 164
    invoke-static/range {v0 .. v5}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleSummary(Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    :cond_b
    :goto_2
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment$a$a;->i:LI2/m$a;

    .line 172
    .line 173
    invoke-virtual {p1}, LI2/m$a;->b()LH/w;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    if-eqz p1, :cond_c

    .line 178
    .line 179
    sget p1, Le/b;->G:I

    .line 180
    .line 181
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleSummaryColorByAttr(I)V

    .line 182
    .line 183
    .line 184
    :cond_c
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN4/e0$a;

    .line 2
    .line 3
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 4
    .line 5
    check-cast p3, LN4/P$b;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment$a$a;->a(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Le7/E;->a:Le7/E;

    .line 11
    .line 12
    return-object p1
.end method
