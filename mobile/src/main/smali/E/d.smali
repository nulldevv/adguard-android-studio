.class public final LE/d;
.super Ljava/lang/Object;
.source "FlmFilterCrudDelegate.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\r\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0013\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ#\u0010\u000f\u001a\u00020\u000e2\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00062\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J#\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00062\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\u0006\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J!\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u00140\u00062\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\u0006\u00a2\u0006\u0004\u0008\u0015\u0010\u0013J\u0017\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001aJ\u0013\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\u0004\u0008\u001c\u0010\tJ#\u0010\u001d\u001a\u00020\u000e2\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00062\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u001d\u0010\u0010J!\u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00020\u00140\u00062\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\u0006\u00a2\u0006\u0004\u0008\u001e\u0010\u0013J7\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u000c2\n\u0008\u0002\u0010!\u001a\u0004\u0018\u00010\u00162\n\u0008\u0002\u0010\"\u001a\u0004\u0018\u00010\u0016\u00a2\u0006\u0004\u0008$\u0010%JO\u0010*\u001a\u0004\u0018\u00010#2\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010 \u001a\u00020\u000c2\u0006\u0010\'\u001a\u00020\u00162\n\u0008\u0002\u0010(\u001a\u0004\u0018\u00010\u00162\n\u0008\u0002\u0010)\u001a\u0004\u0018\u00010\u0016\u00a2\u0006\u0004\u0008*\u0010+J\u001b\u0010,\u001a\u00020\u000e2\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\u0006\u00a2\u0006\u0004\u0008,\u0010-JM\u00100\u001a\u0004\u0018\u00010#2\u0006\u0010\u001f\u001a\u00020\u00162\u0008\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010 \u001a\u00020\u000c2\u0008\u0010(\u001a\u0004\u0018\u00010\u00162\u0008\u0010)\u001a\u0004\u0018\u00010\u0016\u00a2\u0006\u0004\u00080\u00101J%\u00103\u001a\u00020\u000c2\u0006\u00102\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u000c\u00a2\u0006\u0004\u00083\u00104J!\u00106\u001a\u0008\u0012\u0004\u0012\u0002050\u00062\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\u0006\u00a2\u0006\u0004\u00086\u0010\u0013J\u001d\u00109\u001a\u00020\u000c2\u0006\u00107\u001a\u00020\n2\u0006\u00108\u001a\u00020\u0016\u00a2\u0006\u0004\u00089\u0010:J7\u0010;\u001a\u0004\u0018\u00010#2\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u000c2\n\u0008\u0002\u0010!\u001a\u0004\u0018\u00010\u00162\n\u0008\u0002\u0010\"\u001a\u0004\u0018\u00010\u0016\u00a2\u0006\u0004\u0008;\u0010%JO\u0010<\u001a\u0004\u0018\u00010#2\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010 \u001a\u00020\u000c2\u0006\u0010\'\u001a\u00020\u00162\n\u0008\u0002\u0010(\u001a\u0004\u0018\u00010\u00162\n\u0008\u0002\u0010)\u001a\u0004\u0018\u00010\u0016\u00a2\u0006\u0004\u0008<\u0010+J\u001b\u0010=\u001a\u00020\u000e2\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\u0006\u00a2\u0006\u0004\u0008=\u0010-JM\u0010>\u001a\u0004\u0018\u00010#2\u0006\u0010\u001f\u001a\u00020\u00162\u0008\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010 \u001a\u00020\u000c2\u0008\u0010(\u001a\u0004\u0018\u00010\u00162\u0008\u0010)\u001a\u0004\u0018\u00010\u0016\u00a2\u0006\u0004\u0008>\u00101J!\u0010?\u001a\u0008\u0012\u0004\u0012\u0002050\u00062\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\u0006\u00a2\u0006\u0004\u0008?\u0010\u0013J\u001d\u0010@\u001a\u00020\u000c2\u0006\u00107\u001a\u00020\n2\u0006\u00108\u001a\u00020\u0016\u00a2\u0006\u0004\u0008@\u0010:R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008,\u0010A\u00a8\u0006B"
    }
    d2 = {
        "LE/d;",
        "",
        "Lf3/d;",
        "adapters",
        "<init>",
        "(Lf3/d;)V",
        "",
        "Lcom/adguard/flm/protobuf/StoredFilterMetadata;",
        "m",
        "()Ljava/util/List;",
        "",
        "ids",
        "",
        "isEnabled",
        "",
        "d",
        "(Ljava/util/List;Z)J",
        "Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;",
        "g",
        "(Ljava/util/List;)Ljava/util/List;",
        "Lcom/adguard/flm/protobuf/RulesCountByFilter;",
        "l",
        "",
        "url",
        "Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;",
        "f",
        "(Ljava/lang/String;)Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;",
        "e",
        "j",
        "c",
        "i",
        "downloadUrl",
        "isTrusted",
        "title",
        "description",
        "Lcom/adguard/flm/protobuf/FullFilterList;",
        "n",
        "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Lcom/adguard/flm/protobuf/FullFilterList;",
        "lastDownloadTime",
        "filterBody",
        "customTitle",
        "customDescription",
        "p",
        "(Ljava/lang/String;JZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/adguard/flm/protobuf/FullFilterList;",
        "a",
        "(Ljava/util/List;)J",
        "Ljava/io/File;",
        "bodyFile",
        "o",
        "(Ljava/lang/String;Ljava/io/File;JZZLjava/lang/String;Ljava/lang/String;)Lcom/adguard/flm/protobuf/FullFilterList;",
        "id",
        "v",
        "(ILjava/lang/String;Z)Z",
        "Lcom/adguard/flm/protobuf/FilterListRulesRaw;",
        "k",
        "filterId",
        "filePath",
        "u",
        "(ILjava/lang/String;)Z",
        "q",
        "s",
        "b",
        "r",
        "h",
        "t",
        "Lf3/d;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Lf3/d;


# direct methods
.method public constructor <init>(Lf3/d;)V
    .locals 1

    .line 1
    const-string v0, "adapters"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LE/d;->a:Lf3/d;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(Ljava/util/List;)J
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)J"
        }
    .end annotation

    .line 1
    const-string v0, "ids"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LE/d;->a:Lf3/d;

    .line 7
    .line 8
    invoke-virtual {v0}, Lf3/d;->i()Lcom/adguard/flm/FlmAdapter;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p1}, Lcom/adguard/flm/FlmAdapter;->deleteCustomFilterLists(Ljava/util/List;)Ljava/lang/Long;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const-wide/16 v0, 0x0

    .line 24
    .line 25
    :goto_0
    return-wide v0
