.class public final Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment$a;
.super Lkotlin/jvm/internal/r;
.source "OnboardingWelcomeFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lcom/adguard/android/ui/viewmodel/onboarding/a$b;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lcom/adguard/android/ui/viewmodel/onboarding/a$b;",
        "it",
        "Le7/E;",
        "a",
        "(Lcom/adguard/android/ui/viewmodel/onboarding/a$b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment$a;->e:Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(Lcom/adguard/android/ui/viewmodel/onboarding/a$b;)V
    .locals 10

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment$a;->e:Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;

    .line 5
    .line 6
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;->B(Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;)Lcom/adguard/android/ui/viewmodel/onboarding/a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/adguard/android/ui/viewmodel/onboarding/a;->x()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment$a;->e:Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;->B(Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;)Lcom/adguard/android/ui/viewmodel/onboarding/a;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const/4 v2, 0x1

    .line 23
    const/4 v3, 0x0

    .line 24
    invoke-static {v0, v1, v3, v2, v3}, Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$DefaultImpls;->c(Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant;LM5/a;LJ3/k;ILjava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    :cond_1
    invoke-virtual {p1}, Lcom/adguard/android/ui/viewmodel/onboarding/a$b;->c()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_2

    .line 32
    .line 33
    invoke-virtual {p1}, Lcom/adguard/android/ui/viewmodel/onboarding/a$b;->b()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment$a;->e:Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;

    .line 40
    .line 41
    sget v0, Le/f;->f0:I

    .line 42
    .line 43
    new-instance v1, Landroid/os/Bundle;

    .line 44
    .line 45
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 46
    .line 47
    .line 48
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment$a;->e:Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;

    .line 49
    .line 50
    invoke-virtual {v2}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;->F()Lz/e;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-static {v1, v2}, Lx3/c;->i(Landroid/os/Bundle;LJ3/k;)Landroid/os/Bundle;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-static {p1, v0, v1}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;->C(Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;ILandroid/os/Bundle;)V

    .line 59
    .line 60
    .line 61
    goto/16 :goto_0

    .line 62
    .line 63
    :cond_2
    invoke-virtual {p1}, Lcom/adguard/android/ui/viewmodel/onboarding/a$b;->a()Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-nez v0, :cond_3

    .line 68
    .line 69
    sget-object v0, Lk3/a;->a:Lk3/a;

    .line 70
    .line 71
    invoke-virtual {v0}, Lk3/a;->g()Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-nez v0, :cond_3

    .line 76
    .line 77
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment$a;->e:Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;

    .line 78
    .line 79
    sget v0, Le/f;->d0:I

    .line 80
    .line 81
    new-instance v1, Landroid/os/Bundle;

    .line 82
    .line 83
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 84
    .line 85
    .line 86
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment$a;->e:Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;

    .line 87
    .line 88
    invoke-virtual {v2}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;->F()Lz/e;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    invoke-static {v1, v2}, Lx3/c;->i(Landroid/os/Bundle;LJ3/k;)Landroid/os/Bundle;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-static {p1, v0, v1}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;->C(Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;ILandroid/os/Bundle;)V

    .line 97
    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_3
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment$a;->e:Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;

    .line 101
    .line 102
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;->B(Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;)Lcom/adguard/android/ui/viewmodel/onboarding/a;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-virtual {v0}, Lcom/adguard/android/ui/viewmodel/onboarding/a;->w()Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    sget-object v1, Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;->Base:Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;

    .line 111
    .line 112
    if-ne v0, v1, :cond_4

    .line 113
    .line 114
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment$a;->e:Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;

    .line 115
    .line 116
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;->B(Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;)Lcom/adguard/android/ui/viewmodel/onboarding/a;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    invoke-virtual {v0}, Lcom/adguard/android/ui/viewmodel/onboarding/a;->I()V

    .line 121
    .line 122
    .line 123
    sget-object v1, Lg5/k;->a:Lg5/k;

    .line 124
    .line 125
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment$a;->e:Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;

    .line 126
    .line 127
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    new-instance v4, Landroid/os/Bundle;

    .line 132
    .line 133
    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    .line 134
    .line 135
    .line 136
    const-string v0, "start_protection"

    .line 137
    .line 138
    invoke-virtual {p1}, Lcom/adguard/android/ui/viewmodel/onboarding/a$b;->c()Z

    .line 139
    .line 140
    .line 141
    move-result p1

    .line 142
    invoke-virtual {v4, v0, p1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 143
    .line 144
    .line 145
    sget-object p1, Le7/E;->a:Le7/E;

    .line 146
    .line 147
    const/16 v8, 0x38

    .line 148
    .line 149
    const/4 v9, 0x0

    .line 150
    const-class v3, Lcom/adguard/android/ui/activity/MainActivity;

    .line 151
    .line 152
    const/4 v5, 0x0

    .line 153
    const/4 v6, 0x0

    .line 154
    const/4 v7, 0x0

    .line 155
    invoke-static/range {v1 .. v9}, Lg5/k;->x(Lg5/k;Landroid/content/Context;Ljava/lang/Class;Landroid/os/Bundle;Landroid/content/Intent;Landroid/net/Uri;IILjava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment$a;->e:Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;

    .line 159
    .line 160
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    if-eqz p1, :cond_5

    .line 165
    .line 166
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 167
    .line 168
    .line 169
    goto :goto_0

    .line 170
    :cond_4
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment$a;->e:Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;

    .line 171
    .line 172
    sget v0, Le/f;->e0:I

    .line 173
    .line 174
    new-instance v1, Landroid/os/Bundle;

    .line 175
    .line 176
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 177
    .line 178
    .line 179
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment$a;->e:Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;

    .line 180
    .line 181
    invoke-virtual {v2}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;->F()Lz/e;

    .line 182
    .line 183
    .line 184
    move-result-object v2

    .line 185
    invoke-static {v1, v2}, Lx3/c;->i(Landroid/os/Bundle;LJ3/k;)Landroid/os/Bundle;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    invoke-static {p1, v0, v1}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;->C(Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;ILandroid/os/Bundle;)V

    .line 190
    .line 191
    .line 192
    :cond_5
    :goto_0
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment$a;->e:Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;

    .line 193
    .line 194
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;->B(Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;)Lcom/adguard/android/ui/viewmodel/onboarding/a;

    .line 195
    .line 196
    .line 197
    move-result-object p1

    .line 198
    invoke-virtual {p1}, Lcom/adguard/android/ui/viewmodel/onboarding/a;->G()V

    .line 199
    .line 200
    .line 201
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/adguard/android/ui/viewmodel/onboarding/a$b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment$a;->a(Lcom/adguard/android/ui/viewmodel/onboarding/a$b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
