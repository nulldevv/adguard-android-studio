.class public final Lw2/i$a$b$b$b;
.super Ljava/lang/Object;
.source "InputExtensions.kt"

# interfaces
.implements Landroid/text/TextWatcher;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw2/i$a$b$b;->c(LE4/e;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0008*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J1\u0010\r\u001a\u00020\u00042\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ1\u0010\u0010\u001a\u00020\u00042\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u000e\u00a8\u0006\u0011"
    }
    d2 = {
        "w2/i$a$b$b$b",
        "Landroid/text/TextWatcher;",
        "Landroid/text/Editable;",
        "s",
        "Le7/E;",
        "afterTextChanged",
        "(Landroid/text/Editable;)V",
        "",
        "text",
        "",
        "start",
        "count",
        "after",
        "beforeTextChanged",
        "(Ljava/lang/CharSequence;III)V",
        "before",
        "onTextChanged",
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
.field public final synthetic e:Lkotlin/jvm/internal/G;

.field public final synthetic i:Lcom/adguard/mobile/multikit/common/ui/view/ConstructButton;


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/G;Lcom/adguard/mobile/multikit/common/ui/view/ConstructButton;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw2/i$a$b$b$b;->e:Lkotlin/jvm/internal/G;

    .line 2
    .line 3
    iput-object p2, p0, Lw2/i$a$b$b$b;->i:Lcom/adguard/mobile/multikit/common/ui/view/ConstructButton;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public afterTextChanged(Landroid/text/Editable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lw2/i$a$b$b$b;->e:Lkotlin/jvm/internal/G;

    .line 2
    .line 3
    iget-object p1, p1, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p1, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->v()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p1, p0, Lw2/i$a$b$b$b;->i:Lcom/adguard/mobile/multikit/common/ui/view/ConstructButton;

    .line 13
    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    invoke-virtual {p1, v0}, Lcom/adguard/mobile/multikit/common/ui/view/ConstructButton;->setEnabled(Z)V

    .line 18
    .line 19
    .line 20
    :cond_1
    return-void
.end method

.method public beforeTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    .line 1
    return-void
.end method

.method public onTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    .line 1
    return-void
.end method
