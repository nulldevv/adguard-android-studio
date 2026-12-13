.class public final Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$i;
.super Lkotlin/jvm/internal/r;
.source "SuperBottomSheetBehavior.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->q(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroid/content/res/TypedArray;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0006\u001a\u00020\u0005\"\u0008\u0008\u0000\u0010\u0001*\u00020\u0000\"\u0008\u0008\u0001\u0010\u0002*\u00020\u0000\"\u0008\u0008\u0002\u0010\u0003*\u00020\u0000*\u00020\u0004H\n\u00a2\u0006\u0004\u0008\u0006\u0010\u0007"
    }
    d2 = {
        "Landroid/view/View;",
        "V",
        "P",
        "C",
        "Landroid/content/res/TypedArray;",
        "Lm6/E;",
        "a",
        "(Landroid/content/res/TypedArray;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior<",
            "TV;TP;TC;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior<",
            "TV;TP;TC;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$i;->e:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;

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
.method public final a(Landroid/content/res/TypedArray;)V
    .locals 4

    .line 1
    const-string v0, "$this$useStyledAttributes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$i;->e:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;

    .line 7
    .line 8
    sget v1, Ll2/i;->w5:I

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-virtual {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->z(I)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$i;->e:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;

    .line 19
    .line 20
    sget v1, Ll2/i;->q5:I

    .line 21
    .line 22
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    invoke-virtual {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->u(I)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$i;->e:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;

    .line 30
    .line 31
    sget v1, Ll2/i;->v5:I

    .line 32
    .line 33
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    invoke-virtual {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->y(I)V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$i;->e:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;

    .line 41
    .line 42
    sget v1, Ll2/i;->r5:I

    .line 43
    .line 44
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    invoke-virtual {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->D(Z)V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$i;->e:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;

    .line 52
    .line 53
    sget v1, Ll2/i;->t5:I

    .line 54
    .line 55
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    invoke-static {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->f(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;Z)V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$i;->e:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;

    .line 63
    .line 64
    sget v1, Ll2/i;->y5:I

    .line 65
    .line 66
    const v3, 0x3f4ccccd    # 0.8f

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1, v1, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    invoke-virtual {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->B(F)V

    .line 74
    .line 75
    .line 76
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$i;->e:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;

    .line 77
    .line 78
    sget v1, Ll2/i;->z5:I

    .line 79
    .line 80
    const/high16 v3, -0x1000000

    .line 81
    .line 82
    invoke-virtual {p1, v1, v3}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    invoke-virtual {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->C(I)V

    .line 87
    .line 88
    .line 89
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$i;->e:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;

    .line 90
    .line 91
    sget v1, Ll2/i;->A5:I

    .line 92
    .line 93
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    invoke-virtual {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->E(I)V

    .line 98
    .line 99
    .line 100
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$i;->e:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;

    .line 101
    .line 102
    sget v1, Ll2/i;->u5:I

    .line 103
    .line 104
    const v3, 0x3e4ccccd    # 0.2f

    .line 105
    .line 106
    .line 107
    invoke-virtual {p1, v1, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 108
    .line 109
    .line 110
    move-result v1

    .line 111
    invoke-virtual {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->x(F)V

    .line 112
    .line 113
    .line 114
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$i;->e:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;

    .line 115
    .line 116
    sget v1, Ll2/i;->s5:I

    .line 117
    .line 118
    const/4 v3, 0x1

    .line 119
    invoke-virtual {p1, v1, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 120
    .line 121
    .line 122
    move-result v1

    .line 123
    invoke-virtual {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->v(Z)V

    .line 124
    .line 125
    .line 126
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$i;->e:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;

    .line 127
    .line 128
    sget v1, Ll2/i;->x5:I

    .line 129
    .line 130
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 131
    .line 132
    .line 133
    move-result v1

    .line 134
    invoke-virtual {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->A(I)V

    .line 135
    .line 136
    .line 137
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$i;->e:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;

    .line 138
    .line 139
    sget v1, Ll2/i;->o5:I

    .line 140
    .line 141
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    invoke-virtual {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->s(Z)V

    .line 146
    .line 147
    .line 148
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$i;->e:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;

    .line 149
    .line 150
    sget v1, Ll2/i;->n5:I

    .line 151
    .line 152
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 153
    .line 154
    .line 155
    move-result v1

    .line 156
    invoke-virtual {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->r(I)V

    .line 157
    .line 158
    .line 159
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$i;->e:Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;

    .line 160
    .line 161
    sget v1, Ll2/i;->p5:I

    .line 162
    .line 163
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 164
    .line 165
    .line 166
    move-result p1

    .line 167
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;->t(I)V

    .line 168
    .line 169
    .line 170
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroid/content/res/TypedArray;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$i;->a(Landroid/content/res/TypedArray;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
