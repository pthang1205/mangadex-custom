package eu.kanade.tachiyomi.extension.vi.demosource

import eu.kanade.tachiyomi.source.model.FilterList
import eu.kanade.tachiyomi.source.model.MangasPage
import eu.kanade.tachiyomi.source.model.Page
import eu.kanade.tachiyomi.source.model.SChapter
import eu.kanade.tachiyomi.source.model.SManga
import keiyoushi.annotation.Source
import keiyoushi.source.KeiSource
import keiyoushi.source.model.SMangaUpdate

@Source
abstract class DemoSource : KeiSource() {

    private val demoImage =
        "https://placehold.co/600x900/png"

    private fun demoManga() = SManga.create().apply {
        title = "Truyen Demo"
        url = "/demo"
        author = "Demo Author"
        description = "Truyen mau kiem tra extension."
        thumbnail_url = demoImage
    }

    override suspend fun getPopularMangaList(
        page: Int
    ): MangasPage =
        MangasPage(listOf(demoManga()), false)

    override suspend fun getLatestMangaList(
        page: Int
    ): MangasPage = getPopularMangaList(page)

    override suspend fun getSearchMangaList(
        page: Int,
        query: String,
        filters: FilterList
    ): MangasPage {
        val results = listOf(demoManga()).filter {
            it.title.contains(query, ignoreCase = true)
        }
        return MangasPage(results, false)
    }

    override suspend fun getMangaUpdate(
        manga: SManga,
        chapters: List<SChapter>,
        fetchDetails: Boolean,
        fetchChapters: Boolean
    ): SMangaUpdate {
        val chapter = SChapter.create().apply {
            name = "Chapter 1"
            url = "/demo/chapter-1"
            chapter_number = 1f
        }

        return SMangaUpdate(
            demoManga(),
            listOf(chapter)
        )
    }

    override suspend fun getPageList(
        chapter: SChapter
    ): List<Page> =
        (0..2).map {
            Page(it, imageUrl = demoImage)
        }
}
