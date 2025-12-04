package com.example.a20210806_jung_jaehun

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.result)
        title = "투표 결과"

        val intent = intent
        val voteResult = intent.getIntArrayExtra("VoteCount")!!
        val imageName = intent.getStringArrayExtra("ImageName")!!

        val imageFileId = arrayOf(
            R.drawable.pic1, R.drawable.pic2, R.drawable.pic3,
            R.drawable.pic4, R.drawable.pic5, R.drawable.pic6,
            R.drawable.pic7, R.drawable.pic8, R.drawable.pic9
        )

        val tvTop = findViewById<TextView>(R.id.tvTop)
        val ivTop = findViewById<ImageView>(R.id.ivTop)
        var maxEntry = 0
        for (i in 1 until voteResult.size) {
            if (voteResult[maxEntry] < voteResult[i]) {
                maxEntry = i
            }
        }
        tvTop.text = imageName[maxEntry]
        ivTop.setImageResource(imageFileId[maxEntry])

        val tv = arrayOfNulls<TextView>(imageName.size)
        val rbar = arrayOfNulls<RatingBar>(imageName.size)

        val tvID = arrayOf(
            R.id.tv1, R.id.tv2, R.id.tv3, R.id.tv4, R.id.tv5,
            R.id.tv6, R.id.tv7, R.id.tv8, R.id.tv9
        )
        val rbarID = arrayOf(
            R.id.rbar1, R.id.rbar2, R.id.rbar3, R.id.rbar4,
            R.id.rbar5, R.id.rbar6, R.id.rbar7, R.id.rbar8, R.id.rbar9
        )

        for (i in 0 until voteResult.size) {
            tv[i] = findViewById(tvID[i])
            rbar[i] = findViewById(rbarID[i])
        }

        for (i in 0 until voteResult.size) {
            tv[i]?.text = imageName[i]
            rbar[i]?.rating = voteResult[i].toFloat()
        }

        val btnReturn = findViewById<Button>(R.id.btnReturn)
        btnReturn.setOnClickListener {
            finish()
        }
    }
}