.end method

.method public final b(Ljava/util/List;)J
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)J"
        }
    .end annotation

    .line 1
    const-string v0, "ids"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LE/d;->a:Lf3/d;

    .line 7
    .line 8
    invoke-virtual {v0}, Lf3/d;->f()Lcom/adguard/flm/FlmAdapter;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p1}, Lcom/adguard/flm/FlmAdapter;->deleteCustomFilterLists(Ljava/util/List;)Ljava/lang/Long;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const-wide/16 v0, 0x0

    .line 24
    .line 25
    :goto_0
    return-wide v0
.end method

.method public final c(Ljava/util/List;Z)J
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;Z)J"
        }
    .end annotation

    .line 1
    const-string v0, "ids"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LE/d;->a:Lf3/d;

    .line 7
    .line 8
    invoke-virtual {v0}, Lf3/d;->f()Lcom/adguard/flm/FlmAdapter;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p1, p2}, Lcom/adguard/flm/FlmAdapter;->enableFilterLists(Ljava/util/List;Z)Ljava/lang/Long;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 19
    .line 20
    .line 21
    move-result-wide p1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const-wide/16 p1, 0x0

    .line 24
    .line 25
    :goto_0
    return-wide p1
.end method

.method public final d(Ljava/util/List;Z)J
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;Z)J"
        }
    .end annotation

    .line 1
    const-string v0, "ids"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LE/d;->a:Lf3/d;

    .line 7
    .line 8
    invoke-virtual {v0}, Lf3/d;->i()Lcom/adguard/flm/FlmAdapter;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p1, p2}, Lcom/adguard/flm/FlmAdapter;->enableFilterLists(Ljava/util/List;Z)Ljava/lang/Long;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 19
    .line 20
    .line 21
    move-result-wide p1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const-wide/16 p1, 0x0

    .line 24
    .line 25
    :goto_0
    return-wide p1
.end method

