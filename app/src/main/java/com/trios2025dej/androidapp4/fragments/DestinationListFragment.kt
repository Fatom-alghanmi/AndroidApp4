package com.trios2025dej.androidapp4.fragments

import android.app.AlertDialog
import android.os.Bundle
import android.view.*
import android.widget.EditText
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.trios2025dej.androidapp4.R
import com.trios2025dej.androidapp4.adapters.DestinationAdapter
import com.trios2025dej.androidapp4.model.Destination
import com.trios2025dej.androidapp4.utils.DestinationRepository

class DestinationListFragment : Fragment() {

    private lateinit var adapter: DestinationAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setHasOptionsMenu(true)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_list, container, false)

        // ✅ Load saved cities and favorites
        DestinationRepository.loadCities()
        DestinationRepository.loadFavorites()

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(context)
        adapter = DestinationAdapter(
            DestinationRepository.destinations.toMutableList(),
            onItemClick = { destination ->
                parentFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, DetailFragment.newInstance(destination))
                    .addToBackStack(null)
                    .commit()
            },
            onFavoriteChanged = { DestinationRepository.saveFavorites() }
        )
        recyclerView.adapter = adapter

        return view
    }

    // Public function to add a new city
    fun showAddCityDialog() {
        val context = requireContext()
        val dialogView = layoutInflater.inflate(R.layout.dialog_add_city, null)
        val nameInput = dialogView.findViewById<EditText>(R.id.cityNameInput)
        val countryInput = dialogView.findViewById<EditText>(R.id.cityCountryInput)
        val descriptionInput = dialogView.findViewById<EditText>(R.id.cityDescInput)
        val funFactInput = dialogView.findViewById<EditText>(R.id.cityFunFactInput)

        AlertDialog.Builder(context)
            .setTitle("Add New City")
            .setView(dialogView)
            .setPositiveButton("Add") { dialog, _ ->
                val name = nameInput.text.toString().trim()
                val country = countryInput.text.toString().trim()
                val desc = descriptionInput.text.toString().trim()
                val funFact = funFactInput.text.toString().trim()

                if (name.isNotEmpty() && country.isNotEmpty()) {
                    val newCity = Destination(
                        name = name,
                        country = country,
                        imageResId = getImageForCity(name),
                        description = desc,
                        funFact = funFact
                    )
                    DestinationRepository.destinations.add(newCity)
                    adapter.notifyItemInserted(DestinationRepository.destinations.size - 1)

                    // ✅ Save new city
                    DestinationRepository.saveCities()
                }

                dialog.dismiss()
            }
            .setNegativeButton("Cancel") { dialog, _ -> dialog.dismiss() }
            .show()
    }

    // Helper function to get city image
    private fun getImageForCity(name: String): Int {
        return when (name.lowercase()) {
            "paris" -> R.drawable.paris
            "tokyo" -> R.drawable.tokyo
            "toronto" -> R.drawable.toronto
            "cairo" -> R.drawable.cairo
            "sanaa" -> R.drawable.sanaa
            else -> R.drawable.ic_default_city // fallback
        }
    }
}
