package com.example.data

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import com.example.model.StudyMaterial
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

object StudyPdfGenerator {

    private const val PAGE_WIDTH = 595
    private const val PAGE_HEIGHT = 842
    private const val MARGIN_X = 44f

    suspend fun ensurePdfFile(context: Context, material: StudyMaterial): File = withContext(Dispatchers.IO) {
        val dir = File(context.filesDir, "pdfs")
        if (!dir.exists()) dir.mkdirs()
        val file = File(dir, "${material.id}.pdf")
        if (file.exists() && file.length() > 1024L) {
            return@withContext file
        }

        val document = PdfDocument()

        // Page 1: Title Banner, Overview & Key Concepts
        val page1 = document.startPage(PdfDocument.PageInfo.Builder(PAGE_WIDTH, PAGE_HEIGHT, 1).create())
        drawPage1(page1.canvas, material)
        document.finishPage(page1)

        // Page 2: Core Formulas / Rules & Exam Tips
        val page2 = document.startPage(PdfDocument.PageInfo.Builder(PAGE_WIDTH, PAGE_HEIGHT, 2).create())
        drawPage2(page2.canvas, material)
        document.finishPage(page2)

        // Page 3: Worked Example & Quick Self-Check
        val page3 = document.startPage(PdfDocument.PageInfo.Builder(PAGE_WIDTH, PAGE_HEIGHT, 3).create())
        drawPage3(page3.canvas, material)
        document.finishPage(page3)

        FileOutputStream(file).use { out ->
            document.writeTo(out)
        }
        document.close()
        file
    }

    private fun drawHeader(canvas: Canvas, material: StudyMaterial, pageNumber: Int) {
        val headerBg = Paint().apply { color = Color.rgb(13, 71, 161) }
        canvas.drawRect(0f, 0f, PAGE_WIDTH.toFloat(), 96f, headerBg)

        val accentBar = Paint().apply { color = Color.rgb(30, 136, 229) }
        canvas.drawRect(0f, 92f, PAGE_WIDTH.toFloat(), 98f, accentBar)

        val schoolPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.rgb(191, 219, 254)
            textSize = 11f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
        }
        canvas.drawText("SWAMI ATMANAND EXCELLENCE SCHOOL • STUDY NOTES", MARGIN_X, 32f, schoolPaint)

