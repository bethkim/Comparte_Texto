package com.example.comparte_texto



import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import com.example.comparte_texto.R

class TextShareFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val view = inflater.inflate(R.layout.fragment_share_text, container, false)

        setupShareButton(view)

        return view
    }

    private fun setupShareButton(view: View) {

        val editTextShare = view.findViewById<EditText>(R.id.editTextShare)
        val buttonShare = view.findViewById<Button>(R.id.buttonShare)


        buttonShare.setOnClickListener {
            val textToShare = editTextShare.text.toString()

            if (textToShare.isNotEmpty()) {
                val shareIntent = Intent().apply {
                    action = Intent.ACTION_SEND
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, textToShare)
                }


                val chooser = Intent.createChooser(shareIntent, "Reina, Por deonde desea compartir el texto?")
                startActivity(chooser)
            }
        }
    }
}