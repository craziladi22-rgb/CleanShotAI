
package com.example.cleanshotai

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.graphics.BitmapFactory
import android.net.Uri
import android.widget.*
import android.view.ViewGroup
import android.graphics.Color

class MainActivity : Activity() {

    private lateinit var preview: ImageView
    private lateinit var status: TextView

    private val PICK_IMAGE = 100

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(32, 40, 32, 32)
        layout.setBackgroundColor(Color.rgb(248, 247, 244))

        val title = TextView(this)
        title.text = "CleanShot AI"
        title.textSize = 30f
        title.setTextColor(Color.rgb(35, 45, 55))
        layout.addView(title)

        val subtitle = TextView(this)
        subtitle.text = "A cleaner-looking room starts with a photo."
        subtitle.textSize = 16f
        layout.addView(subtitle)

        val chooseButton = Button(this)
        chooseButton.text = "Choose a Room Photo"
        layout.addView(chooseButton)

        preview = ImageView(this)
        preview.adjustViewBounds = true
        preview.scaleType = ImageView.ScaleType.FIT_CENTER

        layout.addView(
            preview,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        val cleanupButton = Button(this)
        cleanupButton.text = "Clean My Photo"
        layout.addView(cleanupButton)

        status = TextView(this)
        status.text = "Choose a photo to get started."
        status.textSize = 15f
        layout.addView(status)

        chooseButton.setOnClickListener {
            val intent = Intent(Intent.ACTION_GET_CONTENT)
            intent.type = "image/*"
            startActivityForResult(intent, PICK_IMAGE)
        }

        cleanupButton.setOnClickListener {
            status.text =
                "Your photo is ready. AI cleanup will be connected in the next stage."
        }

        setContentView(layout)
    }

    @Deprecated("Use Activity Result APIs in a future update")
    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == PICK_IMAGE &&
            resultCode == RESULT_OK &&
            data?.data != null
        ) {
            val uri: Uri = data.data!!
            preview.setImageURI(uri)
            status.text = "Photo selected! Ready for cleanup."
        }
    }
}
