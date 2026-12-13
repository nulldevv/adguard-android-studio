.class public final Ln5/a;
.super Ljava/lang/Object;
.source "ChartViewScrollEventsInterceptor.kt"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0016\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0004\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0017\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016R\u001a\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0018R\u001a\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u0018R$\u0010 \u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001a\u0010\u001b\u001a\u0004\u0008\u001c\u0010\u001d\"\u0004\u0008\u001e\u0010\u001fR\"\u0010\'\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008!\u0010\"\u001a\u0004\u0008#\u0010$\"\u0004\u0008%\u0010&\u00a8\u0006("
    }
    d2 = {
        "Ln5/a;",
        "Landroid/view/View$OnTouchListener;",
        "Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;",
        "chartView",
        "Lkotlin/Function0;",
        "",
        "parentScrollY",
        "",
        "parentX",
        "<init>",
        "(Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;Lt7/a;Lt7/a;)V",
        "Landroid/view/View;",
        "v",
        "Landroid/view/MotionEvent;",
        "event",
        "",
        "onTouch",
        "(Landroid/view/View;Landroid/view/MotionEvent;)Z",
        "Le7/E;",
        "a",
        "(Landroid/view/MotionEvent;)V",
        "e",
        "Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;",
        "i",
        "Lt7/a;",
        "j",
        "k",
        "Ljava/lang/Integer;",
        "getLastDetectedAction",
        "()Ljava/lang/Integer;",
        "setLastDetectedAction",
        "(Ljava/lang/Integer;)V",
        "lastDetectedAction",
        "l",
        "Z",
        "getChartViewInterceptionInProgress",
        "()Z",
        "setChartViewInterceptionInProgress",
        "(Z)V",
        "chartViewInterceptionInProgress",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final e:Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;

.field public final i:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final j:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field public k:Ljava/lang/Integer;

.field public l:Z


# direct methods
.method public constructor <init>(Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;Lt7/a;Lt7/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;",
            "Lt7/a<",
            "Ljava/lang/Integer;",
            ">;",
            "Lt7/a<",
            "Ljava/lang/Float;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "chartView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "parentScrollY"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "parentX"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Ln5/a;->e:Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;

    .line 20
    .line 21
    iput-object p2, p0, Ln5/a;->i:Lt7/a;

    .line 22
    .line 23
    iput-object p3, p0, Ln5/a;->j:Lt7/a;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final a(Landroid/view/MotionEvent;)V
    .locals 8

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getDownTime()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getEventTime()J

    .line 6
    .line 7
    .line 8
    move-result-wide v2

    .line 9
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 10
    .line 11
    .line 12
    move-result v4

    .line 13
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 14
    .line 15
    .line 16
    move-result v5

    .line 17
    iget-object v6, p0, Ln5/a;->e:Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;

    .line 18
    .line 19
    invoke-virtual {v6}, Landroid/view/View;->getX()F

    .line 20
    .line 21
    .line 22
    move-result v6

    .line 23
    iget-object v7, p0, Ln5/a;->j:Lt7/a;

    .line 24
    .line 25
    invoke-interface {v7}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v7

    .line 29
    check-cast v7, Ljava/lang/Number;

    .line 30
    .line 31
    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    .line 32
    .line 33
    .line 34
    move-result v7

    .line 35
    sub-float/2addr v6, v7

    .line 36
    sub-float/2addr v5, v6

    .line 37
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 38
    .line 39
    .line 40
    move-result v6

    .line 41
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getMetaState()I

    .line 42
    .line 43
    .line 44
    move-result v7

    .line 45
    invoke-static/range {v0 .. v7}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iget-object v0, p0, Ln5/a;->e:Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;

    .line 50
    .line 51
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1}, Landroid/view/MotionEvent;->recycle()V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 5
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ClickableViewAccessibility"
        }
    .end annotation

    .line 1
    const-string v0, "v"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "event"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Ln5/a;->e:Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/view/View;->getY()F

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    iget-object v0, p0, Ln5/a;->i:Lt7/a;

    .line 18
    .line 19
    invoke-interface {v0}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Ljava/lang/Number;

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    sub-float/2addr p1, v0

    .line 30
    iget-object v0, p0, Ln5/a;->e:Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;

    .line 31
    .line 32
    invoke-virtual {v0}, Landroid/view/View;->getY()F

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    iget-object v1, p0, Ln5/a;->e:Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;

    .line 37
    .line 38
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    int-to-float v1, v1

    .line 43
    add-float/2addr v0, v1

    .line 44
    iget-object v1, p0, Ln5/a;->i:Lt7/a;

    .line 45
    .line 46
    invoke-interface {v1}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    check-cast v1, Ljava/lang/Number;

    .line 51
    .line 52
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    sub-float/2addr v0, v1

    .line 57
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    cmpg-float p1, p1, v1

    .line 62
    .line 63
    const/4 v2, 0x0

    .line 64
    const/4 v3, 0x1

    .line 65
    if-gtz p1, :cond_0

    .line 66
    .line 67
    cmpg-float p1, v1, v0

    .line 68
    .line 69
    if-gtz p1, :cond_0

    .line 70
    .line 71
    move p1, v3

    .line 72
    goto :goto_0

    .line 73
    :cond_0
    move p1, v2

    .line 74
    :goto_0
    iget-object v0, p0, Ln5/a;->k:Ljava/lang/Integer;

    .line 75
    .line 76
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    iput-object v1, p0, Ln5/a;->k:Ljava/lang/Integer;

    .line 85
    .line 86
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    if-nez v1, :cond_1

    .line 91
    .line 92
    if-nez p1, :cond_3

    .line 93
    .line 94
    :cond_1
    iget-object v1, p0, Ln5/a;->k:Ljava/lang/Integer;

    .line 95
    .line 96
    const/4 v4, 0x2

    .line 97
    if-nez v1, :cond_2

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_2
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    if-ne v1, v4, :cond_4

    .line 105
    .line 106
    if-eqz p1, :cond_4

    .line 107
    .line 108
    if-nez v0, :cond_4

    .line 109
    .line 110
    :cond_3
    iput-boolean v3, p0, Ln5/a;->l:Z

    .line 111
    .line 112
    invoke-virtual {p0, p2}, Ln5/a;->a(Landroid/view/MotionEvent;)V

    .line 113
    .line 114
    .line 115
    return v3

    .line 116
    :cond_4
    :goto_1
    iget-object p1, p0, Ln5/a;->k:Ljava/lang/Integer;

    .line 117
    .line 118
    if-nez p1, :cond_5

    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_5
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 122
    .line 123
    .line 124
    move-result p1

    .line 125
    if-ne p1, v4, :cond_6

    .line 126
    .line 127
    iget-boolean p1, p0, Ln5/a;->l:Z

    .line 128
    .line 129
    if-eqz p1, :cond_6

    .line 130
    .line 131
    invoke-virtual {p0, p2}, Ln5/a;->a(Landroid/view/MotionEvent;)V

    .line 132
    .line 133
    .line 134
    return v3

    .line 135
    :cond_6
    :goto_2
    iget-object p1, p0, Ln5/a;->k:Ljava/lang/Integer;

    .line 136
    .line 137
    if-nez p1, :cond_7

    .line 138
    .line 139
    goto :goto_3

    .line 140
    :cond_7
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 141
    .line 142
    .line 143
    move-result p1

    .line 144
    if-eq p1, v3, :cond_9

    .line 145
    .line 146
    :goto_3
    iget-object p1, p0, Ln5/a;->k:Ljava/lang/Integer;

    .line 147
    .line 148
    if-nez p1, :cond_8

    .line 149
    .line 150
    goto :goto_4

    .line 151
    :cond_8
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 152
    .line 153
    .line 154
    move-result p1

    .line 155
    const/4 v0, 0x3

    .line 156
    if-ne p1, v0, :cond_a

    .line 157
    .line 158
    :cond_9
    const/4 p1, 0x0

    .line 159
    iput-object p1, p0, Ln5/a;->k:Ljava/lang/Integer;

    .line 160
    .line 161
    iget-boolean p1, p0, Ln5/a;->l:Z

    .line 162
    .line 163
    if-eqz p1, :cond_a

    .line 164
    .line 165
    invoke-virtual {p0, p2}, Ln5/a;->a(Landroid/view/MotionEvent;)V

    .line 166
    .line 167
    .line 168
    iput-boolean v2, p0, Ln5/a;->l:Z

    .line 169
    .line 170
    return v3

    .line 171
    :cond_a
    :goto_4
    iput-boolean v2, p0, Ln5/a;->l:Z

    .line 172
    .line 173
    return v2
.end method
