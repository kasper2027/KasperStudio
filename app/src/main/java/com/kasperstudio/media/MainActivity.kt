package com.kasperstudio.media

import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.*
import androidx.activity.ComponentActivity
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : ComponentActivity() {

    private lateinit var page: LinearLayout
    private lateinit var scroll: ScrollView

    private val gold = Color.parseColor("#FFD978")
    private val white = Color.parseColor("#F4F8FF")
    private val muted = Color.parseColor("#A9BDE2")

    private var selectedTool = 0

    private val tools = listOf(
        "تحويل الفيديو إلى MP3",
        "قص الفيديو",
        "ضغط الفيديو",
        "دمج الفيديوهات",
        "تعديل صوت الفيديو",
        "قص الصوت",
        "دمج المقاطع الصوتية",
        "تعديل مستوى الصوت"
    )

    private val descriptions = listOf(
        "استخراج الصوت من مقاطع الفيديو",
        "تحديد بداية ونهاية الفيديو",
        "تقليل حجم الفيديو والتحكم بالجودة",
        "جمع عدة فيديوهات في مقطع واحد",
        "رفع الصوت وخفضه وكتمه",
        "استخراج جزء من التسجيل الصوتي",
        "دمج عدة تسجيلات صوتية",
        "التحكم بمستوى الصوت"
    )

    private val picker =
        registerForActivityResult(
            ActivityResultContracts.OpenDocument()
        ) { uri ->

            if (uri != null) {
                showSelectedFiles(listOf(uri))
            }
        }

    private val multiPicker =
        registerForActivityResult(
            ActivityResultContracts.OpenMultipleDocuments()
        ) { files ->

            if (files.size >= 2) {
                showSelectedFiles(files)
            } else if (files.isNotEmpty()) {
                toast("اختر ملفين على الأقل")
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        selectedTool =
            savedInstanceState?.getInt("tool") ?: 0

        scroll = ScrollView(this).apply {

            isFillViewport = true

            setBackgroundResource(
                R.drawable.bg_studio
            )

            layoutDirection =
                View.LAYOUT_DIRECTION_RTL
        }

        page = LinearLayout(this).apply {

            orientation = LinearLayout.VERTICAL

            gravity = Gravity.CENTER_HORIZONTAL

            setPadding(
                dp(18),
                dp(20),
                dp(18),
                dp(30)
            )
        }

        scroll.addView(page)

        setContentView(scroll)

        ViewCompat.setOnApplyWindowInsetsListener(
            scroll
        ) { view, insets ->

            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )

            view.setPadding(
                bars.left,
                bars.top,
                bars.right,
                bars.bottom
            )

            insets
        }

        home()
    }

    override fun onSaveInstanceState(out: Bundle) {

        out.putInt("tool", selectedTool)

        super.onSaveInstanceState(out)
    }

    private fun dp(value: Int): Int {

        return (
            value *
            resources.displayMetrics.density
        ).toInt()
    }

    private fun toast(message: String) {

        Toast.makeText(
            this,
            message,
            Toast.LENGTH_LONG
        ).show()
    }

    private fun label(
        value: String,
        size: Float,
        color: Int = white,
        bold: Boolean = false
    ) {

        val textView = TextView(this).apply {

            text = value

            textSize = size

            setTextColor(color)

            gravity = Gravity.CENTER

            setPadding(
                dp(4),
                dp(5),
                dp(4),
                dp(5)
            )

            if (bold) {

                setTypeface(
                    Typeface.DEFAULT,
                    Typeface.BOLD
                )
            }
        }

        page.addView(
            textView,
            LinearLayout.LayoutParams(-1, -2)
        )
    }

    private fun space(height: Int) {

        page.addView(
            Space(this),
            LinearLayout.LayoutParams(
                -1,
                dp(height)
            )
        )
    }

    private fun logo() {

        val image = ImageView(this).apply {

            setImageResource(
                R.drawable.ic_kasper
            )

            contentDescription =
                "شعار كاسبر ستوديو"

            elevation = dp(8).toFloat()
        }

        page.addView(
            image,
            LinearLayout.LayoutParams(
                dp(112),
                dp(112)
            )
        )
    }

    private fun card(
        title: String,
        subtitle: String,
        action: () -> Unit
    ) {

        val box = LinearLayout(this).apply {

            orientation = LinearLayout.VERTICAL

            gravity =
                Gravity.CENTER_VERTICAL or Gravity.START

            setPadding(
                dp(20),
                dp(16),
                dp(20),
                dp(16)
            )

            background = GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                intArrayOf(
                    Color.parseColor("#153567"),
                    Color.parseColor("#0C1D42"),
                    Color.parseColor("#08152F")
                )
            ).apply {

                cornerRadius = dp(20).toFloat()

                setStroke(
                    dp(1),
                    Color.parseColor("#365D99")
                )
            }

            elevation = dp(5).toFloat()

            isClickable = true

            isFocusable = true

            setOnClickListener {

                animate()
                    .scaleX(0.97f)
                    .scaleY(0.97f)
                    .setDuration(80)
                    .withEndAction {

                        animate()
                            .scaleX(1f)
                            .scaleY(1f)
                            .setDuration(100)
                            .start()

                        action()
                    }
                    .start()
            }
        }

        val heading = TextView(this).apply {

            text = title

            textSize = 18f

            setTextColor(gold)

            setTypeface(
                Typeface.DEFAULT,
                Typeface.BOLD
            )
        }

        val description = TextView(this).apply {

            text = subtitle

            textSize = 13f

            setTextColor(muted)

            setPadding(
                0,
                dp(6),
                0,
                0
            )
        }

        box.addView(heading)
        box.addView(description)

        val params = LinearLayout.LayoutParams(
            -1,
            -2
        )

        params.setMargins(
            0,
            dp(7),
            0,
            dp(7)
        )

        page.addView(box, params)
    }

    private fun home() {

        page.removeAllViews()

        scroll.scrollTo(0, 0)

        logo()

        space(10)

        label(
            "KASPER STUDIO",
            29f,
            gold,
            true
        )

        label(
            "كاسبر",
            24f,
            white,
            true
        )

        label(
            "استوديو احترافي بين يديك",
            15f,
            muted
        )

        space(8)

        label(
            "● معالجة محلية بدون إنترنت",
            14f,
            Color.parseColor("#28D99B"),
            true
        )

        space(20)

        label(
            "أدوات الفيديو",
            22f,
            gold,
            true
        )

        for (i in 0..4) {

            card(
                tools[i],
                descriptions[i]
            ) {

                selectFile(i)
            }
        }

        space(20)

        label(
            "أدوات الصوت",
            22f,
            gold,
            true
        )

        for (i in 5..7) {

            card(
                tools[i],
                descriptions[i]
            ) {

                selectFile(i)
            }
        }

        space(20)

        card(
            "عن التطبيق والمطور",
            "محمد المسّمني • تواصل معنا"
        ) {

            developer()
        }

        space(20)

        label(
            "تصميم وتطوير",
            13f,
            muted
        )

        label(
            "المصمم محمد المسّمني",
            16f,
            gold,
            true
        )

        label(
            "KASPER STUDIO © 2026",
            12f,
            muted
        )

        label(
            "الإصدار التجريبي 1.0.0",
            12f,
            muted
        )
    }

    private fun selectFile(index: Int) {

        selectedTool = index

        val mime = if (index <= 4) {
            "video/*"
        } else {
            "audio/*"
        }

        if (index == 3 || index == 6) {

            multiPicker.launch(
                arrayOf(mime)
            )

        } else {

            picker.launch(
                arrayOf(mime)
            )
        }
    }

    private fun showSelectedFiles(
        files: List<Uri>
    ) {

        page.removeAllViews()

        scroll.scrollTo(0, 0)

        logo()

        space(18)

        label(
            tools[selectedTool],
            24f,
            gold,
            true
        )

        label(
            "عدد الملفات المحددة: ${files.size}",
            16f,
            white
        )

        files.forEachIndexed { index, uri ->

            card(
                "الملف رقم ${index + 1}",
                "اضغط لفتح الملف ومعاينته"
            ) {

                val intent = Intent(
                    Intent.ACTION_VIEW
                ).apply {

                    setDataAndType(
                        uri,
                        contentResolver.getType(uri)
                            ?: if (selectedTool <= 4)
                                "video/*"
                            else
                                "audio/*"
                    )

                    addFlags(
                        Intent.FLAG_GRANT_READ_URI_PERMISSION
                    )
                }

                runCatching {

                    startActivity(intent)

                }.onFailure {

                    toast("تعذر فتح الملف")
                }
            }
        }

        space(15)

        label(
            "لم يتم ربط محرك التحرير بهذه النسخة بعد",
            14f,
            muted
        )

        card(
            "اختيار ملفات أخرى",
            "فتح مدير ملفات الهاتف"
        ) {

            selectFile(selectedTool)
        }

        card(
            "العودة للرئيسية",
            "جميع أدوات كاسبر"
        ) {

            home()
        }
    }

    private fun developer() {

        page.removeAllViews()

        scroll.scrollTo(0, 0)

        logo()

        space(15)

        label(
            "KASPER STUDIO",
            26f,
            gold,
            true
        )

        label(
            "المصمم والمطور",
            17f,
            muted
        )

        label(
            "محمد المسّمني",
            26f,
            gold,
            true
        )

        label(
            "Mohammed Al-Masmnee",
            16f,
            white
        )

        space(15)

        label(
            "\u200E+967733857138",
            20f,
            gold,
            true
        )

        card(
            "التواصل عبر واتساب",
            "إرسال رسالة مباشرة للمطور"
        ) {

            val message = Uri.encode(
                "مرحباً أستاذ محمد، أتواصل معك بخصوص تطبيق كاسبر ستوديو."
            )

            openLink(
                "https://wa.me/967733857138?text=$message"
            )
        }

        card(
            "الاتصال بالمطور",
            "فتح تطبيق الاتصال"
        ) {

            runCatching {

                startActivity(
                    Intent(
                        Intent.ACTION_DIAL,
                        Uri.parse("tel:+967733857138")
                    )
                )

            }.onFailure {

                toast("تطبيق الاتصال غير متوفر")
            }
        }

        card(
            "نسخ رقم المطور",
            "نسخ الرقم إلى الحافظة"
        ) {

            val clipboard = getSystemService(
                android.content.ClipboardManager::class.java
            )

            clipboard.setPrimaryClip(
                android.content.ClipData.newPlainText(
                    "Kasper Studio",
                    "+967733857138"
                )
            )

            toast("تم نسخ الرقم")
        }

        space(15)

        label(
            "الخصوصية",
            20f,
            gold,
            true
        )

        label(
            "لا يرفع التطبيق ملفاتك إلى خوادم خارجية.",
            15f,
            muted
        )

        space(15)

        card(
            "العودة للرئيسية",
            "استوديو كاسبر"
        ) {

            home()
        }
    }

    private fun openLink(url: String) {

        runCatching {

            startActivity(
                Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse(url)
                )
            )

        }.onFailure {

            toast("تعذر فتح الرابط")
        }
    }
}
