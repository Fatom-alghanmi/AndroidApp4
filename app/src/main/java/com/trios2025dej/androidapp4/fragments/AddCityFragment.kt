package com.trios2025dej.androidapp4.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.trios2025dej.androidapp4.R
import com.trios2025dej.androidapp4.model.Destination
import com.trios2025dej.androidapp4.utils.DestinationRepository

class AddCityFragment : Fragment() {

    private lateinit var cityNameInput: EditText
    private lateinit var cityCountryInput: EditText
    private lateinit var cityDescInput: EditText
    private lateinit var cityFunFactInput: EditText
    private lateinit var saveButton: Button

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_add_city, container, false)

        cityNameInput = view.findViewById(R.id.cityNameInput)
        cityCountryInput = view.findViewById(R.id.cityCountryInput)
        cityDescInput = view.findViewById(R.id.cityDescInput)
        cityFunFactInput = view.findViewById(R.id.cityFunFactInput)
        saveButton = view.findViewById(R.id.saveCityButton)

        saveButton.setOnClickListener {
            addCity()
        }

        return view
    }

    private fun addCity() {
        val name = cityNameInput.text.toString().trim()
        val country = cityCountryInput.text.toString().trim()
        val desc = cityDescInput.text.toString().trim()
        val funFact = cityFunFactInput.text.toString().trim()

        if (name.isEmpty() || country.isEmpty()) {
            Toast.makeText(requireContext(), "Name and country are required", Toast.LENGTH_SHORT).show()
            return
        }

        // Add new city with default placeholder image
        val newCity = Destination(
            name = name,
            country = country,
            description = desc,
            funFact = funFact,
            imageResId = R.drawable.ic_default_city
        )
        DestinationRepository.destinations.add(newCity)

        Toast.makeText(requireContext(), "$name added!", Toast.LENGTH_SHORT).show()

        // Go back to the list
        requireActivity().supportFragmentManager.popBackStack()
    }
}