.method public final e(Ljava/lang/String;)Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;
    .locals 1

    .line 1
    const-string/jumbo v0, "url"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, LE/d;->a:Lf3/d;

    .line 8
    .line 9
    invoke-virtual {v0}, Lf3/d;->f()Lcom/adguard/flm/FlmAdapter;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0, p1}, Lcom/adguard/flm/FlmAdapter;->fetchFilterListMetadataWithBody(Ljava/lang/String;)Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final f(Ljava/lang/String;)Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;
    .locals 1

    .line 1
    const-string/jumbo v0, "url"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, LE/d;->a:Lf3/d;

    .line 8
    .line 9
    invoke-virtual {v0}, Lf3/d;->i()Lcom/adguard/flm/FlmAdapter;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0, p1}, Lcom/adguard/flm/FlmAdapter;->fetchFilterListMetadataWithBody(Ljava/lang/String;)Lcom/adguard/flm/protobuf/FilterListMetadataWithBody;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final g(Ljava/util/List;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/adguard/flm/protobuf/ActiveRulesInfoRaw;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "ids"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LE/d;->a:Lf3/d;

    .line 7
    .line 8
    invoke-virtual {v0}, Lf3/d;->i()Lcom/adguard/flm/FlmAdapter;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p1}, Lcom/adguard/flm/FlmAdapter;->getActiveRulesRaw(Ljava/util/List;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final h(Ljava/util/List;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/adguard/flm/protobuf/FilterListRulesRaw;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "ids"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LE/d;->a:Lf3/d;

    .line 7
    .line 8
    invoke-virtual {v0}, Lf3/d;->f()Lcom/adguard/flm/FlmAdapter;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p1}, Lcom/adguard/flm/FlmAdapter;->getFilterRulesAsStrings(Ljava/util/List;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    :cond_0
    return-object p1
.end method

.method public final i(Ljava/util/List;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/adguard/flm/protobuf/RulesCountByFilter;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "ids"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LE/d;->a:Lf3/d;

    .line 7
    .line 8
    invoke-virtual {v0}, Lf3/d;->f()Lcom/adguard/flm/FlmAdapter;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p1}, Lcom/adguard/flm/FlmAdapter;->getRulesCount(Ljava/util/List;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    :cond_0
    return-object p1
.end method

.method public final j()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adguard/flm/protobuf/StoredFilterMetadata;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LE/d;->a:Lf3/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Lf3/d;->f()Lcom/adguard/flm/FlmAdapter;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcom/adguard/flm/FlmAdapter;->getStoredFiltersMetadata()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :cond_0
    return-object v0
.end method

.method public final k(Ljava/util/List;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/adguard/flm/protobuf/FilterListRulesRaw;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "ids"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LE/d;->a:Lf3/d;

    .line 7
    .line 8
    invoke-virtual {v0}, Lf3/d;->i()Lcom/adguard/flm/FlmAdapter;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p1}, Lcom/adguard/flm/FlmAdapter;->getFilterRulesAsStrings(Ljava/util/List;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    :cond_0
    return-object p1
.end method

.method public final l(Ljava/util/List;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/adguard/flm/protobuf/RulesCountByFilter;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "ids"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LE/d;->a:Lf3/d;

    .line 7
    .line 8
    invoke-virtual {v0}, Lf3/d;->i()Lcom/adguard/flm/FlmAdapter;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p1}, Lcom/adguard/flm/FlmAdapter;->getRulesCount(Ljava/util/List;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    :cond_0
    return-object p1
.end method

.method public final m()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/adguard/flm/protobuf/StoredFilterMetadata;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LE/d;->a:Lf3/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Lf3/d;->i()Lcom/adguard/flm/FlmAdapter;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcom/adguard/flm/FlmAdapter;->getStoredFiltersMetadata()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :cond_0
    return-object v0
.end method

.method public final n(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Lcom/adguard/flm/protobuf/FullFilterList;
    .locals 1

    .line 1
    const-string v0, "downloadUrl"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LE/d;->a:Lf3/d;

    .line 7
    .line 8
    invoke-virtual {v0}, Lf3/d;->i()Lcom/adguard/flm/FlmAdapter;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p1, p2, p3, p4}, Lcom/adguard/flm/FlmAdapter;->installCustomFilterList(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Lcom/adguard/flm/protobuf/FullFilterList;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final o(Ljava/lang/String;Ljava/io/File;JZZLjava/lang/String;Ljava/lang/String;)Lcom/adguard/flm/protobuf/FullFilterList;
    .locals 10

    .line 1
    move-object v9, p0

    .line 2
    move-object v1, p1

    .line 3
    move-object v0, p2

    .line 4
    const-string v2, "downloadUrl"

    .line 5
    .line 6
    invoke-static {p1, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p2}, Ljava/io/File;->exists()Z

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-eqz v3, :cond_0

    .line 17
    .line 18
    const/4 v3, 0x1

    .line 19
    invoke-static {p2, v2, v3, v2}, Lq7/i;->f(Ljava/io/File;Ljava/nio/charset/Charset;ILjava/lang/Object;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v6

    .line 23
    move-object v0, p0

    .line 24
    move-object v1, p1

    .line 25
    move-wide v2, p3

    .line 26
    move v4, p5

    .line 27
    move/from16 v5, p6

    .line 28
    .line 29
    move-object/from16 v7, p7

    .line 30
    .line 31
    move-object/from16 v8, p8

    .line 32
    .line 33
    invoke-virtual/range {v0 .. v8}, LE/d;->p(Ljava/lang/String;JZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/adguard/flm/protobuf/FullFilterList;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    return-object v0

    .line 38
    :cond_0
    invoke-static {p1}, LN8/o;->y(Ljava/lang/CharSequence;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    return-object v2

    .line 45
    :cond_1
    move/from16 v0, p6

    .line 46
    .line 47
    move-object/from16 v3, p7

    .line 48
    .line 49
    move-object/from16 v4, p8

    .line 50
    .line 51
    invoke-virtual {p0, p1, v0, v3, v4}, LE/d;->n(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Lcom/adguard/flm/protobuf/FullFilterList;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    if-eqz v0, :cond_2

    .line 56
    .line 57
    invoke-virtual {v0}, Lcom/adguard/flm/protobuf/FullFilterList;->getId()I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-static {v1}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    move v2, p5

    .line 70
    invoke-virtual {p0, v1, p5}, LE/d;->d(Ljava/util/List;Z)J

    .line 71
    .line 72
    .line 73
    move-object v2, v0

    .line 74
    :cond_2
    return-object v2
.end method

.method public final p(Ljava/lang/String;JZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/adguard/flm/protobuf/FullFilterList;
    .locals 10

    .line 1
    const-string v0, "downloadUrl"

    .line 2
    .line 3
    move-object v2, p1

    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "filterBody"

    .line 8
    .line 9
    move-object/from16 v7, p6

    .line 10
    .line 11
    invoke-static {v7, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    move-object v0, p0

    .line 15
    iget-object v1, v0, LE/d;->a:Lf3/d;

    .line 16
    .line 17
    invoke-virtual {v1}, Lf3/d;->i()Lcom/adguard/flm/FlmAdapter;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    move-wide v3, p2

    .line 22
    move v5, p4

    .line 23
    move v6, p5

    .line 24
    move-object/from16 v8, p7

    .line 25
    .line 26
    move-object/from16 v9, p8

    .line 27
    .line 28
    invoke-interface/range {v1 .. v9}, Lcom/adguard/flm/FlmAdapter;->installCustomFilterFromString(Ljava/lang/String;JZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/adguard/flm/protobuf/FullFilterList;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    return-object v1
.end method

.method public final q(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Lcom/adguard/flm/protobuf/FullFilterList;
    .locals 1

    .line 1
    const-string v0, "downloadUrl"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LE/d;->a:Lf3/d;

    .line 7
    .line 8
    invoke-virtual {v0}, Lf3/d;->f()Lcom/adguard/flm/FlmAdapter;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p1, p2, p3, p4}, Lcom/adguard/flm/FlmAdapter;->installCustomFilterList(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Lcom/adguard/flm/protobuf/FullFilterList;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final r(Ljava/lang/String;Ljava/io/File;JZZLjava/lang/String;Ljava/lang/String;)Lcom/adguard/flm/protobuf/FullFilterList;
    .locals 10

    .line 1
    move-object v9, p0

    .line 2
    move-object v1, p1

    .line 3
    move-object v0, p2

    .line 4
    const-string v2, "downloadUrl"

    .line 5
    .line 6
    invoke-static {p1, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p2}, Ljava/io/File;->exists()Z

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-eqz v3, :cond_0

    .line 17
    .line 18
    const/4 v3, 0x1

    .line 19
    invoke-static {p2, v2, v3, v2}, Lq7/i;->f(Ljava/io/File;Ljava/nio/charset/Charset;ILjava/lang/Object;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v6

    .line 23
    move-object v0, p0

    .line 24
    move-object v1, p1

    .line 25
    move-wide v2, p3

    .line 26
    move v4, p5

    .line 27
    move/from16 v5, p6

    .line 28
    .line 29
    move-object/from16 v7, p7

    .line 30
    .line 31
    move-object/from16 v8, p8

    .line 32
    .line 33
    invoke-virtual/range {v0 .. v8}, LE/d;->s(Ljava/lang/String;JZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/adguard/flm/protobuf/FullFilterList;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    return-object v0

    .line 38
    :cond_0
    invoke-static {p1}, LN8/o;->y(Ljava/lang/CharSequence;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    return-object v2

    .line 45
    :cond_1
    const/4 v0, 0x0

    .line 46
    move-object/from16 v3, p7

    .line 47
    .line 48
    move-object/from16 v4, p8

    .line 49
    .line 50
    invoke-virtual {p0, p1, v0, v3, v4}, LE/d;->q(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Lcom/adguard/flm/protobuf/FullFilterList;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    if-eqz v0, :cond_2

    .line 55
    .line 56
    invoke-virtual {v0}, Lcom/adguard/flm/protobuf/FullFilterList;->getId()I

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-static {v1}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    move v2, p5

    .line 69
    invoke-virtual {p0, v1, p5}, LE/d;->c(Ljava/util/List;Z)J

    .line 70
    .line 71
    .line 72
    move-object v2, v0

    .line 73
    :cond_2
    return-object v2
.end method

.method public final s(Ljava/lang/String;JZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/adguard/flm/protobuf/FullFilterList;
    .locals 10

    .line 1
    const-string v0, "downloadUrl"

    .line 2
    .line 3
    move-object v2, p1

    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "filterBody"

    .line 8
    .line 9
    move-object/from16 v7, p6

    .line 10
    .line 11
    invoke-static {v7, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    move-object v0, p0

    .line 15
    iget-object v1, v0, LE/d;->a:Lf3/d;

    .line 16
    .line 17
    invoke-virtual {v1}, Lf3/d;->f()Lcom/adguard/flm/FlmAdapter;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    move-wide v3, p2

    .line 22
    move v5, p4

    .line 23
    move v6, p5

    .line 24
    move-object/from16 v8, p7

    .line 25
    .line 26
    move-object/from16 v9, p8

    .line 27
    .line 28
    invoke-interface/range {v1 .. v9}, Lcom/adguard/flm/FlmAdapter;->installCustomFilterFromString(Ljava/lang/String;JZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/adguard/flm/protobuf/FullFilterList;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    return-object v1
.end method

.method public final t(ILjava/lang/String;)Z
    .locals 1

    .line 1
    const-string v0, "filePath"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LE/d;->a:Lf3/d;

    .line 7
    .line 8
    invoke-virtual {v0}, Lf3/d;->f()Lcom/adguard/flm/FlmAdapter;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p1, p2}, Lcom/adguard/flm/FlmAdapter;->saveRulesToFileBlob(ILjava/lang/String;)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    return p1
.end method

.method public final u(ILjava/lang/String;)Z
    .locals 1

    .line 1
    const-string v0, "filePath"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LE/d;->a:Lf3/d;

    .line 7
    .line 8
    invoke-virtual {v0}, Lf3/d;->i()Lcom/adguard/flm/FlmAdapter;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p1, p2}, Lcom/adguard/flm/FlmAdapter;->saveRulesToFileBlob(ILjava/lang/String;)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    return p1
.end method

.method public final v(ILjava/lang/String;Z)Z
    .locals 1

    .line 1
    const-string v0, "title"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LE/d;->a:Lf3/d;

    .line 7
    .line 8
    invoke-virtual {v0}, Lf3/d;->i()Lcom/adguard/flm/FlmAdapter;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p1, p2, p3}, Lcom/adguard/flm/FlmAdapter;->updateCustomFilterMetadata(ILjava/lang/String;Z)Ljava/lang/Boolean;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 p1, 0x0

    .line 24
    :goto_0
    return p1
.end method