        val titlePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.WHITE
            textSize = 18f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
        }
        canvas.drawText(material.title.take(44), MARGIN_X, 58f, titlePaint)

        val metaPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.rgb(227, 242, 253)
            textSize = 11f
        }
        canvas.drawText("${material.subject.label}  |  ${material.classRange}  |  ${material.chapterLabel}", MARGIN_X, 78f, metaPaint)

        // Footer
        val linePaint = Paint().apply {
            color = Color.rgb(203, 213, 225)
            strokeWidth = 1f
        }
        canvas.drawLine(MARGIN_X, PAGE_HEIGHT - 44f, PAGE_WIDTH - MARGIN_X, PAGE_HEIGHT - 44f, linePaint)

        val footerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.rgb(100, 116, 139)
            textSize = 10f
        }
        canvas.drawText("Swami Atmanand Excellence School • Digital Notes Archive", MARGIN_X, PAGE_HEIGHT - 24f, footerPaint)
        canvas.drawText("Page $pageNumber of 3", PAGE_WIDTH - MARGIN_X - 60f, PAGE_HEIGHT - 24f, footerPaint)
    }

    private fun drawPage1(canvas: Canvas, material: StudyMaterial) {
        canvas.drawColor(Color.WHITE)
        drawHeader(canvas, material, 1)

        var y = 140f
        y = drawSectionHeading(canvas, "1. Chapter Overview", y)

        val boxPaint = Paint().apply { color = Color.rgb(239, 246, 255) }
        val borderPaint = Paint().apply {
            color = Color.rgb(147, 197, 253)
            style = Paint.Style.STROKE
            strokeWidth = 1.5f
        }
        val boxRect = RectF(MARGIN_X, y, PAGE_WIDTH - MARGIN_X, y + 110f)
        canvas.drawRoundRect(boxRect, 12f, 12f, boxPaint)
        canvas.drawRoundRect(boxRect, 12f, 12f, borderPaint)

        y = drawWrappedText(canvas, material.overview, MARGIN_X + 16f, y + 26f, PAGE_WIDTH - 2 * MARGIN_X - 32f, 13f, Color.rgb(30, 41, 59))
        y = maxOf(y + 24f, boxRect.bottom + 34f)

        y = drawSectionHeading(canvas, "2. Key Takeaways & Core Concepts", y)
        material.keyPoints.forEachIndexed { idx, point ->
            val bulletBg = Paint().apply { color = Color.rgb(21, 101, 192) }
            canvas.drawCircle(MARGIN_X + 10f, y + 10f, 9f, bulletBg)
            val numPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.WHITE
                textSize = 10f
                typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
            }
            canvas.drawText("${idx + 1}", MARGIN_X + 7f, y + 14f, numPaint)
            y = drawWrappedText(
                canvas,
                point,
                MARGIN_X + 30f,
                y + 14f,
                PAGE_WIDTH - 2 * MARGIN_X - 30f,
                13f,
                Color.rgb(51, 65, 85)
            )
            y += 18f
        }
    }

    private fun drawPage2(canvas: Canvas, material: StudyMaterial) {
        canvas.drawColor(Color.WHITE)
        drawHeader(canvas, material, 2)

        var y = 140f
        y = drawSectionHeading(canvas, "3. Essential Formulas & Rules", y)

        material.formulasOrRules.forEach { formula ->
            val cardRect = RectF(MARGIN_X, y, PAGE_WIDTH - MARGIN_X, y + 72f)
            val cardPaint = Paint().apply { color = Color.rgb(248, 250, 255) }
            val strokePaint = Paint().apply {
                color = Color.rgb(191, 219, 254)
                style = Paint.Style.STROKE
                strokeWidth = 1.5f
            }
            val barPaint = Paint().apply { color = Color.rgb(13, 71, 161) }

            canvas.drawRoundRect(cardRect, 10f, 10f, cardPaint)
            canvas.drawRoundRect(cardRect, 10f, 10f, strokePaint)
            canvas.drawRoundRect(RectF(MARGIN_X, y, MARGIN_X + 6f, y + 72f), 4f, 4f, barPaint)

            drawWrappedText(
                canvas,
                formula,
                MARGIN_X + 20f,
                y + 30f,
                PAGE_WIDTH - 2 * MARGIN_X - 36f,
                13.5f,
                Color.rgb(15, 23, 42),
                bold = true
            )
            y += 90f
        }

        y += 16f
        y = drawSectionHeading(canvas, "4. Quick Exam Preparation Checklist", y)
        val tips = listOf(
            "Read each definition carefully and underline key scientific or mathematical terms.",
            "Show step-by-step substitution and units clearly to score full step marks.",
            "Practice at least 5 problems from this chapter in the Interactive Quiz tab."
        )
        tips.forEach { tip ->
            y = drawWrappedText(
                canvas,
                "•  $tip",
                MARGIN_X + 6f,
                y + 14f,
                PAGE_WIDTH - 2 * MARGIN_X - 12f,
                12.5f,
                Color.rgb(71, 85, 105)
            )
            y += 12f
        }
    }

    private fun drawPage3(canvas: Canvas, material: StudyMaterial) {
        canvas.drawColor(Color.WHITE)
        drawHeader(canvas, material, 3)

        var y = 140f
        y = drawSectionHeading(canvas, "5. ${material.workedExampleTitle}", y)

        val exRect = RectF(MARGIN_X, y, PAGE_WIDTH - MARGIN_X, y + 210f)
        val exBg = Paint().apply { color = Color.rgb(241, 245, 253) }
        val exBorder = Paint().apply {
            color = Color.rgb(21, 101, 192)
            style = Paint.Style.STROKE
            strokeWidth = 1.5f
        }
        canvas.drawRoundRect(exRect, 12f, 12f, exBg)
        canvas.drawRoundRect(exRect, 12f, 12f, exBorder)

        var innerY = y + 30f
        material.workedExampleBody.split("\n").forEach { line ->
            innerY = drawWrappedText(
                canvas,
                line,
                MARGIN_X + 18f,
                innerY,
                PAGE_WIDTH - 2 * MARGIN_X - 36f,
                13f,
                Color.rgb(15, 23, 42)
            )
            innerY += 10f
        }

        y = exRect.bottom + 36f
        y = drawSectionHeading(canvas, "6. Self-Revision Reflection", y)
        drawWrappedText(
            canvas,
            "Prepared by the Faculty of Swami Atmanand Excellence School. Review these notes before class discussions and complete the subject practice quiz for mastery.",
            MARGIN_X,
            y + 14f,
            PAGE_WIDTH - 2 * MARGIN_X,
            12.5f,
            Color.rgb(71, 85, 105)
        )
    }

    private fun drawSectionHeading(canvas: Canvas, heading: String, y: Float): Float {
        val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.rgb(13, 71, 161)
            textSize = 16f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
        }
        canvas.drawText(heading, MARGIN_X, y, paint)
        return y + 18f
    }

    private fun drawWrappedText(
        canvas: Canvas,
        text: String,
        startX: Float,
        startY: Float,
        maxWidth: Float,
        textSize: Float,
        color: Int,
        bold: Boolean = false
    ): Float {
        val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            this.color = color
            this.textSize = textSize
            this.typeface = Typeface.create(Typeface.SANS_SERIF, if (bold) Typeface.BOLD else Typeface.NORMAL)
        }
        val words = text.split(" ")
        var line = StringBuilder()
        var currentY = startY
        val lineHeight = textSize + 6f

        for (word in words) {
            val candidate = if (line.isEmpty()) word else "${line} $word"
            if (paint.measureText(candidate) <= maxWidth) {
                line = StringBuilder(candidate)
            } else {
                canvas.drawText(line.toString(), startX, currentY, paint)
                currentY += lineHeight
                line = StringBuilder(word)
            }
        }
        if (line.isNotEmpty()) {
            canvas.drawText(line.toString(), startX, currentY, paint)
            currentY += lineHeight
        }
        return currentY
    }
}
