.class public Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/SceneDialogActivity;
.super Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;
.source "SceneDialogActivity.kt"

# interfaces
.implements Ly4/p;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/SceneDialogActivity$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a<",
        "Ly4/p;",
        "LI4/k;",
        ">;",
        "Ly4/p;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u000c\u0008\u0016\u0018\u0000 \u00182\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0002:\u0001\u0019B\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0005J\u000f\u0010\u0008\u001a\u00020\u0006H\u0014\u00a2\u0006\u0004\u0008\u0008\u0010\u0005J\u0017\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0014\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00062\u0008\u0008\u0001\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0005J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0011J\u000f\u0010\u0015\u001a\u00020\u0006H\u0014\u00a2\u0006\u0004\u0008\u0015\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\u000eH\u0014\u00a2\u0006\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u001a"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/SceneDialogActivity;",
        "Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;",
        "Ly4/p;",
        "LI4/k;",
        "<init>",
        "()V",
        "Le7/E;",
        "dismiss",
        "X",
        "Landroid/content/Intent;",
        "intent",
        "",
        "h0",
        "(Landroid/content/Intent;)Z",
        "",
        "id",
        "e",
        "(I)V",
        "a",
        "requestCode",
        "h",
        "a0",
        "V",
        "()I",
        "z",
        "b",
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
.field public static final A:LC3/a;

.field public static final z:Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/SceneDialogActivity$b;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/SceneDialogActivity$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/SceneDialogActivity$b;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/SceneDialogActivity;->z:Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/SceneDialogActivity$b;

    .line 8
    .line 9
    new-instance v0, LC3/a;

    .line 10
    .line 11
    sget-object v1, LC3/q;->a:LC3/q;

    .line 12
    .line 13
    const-class v2, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/SceneDialogActivity;

    .line 14
    .line 15
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1, v2}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-direct {v0, v1}, LC3/a;-><init>(LC3/n;)V

    .line 24
    .line 25
    .line 26
    sput-object v0, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/SceneDialogActivity;->A:LC3/a;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/SceneDialogActivity$a;->e:Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/SceneDialogActivity$a;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public V()I
    .locals 1

    .line 1
    sget v0, Li3/g;->v:I

    .line 2
    .line 3
    return v0
.end method

.method public X()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;->W()LI4/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, LI4/k;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;->U()Landroid/view/ViewGroup;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v0, v1, p0}, LI4/k;->x(Landroid/view/ViewGroup;Ly4/p;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public a()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;->W()LI4/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, LI4/k;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;->U()Landroid/view/ViewGroup;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v0, v1, p0}, LI4/k;->x(Landroid/view/ViewGroup;Ly4/p;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public a0()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;->W()LI4/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, LI4/k;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;->U()Landroid/view/ViewGroup;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    new-instance v2, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/SceneDialogActivity$d;

    .line 12
    .line 13
    invoke-direct {v2, p0}, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/SceneDialogActivity$d;-><init>(Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/SceneDialogActivity;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1, p0, v2}, LI4/k;->C(Landroid/view/ViewGroup;Ly4/p;Lt7/a;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public dismiss()V
    .locals 6

    .line 1
    new-instance v3, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/SceneDialogActivity$c;

    .line 2
    .line 3
    invoke-direct {v3, p0}, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/SceneDialogActivity$c;-><init>(Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/SceneDialogActivity;)V

    .line 4
    .line 5
    .line 6
    const/4 v4, 0x1

    .line 7
    const/4 v5, 0x0

    .line 8
    const-wide/16 v1, 0x0

    .line 9
    .line 10
    move-object v0, p0

    .line 11
    invoke-static/range {v0 .. v5}, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;->P(Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;JLt7/a;ILjava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public e(I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;->W()LI4/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, LI4/k;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;->U()Landroid/view/ViewGroup;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v0, v1, p0, p1}, LI4/k;->A(Landroid/view/ViewGroup;Ly4/p;I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public h(I)V
    .locals 1

    .line 1
    sget-object v0, Lg5/b;->a:Lg5/b;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1}, Lg5/b;->g(Landroid/app/Activity;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public h0(Landroid/content/Intent;)Z
    .locals 8

    .line 1
    const-string v0, "intent"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;->W()LI4/a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, LI4/k;

    .line 11
    .line 12
    new-instance v1, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/SceneDialogActivity$e;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/SceneDialogActivity$e;-><init>(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, LI4/k;->F(Lt7/a;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;->W()LI4/a;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, LI4/k;

    .line 25
    .line 26
    invoke-virtual {v0}, LI4/k;->i()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    const/4 p1, 0x1

    .line 33
    return p1

    .line 34
    :cond_0
    const-string v0, "timestamp"

    .line 35
    .line 36
    const-wide/16 v1, -0x1

    .line 37
    .line 38
    invoke-virtual {p1, v0, v1, v2}, Landroid/content/Intent;->getLongExtra(Ljava/lang/String;J)J

    .line 39
    .line 40
    .line 41
    move-result-wide v3

    .line 42
    sget-object v0, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/SceneDialogActivity;->A:LC3/a;

    .line 43
    .line 44
    new-instance v5, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 47
    .line 48
    .line 49
    const-string v6, "Dialog Confirmation code is "

    .line 50
    .line 51
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v5, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    invoke-virtual {v0, v5}, LC3/a;->debug(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    const-string v5, "scenes"

    .line 65
    .line 66
    invoke-virtual {p1, v5}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    instance-of v6, v5, Ljava/util/ArrayList;

    .line 71
    .line 72
    const/4 v7, 0x0

    .line 73
    if-eqz v6, :cond_1

    .line 74
    .line 75
    check-cast v5, Ljava/util/ArrayList;

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_1
    move-object v5, v7

    .line 79
    :goto_0
    if-eqz v5, :cond_2

    .line 80
    .line 81
    new-instance v7, LD4/b;

    .line 82
    .line 83
    invoke-direct {v7, v5}, LD4/b;-><init>(Ljava/util/List;)V

    .line 84
    .line 85
    .line 86
    new-instance v5, Ljava/lang/StringBuilder;

    .line 87
    .line 88
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 89
    .line 90
    .line 91
    const-string v6, "Requested dialog scenes are "

    .line 92
    .line 93
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v5

    .line 103
    invoke-virtual {v0, v5}, LC3/a;->debug(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    :cond_2
    cmp-long v0, v3, v1

    .line 107
    .line 108
    if-eqz v0, :cond_3

    .line 109
    .line 110
    if-eqz v7, :cond_3

    .line 111
    .line 112
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;->W()LI4/a;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    check-cast v0, LI4/k;

    .line 117
    .line 118
    const-string v1, "dialog_name"

    .line 119
    .line 120
    invoke-virtual {p1, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    invoke-virtual {v0, p1}, LI4/a;->j(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;->W()LI4/a;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    check-cast p1, LI4/k;

    .line 132
    .line 133
    invoke-virtual {p1, v3, v4, v7, p0}, LI4/k;->E(JLD4/b;Landroid/content/Context;)V

    .line 134
    .line 135
    .line 136
    :cond_3
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;->W()LI4/a;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    check-cast p1, LI4/k;

    .line 141
    .line 142
    invoke-virtual {p1}, LI4/k;->i()Z

    .line 143
    .line 144
    .line 145
    move-result p1

    .line 146
    return p1
.end method
