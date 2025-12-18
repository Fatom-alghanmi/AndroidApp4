package com.trios2025dej.androidapp4.fragments

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.trios2025dej.androidapp4.adapters.DestinationAdapter
import com.trios2025dej.androidapp4.utils.DestinationRepository
import com.trios2025dej.androidapp4.R

class FavoriteFragment : Fragment() {

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        val view = inflater.inflate(R.layout.fragment_list, container, false)

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(context)

        recyclerView.adapter = DestinationAdapter(
            DestinationRepository.getFavorites().toMutableList(),
            onItemClick = { destination ->
                parentFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, DetailFragment.newInstance(destination))
                    .addToBackStack(null)
                    .commit()
            },
            onFavoriteChanged = { DestinationRepository.saveFavorites() }
        )

        return view
    }
}
