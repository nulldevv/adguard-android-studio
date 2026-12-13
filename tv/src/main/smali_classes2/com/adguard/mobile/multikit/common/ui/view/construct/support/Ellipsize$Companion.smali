.class public final Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize$Companion;
.super Lt4/e$a;
.source "Ellipsize.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize$Companion$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lt4/e$a<",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u0002\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize$Companion;",
        "Lt4/e$a;",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;",
        "<init>",
        "()V",
        "Landroid/text/TextUtils$TruncateAt;",
        "toTruncateAt",
        "(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)Landroid/text/TextUtils$TruncateAt;",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 2
    sget-object v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize$Companion$a;->e:Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize$Companion$a;

    invoke-direct {p0, v0}, Lt4/e$a;-><init>(LB6/a;)V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final toTruncateAt(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)Landroid/text/TextUtils$TruncateAt;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize$Companion$b;->a:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    aget p1, v0, p1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    if-eq p1, v0, :cond_4

    .line 16
    .line 17
    const/4 v0, 0x2

    .line 18
    if-eq p1, v0, :cond_3

    .line 19
    .line 20
    const/4 v0, 0x3

    .line 21
    if-eq p1, v0, :cond_2

    .line 22
    .line 23
    const/4 v0, 0x4

    .line 24
    if-eq p1, v0, :cond_1

    .line 25
    .line 26
    const/4 v0, 0x5

    .line 27
    if-ne p1, v0, :cond_0

    .line 28
    .line 29
    sget-object p1, Landroid/text/TextUtils$TruncateAt;->MARQUEE:Landroid/text/TextUtils$TruncateAt;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    new-instance p1, Lm6/l;

    .line 33
    .line 34
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 35
    .line 36
    .line 37
    throw p1

    .line 38
    :cond_1
    sget-object p1, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    sget-object p1, Landroid/text/TextUtils$TruncateAt;->MIDDLE:Landroid/text/TextUtils$TruncateAt;

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_3
    sget-object p1, Landroid/text/TextUtils$TruncateAt;->START:Landroid/text/TextUtils$TruncateAt;

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_4
    const/4 p1, 0x0

    .line 48
    :goto_0
    return-object p1
.end method
