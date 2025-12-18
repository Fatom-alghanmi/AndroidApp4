package com.trios2025dej.androidapp4.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.trios2025dej.androidapp4.R

class CityDetailFragment : Fragment() {

    companion object {
        const val ARG_CITY_NAME = "city_name"
        const val ARG_ATTRACTIONS = "attractions"
        const val ARG_FUN_FACT = "fun_fact"

        fun newInstance(cityName: String, attractions: String, funFact: String): CityDetailFragment {
            val fragment = CityDetailFragment()
            val args = Bundle()
            args.putString(ARG_CITY_NAME, cityName)
            args.putString(ARG_ATTRACTIONS, attractions)
            args.putString(ARG_FUN_FACT, funFact)
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_city_detail, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val cityName = arguments?.getString(ARG_CITY_NAME)
        val attractions = arguments?.getString(ARG_ATTRACTIONS)
        val funFact = arguments?.getString(ARG_FUN_FACT)

        view.findViewById<TextView>(R.id.tvCityName).text = cityName
        view.findViewById<TextView>(R.id.tvAttractions).text = attractions
        view.findViewById<TextView>(R.id.tvFunFact).text = funFact
    }
}
