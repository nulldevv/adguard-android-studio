.class public Lcom/airbnb/lottie/D$a;
.super Ljava/lang/Object;
.source "LottieDrawable.java"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/airbnb/lottie/D;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/airbnb/lottie/D;


# direct methods
.method public constructor <init>(Lcom/airbnb/lottie/D;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/airbnb/lottie/D$a;->a:Lcom/airbnb/lottie/D;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/airbnb/lottie/D$a;->a:Lcom/airbnb/lottie/D;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/airbnb/lottie/D;->n(Lcom/airbnb/lottie/D;)LU5/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/airbnb/lottie/D$a;->a:Lcom/airbnb/lottie/D;

    .line 10
    .line 11
    invoke-static {p1}, Lcom/airbnb/lottie/D;->n(Lcom/airbnb/lottie/D;)LU5/c;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-object v0, p0, Lcom/airbnb/lottie/D$a;->a:Lcom/airbnb/lottie/D;

    .line 16
    .line 17
    invoke-static {v0}, Lcom/airbnb/lottie/D;->o(Lcom/airbnb/lottie/D;)LY5/e;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, LY5/e;->h()F

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    invoke-virtual {p1, v0}, LU5/c;->L(F)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method
