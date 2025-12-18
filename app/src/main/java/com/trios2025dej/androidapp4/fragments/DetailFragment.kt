package com.trios2025dej.androidapp4.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.trios2025dej.androidapp4.R
import com.trios2025dej.androidapp4.model.Destination

class DetailFragment : Fragment() {

    companion object {
        private const val ARG_DESTINATION = "destination"

        fun newInstance(destination: Destination) = DetailFragment().apply {
            arguments = Bundle().apply {
                putParcelable(ARG_DESTINATION, destination)
            }
        }
    }

    private var destination: Destination? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        destination = arguments?.getParcelable(ARG_DESTINATION)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_detail, container, false)

        val cityImage = view.findViewById<ImageView>(R.id.cityImage)
        val cityName = view.findViewById<TextView>(R.id.cityName)
        val cityDesc = view.findViewById<TextView>(R.id.cityDesc)
        val funFact = view.findViewById<TextView>(R.id.funFact)

        // Safely set data
        destination?.let {
            cityImage.setImageResource(it.imageResId)
            cityName.text = it.name
            cityDesc.text = it.description
            funFact.text = it.funFact
        }

        return view
    }
}
