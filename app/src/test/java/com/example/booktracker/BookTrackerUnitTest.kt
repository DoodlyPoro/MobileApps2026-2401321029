package com.example.booktracker

import com.example.booktracker.data.entity.Book
import com.example.booktracker.data.entity.Category
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test

class BookTrackerUnitTest {

    @Test
    fun book_creation_and_fields_are_preserved() {
        val book = Book(
            id = 1L,
            title = "Lord of the Mysteries",
            author = "Cuttlefish that loves diving",
            status = "Completed",
            rating = 10,
            notes = "Great web novel",
            categoryId = 2L
        )

        assertEquals(1L, book.id)
        assertEquals("Lord of the Mysteries", book.title)
        assertEquals("Cuttlefish that loves diving", book.author)
        assertEquals("Completed", book.status)
        assertEquals(10, book.rating)
        assertEquals("Great web novel", book.notes)
        assertEquals(2L, book.categoryId)
    }

    @Test
    fun category_equality_works_as_expected() {
        val c1 = Category(id = 1L, name = "Fantasy")
        val c2 = Category(id = 1L, name = "Fantasy")
        val c3 = Category(id = 2L, name = "Sci-Fi")

        assertEquals(c1, c2)
        assertNotEquals(c1, c3)
    }

    @Test
    fun book_copy_updates_rating_and_status() {
        val original = Book(
            id = 5L,
            title = "'Yellow Kid' Weil",
            author = "Joseph Weil",
            status = "To Read",
            rating = 5,
            notes = "",
            categoryId = 1L
        )

        val updated = original.copy(
            status = "Completed",
            rating = 8
        )

        assertEquals(original.id, updated.id)
        assertEquals(original.title, updated.title)
        assertEquals("Completed", updated.status)
        assertEquals(8, updated.rating)
    }
}