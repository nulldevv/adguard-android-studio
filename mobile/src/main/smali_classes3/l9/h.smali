.class public Ll9/h;
.super Ll9/m;
.source "Element.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ll9/h$b;
    }
.end annotation


# static fields
.field public static final n:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ll9/m;",
            ">;"
        }
    .end annotation
.end field

.field public static final o:Ljava/util/regex/Pattern;

.field public static final p:Ljava/lang/String;


# instance fields
.field public j:Lorg/jsoup/parser/h;

.field public k:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Ljava/util/List<",
            "Ll9/h;",
            ">;>;"
        }
    .end annotation
.end field

.field public l:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ll9/m;",
            ">;"
        }
    .end annotation
.end field

.field public m:Ll9/b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Ll9/h;->n:Ljava/util/List;

    .line 6
    .line 7
    const-string v0, "\\s+"

    .line 8
    .line 9
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Ll9/h;->o:Ljava/util/regex/Pattern;

    .line 14
    .line 15
    const-string v0, "baseUri"

    .line 16
    .line 17
    invoke-static {v0}, Ll9/b;->y(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Ll9/h;->p:Ljava/lang/String;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Lorg/jsoup/parser/h;Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x0

    .line 7
    invoke-direct {p0, p1, p2, v0}, Ll9/h;-><init>(Lorg/jsoup/parser/h;Ljava/lang/String;Ll9/b;)V

    return-void
.end method

.method public constructor <init>(Lorg/jsoup/parser/h;Ljava/lang/String;Ll9/b;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ll9/m;-><init>()V

    .line 2
    invoke-static {p1}, Lj9/d;->j(Ljava/lang/Object;)V

    .line 3
    sget-object v0, Ll9/h;->n:Ljava/util/List;

    iput-object v0, p0, Ll9/h;->l:Ljava/util/List;

    .line 4
    iput-object p3, p0, Ll9/h;->m:Ll9/b;

    .line 5
    iput-object p1, p0, Ll9/h;->j:Lorg/jsoup/parser/h;

    if-eqz p2, :cond_0

    .line 6
    invoke-virtual {p0, p2}, Ll9/m;->L(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public static A0(Ll9/m;)Z
    .locals 4

    .line 1
    instance-of v0, p0, Ll9/h;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    check-cast p0, Ll9/h;

    .line 7
    .line 8
    move v0, v1

    .line 9
    :cond_0
    iget-object v2, p0, Ll9/h;->j:Lorg/jsoup/parser/h;

    .line 10
    .line 11
    invoke-virtual {v2}, Lorg/jsoup/parser/h;->k()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    const/4 v3, 0x1

    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    return v3

    .line 19
    :cond_1
    invoke-virtual {p0}, Ll9/h;->y0()Ll9/h;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    add-int/2addr v0, v3

    .line 24
    const/4 v2, 0x6

    .line 25
    if-ge v0, v2, :cond_2

    .line 26
    .line 27
    if-nez p0, :cond_0

    .line 28
    .line 29
    :cond_2
    return v1
.end method

.method public static D0(Ll9/h;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    :goto_0
    if-eqz p0, :cond_1

    .line 2
    .line 3
    invoke-virtual {p0}, Ll9/h;->q()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Ll9/h;->m:Ll9/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ll9/b;->r(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object p0, p0, Ll9/h;->m:Ll9/b;

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Ll9/b;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_0
    invoke-virtual {p0}, Ll9/h;->y0()Ll9/h;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const-string p0, ""

    .line 30
    .line 31
    return-object p0
.end method

.method public static synthetic R(Ljava/lang/StringBuilder;Ll9/p;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Ll9/h;->V(Ljava/lang/StringBuilder;Ll9/p;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic S(Ll9/h;)Lorg/jsoup/parser/h;
    .locals 0

    .line 1
    iget-object p0, p0, Ll9/h;->j:Lorg/jsoup/parser/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public static V(Ljava/lang/StringBuilder;Ll9/p;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Ll9/p;->V()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p1, Ll9/m;->e:Ll9/m;

    .line 6
    .line 7
    invoke-static {v1}, Ll9/h;->A0(Ll9/m;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_1

    .line 12
    .line 13
    instance-of p1, p1, Ll9/c;

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-static {p0}, Ll9/p;->Y(Ljava/lang/StringBuilder;)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    invoke-static {p0, v0, p1}, Lk9/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Z)V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    :goto_1
    return-void
.end method

.method public static W(Ll9/h;Ljava/lang/StringBuilder;)V
    .locals 1

    .line 1
    iget-object p0, p0, Ll9/h;->j:Lorg/jsoup/parser/h;

    .line 2
    .line 3
    invoke-virtual {p0}, Lorg/jsoup/parser/h;->c()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "br"

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    invoke-static {p1}, Ll9/p;->Y(Ljava/lang/StringBuilder;)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-nez p0, :cond_0

    .line 20
    .line 21
    const-string p0, " "

    .line 22
    .line 23
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public static r0(Ll9/h;Ljava/util/List;)I
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ll9/h;",
            ">(",
            "Ll9/h;",
            "Ljava/util/List<",
            "TE;>;)I"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    move v2, v1

    .line 7
    :goto_0
    if-ge v2, v0, :cond_1

    .line 8
    .line 9
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    if-ne v3, p0, :cond_0

    .line 14
    .line 15
    return v2

    .line 16
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    return v1
.end method


# virtual methods
.method public bridge synthetic B()Ll9/m;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ll9/h;->y0()Ll9/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public B0()Ll9/h;
    .locals 3

    .line 1
    iget-object v0, p0, Ll9/m;->e:Ll9/m;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return-object v1

    .line 7
    :cond_0
    invoke-virtual {p0}, Ll9/h;->y0()Ll9/h;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Ll9/h;->b0()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {p0, v0}, Ll9/h;->r0(Ll9/h;Ljava/util/List;)I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-lez v2, :cond_1

    .line 20
    .line 21
    add-int/lit8 v2, v2, -0x1

    .line 22
    .line 23
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Ll9/h;

    .line 28
    .line 29
    return-object v0

    .line 30
    :cond_1
    return-object v1
.end method

.method public C0()Ll9/h;
    .locals 1

    .line 1
    invoke-super {p0}, Ll9/m;->K()Ll9/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ll9/h;

    .line 6
    .line 7
    return-object v0
.end method

.method public E0(Ljava/lang/String;)Lm9/c;
    .locals 0

    .line 1
    invoke-static {p1, p0}, Lm9/i;->a(Ljava/lang/String;Ll9/h;)Lm9/c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public F0(Ljava/lang/String;)Ll9/h;
    .locals 0

    .line 1
    invoke-static {p1, p0}, Lm9/i;->c(Ljava/lang/String;Ll9/h;)Ll9/h;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public G0()Lm9/c;
    .locals 3

    .line 1
    iget-object v0, p0, Ll9/m;->e:Ll9/m;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lm9/c;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v0, v1}, Lm9/c;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    invoke-virtual {p0}, Ll9/h;->y0()Ll9/h;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Ll9/h;->b0()Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v1, Lm9/c;

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    add-int/lit8 v2, v2, -0x1

    .line 27
    .line 28
    invoke-direct {v1, v2}, Lm9/c;-><init>(I)V

    .line 29
    .line 30
    .line 31
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_2

    .line 40
    .line 41
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    check-cast v2, Ll9/h;

    .line 46
    .line 47
    if-eq v2, p0, :cond_1

    .line 48
    .line 49
    invoke-virtual {v1, v2}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    return-object v1
.end method

.method public H0()Lorg/jsoup/parser/h;
    .locals 1

    .line 1
    iget-object v0, p0, Ll9/h;->j:Lorg/jsoup/parser/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public I0()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ll9/h;->j:Lorg/jsoup/parser/h;

    .line 2
    .line 3
    invoke-virtual {v0}, Lorg/jsoup/parser/h;->c()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public J0()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {}, Lk9/c;->b()Ljava/lang/StringBuilder;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ll9/h$a;

    .line 6
    .line 7
    invoke-direct {v1, p0, v0}, Ll9/h$a;-><init>(Ll9/h;Ljava/lang/StringBuilder;)V

    .line 8
    .line 9
    .line 10
    invoke-static {v1, p0}, Lm9/f;->b(Lm9/g;Ll9/m;)V

    .line 11
    .line 12
    .line 13
    invoke-static {v0}, Lk9/c;->n(Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    return-object v0
.end method

.method public bridge synthetic K()Ll9/m;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ll9/h;->C0()Ll9/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public K0()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ll9/p;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Ll9/h;->l:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Ll9/m;

    .line 23
    .line 24
    instance-of v3, v2, Ll9/p;

    .line 25
    .line 26
    if-eqz v3, :cond_0

    .line 27
    .line 28
    check-cast v2, Ll9/p;

    .line 29
    .line 30
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    return-object v0
.end method

.method public T(Ll9/m;)Ll9/h;
    .locals 1

    .line 1
    invoke-static {p1}, Lj9/d;->j(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Ll9/m;->H(Ll9/m;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Ll9/h;->o()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Ll9/h;->l:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Ll9/h;->l:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    add-int/lit8 v0, v0, -0x1

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Ll9/m;->O(I)V

    .line 24
    .line 25
    .line 26
    return-object p0
.end method

.method public U(Ljava/lang/String;)Ll9/h;
    .locals 2

    .line 1
    new-instance v0, Ll9/h;

    .line 2
    .line 3
    invoke-static {p0}, Ll9/n;->b(Ll9/m;)Lorg/jsoup/parser/g;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Lorg/jsoup/parser/g;->e()Lorg/jsoup/parser/f;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {p1, v1}, Lorg/jsoup/parser/h;->o(Ljava/lang/String;Lorg/jsoup/parser/f;)Lorg/jsoup/parser/h;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0}, Ll9/h;->f()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-direct {v0, p1, v1}, Ll9/h;-><init>(Lorg/jsoup/parser/h;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, v0}, Ll9/h;->T(Ll9/m;)Ll9/h;

    .line 23
    .line 24
    .line 25
    return-object v0
.end method

.method public Y(Ljava/lang/String;Ljava/lang/String;)Ll9/h;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Ll9/m;->d(Ljava/lang/String;Ljava/lang/String;)Ll9/m;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public Z(Ll9/m;)Ll9/h;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Ll9/m;->g(Ll9/m;)Ll9/m;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ll9/h;

    .line 6
    .line 7
    return-object p1
.end method

.method public a0(I)Ll9/h;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ll9/h;->b0()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Ll9/h;

    .line 10
    .line 11
    return-object p1
.end method

.method public final b0()Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ll9/h;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ll9/h;->k:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/util/List;

    .line 10
    .line 11
    if-nez v0, :cond_3

    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Ll9/h;->l:Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    new-instance v1, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 22
    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    :goto_0
    if-ge v2, v0, :cond_2

    .line 26
    .line 27
    iget-object v3, p0, Ll9/h;->l:Ljava/util/List;

    .line 28
    .line 29
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    check-cast v3, Ll9/m;

    .line 34
    .line 35
    instance-of v4, v3, Ll9/h;

    .line 36
    .line 37
    if-eqz v4, :cond_1

    .line 38
    .line 39
    check-cast v3, Ll9/h;

    .line 40
    .line 41
    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 48
    .line 49
    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    iput-object v0, p0, Ll9/h;->k:Ljava/lang/ref/WeakReference;

    .line 53
    .line 54
    move-object v0, v1

    .line 55
    :cond_3
    return-object v0
.end method

.method public c0()Lm9/c;
    .locals 2

    .line 1
    new-instance v0, Lm9/c;

    .line 2
    .line 3
    invoke-virtual {p0}, Ll9/h;->b0()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Lm9/c;-><init>(Ljava/util/List;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ll9/h;->d0()Ll9/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public d0()Ll9/h;
    .locals 1

    .line 1
    invoke-super {p0}, Ll9/m;->k()Ll9/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ll9/h;

    .line 6
    .line 7
    return-object v0
.end method

.method public e()Ll9/b;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ll9/h;->q()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ll9/b;

    .line 8
    .line 9
    invoke-direct {v0}, Ll9/b;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Ll9/h;->m:Ll9/b;

    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Ll9/h;->m:Ll9/b;

    .line 15
    .line 16
    return-object v0
.end method

.method public e0()Ljava/lang/String;
    .locals 4

    .line 1
    invoke-static {}, Lk9/c;->b()Ljava/lang/StringBuilder;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Ll9/h;->l:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_4

    .line 16
    .line 17
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Ll9/m;

    .line 22
    .line 23
    instance-of v3, v2, Ll9/e;

    .line 24
    .line 25
    if-eqz v3, :cond_1

    .line 26
    .line 27
    check-cast v2, Ll9/e;

    .line 28
    .line 29
    invoke-virtual {v2}, Ll9/e;->V()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    instance-of v3, v2, Ll9/d;

    .line 38
    .line 39
    if-eqz v3, :cond_2

    .line 40
    .line 41
    check-cast v2, Ll9/d;

    .line 42
    .line 43
    invoke-virtual {v2}, Ll9/d;->W()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    instance-of v3, v2, Ll9/h;

    .line 52
    .line 53
    if-eqz v3, :cond_3

    .line 54
    .line 55
    check-cast v2, Ll9/h;

    .line 56
    .line 57
    invoke-virtual {v2}, Ll9/h;->e0()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_3
    instance-of v3, v2, Ll9/c;

    .line 66
    .line 67
    if-eqz v3, :cond_0

    .line 68
    .line 69
    check-cast v2, Ll9/c;

    .line 70
    .line 71
    invoke-virtual {v2}, Ll9/p;->V()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_4
    invoke-static {v0}, Lk9/c;->n(Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    return-object v0
.end method

.method public f()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Ll9/h;->p:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {p0, v0}, Ll9/h;->D0(Ll9/h;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public g0(Ll9/m;)Ll9/h;
    .locals 2

    .line 1
    invoke-super {p0, p1}, Ll9/m;->l(Ll9/m;)Ll9/m;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ll9/h;

    .line 6
    .line 7
    iget-object v0, p0, Ll9/h;->m:Ll9/b;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Ll9/b;->k()Ll9/b;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    iput-object v0, p1, Ll9/h;->m:Ll9/b;

    .line 18
    .line 19
    new-instance v0, Ll9/h$b;

    .line 20
    .line 21
    iget-object v1, p0, Ll9/h;->l:Ljava/util/List;

    .line 22
    .line 23
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    invoke-direct {v0, p1, v1}, Ll9/h$b;-><init>(Ll9/h;I)V

    .line 28
    .line 29
    .line 30
    iput-object v0, p1, Ll9/h;->l:Ljava/util/List;

    .line 31
    .line 32
    iget-object v1, p0, Ll9/h;->l:Ljava/util/List;

    .line 33
    .line 34
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, Ll9/h;->f()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {p1, v0}, Ll9/m;->L(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    return-object p1
.end method

.method public h0()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Ll9/h;->y0()Ll9/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    return v0

    .line 9
    :cond_0
    invoke-virtual {p0}, Ll9/h;->y0()Ll9/h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Ll9/h;->b0()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {p0, v0}, Ll9/h;->r0(Ll9/h;Ljava/util/List;)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    return v0
.end method

.method public i()I
    .locals 1

    .line 1
    iget-object v0, p0, Ll9/h;->l:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public i0()Ll9/h;
    .locals 1

    .line 1
    iget-object v0, p0, Ll9/h;->l:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public j0()Lm9/c;
    .locals 1

    .line 1
    new-instance v0, Lm9/d$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lm9/d$a;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {v0, p0}, Lm9/a;->a(Lm9/d;Ll9/h;)Lm9/c;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public bridge synthetic k()Ll9/m;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ll9/h;->d0()Ll9/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public k0(Ljava/lang/String;Ljava/lang/String;)Lm9/c;
    .locals 1

    .line 1
    new-instance v0, Lm9/d$e;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lm9/d$e;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0, p0}, Lm9/a;->a(Lm9/d;Ll9/h;)Lm9/c;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public bridge synthetic l(Ll9/m;)Ll9/m;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ll9/h;->g0(Ll9/m;)Ll9/h;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public l0(Ljava/lang/String;)Lm9/c;
    .locals 1

    .line 1
    invoke-static {p1}, Lj9/d;->h(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lk9/b;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    new-instance v0, Lm9/d$J;

    .line 9
    .line 10
    invoke-direct {v0, p1}, Lm9/d$J;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-static {v0, p0}, Lm9/a;->a(Lm9/d;Ll9/h;)Lm9/c;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public m(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Ll9/h;->e()Ll9/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Ll9/h;->p:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1, p1}, Ll9/b;->B(Ljava/lang/String;Ljava/lang/String;)Ll9/b;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public m0(Ljava/lang/String;)Z
    .locals 13

    .line 1
    invoke-virtual {p0}, Ll9/h;->q()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    iget-object v0, p0, Ll9/h;->m:Ll9/b;

    .line 10
    .line 11
    const-string v2, "class"

    .line 12
    .line 13
    invoke-virtual {v0, v2}, Ll9/b;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 22
    .line 23
    .line 24
    move-result v9

    .line 25
    if-eqz v2, :cond_7

    .line 26
    .line 27
    if-ge v2, v9, :cond_1

    .line 28
    .line 29
    goto :goto_2

    .line 30
    :cond_1
    if-ne v2, v9, :cond_2

    .line 31
    .line 32
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    return p1

    .line 37
    :cond_2
    move v3, v1

    .line 38
    move v10, v3

    .line 39
    move v11, v10

    .line 40
    :goto_0
    if-ge v11, v2, :cond_6

    .line 41
    .line 42
    invoke-virtual {v0, v11}, Ljava/lang/String;->charAt(I)C

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    invoke-static {v4}, Ljava/lang/Character;->isWhitespace(C)Z

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    const/4 v12, 0x1

    .line 51
    if-eqz v4, :cond_4

    .line 52
    .line 53
    if-eqz v3, :cond_5

    .line 54
    .line 55
    sub-int v3, v11, v10

    .line 56
    .line 57
    if-ne v3, v9, :cond_3

    .line 58
    .line 59
    const/4 v4, 0x1

    .line 60
    const/4 v7, 0x0

    .line 61
    move-object v3, v0

    .line 62
    move v5, v10

    .line 63
    move-object v6, p1

    .line 64
    move v8, v9

    .line 65
    invoke-virtual/range {v3 .. v8}, Ljava/lang/String;->regionMatches(ZILjava/lang/String;II)Z

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    if-eqz v3, :cond_3

    .line 70
    .line 71
    return v12

    .line 72
    :cond_3
    move v3, v1

    .line 73
    goto :goto_1

    .line 74
    :cond_4
    if-nez v3, :cond_5

    .line 75
    .line 76
    move v10, v11

    .line 77
    move v3, v12

    .line 78
    :cond_5
    :goto_1
    add-int/lit8 v11, v11, 0x1

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_6
    if-eqz v3, :cond_7

    .line 82
    .line 83
    sub-int/2addr v2, v10

    .line 84
    if-ne v2, v9, :cond_7

    .line 85
    .line 86
    const/4 v4, 0x1

    .line 87
    const/4 v7, 0x0

    .line 88
    move-object v3, v0

    .line 89
    move v5, v10

    .line 90
    move-object v6, p1

    .line 91
    move v8, v9

    .line 92
    invoke-virtual/range {v3 .. v8}, Ljava/lang/String;->regionMatches(ZILjava/lang/String;II)Z

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    return p1

    .line 97
    :cond_7
    :goto_2
    return v1
.end method

.method public bridge synthetic n()Ll9/m;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ll9/h;->i0()Ll9/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public n0(Ljava/lang/Appendable;)Ljava/lang/Appendable;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Ljava/lang/Appendable;",
            ">(TT;)TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ll9/h;->l:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    if-ge v1, v0, :cond_0

    .line 9
    .line 10
    iget-object v2, p0, Ll9/h;->l:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    check-cast v2, Ll9/m;

    .line 17
    .line 18
    invoke-virtual {v2, p1}, Ll9/m;->x(Ljava/lang/Appendable;)V

    .line 19
    .line 20
    .line 21
    add-int/lit8 v1, v1, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-object p1
.end method

.method public o()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ll9/m;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ll9/h;->l:Ljava/util/List;

    .line 2
    .line 3
    sget-object v1, Ll9/h;->n:Ljava/util/List;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    new-instance v0, Ll9/h$b;

    .line 8
    .line 9
    const/4 v1, 0x4

    .line 10
    invoke-direct {v0, p0, v1}, Ll9/h$b;-><init>(Ll9/h;I)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Ll9/h;->l:Ljava/util/List;

    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Ll9/h;->l:Ljava/util/List;

    .line 16
    .line 17
    return-object v0
.end method

.method public o0()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {}, Lk9/c;->b()Ljava/lang/StringBuilder;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, Ll9/h;->n0(Ljava/lang/Appendable;)Ljava/lang/Appendable;

    .line 6
    .line 7
    .line 8
    invoke-static {v0}, Lk9/c;->n(Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {p0}, Ll9/n;->a(Ll9/m;)Ll9/f$a;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, Ll9/f$a;->j()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    :cond_0
    return-object v0
.end method

.method public q()Z
    .locals 1

    .line 1
    iget-object v0, p0, Ll9/h;->m:Ll9/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public q0()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Ll9/h;->q()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Ll9/h;->m:Ll9/b;

    .line 8
    .line 9
    const-string v1, "id"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ll9/b;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const-string v0, ""

    .line 17
    .line 18
    :goto_0
    return-object v0
.end method

.method public s0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Ll9/h;->j:Lorg/jsoup/parser/h;

    .line 2
    .line 3
    invoke-virtual {v0}, Lorg/jsoup/parser/h;->d()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final t0(Ll9/f$a;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Ll9/h;->j:Lorg/jsoup/parser/h;

    .line 2
    .line 3
    invoke-virtual {v0}, Lorg/jsoup/parser/h;->b()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_2

    .line 8
    .line 9
    invoke-virtual {p0}, Ll9/h;->y0()Ll9/h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Ll9/h;->y0()Ll9/h;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Ll9/h;->H0()Lorg/jsoup/parser/h;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Lorg/jsoup/parser/h;->b()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_2

    .line 28
    .line 29
    :cond_0
    invoke-virtual {p1}, Ll9/f$a;->h()Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 p1, 0x0

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    :goto_0
    const/4 p1, 0x1

    .line 39
    :goto_1
    return p1
.end method

.method public u()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ll9/h;->j:Lorg/jsoup/parser/h;

    .line 2
    .line 3
    invoke-virtual {v0}, Lorg/jsoup/parser/h;->c()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final u0(Ll9/f$a;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Ll9/h;->H0()Lorg/jsoup/parser/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lorg/jsoup/parser/h;->g()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Ll9/h;->H0()Lorg/jsoup/parser/h;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lorg/jsoup/parser/h;->e()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Ll9/h;->y0()Ll9/h;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Ll9/h;->s0()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    invoke-virtual {p0}, Ll9/m;->D()Ll9/m;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    invoke-virtual {p1}, Ll9/f$a;->h()Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-nez p1, :cond_0

    .line 42
    .line 43
    const/4 p1, 0x1

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    const/4 p1, 0x0

    .line 46
    :goto_0
    return p1
.end method

.method public v()V
    .locals 1

    .line 1
    invoke-super {p0}, Ll9/m;->v()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Ll9/h;->k:Ljava/lang/ref/WeakReference;

    .line 6
    .line 7
    return-void
.end method

.method public v0()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ll9/h;->j:Lorg/jsoup/parser/h;

    .line 2
    .line 3
    invoke-virtual {v0}, Lorg/jsoup/parser/h;->j()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public w0()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {}, Lk9/c;->b()Ljava/lang/StringBuilder;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, Ll9/h;->x0(Ljava/lang/StringBuilder;)V

    .line 6
    .line 7
    .line 8
    invoke-static {v0}, Lk9/c;->n(Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    return-object v0
.end method

.method public final x0(Ljava/lang/StringBuilder;)V
    .locals 3

    .line 1
    iget-object v0, p0, Ll9/h;->l:Ljava/util/List;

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
    if-eqz v1, :cond_2

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Ll9/m;

    .line 18
    .line 19
    instance-of v2, v1, Ll9/p;

    .line 20
    .line 21
    if-eqz v2, :cond_1

    .line 22
    .line 23
    check-cast v1, Ll9/p;

    .line 24
    .line 25
    invoke-static {p1, v1}, Ll9/h;->V(Ljava/lang/StringBuilder;Ll9/p;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    instance-of v2, v1, Ll9/h;

    .line 30
    .line 31
    if-eqz v2, :cond_0

    .line 32
    .line 33
    check-cast v1, Ll9/h;

    .line 34
    .line 35
    invoke-static {v1, p1}, Ll9/h;->W(Ll9/h;Ljava/lang/StringBuilder;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    return-void
.end method

.method public y(Ljava/lang/Appendable;ILl9/f$a;)V
    .locals 1

    .line 1
    invoke-virtual {p3}, Ll9/f$a;->j()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0, p3}, Ll9/h;->t0(Ll9/f$a;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0, p3}, Ll9/h;->u0(Ll9/f$a;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    instance-of v0, p1, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    move-object v0, p1

    .line 24
    check-cast v0, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-lez v0, :cond_1

    .line 31
    .line 32
    invoke-virtual {p0, p1, p2, p3}, Ll9/m;->s(Ljava/lang/Appendable;ILl9/f$a;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Ll9/m;->s(Ljava/lang/Appendable;ILl9/f$a;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    :goto_0
    const/16 p2, 0x3c

    .line 40
    .line 41
    invoke-interface {p1, p2}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    invoke-virtual {p0}, Ll9/h;->I0()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-interface {p2, v0}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 50
    .line 51
    .line 52
    iget-object p2, p0, Ll9/h;->m:Ll9/b;

    .line 53
    .line 54
    if-eqz p2, :cond_2

    .line 55
    .line 56
    invoke-virtual {p2, p1, p3}, Ll9/b;->u(Ljava/lang/Appendable;Ll9/f$a;)V

    .line 57
    .line 58
    .line 59
    :cond_2
    iget-object p2, p0, Ll9/h;->l:Ljava/util/List;

    .line 60
    .line 61
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 62
    .line 63
    .line 64
    move-result p2

    .line 65
    const/16 v0, 0x3e

    .line 66
    .line 67
    if-eqz p2, :cond_4

    .line 68
    .line 69
    iget-object p2, p0, Ll9/h;->j:Lorg/jsoup/parser/h;

    .line 70
    .line 71
    invoke-virtual {p2}, Lorg/jsoup/parser/h;->i()Z

    .line 72
    .line 73
    .line 74
    move-result p2

    .line 75
    if-eqz p2, :cond_4

    .line 76
    .line 77
    invoke-virtual {p3}, Ll9/f$a;->k()Ll9/f$a$a;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    sget-object p3, Ll9/f$a$a;->html:Ll9/f$a$a;

    .line 82
    .line 83
    if-ne p2, p3, :cond_3

    .line 84
    .line 85
    iget-object p2, p0, Ll9/h;->j:Lorg/jsoup/parser/h;

    .line 86
    .line 87
    invoke-virtual {p2}, Lorg/jsoup/parser/h;->e()Z

    .line 88
    .line 89
    .line 90
    move-result p2

    .line 91
    if-eqz p2, :cond_3

    .line 92
    .line 93
    invoke-interface {p1, v0}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 94
    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_3
    const-string p2, " />"

    .line 98
    .line 99
    invoke-interface {p1, p2}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 100
    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_4
    invoke-interface {p1, v0}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 104
    .line 105
    .line 106
    :goto_1
    return-void
.end method

.method public final y0()Ll9/h;
    .locals 1

    .line 1
    iget-object v0, p0, Ll9/m;->e:Ll9/m;

    .line 2
    .line 3
    check-cast v0, Ll9/h;

    .line 4
    .line 5
    return-object v0
.end method

.method public z(Ljava/lang/Appendable;ILl9/f$a;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ll9/h;->l:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Ll9/h;->j:Lorg/jsoup/parser/h;

    .line 10
    .line 11
    invoke-virtual {v0}, Lorg/jsoup/parser/h;->i()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_3

    .line 16
    .line 17
    :cond_0
    invoke-virtual {p3}, Ll9/f$a;->j()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    iget-object v0, p0, Ll9/h;->l:Ljava/util/List;

    .line 24
    .line 25
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_2

    .line 30
    .line 31
    iget-object v0, p0, Ll9/h;->j:Lorg/jsoup/parser/h;

    .line 32
    .line 33
    invoke-virtual {v0}, Lorg/jsoup/parser/h;->b()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_1

    .line 38
    .line 39
    invoke-virtual {p3}, Ll9/f$a;->h()Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_2

    .line 44
    .line 45
    iget-object v0, p0, Ll9/h;->l:Ljava/util/List;

    .line 46
    .line 47
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    const/4 v1, 0x1

    .line 52
    if-gt v0, v1, :cond_1

    .line 53
    .line 54
    iget-object v0, p0, Ll9/h;->l:Ljava/util/List;

    .line 55
    .line 56
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-ne v0, v1, :cond_2

    .line 61
    .line 62
    iget-object v0, p0, Ll9/h;->l:Ljava/util/List;

    .line 63
    .line 64
    const/4 v1, 0x0

    .line 65
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    instance-of v0, v0, Ll9/p;

    .line 70
    .line 71
    if-nez v0, :cond_2

    .line 72
    .line 73
    :cond_1
    invoke-virtual {p0, p1, p2, p3}, Ll9/m;->s(Ljava/lang/Appendable;ILl9/f$a;)V

    .line 74
    .line 75
    .line 76
    :cond_2
    const-string p2, "</"

    .line 77
    .line 78
    invoke-interface {p1, p2}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-virtual {p0}, Ll9/h;->I0()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    invoke-interface {p1, p2}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    const/16 p2, 0x3e

    .line 91
    .line 92
    invoke-interface {p1, p2}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 93
    .line 94
    .line 95
    :cond_3
    return-void
.end method

.method public z0(Ll9/m;)Ll9/h;
    .locals 1

    .line 1
    invoke-static {p1}, Lj9/d;->j(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    filled-new-array {p1}, [Ll9/m;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, v0, p1}, Ll9/m;->b(I[Ll9/m;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method
