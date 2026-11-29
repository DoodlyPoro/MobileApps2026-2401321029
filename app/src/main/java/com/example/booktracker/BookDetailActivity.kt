package com.example.booktracker

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class BookDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_book_detail)

        val title = intent.getStringExtra(EXTRA_TITLE).orEmpty()
        val author = intent.getStringExtra(EXTRA_AUTHOR).orEmpty()
        val category = intent.getStringExtra(EXTRA_CATEGORY).orEmpty().ifBlank { "Uncategorized" }
        val status = intent.getStringExtra(EXTRA_STATUS).orEmpty()
        val rating = intent.getIntExtra(EXTRA_RATING, 0)
        val notes = intent.getStringExtra(EXTRA_NOTES).orEmpty()

        findViewById<TextView>(R.id.tvDetailTitle).text = title
        findViewById<TextView>(R.id.tvDetailAuthor).text = "Author: $author"
        findViewById<TextView>(R.id.tvDetailCategory).text = "Category: $category"
        findViewById<TextView>(R.id.tvDetailStatus).text = "Status: $status"
        findViewById<TextView>(R.id.tvDetailRating).text = "Rating: ★ $rating/10"
        findViewById<TextView>(R.id.tvDetailNotes).text =
            if (notes.isNotBlank()) "Notes: $notes" else "Notes: —"

        val shareText = buildString {
            appendLine("Book: $title")
            appendLine("Author: $author")
            appendLine("Category: $category")
            appendLine("Status: $status")
            appendLine("Rating: $rating/10")
            if (notes.isNotBlank()) {
                appendLine("Notes: $notes")
            }
        }.trim()

        findViewById<MaterialButton>(R.id.btnDetailShare).setOnClickListener {
            val sendIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_SUBJECT, "Book: $title")
                putExtra(Intent.EXTRA_TEXT, shareText)
            }
            startActivity(Intent.createChooser(sendIntent, "Share book via"))
        }

        findViewById<MaterialButton>(R.id.btnDetailBack).setOnClickListener {
            finish()
        }
    }

    companion object {
        const val EXTRA_TITLE = "extra_title"
        const val EXTRA_AUTHOR = "extra_author"
        const val EXTRA_CATEGORY = "extra_category"
        const val EXTRA_STATUS = "extra_status"
        const val EXTRA_RATING = "extra_rating"
        const val EXTRA_NOTES = "extra_notes"
    }
}